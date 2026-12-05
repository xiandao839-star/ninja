#!/usr/bin/env python3
import subprocess, re, os, json, glob, xml.etree.ElementTree as ET

APK = "Ninja Kernel (1.3.0).apk"
AAPT2 = "/home/antigravity/.local/bin/aapt2"

# 1. Source 1: unzip -l
unzip_out = subprocess.check_output(["unzip", "-l", APK], text=True)
zip_files = []
for line in unzip_out.splitlines():
    m = re.match(r'\s*(\d+)\s+\d{4}-\d{2}-\d{2}\s+\d{2}:\d{2}\s+(.+)$', line)
    if m and not m.group(2).endswith('/'):
        zip_files.append((int(m.group(1)), m.group(2)))

dex_in_zip = sorted(f for _, f in zip_files if f.endswith(".dex"))
so_in_zip = sorted(f for _, f in zip_files if f.endswith(".so"))
assets_in_zip = sorted(f for _, f in zip_files if f.startswith("assets/"))
raw_in_zip = sorted(f for _, f in zip_files if f.startswith("res/raw/"))

# 2. Source 1b: aapt2 dump permissions
perm_out = subprocess.check_output([AAPT2, "dump", "permissions", APK], text=True)
aapt2_uses_perms = re.findall(r"uses-permission: name='([^']+)'", perm_out)
aapt2_custom_perms = re.findall(r"^permission: (\S+)", perm_out, re.M)

# 3. Source 2: apktool_out
tree = ET.parse("extracted/apktool_out/AndroidManifest.xml")
root = tree.getroot()
ns = "{http://schemas.android.com/apk/res/android}"
manifest_uses_perms = [el.get(ns + "name") for el in root.findall("uses-permission")]
manifest_custom_perms = [el.get(ns + "name") for el in root.findall("permission")]

so_in_apktool = sorted(
    p.replace("extracted/apktool_out/", "")
    for p in glob.glob("extracted/apktool_out/lib/**/*.so", recursive=True)
)
assets_in_apktool = sorted(
    p.replace("extracted/apktool_out/", "")
    for p in glob.glob("extracted/apktool_out/assets/**/*", recursive=True)
    if os.path.isfile(p)
)
smali_dirs = sorted(glob.glob("extracted/apktool_out/smali*"))
smali_files = glob.glob("extracted/apktool_out/smali*/**/*.smali", recursive=True)

# 4. Source 3: jadx_out
java_files = glob.glob("extracted/java_src/sources/**/*.java", recursive=True)
app_java_files = glob.glob("extracted/java_src/sources/com/ninjakernel/**/*.java", recursive=True)
jadx_log = open("extracted/jadx_log.txt", encoding="utf-8", errors="ignore").read()
m_total = re.findall(r'progress:\s+\d+\s+of\s+(\d+)', jadx_log)
jadx_total_classes = int(m_total[-1]) if m_total else 0
m_err = re.search(r'finished with errors, count:\s+(\d+)', jadx_log)
jadx_error_count = int(m_err.group(1)) if m_err else 0
m_exit = re.search(r'JADX_EXIT=(\d+)', jadx_log)
jadx_exit = int(m_exit.group(1)) if m_exit else -1

# Cross-verification assertions
checks = {
    "dex_count_matches_smali_dirs": len(dex_in_zip) == len(smali_dirs),
    "so_list_matches_unzip": so_in_zip == so_in_apktool,
    "assets_list_matches_unzip": assets_in_zip == assets_in_apktool,
    "uses_permissions_match_100pct": aapt2_uses_perms == manifest_uses_perms,
    "custom_permissions_match_100pct": aapt2_custom_perms == manifest_custom_perms,
    "java_src_non_empty": len(java_files) > 0,
    "apktool_out_non_empty": len(smali_files) > 0,
    "espview_smali_backup_exists": os.path.isfile("extracted/apktool_out/smali_classes3/com/ninjakernel/view/ESPView.smali"),
}

result = {
    "apk": APK,
    "total_zip_files": len(zip_files),
    "dex_files": dex_in_zip,
    "so_files": so_in_zip,
    "assets_files": assets_in_zip,
    "res_raw_files_in_zip": raw_in_zip,
    "res_raw_files_in_apktool": sorted(os.listdir("extracted/apktool_out/res/raw")) if os.path.isdir("extracted/apktool_out/res/raw") else [],
    "uses_permissions_count": len(aapt2_uses_perms),
    "uses_permissions": aapt2_uses_perms,
    "custom_permissions": aapt2_custom_perms,
    "java_files_count": len(java_files),
    "app_java_files_count": len(app_java_files),
    "smali_files_count": len(smali_files),
    "smali_dirs": [os.path.basename(d) for d in smali_dirs],
    "jadx_total_classes": jadx_total_classes,
    "jadx_error_count": jadx_error_count,
    "jadx_error_rate_pct": round((jadx_error_count / jadx_total_classes * 100) if jadx_total_classes else 0, 4),
    "jadx_exit_code": jadx_exit,
    "checks": checks,
    "all_checks_passed": all(checks.values()),
}

with open("extracted/verify_gate_result.json", "w", encoding="utf-8") as f:
    json.dump(result, f, indent=2, ensure_ascii=False)

print(json.dumps(result, indent=2, ensure_ascii=False))
if not result["all_checks_passed"]:
    raise SystemExit(1)
