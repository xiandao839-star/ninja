---
name: apk-deep-re-auditor
description: Static Android APK reverse engineering, full extraction, native library inspection, and evidence-backed security auditing with strict three-source cross-verification and anti-hallucination gates.
---

# APK Deep Reverse Engineering & Static Security Auditor

This skill defines the mandatory static-analysis workflow for auditing Android APK files safely, reproducibly, and with zero hallucination.

## Non-Negotiable Rules

### 1. Strict Static Analysis Only
- **NEVER execute** any binary, DEX, ELF (`.so`), kernel module (`.ko`), shell script (`.sh`), or payload extracted from the APK.
- Perform inspection strictly via read-only static analysis tools (`unzip`, `aapt2`/`aapt`, `apksigner`, `keytool`, `jadx`, `apktool`, `file`, `readelf`, `objdump`, `nm`, `strings`, `rg`, `sha256sum`, Python entropy/parsing scripts).

### 2. Zero Hallucination (Evidence-First Mandate)
- Every single claim about application identity, functionality, permissions, exported components, network endpoints (URLs/IPs/domains), root/su/kernel commands, memory access APIs, or native `.so` behavior **MUST** be backed by concrete evidence:
  - Exact file path and line numbers in `extracted/java_src/` or `extracted/apktool_out/`, OR
  - Exact ELF symbol name (`readelf -Ws` / `nm -D`) and filtered `strings` output, OR
  - Verbatim CLI output (`aapt2`, `apksigner`, `keytool`, `unzip -l`, `sha256sum`).
- Never infer or fabricate internal behavior of a class, native library, or encrypted blob without direct static evidence.

### 3. Mandatory Three-Source Cross-Verification
Always cross-check findings across all three independent sources before finalizing any audit report:
1. **Package Metadata & Signing Integrity:**
   - Archive inventory: `unzip -l <apk>`
   - Package metadata & permissions: `aapt2 dump badging <apk>` and `aapt2 dump permissions <apk>`
   - Cryptographic integrity & certificates: `sha256sum <apk>`, `apksigner verify --verbose --print-certs <apk>` (and/or `keytool -printcert -jarfile <apk>`). Check for AOSP `testkey`, debug certs, modded/resigned indicators, or signature-bypass/signature-killer patterns.
2. **Decoded Resources & Smali (`apktool`):**
   - `apktool d -f -o extracted/apktool_out <apk>`
   - Verify decoded `AndroidManifest.xml`, `res/` XMLs/strings, `assets/`, `res/raw/`, and `smali*` classes (especially for classes where JADX reports decompilation warnings/errors).
3. **Decompiled Java/Kotlin (`jadx`) & Binary Analysis:**
   - `jadx -d extracted/java_src --deobf --deobf-min 3 --deobf-max 64 -j 4 <apk>` (capture full stdout/stderr to `extracted/jadx_log.txt`).
   - Native & payload inspection across every file in `lib/`, `assets/`, and `res/raw/`:
     - File type identification (`file`)
     - Shannon entropy measurement (bits/byte, scale 0.0–8.0)
     - ELF inspection (`readelf -h`, `readelf -d`, `readelf -Ws`, `nm -D`), specifically checking `JNI_OnLoad` and `Java_*` JNI bindings
     - Targeted string extraction (`strings`) for root/kernel/system calls (`su`, `/proc/`, `/sys/`, `ioctl`, `ptrace`, `process_vm_readv`), process/game targets, URLs/IPs, keys/licenses, and embedded commands.

### 4. Honest Reporting of Packers, Obfuscation, and Encryption
- If the APK uses a packer/protector (e.g., 360 Jiagu, Tencent Legu, Bangcle/SecNeo, DexGuard, iJiami, Naga, Virbox, custom DEX loader/encrypted assets) or native `.so` libraries exhibit high entropy (typically `> 7.2`–`7.5` bits/byte), stripped symbol tables, UPX/packed sections, or OLLVM control-flow flattening:
  - Explicitly document the exact indicators (section names, entropy values, stub classes, loader libraries, `Application` subclass in `AndroidManifest.xml`).
  - Clearly distinguish between **verified observable facts** and **opaque/protected regions**. Never fabricate the hidden logic inside encrypted or packed payloads.

## Verification Gate Checklist

Before delivering any report or archive, run an automated cross-verification script confirming:
1. Exact count and list of `.dex`, `.so`, and `assets/` files in the report match `unzip -l <apk>` 100%.
2. Exact list of `uses-permission` entries in the report matches `aapt2 dump permissions <apk>` 100%.
3. Both `extracted/java_src/` and `extracted/apktool_out/` are non-empty; record exact counts of `.java`, `.smali`, `.so` files and parse `extracted/jadx_log.txt` for decompilation warning/error counts.
4. All native libraries and embedded binaries/scripts have recorded `file` types, sizes, SHA-256 hashes, entropy scores, and symbol/string dumps.
