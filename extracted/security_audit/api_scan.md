# Static Security & Sensitive API Scan

## Runtime.exec / ProcessBuilder

Matches in app scope: 1
```
extracted/java_src/sources/com/ninjakernel/view/AbstractC3421n0.java:92:            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
```

Matches across ENTIRE extracted/java_src/sources: 2
```
extracted/java_src/sources/p145u3/C4227a.java:82:            return m29630d(Runtime.getRuntime().exec(strArr));
extracted/java_src/sources/com/ninjakernel/view/AbstractC3421n0.java:92:            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
```

## Dynamic Code Loading (DexClassLoader / PathClassLoader / System.load)

Matches in app scope: 2
```
extracted/java_src/sources/p000a/p001b/C0002c.java:7:        System.loadLibrary("t1.b3.a");
extracted/java_src/sources/com/ninjakernel/view/ESP.java:5650:            System.loadLibrary("native-lib");
```

Matches across ENTIRE extracted/java_src/sources: 7
```
extracted/java_src/sources/p000a/p001b/C0002c.java:7:        System.loadLibrary("t1.b3.a");
extracted/java_src/sources/androidx/browser/browseractions/hijklmnabcdefghijklmnabcdefghijklmn.java:27:            System.loadLibrary((String) obj);
extracted/java_src/sources/com/ninjakernel/view/ESP.java:5650:            System.loadLibrary("native-lib");
extracted/java_src/sources/com/google/android/gms/dynamite/zzc.java:3:import dalvik.system.PathClassLoader;
extracted/java_src/sources/com/google/android/gms/dynamite/zzc.java:6:final class zzc extends PathClassLoader {
extracted/java_src/sources/com/google/firebase/crashlytics/ndk/CrashpadMain.java:13:            System.load(str + "libcrashlytics-handler.so");
extracted/java_src/sources/com/google/firebase/crashlytics/ndk/JniNativeApi.java:37:            System.loadLibrary("crashlytics");
```

## AccessibilityService

Matches in app scope: 0
```
```

Matches across ENTIRE extracted/java_src/sources: 7
```
extracted/java_src/sources/com/google/android/material/snackbar/BaseTransientBottomBar.java:3:import android.accessibilityservice.AccessibilityServiceInfo;
extracted/java_src/sources/com/google/android/material/snackbar/BaseTransientBottomBar.java:1058:        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
extracted/java_src/sources/com/google/android/material/snackbar/BaseTransientBottomBar.java:1059:        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
extracted/java_src/sources/com/google/android/material/textfield/MaterialAutoCompleteTextView.java:4:import android.accessibilityservice.AccessibilityServiceInfo;
extracted/java_src/sources/com/google/android/material/textfield/MaterialAutoCompleteTextView.java:157:        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
extracted/java_src/sources/com/google/android/material/textfield/MaterialAutoCompleteTextView.java:159:        if (accessibilityManager != null && accessibilityManager.isEnabled() && (enabledAccessibilityServiceList = this.f13298f.getEnabledAccessibilityServiceList(16)) != null) {
extracted/java_src/sources/com/google/android/material/textfield/MaterialAutoCompleteTextView.java:160:            for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
```

## SYSTEM_ALERT_WINDOW / TYPE_APPLICATION_OVERLAY

Matches in app scope: 0
```
```

## Root / su / Magisk / APatch / KernelSU / SukiSU

Matches in app scope: 18
```
extracted/apktool_out/res/values/strings.xml:280:    <string name="enter_apatch_superkey">Enter APatch SuperKey</string>
extracted/apktool_out/res/values/strings.xml:402:    <string name="invalid_superkey">Invalid Superkey!</string>
extracted/apktool_out/res/values/strings.xml:416:    <string name="kernel_patch_mode">KP Mode (Apatch root / SukiSU-Ultra root / KPatch-Next Module)</string>
extracted/apktool_out/res/values/strings.xml:425:    <string name="kpatch_next_module_not_found">KPatch-Next Module not found!</string>
extracted/apktool_out/res/values/strings.xml:426:    <string name="kpm_version_4_4_6_12">KPM: 4.4 - 6.12</string>
extracted/apktool_out/res/values/strings.xml:427:    <string name="kpmodule_not_detected">KP module not detected!</string>
extracted/apktool_out/res/values/strings.xml:661:    <string name="root_permission_denied_message">This app has not been granted root access. Some features may not work properly.Please ensure your device is properly rooted and manually grant root permissions to this app via your root management tool (e.g., Magisk, APatch, SukiSU).</string>
extracted/apktool_out/res/values/strings.xml:722:    <string name="standard_version_info2">Supports kernel version from 4.14 to 6.12 and KPM supports from 4.4 to 6.12.</string>
extracted/apktool_out/res/values/strings.xml:743:    <string name="superkey_is_required">SuperKey is required!</string>
extracted/apktool_out/res/values/strings.xml:744:    <string name="superkey_set_scuccessful">Superkey Set Successful</string>
extracted/apktool_out/res/values/strings.xml:771:    <string name="tip_kpm_load_failed">Failed to enable Kernel Mode. Please check the current environment or the APatch key.</string>
extracted/apktool_out/res/values/strings.xml:772:    <string name="tip_kpm_load_success">KPM Mode enabled successfully.</string>
extracted/java_src/sources/com/ninjakernel/cncarsgh/Activities/MainActivity.java:1797:    public static native String FMagisk();
extracted/java_src/sources/com/ninjakernel/cncarsgh/Activities/MainActivity.java:1825:    public static native void KSukisu(String str);
extracted/java_src/sources/com/ninjakernel/cncarsgh/Activities/MainActivity.java:1842:    public static native boolean MMagisk(String str, String str2, String str3);
extracted/java_src/sources/com/ninjakernel/cncarsgh/Activities/MainActivity.java:1844:    public static native boolean MSukisu(String str, String str2, String str3);
extracted/java_src/sources/com/ninjakernel/cncarsgh/Activities/MainActivity.java:2078:    public static native boolean unloadKPMModule(String str, String str2, String str3);
extracted/java_src/sources/com/ninjakernel/cncarsgh/Activities/MainActivity.java:2080:    public static native boolean unloadKPMModuleMagisk(String str);
```

## Memory / Kernel / Native hooks

Matches in app scope: 4
```
extracted/apktool_out/res/values/strings.xml:420:    <string name="kernel_visibility_mode">Kernel Mode (PhysX Visibility Judgement)</string>
extracted/apktool_out/res/values/strings.xml:615:    <string name="physx_visibility_check">PhysX Visibility Check (Open/Cover)</string>
extracted/apktool_out/res/values/strings.xml:721:    <string name="standard_version_info">Features: Player ESP + Items + Vehicles + Touch Simulation Aimbot (Shoulder Triggers support) + Gyroscope Aimbot + PhysX Visibility Check (Open/Cover).</string>
extracted/apktool_out/res/values/strings.xml:814:    <string name="visibility_check_not_supported_on_your_device">PhysX Visibility Judgement only supported from Kernel versions 4.19 to 6.12 high end devices!</string>
```

## URLs (http/https in com/ninjakernel + res/values)

Matches in app scope: 1
```
extracted/apktool_out/res/values/strings.xml:320:    <string name="firebase_database_url">https://cheat-ninja-kernel-v1-default-rtdb.firebaseio.com</string>
```

## Hardcoded IPv4 addresses (non-version)

Matches in app scope: 0
```
```

## Package / Signature / Anti-Tamper

Matches in app scope: 4
```
extracted/java_src/sources/p114p3/C3909d.java:8:import com.github.javiersantos.piracychecker.enums.opqrstuvwxyzvwxyzopqrstuvwxyzabcdefg;
extracted/java_src/sources/com/ninjakernel/cncarsgh/Activities/MainActivity.java:8:import android.content.pm.Signature;
extracted/java_src/sources/com/ninjakernel/cncarsgh/Activities/MainActivity.java:27:import com.github.javiersantos.piracychecker.opqrstuhijklmnhijklmnabcdefgopqrstuvwxyzopqrstu;
extracted/java_src/sources/com/ninjakernel/cncarsgh/Activities/MainActivity.java:2073:    private static native String m25702s1(Signature signature);
```
