# BÁO CÁO PHÂN TÍCH TĨNH & KIỂM TOÁN BẢO MẬT: `Ninja Kernel (1.3.0).apk`

> **Nguyên tắc kiểm toán:** Chỉ thực hiện phân tích tĩnh (tuyệt đối không chạy APK, không thực thi bất kỳ tệp nhị phân `.so`, `.dex`, hay script nào bên trong). Mọi nhận định dưới đây đều được dẫn kèm bằng chứng xác thực từ 3 nguồn độc lập: siêu dữ liệu gói (`unzip -l`, `aapt2`, `apksigner`, `keytool`), tài nguyên/smali giải mã (`apktool 3.0.3`), và mã nguồn dịch ngược (`jadx 1.5.7`) kết hợp kiểm tra ELF (`file`, `readelf`, `nm`, `strings`, đo Shannon entropy).

---

## 1. Tóm tắt điều hành (Executive Summary)

- **Bản chất thực sự của ứng dụng:** `Ninja Kernel (1.3.0).apk` (package `com.android.cncarsgh`, tên hiển thị `NinjaKernel`, Firebase Project ID `cheat-ninja-kernel-v1`) **KHÔNG phải** trình quản lý nhân Linux (Kernel Manager) thông thường. Đây là một **phần mềm gian lận (cheat/hack) thương mại hoạt động ở mức Root/Kernel dành cho game PUBG Mobile & BGMI** (hỗ trợ 5 phiên bản: Global `com.tencent.ig`, Korea `com.pubg.krmobile`, Vietnam `com.vng.pubgmobile`, Taiwan `com.rekoo.pubgm`, và BGMI `com.pubg.imobile`).
- **Chức năng cốt lõi (có bằng chứng tĩnh):**
  1. **ESP (Wallhack / Overlay):** Vẽ khung xương (Skeleton), hộp (Box 4 kiểu), tên/UID/quốc kỳ người chơi & bot, máu, khoảng cách, cảnh báo lựu đạn/bom/pháo cối/vùng đỏ, radar, hơn 200 vật phẩm/vũ khí/phương tiện (`ESP.java:108`, `ESPView.java`).
  2. **Cảnh báo âm thanh định hướng:** Phát âm thanh báo vị trí địch phía trước/sau/trái/phải bằng tiếng Anh và tiếng Ả Rập (`res/raw/{en,ar}_{ahead,behind,left,right}.mp3`, `ESPView.java:3654-3769`).
  3. **Aimbot & Bullet Track mức nhân:** Hỗ trợ Touch Simulation Aimbot (tương thích nút trigger vật lý), Gyroscope Aimbot, kiểm tra tầm nhìn **PhysX Visibility Check (Open/Cover)**, và **Kernel-based / Hardware Breakpoint Bullet Track** (`res/values/strings.xml:362-426, 721-722`, `libnative-lib.so`).
  4. **Ẩn ESP khi quay màn hình / livestream (`Hide ESP Record`):** Giả mạo tiêu đề cửa sổ overlay thành tiến trình quay màn hình gốc của từng hãng (MIUI, ColorOS/OPPO, Vivo, EMUI, Samsung OneUI, Flyme, BlackShark JOYUI, HydrogenOS, ASUS ROG, Nubia) và dùng Reflection đặt cờ ẩn cửa sổ hệ thống (`com/ninjakernel/view/AbstractC3421n0.java:19-236` + JNI `MainActivity.Hide`).
  5. **Quản lý bản quyền (License Key) & tải payload động:** Xác thực key qua Firebase Auth + Firebase Realtime Database (`https://cheat-ninja-kernel-v1-default-rtdb.firebaseio.com`) + Firebase App Check, khóa thiết bị (chỉ cho reset/unbind 1 lần mỗi 24 giờ — `strings.xml:421`), tích hợp thư viện tải tệp (`p156w2.*`) và tải/nạp module nhân (KPM) qua Magisk, APatch (yêu cầu nhập **APatch SuperKey**), SukiSU-Ultra, hoặc KPatch-Next (`strings.xml:280, 416-427, 771-772`; `MainActivity.java:1784-2080`).
- **Lớp bảo vệ & làm rối phát hiện được (Báo cáo trung thực):**
  - Ứng dụng **không bị đóng gói packer toàn cục dạng 360/Legu/Bangcle**, nhưng áp dụng **bảo vệ đa tầng của bộ công cụ NP Manager**:
    1. **Dex-VMP (Virtual Machine Protection):** Các lớp nghiệp vụ chính (`Startup`, `VersionSelection`, `LoginActivity`, `MainActivity`, `Overlay`, `FirebaseMessageReceiver`, `p114p3.C3909d`, `p114p3.AbstractC3911f`) bị chuyển hầu hết thân hàm Java sang `native` và nạp qua `p000a.p001b.C0002c.classes*Init0()` -> `libt1.b3.a.so` (`JNI_OnLoad`) -> `libp2.a1.b.so` (`vmInterpret`). Do đó logic bên trong các phương thức đã VMP hóa **không thể đọc trực tiếp ở tầng Java/Smali** nếu không giải ảo VM bytecode.
    2. **Mã hóa chuỗi bằng mảng `short[]` XOR:** Chuỗi trong các lớp được lưu dạng `short[]` và giải mã lúc chạy bằng `sArr[offset + i] ^ key` (`p044f5/hijklmnabcdefg.java:43-49`).
    3. **Chống hook & chống đóng gói lại (`np.*`):** `np.C3798` quét phát hiện `libsandhook`, `libarm`, `libmthook`, `libSub`; `np.C3799`/`C3801`/`C3802` đọc trực tiếp `/data/app/.../base.apk` qua `PackageParser` để kiểm tra chữ ký MD5.
    4. **Làm rối chuỗi biên dịch trong `libnative-lib.so`:** File không bị nén/mã hóa section (entropy `6.2572`), nhưng các chuỗi nghiệp vụ nội bộ (URL, lệnh shell, tên socket, tham số KPM) đã được làm rối tại thời điểm biên dịch (compile-time string obfuscation), chỉ còn lộ `/dev/input/event0` và tên 64 hàm JNI.
- **Đánh giá rủi ro tổng thể:** **NGUY CƠ RẤT CAO (CRITICAL / HIGH RISK)** cho thiết bị người dùng (xem chi tiết Mục 7): chạy lệnh root tùy ý (`su`, `ExecuteCmd`), thu thập **APatch SuperKey** (chìa khóa đặc quyền mức nhân của toàn thiết bị), nạp mã mức nhân (KPM) và tải payload từ xa trên cấu hình `usesCleartextTraffic="true"`, cùng mã thực thi bị che giấu bởi Dex-VMP không thể kiểm chứng minh bạch.

---

## 2. Thông tin gói, Tính toàn vẹn & Chữ ký số

### 2.1. Siêu dữ liệu APK (`aapt2 dump badging` & `sha256sum`)

| Thuộc tính | Giá trị xác thực | Nguồn bằng chứng |
|---|---|---|
| Tên tệp | `Ninja Kernel (1.3.0).apk` | Hệ thống tệp |
| Dung lượng | `11,409,384` bytes (~10.88 MB) | `ls -la` |
| SHA-256 | `0cd15d50f793cd590635089368564c4da07328672a95eb3c764a9c8960dacca3` | `extracted/metadata/sha256.txt` |
| Package Name | `com.android.cncarsgh` | `aapt2_badging.txt`, `AndroidManifest.xml:2` |
| Application Label | `NinjaKernel` | `aapt2_badging.txt` |
| Version Name / Code | `1.3.0` / `1` | `aapt2_badging.txt` |
| `minSdkVersion` | `26` (Android 8.0) | `aapt2_badging.txt` |
| `targetSdkVersion` | `28` (Android 9.0 — cố tình đặt thấp dù compile trên SDK 36) | `aapt2_badging.txt` |
| `compileSdkVersion` | `36` (Android 16) | `aapt2_badging.txt` |
| ABI Native | `arm64-v8a` (chỉ hỗ trợ 64-bit ARM) | `aapt2_badging.txt` |
| `Application` Class | `com.ninjakernel.cncarsgh.Other.Startup` | `AndroidManifest.xml:35` |
| Launcher Activity | `com.ninjakernel.cncarsgh.Activities.VersionSelection` | `AndroidManifest.xml:36` |
| Tổng tệp trong ZIP | `1,153` tệp | `unzip -l` / `verify_gate.py` |

### 2.2. Kiểm tra chữ ký số & Dấu hiệu chỉnh sửa (`apksigner` & `keytool`)

- **Trạng thái xác thực chữ ký:**
  - `apksigner verify --verbose --print-certs`: **Verifies** (`v2=true`, `v3=true`; `v1` bỏ qua mặc định do `minSdkVersion=26`).
  - `apksigner verify --min-sdk-version 21 --verbose`: **Verifies** cả 3 lược đồ **`v1=true`, `v2=true`, `v3=true`** (`extracted/metadata/apksigner_v1_check.txt`).
- **Thông tin chứng chỉ (1 Signer duy nhất):**
  - **Owner / Issuer DN:** `C=GB` (tự ký tối giản, không điền CN/O/OU).
  - **Serial Number:** `6d733e8c`, hiệu lực từ `2025-12-07` đến `2050-12-01` (25 năm).
  - **Thuật toán:** `SHA256withRSA`, khóa RSA 2048-bit.
  - **SHA-256 Digest:** `3eefd1db3cc3ab7b02fa2a1fdacdaab48241931e7f23b4ebf8c7eb4c607726e4`
  - **SHA-1 Digest:** `e296373301381422784d1d8d28bcca86cbac4b39`
  - **MD5 Digest:** `2d00cbd57878c3d3f58e86e0752ee075`
- **Đánh giá `testkey` / APK mod / Signature Killer:**
  - **KHÔNG phải `testkey` của AOSP** (SHA-256 của AOSP testkey là `a40da80a...`).
  - **KHÔNG phát hiện Signature Killer (hook giả mạo chữ ký để crack/mod):** Ngược lại, gói chứa bộ lớp `np.*` (`np/C3798.java`..`C3807.java`) do chính tác giả áp dụng bằng **NP Manager** để **chống bị mod/repack/hook**:
    - `np/C3798.java` giải mã chính xác chuỗi (qua `String.hashCode() ^ const`): `'lib'`, `'libsandhook'`, `'libarm'`, `'libmthook'`, `'libSub'` — dùng để phát hiện công cụ hook (MT Manager hook, SandHook, Substrate).
    - `np/C3799.java`, `np/C3801.java`, `np/C3802.java` giải mã chính xác: `'android.content.pm.PackageParser'`, `'parsePackage'`, `'collectCertificates'`, `'mSignatures'`, `'mSigningDetails'`, `'getAPKSignatures'`, `'YmFzZS5hcGs='` (`base.apk`), `'L2RhdGEvYXBwLw=='` (`/data/app/`), `'MD5'` — kiểm tra chữ ký gốc trên đĩa và được gọi từ các Activity qua `C3800.m27043(this)` (ví dụ `LicenseActivity.java:103`, `GoogleApiActivity.java:119`).
  - **Ghi nhận dấu thời gian trong ZIP (`unzip -l`):** `classes.dex`..`classes4.dex` có timestamp `2026-07-09 11:51`, `META-INF/CERT.*` là `2026-07-09 11:57`, trong khi `libp2.a1.b.so` và `libt1.b3.a.so` là `2026-07-09 14:20` (chênh lệch múi giờ trong bước hậu xử lý Dex-VMP trước khi ký APK; cả 2 tệp `.so` này đều nằm hợp lệ trong `META-INF/MANIFEST.MF` và vượt qua kiểm tra `v1/v2/v3`).

---

## 3. Kiến trúc lõi & Cơ chế hoạt động

### 3.1. Sơ đồ kiến trúc tổng thể

```
[VersionSelection] (Chọn gói Standard / Bullet Track & chế độ thực thi)
        │
        ▼
[LoginActivity] ──► Firebase Auth + Firebase App Check + Firebase RTDB
        │           (https://cheat-ninja-kernel-v1-default-rtdb.firebaseio.com)
        │           (Kiểm tra Key, Device Unbind 24h, tải file Core/KPM qua p156w2.*)
        ▼
[MainActivity] ───► Lưu cấu hình mã hóa (EncryptedSharedPreferences "myprefs" - p114p3.C3909d)
        │           Kiểm tra Root (libsu: p145u3/C4227a.java -> "su --mount-master" / "su")
        │           Gọi JNI libnative-lib.so:
        │             • ExecuteCmd / ExecuteCmdwithResult (popen/system)
        │             • F/FMagisk, K/KSukisu, M/MMagisk/MSukisu, unloadKPMModule* (syscall/prctl)
        │             • Z / Z2 / ZVis (Kernel Mode / Bullet Track / PhysX Visibility)
        │             • Hide (ẩn Overlay khỏi quay màn hình)
        ▼
[Service: Overlay] & [Service: ESP] (SYSTEM_ALERT_WINDOW)
        │
        ├──► libnative-lib.so tạo IPC Socket Server (socket/bind/listen/accept)
        │    nhận dữ liệu tọa độ thực thể từ tiến trình/module nhân bên dưới
        │
        ├──► Overlay.DrawOn(ESPView, Canvas) gọi ngược các hàm vẽ trên ESPView.java
        │    (Skeleton, Box, Health, Weapon, Vehicle, Items, Grenade, Radar, Audio Alert)
        │
        └──► AbstractC3421n0.m25883f(LayoutParams) giả mạo cửa sổ quay màn hình theo ROM OEM
```

### 3.2. Phân tích từng tầng thành phần

1. **Tầng Khởi động & Bảo vệ (`a.b.c`, `Startup`, `np.*`):**
   - `p000a/p001b/C0002c.java:7` nạp thư viện `libt1.b3.a.so` (`System.loadLibrary("t1.b3.a")`), kéo theo phụ thuộc động `libp2.a1.b.so` (`NEEDED` trong ELF header).
   - Mọi lớp chính trong `com.ninjakernel.cncarsgh.*` và `com.ninjakernel.view.Overlay` đều gọi `C0002c.classes3Init0(id)` trong khối `static {}` để đăng ký động (`RegisterNatives`) các phương thức Java đã bị ảo hóa vào máy ảo `vmInterpret` trong `libp2.a1.b.so`.
   - `Startup.java` (`Application`) lưu trạng thái toàn cục (`f22987a`..`f22995o`), phương thức `onCreate()` đã bị VMP hóa.

2. **Tầng Cấu hình, Xác thực & Tải tài nguyên từ xa (`VersionSelection`, `LoginActivity`, `p114p3.*`, `p156w2.*`):**
   - **Firebase Backend** (`extracted/apktool_out/res/values/strings.xml:320-631`):
     - `project_id`: `cheat-ninja-kernel-v1`
     - `firebase_database_url`: `https://cheat-ninja-kernel-v1-default-rtdb.firebaseio.com`
     - `google_storage_bucket`: `cheat-ninja-kernel-v1.firebasestorage.app`
     - `gcm_defaultSenderId`: `468782941442`
     - `google_app_id`: `1:468782941442:android:cb1e3b558294c83f6c2e1b`
     - `google_api_key`: `AIzaSyC4UDup6GYvp_QyhJabsj0hVwYzxHpErXs`
   - **Lưu trữ bảo mật cục bộ (`p114p3/C3909d.java`):** Sử dụng `androidx.security:security-crypto` (`MasterKey` + `EncryptedSharedPreferences`) với tên tệp giải mã chính xác tại call-site là `"myprefs"` (`short[]{2459..2437} ^ 2550`).
   - **Tải tệp động (`p156w2.*` & `res/layout/download_files_login.xml`):** `LoginActivity$h` (bộ lắng nghe `ValueEventListener` từ Firebase RTDB) gọi giao diện tải tệp `p156w2.InterfaceC4322b` / `InterfaceC4324d` (tiến trình tải và giải nén/giải mã tệp Core). Kết hợp với việc `MainActivity` khai báo các phương thức giải mã AES `m25692h1(byte[], String)` và `m25694j1(String, byte[]) -> SecretKeySpec` (`MainActivity.java:1979, 2025`), cùng việc **không có tệp `.ko`/`.kpm`/ELF daemon nào được nhúng sẵn trong `assets/` hay `lib/`**, cho thấy các module nhân/daemon thực thi được tải động từ backend sau khi đăng nhập thành công.

3. **Tầng Thực thi Root / Kernel & IPC (`MainActivity`, `p145u3.*`, `libnative-lib.so`):**
   - Thư viện `libsu` (`p145u3/C4227a.java:35-82`) thử mở shell đặc quyền theo thứ tự `su --mount-master` -> `su` -> `sh` qua `Runtime.getRuntime().exec(strArr)`.
   - `MainActivity` khai báo giải mã XOR chính xác tại call-site (`MainActivity.java:223, 241, 1712, 1740`): `'com.tencent.ig'`, `'me.bmax.apatch'`, `'native-lib'`, `'pkill '`.
   - `libnative-lib.so` nhập các hàm hệ thống `popen`, `pclose`, `system`, `syscall`, `prctl`, `socket`, `bind`, `listen`, `accept`, `setsockopt`, `__read_chk`, `__write_chk`, `atan2f`, `sincosf` (`extracted/native_analysis/so_details/libnative-lib.so.nm_undefined.txt`) và xuất các hàm JNI phục vụ nạp/gỡ module KPM cho **APatch**, **Magisk**, **SukiSU-Ultra** (`FMagisk`, `KSukisu`, `MMagisk`, `MSukisu`, `unloadKPMModule`, `unloadKPMModuleMagisk`), thực thi lệnh shell (`ExecuteCmd`, `ExecuteCmdwithResult`), và điều khiển tiến trình đọc bộ nhớ/aimbot/bullet-track (`Z`, `Z2`, `ZVis`).

4. **Tầng Hiển thị Overlay & ESP (`Overlay`, `ESP`, `ESPView`, `AbstractC3421n0`):**
   - Khác với các Activity, hai lớp `ESP.java` (10,067 dòng) và `ESPView.java` (4,322 dòng) **không bị Dex-VMP**, nên toàn bộ logic giao diện nổi và vẽ Canvas đều đọc được rõ ràng.
   - `Overlay` chạy dịch vụ nền (`Service`), tạo `ESPView` toàn màn hình và gọi `Overlay.DrawOn(ESPView, Canvas)` vào `libnative-lib.so`, sau đó mã C++ gọi ngược các phương thức `Draw*` trên `ESPView` để vẽ từng frame.
   - `ESP` chạy dịch vụ bảng điều khiển nổi (Floating Menu), đồng bộ mọi thay đổi cài đặt sang native qua 19 phương thức JNI (`SettingValue`, `AimbotConfig`, `BoxStyle`, `WideView`, `ScopeView`, `RangeWithScope`, `RangeWithoutScope`, `Target`, `AimWhen`, `AimBy`, `BTRange`, `BTTarget`, `BTAimWhen`, `BTAimBy`, `EnemyVisibleColor`, `EnemyCoverColor`, `BotVisibleColor`, `BotCoverColor`, `EngineString`).

---

## 4. Danh sách đầy đủ các Tính năng & Module

| Nhóm Module | Thành phần mã nguồn / tài nguyên | Tính năng cụ thể (có bằng chứng tĩnh) |
|---|---|---|
| **Chọn phiên bản & Chế độ chạy** | `VersionSelection.java`, `layout_version.xml`, `execuation_mode_popup.xml`, `game_versions_selection_popup.xml` | • 2 gói: Standard & Bullet Track (`layout_version.xml`)<br>• 3 chế độ nhân: Kernel Mode (`4.14–6.12`), Kernel Mode + PhysX Visibility (`4.19–6.12`), KP Mode (`4.4–6.12` qua APatch / SukiSU-Ultra / KPatch-Next)<br>• 5 phiên bản game: Global, Korea, Vietnam, Taiwan, BGMI |
| **Đăng nhập & Bản quyền** | `LoginActivity.java`, `layout_login.xml`, `p114p3/C3909d.java`, `PiracyChecker` | • Đăng nhập bằng License Key qua Firebase Auth + RTDB + App Check<br>• Giới hạn Unbind thiết bị 24 giờ/lần (`strings.xml:421`)<br>• Lưu thông tin mã hóa trong `EncryptedSharedPreferences` (`"myprefs"`)<br>• Kiểm tra bản quyền / chống bẻ khóa (`LicenseActivity`, `np.*`) |
| **Quản lý Root & KPM** | `MainActivity.java`, `p145u3/C4227a.java`, `libnative-lib.so` | • Kiểm tra & xin quyền Root (Magisk, APatch, SukiSU-Ultra)<br>• Nhập và xác thực **APatch SuperKey** (`strings.xml:280, 402, 743-744`)<br>• Nạp/gỡ KPM (`MMagisk`, `MSukisu`, `unloadKPMModule*`)<br>• Import / Export / Reset cấu hình, chuyển 5 ngôn ngữ UI (Ả Rập, Anh, Trung, Nga, Thổ Nhĩ Kỳ — `language_popup.xml`) |
| **Player ESP & Cảnh báo** | `ESP.java`, `ESPView.java`, `esp_layout.xml` | • Skeleton (kèm phân biệt màu Visible/Cover cho Enemy & Bot)<br>• Box 4 kiểu (Off / Legacy / Precise / Stylish), Line, Head, Health, Name, Team, Nation (chuyển mã quốc gia sang emoji cờ trong `AbstractC3409h0.java`), UID, Distance, Knocked, Revive Time<br>• Cảnh báo Grenade/Molotov/Explosion Range, Mortar, RedZone, Airbomb, Radar Map, Fight Mode, Fix ESP Flickering |
| **Items & Vehicles ESP** | `ESP.java:108`, `ESPView.java:2348, 3250, 3973` | • Hơn 200 bộ lọc vật phẩm: 28 loại phương tiện (Buggy, UAZ, Dacia, BRDM, Glider, Hovercraft, LootTruck...), vũ khí AR/SMG/Sniper/Shotgun/Pistol/Melee, đạn, scope (`dot`..`x8`), phụ kiện, giáp/mũ/balo, hồi máu, vật phẩm sự kiện (Naruto-themed: `ichiraku_ramen`, `shuriken`, `substitution_jutsu`, `fire_style_great_fireball_jutsu`) |
| **Aimbot & Bullet Track** | `ESP.java:5664-7319`, `aimbot_popup.xml`, `floatingbullettrack.xml`, `floatlogaimbot.xml`, `strings.xml` | • Touch Simulation Aimbot & Gyroscope Aimbot (hỗ trợ Shoulder Triggers, đảo trục cảm ứng/gyro, tốc độ vuốt khi mở/tắt scope & Shotgun Aimbot)<br>• Cấu hình AimBy, AimWhen, Target, RangeWithScope/WithoutScope, WideView, ScopeView, Recoil theo từng súng (`getRecoilWeaponName`)<br>• Hardware Breakpoint Kernel Bullet Track (`5.10–6.12`, `BTRange`, `BTTarget`, `BTAimWhen`, `BTAimBy`) |
| **Cảnh báo giọng nói** | `ESPView.java:3654-3769`, `res/raw/{en,ar}_*.mp3` | • Phát âm thanh cảnh báo hướng địch (Ahead / Behind / Left / Right) bằng tiếng Anh và tiếng Ả Rập |
| **Ẩn quay màn hình (Stream Proof)** | `AbstractC3421n0.java`, `MainActivity.Hide` | • Nhận diện ROM qua `getprop` (`MIUI`, `JOYUI`, `EMUI`, `OPPO`, `VIVO`, `SMARTISAN`, `NUBIAUI`, `HYDROGEN`, `REPLIBLIC`/ASUS, `ONEUI`, `FLYME`) và áp dụng cờ ẩn cửa sổ riêng của từng OEM |
| **Thông báo đẩy & Theo dõi lỗi** | `FirebaseMessageReceiver.java`, `libcrashlytics*.so` | • Firebase Cloud Messaging (FCM) nhận thông báo từ server (`notification_channel`)<br>• Firebase Analytics & Firebase Crashlytics NDK |

---

## 5. Phân tích sâu Thư viện Native (`.so`), `assets/` & `res/raw/`

### 5.1. Bảng kiểm kê, SHA-256 & Shannon Entropy

| Tệp trong APK | Kích thước (bytes) | Entropy (bits/byte) | Kiểu tệp (`file`) | Đánh giá đóng gói / Vai trò |
|---|---:|---:|---|---|
| `lib/arm64-v8a/libnative-lib.so` | 1,194,616 | 6.2572 | ELF 64-bit LSB shared object, ARM aarch64, stripped | **Lõi native chính của NinjaKernel** (Clang 18.0.1). Không nén/pack, nhưng chuỗi nội bộ bị làm rối khi biên dịch. |
| `lib/arm64-v8a/libt1.b3.a.so` | 638,704 | 6.1660 | ELF 64-bit LSB shared object, ARM aarch64, stripped | **Module Dex-VMP** (phụ thuộc `libp2.a1.b.so`). Chỉ xuất 1 symbol `JNI_OnLoad`; `.rodata` dài `436,190` bytes (entropy `5.8383`) chứa bytecode/bảng ánh xạ phương thức VMP. |
| `lib/arm64-v8a/libp2.a1.b.so` | 268,672 | 5.6048 | ELF 64-bit LSB shared object, ARM aarch64, stripped | **Máy ảo thực thi Dex-VMP (NP Manager VM engine):** xuất `vmInterpret`, `cacheInitial`, `getCacheClass`, `getJNIWrapper`, `gVm`. |
| `lib/arm64-v8a/libcrashlytics-common.so` | 755,864 | 6.1684 | ELF 64-bit ARM aarch64, stripped | Thư viện chuẩn Firebase Crashlytics NDK |
| `lib/arm64-v8a/libcrashlytics.so` | 195,568 | 5.7905 | ELF 64-bit ARM aarch64, stripped | Thư viện chuẩn Firebase Crashlytics NDK (`JNI_OnLoad`) |
| `lib/arm64-v8a/libcrashlytics-handler.so` | 185,960 | 5.7571 | ELF 64-bit ARM aarch64, stripped | Thư viện chuẩn Firebase Crashlytics NDK (`JNI_OnLoad`) |
| `lib/arm64-v8a/libcrashlytics-trampoline.so` | 4,848 | 3.1499 | ELF 64-bit ARM aarch64 PIE executable, stripped | Trampoline chuẩn của Firebase Crashlytics NDK |
| `assets/dexopt/baseline.prof` | 2,798 | 7.8927 | Android ART profile v010 P | Profile tối ưu ART chuẩn (nén zlib nên entropy cao bình thường) |
| `assets/dexopt/baseline.profm` | 302 | 7.2551 | Android ART profile metadata v002 | Metadata profile ART chuẩn |
| `res/raw/{ar,en}_{ahead,behind,left,right}.mp3` (8 tệp)* | 33,791 – 40,896 | 7.14 – 7.33 | MP3 128 kbps 44.1 kHz Mono | Âm thanh cảnh báo hướng địch (trong ZIP bị AGP đổi tên ngắn `res/{CU,D5,Jj,ZN,eq,jr,od,p1}.mp3`) |
| `res/raw/splash.wav` (`res/SB.wav`)* | 49,528 | 7.5341 | RIFF WAVE PCM 16-bit 44.1 kHz | Âm thanh màn hình khởi động |
| `res/raw/firebase_{common,crashlytics}_keep.xml` | 290 / 768 | 4.85 / 4.99 | XML ASCII text | Tệp keep resource chuẩn của Firebase |

*(Đầy đủ SHA-256 của từng tệp nằm trong `extracted/native_analysis/inventory_entropy.md`. Không tìm thấy tệp `.sh`, `.ko`, `.bin`, `.dex` ẩn hay cấu trúc ELF/ZIP/GZIP lồng ghép bên trong 3 tệp `.so` của ứng dụng.)*

### 5.2. Phân tích chi tiết từng thư viện `.so` trọng yếu

1. **`libnative-lib.so` (1,194,616 bytes — SHA-256: `0d7a6c6bd6133a35141950b1ade175f1f881c98ac5f31978ac4ddd573ae153e4`):**
   - **Thư viện liên kết động (`NEEDED`):** `liblog.so`, `libm.so`, `libdl.so`, `libc.so`.
   - **64 hàm JNI Export** (`extracted/native_analysis/so_details/libnative-lib.so.nm_defined.txt`):
     - `JNI_OnLoad` (`0x9bee8`), `JNI_OnUnload` (`0x9c438`)
     - `LoginActivity`: `A`, `R`, `V`
     - `MainActivity`: `A`, `B`, `BB`, `C`, `CC`, `D`, `E`, `E2`, `ExecuteCmd`, `ExecuteCmdwithResult`, `F`, `FMagisk`, `G`, `Hide`, `J`, `K`, `KSukisu`, `L`, `LL`, `M`, `MMagisk`, `MSukisu`, `N`, `P`, `S`, `T`, `TT`, `U`, `unloadKPMModule`, `unloadKPMModuleMagisk`, `X`, `Y`, `Z`, `Z2`, `ZVis`
     - `ESP`: `AimbotConfig`, `AimBy`, `AimWhen`, `BotCoverColor`, `BotVisibleColor`, `BoxStyle`, `BTAimBy`, `BTAimWhen`, `BTRange`, `BTTarget`, `EnemyCoverColor`, `EnemyVisibleColor`, `EngineString`, `RangeWithoutScope`, `RangeWithScope`, `ScopeView`, `SettingValue`, `Target`, `WideView`
     - `Overlay`: `Close`, `DrawOn`, `getReady`, `Initialization`, `Orientation`
   - **Các Import hệ thống đáng chú ý (`nm -D -u`):**
     - **Thực thi lệnh hệ thống:** `popen`, `pclose`, `system`
     - **Giao tiếp nhân / SuperCall:** `syscall`, `prctl`
     - **IPC Socket Server:** `socket`, `bind`, `listen`, `accept`, `setsockopt`, `__read_chk`, `__write_chk`
     - **Tính toán Aimbot/ESP:** `atan2f`, `sincosf`
     - **Hệ thống:** `__system_property_get`, `getpid`, `fopen`/`fread`/`fwrite`
   - **Chuỗi đáng chú ý:** Ngoài tên 64 hàm JNI và chuỗi compiler (`Android clang version 18.0.1`), chuỗi đặc biệt duy nhất không bị làm rối là **`/dev/input/event0`** (liên quan đến mô phỏng cảm ứng / đọc thiết bị đầu vào input event cho Touch Aimbot). Không thấy trực tiếp `ptrace`, `process_vm_readv` hay `ioctl` trong bảng import của `libnative-lib.so` (những tác vụ đọc/ghi bộ nhớ game được thực hiện ở lớp module nhân KPM / daemon tải về sau khi đăng nhập).

2. **`libp2.a1.b.so` (268,672 bytes — SHA-256: `23c88e951254b3f1b7e6fb732263d0db804490381289f40a94a3e42354f458c7`):**
   - Xuất 5 symbol lõi đặc trưng của **Dex-VMP runtime**: `vmInterpret` (`0x18d9c`), `cacheInitial` (`0x20e6c`), `getCacheClass` (`0x21be8`), `getJNIWrapper` (`0x21c74`), `gVm` (`0x490d0`).
   - Toàn bộ phần còn lại là runtime C++ (`__cxa_*`, `std::exception`).

3. **`libt1.b3.a.so` (638,704 bytes — SHA-256: `1fed7d03151a53c91b2d34ce6686e87d217fe8feeb2d84c146619fe65c791329`):**
   - `NEEDED`: **`libp2.a1.b.so`**, `liblog.so`, `libm.so`, `libdl.so`, `libc.so`.
   - Chỉ xuất 1 symbol duy nhất: `JNI_OnLoad` (`0x97eb4`).
   - Chứa 4,755 chuỗi (chủ yếu là tên lớp/chữ ký JNI bị làm rối kiểu `abcdefg/hijklmn/opqrstu/vwxyz` dùng cho cơ chế `RegisterNatives` của Dex-VMP, ví dụ ánh xạ vào `com/ninjakernel/*`, `com/google/firebase/*`, v.v.).

---

## 6. Kiểm toán Quyền hạn, Thành phần Exported & API Nhạy cảm

### 6.1. Danh sách toàn bộ 22 `uses-permission` & 1 `permission` tùy chỉnh

*(Khớp 100% giữa `aapt2 dump permissions` và `extracted/apktool_out/AndroidManifest.xml`)*

| # | Quyền (`uses-permission`) | Mức độ nhạy cảm | Mục đích / Bằng chứng trong APK |
|---|---|---|---|
| 1 | `android.permission.MANAGE_EXTERNAL_STORAGE` | **Rất cao** | Toàn quyền đọc/ghi mọi tệp trên bộ nhớ ngoài (dùng kết hợp `requestLegacyExternalStorage="true"` để import/export cấu hình và quản lý tệp payload). |
| 2 | `android.permission.READ_EXTERNAL_STORAGE` | Cao | Đọc bộ nhớ ngoài (Android <= 10 / `targetSdkVersion=28`). |
| 3 | `android.permission.WRITE_EXTERNAL_STORAGE` | Cao | Ghi bộ nhớ ngoài. |
| 4 | `android.permission.SYSTEM_ALERT_WINDOW` | **Rất cao** | Vẽ lớp phủ nổi toàn màn hình (`Overlay` ESP & menu `ESP`). |
| 5 | `android.permission.QUERY_ALL_PACKAGES` | **Cao** | Liệt kê toàn bộ ứng dụng cài trên máy (cùng `<queries>` kiểm tra 5 bản PUBG/BGMI, `me.bmax.apatch`, `com.sukisu.ultra`). |
| 6 | `android.permission.READ_PHONE_STATE` | **Cao** | Đọc trạng thái/định danh thiết bị (phục vụ khóa thiết bị HWID / License binding). |
| 7 | `android.permission.INTERNET` | Trung bình | Kết nối Firebase Auth/RTDB/AppCheck/FCM và tải tệp Core từ xa. |
| 8 | `android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS` | Trung bình | Xin miễn tối ưu hóa pin để giữ dịch vụ ESP chạy nền lâu dài. |
| 9 | `android.permission.FOREGROUND_SERVICE` | Trung bình | Chạy dịch vụ nền (`Overlay` / `ESP` foreground service). |
| 10 | `android.permission.DOWNLOAD_WITHOUT_NOTIFICATION` | Trung bình | Cho phép tải tệp ngầm không hiển thị thông báo trên thanh trạng thái. |
| 11 | `android.permission.POST_NOTIFICATIONS` | Thấp | Hiển thị thông báo (FCM / dịch vụ nền). |
| 12 | `android.permission.VIBRATE` | Thấp | Rung phản hồi trong UI nổi (`ESP.java:15`). |
| 13 | `com.android.vending.CHECK_LICENSE` | Thấp | Do thư viện `com.github.javiersantos.piracychecker` kéo vào. |
| 14 | `android.permission.ACCESS_NETWORK_STATE` | Thấp | Kiểm tra trạng thái mạng (Firebase / tải tệp). |
| 15 | `android.permission.WAKE_LOCK` | Thấp | Giữ CPU thức cho Firebase/FCM. |
| 16 | `com.google.android.c2dm.permission.RECEIVE` | Thấp | Nhận push Firebase Cloud Messaging. |
| 17 | `com.google.android.finsky.permission.BIND_GET_INSTALL_REFERRER_SERVICE` | Thấp | Firebase Analytics Install Referrer. |
| 18 | `com.google.android.gms.permission.AD_ID` | Thấp | Firebase Analytics Advertising ID. |
| 19 | `android.permission.ACCESS_ADSERVICES_ATTRIBUTION` | Thấp | Google Play Services Measurement / AdServices. |
| 20 | `android.permission.ACCESS_ADSERVICES_AD_ID` | Thấp | Google Play Services Measurement / AdServices. |
| 21 | `com.google.android.providers.gsf.permission.READ_GSERVICES` | Thấp | Google Play Services config. |
| 22 | `com.android.cncarsgh.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | Nội bộ (`signature`) | Quyền tự định nghĩa chuẩn của AndroidX Core (`AndroidManifest.xml:33-34`). |

### 6.2. Các thành phần bị `exported="true"` trong `AndroidManifest.xml`

| Loại | Tên lớp | `exported` | Quyền bảo vệ (`permission`) | Nhận xét bảo mật |
|---|---|---|---|---|
| `activity` | `com.ninjakernel.cncarsgh.Activities.VersionSelection` | `true` | Không | Launcher Activity chuẩn (`MAIN`/`LAUNCHER`). |
| `service` | `com.ninjakernel.cncarsgh.Services.FirebaseMessageReceiver` | `true` | **Không có** | Nhận `com.google.firebase.MESSAGING_EVENT`. Khuyến nghị bảo mật chuẩn của Firebase là đặt `exported="false"` (khi để `true` không có permission, app khác trên máy có thể gửi intent giả mạo tới service này). |
| `activity` | `com.google.firebase.auth.internal.GenericIdpActivity` | `true` | Không | Thành phần chuẩn của Firebase Auth SDK (`genericidp://`). |
| `activity` | `com.google.firebase.auth.internal.RecaptchaActivity` | `true` | Không | Thành phần chuẩn của Firebase Auth SDK (`recaptcha://`). |
| `service` | `com.google.android.gms.auth.api.signin.RevocationBoundService` | `true` | `REVOCATION_NOTIFICATION` | Chuẩn Google Sign-In SDK (có permission bảo vệ). |
| `receiver` | `com.google.firebase.iid.FirebaseInstanceIdReceiver` | `true` | `com.google.android.c2dm.permission.SEND` | Chuẩn FCM SDK (có permission bảo vệ). |
| `receiver` | `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `android.permission.DUMP` | Chuẩn AndroidX ProfileInstaller (có permission `DUMP`). |

*(Tất cả `LoginActivity`, `MainActivity`, `ESP`, `Overlay`, `FirebaseInitProvider`, `InitializationProvider` đều không export hoặc có `exported="false"`.)*

### 6.3. Kết quả quét API nhạy cảm & cấu hình Manifest

- **`Runtime.getRuntime().exec`:**
  - `p145u3/C4227a.java:82` (`libsu` gọi `su --mount-master`, `su`, `sh`).
  - `com/ninjakernel/view/AbstractC3421n0.java:92` (gọi `getprop <key>` để nhận diện ROM OEM).
- **Native Shell & Syscall (`libnative-lib.so`):** `popen`, `system`, `syscall`, `prctl` phục vụ `ExecuteCmd`, `ExecuteCmdwithResult`, nạp/gỡ KPM.
- **`DexClassLoader` / `InMemoryDexClassLoader`:** **Không phát hiện** trong mã ứng dụng (`PathClassLoader` chỉ xuất hiện ở Google Play Services `DynamiteModule`).
- **`AccessibilityService`:** **Không sử dụng** (chỉ có tham chiếu đọc trạng thái từ Material Design `Snackbar`/`AutoCompleteTextView`).
- **Hardcoded IPv4:** **Không phát hiện** địa chỉ IP cứng trong mã Java/XML đọc được hay chuỗi không làm rối của `.so`.
- **URL phát hiện được:** `https://cheat-ninja-kernel-v1-default-rtdb.firebaseio.com` (`res/values/strings.xml:320`) cùng bucket `cheat-ninja-kernel-v1.firebasestorage.app` (`strings.xml:356`). *(Lưu ý: các URL phụ bên trong các hàm đã VMP hóa hoặc chuỗi làm rối trong `libnative-lib.so`, ví dụ liên kết "Official Website" hoặc link tải Core/KPM, được phân phối động qua RTDB hoặc ẩn trong lớp VMP/native).*
- **Cấu hình Manifest không an toàn (`AndroidManifest.xml:35`):**
  - `android:usesCleartextTraffic="true"`: cho phép truyền HTTP không mã hóa (dễ bị nghe lén / chèn mã MITM nếu tải payload qua HTTP).
  - `android:allowBackup="true"`: cho phép sao lưu dữ liệu ứng dụng qua `adb backup`.
  - `targetSdkVersion="28"`: cố tình hạ thấp mục tiêu xuống Android 9 để nới lỏng các hạn chế lưu trữ & nền của Android 10–16.

---

## 7. Đánh giá Mức độ An toàn & Rủi ro

| Hạng mục rủi ro | Mức độ | Phân tích dựa trên bằng chứng |
|---|---|---|
| **Thực thi đặc quyền Root & Nạp mã Kernel (KPM)** | **CRITICAL** | Ứng dụng yêu cầu quyền **Root** (`su --mount-master`, `ExecuteCmd`) và **APatch SuperKey** (`strings.xml:280`), đồng thời tải và nạp mã thực thi/module mức nhân (KPM) từ xa. Bất kỳ mã nào chạy ở mức nhân (Ring 0 / EL1) đều có toàn quyền kiểm soát thiết bị (đọc/ghi mọi bộ nhớ tiến trình, vượt qua mọi sandbox của Android, ẩn tệp/tiến trình). |
| **Mã thực thi bị che giấu (Dex-VMP + Native String Obfuscation)** | **HIGH** | Toàn bộ logic xác thực, tải tệp, giải mã AES và thực thi root/KPM trong `LoginActivity`, `MainActivity`, `Overlay` đều bị ảo hóa bằng **Dex-VMP (`libt1.b3.a.so` + `libp2.a1.b.so`)** và làm rối chuỗi trong `libnative-lib.so`. Người dùng không thể kiểm toán minh bạch liệu payload tải về từ server có chứa hành vi ngoài mong muốn (stealer, backdoor, rootkit) hay không. |
| **Tải mã động & `usesCleartextTraffic="true"`** | **HIGH** | Việc tải nhị phân/KPM từ xa kết hợp cờ cho phép HTTP không mã hóa và `DOWNLOAD_WITHOUT_NOTIFICATION` làm tăng mạnh rủi ro bị tấn công chuỗi cung ứng (supply-chain) hoặc MITM. |
| **Quyền xâm lấn diện rộng** | **HIGH** | Xin đồng thời `MANAGE_EXTERNAL_STORAGE`, `READ_PHONE_STATE`, `QUERY_ALL_PACKAGES`, `SYSTEM_ALERT_WINDOW` và chạy với `targetSdkVersion=28`. |
| **Rủi ro tài khoản game & thiết bị** | **HIGH** | Là công cụ gian lận PUBG Mobile/BGMI (ESP, Aimbot, Hardware Breakpoint Bullet Track); vi phạm Điều khoản Dịch vụ (ToS), dẫn đến khóa tài khoản vĩnh viễn và có nguy cơ gây bootloop/crash nhân (ứng dụng thậm chí cảnh báo yêu cầu tắt nguồn 2–3 phút sau khi thiết lập nhân tại `strings.xml:418`). |
| **Phân loại mã độc truyền thống (Banking Trojan / Ransomware / SMS Stealer)** | **Không thấy bằng chứng tĩnh trực tiếp** | Không xin quyền SMS, Call Log, Contacts, Camera, Mic, AccessibilityService; không thấy hành vi mã hóa tệp người dùng hay đánh cắp OTP trong phần mã/tài nguyên giải mã được. Tuy nhiên, **KHÔNG THỂ khẳng định "an toàn"** vì toàn bộ chuỗi tải payload & lệnh root/KPM nằm sau lớp Dex-VMP và server từ xa. |

---

## 8. Kết quả Cổng Tự Kiểm Chéo (Phase 3 Verify Gate)

Chạy kiểm tra tự động bằng `extracted/verify_gate.py` (kết quả lưu tại `extracted/verify_gate_result.json`):

| Tiêu chí kiểm chéo | Kết quả đo được | Trạng thái |
|---|---|---|
| Tổng số tệp `.dex` (`unzip -l` vs `apktool` `smali*`) | **4 tệp** (`classes.dex`, `classes2.dex`, `classes3.dex`, `classes4.dex`) ↔ **4 thư mục** (`smali`, `smali_classes2`, `smali_classes3`, `smali_classes4`) | **PASS (100%)** |
| Tổng số tệp `.so` (`unzip -l` vs `extracted/apktool_out/lib/`) | **7 tệp** (`arm64-v8a`: `libnative-lib.so`, `libp2.a1.b.so`, `libt1.b3.a.so`, 4× `libcrashlytics*.so`) | **PASS (100%)** |
| Tổng số tệp `assets/` (`unzip -l` vs `extracted/apktool_out/assets/`) | **2 tệp** (`assets/dexopt/baseline.prof`, `assets/dexopt/baseline.profm`) | **PASS (100%)** |
| Danh sách `uses-permission` & `permission` (`aapt2` vs `AndroidManifest.xml`) | **22 `uses-permission` + 1 custom `permission`** khớp tuyệt đối | **PASS (100%)** |
| Số tệp `.java` dịch ngược bởi `jadx 1.5.7` | **9,493 tệp `.java`** (trong đó **21 tệp** thuộc `com/ninjakernel/`) trên tổng **7,339 lớp** | **PASS** |
| Số tệp `.smali` giải mã bởi `apktool 3.0.3` | **16,522 tệp `.smali`** (`APKTOOL_EXIT=0`, không lỗi) | **PASS** |
| Tỷ lệ lỗi JADX (`extracted/jadx_log.txt`) | **35 lỗi / 7,339 lớp (0.4769%)** (`JADX_EXIT=3`). Trong phạm vi `com.ninjakernel.*` chỉ có đúng **1 phương thức** bị skip là `ESPView.DrawVehiclesBatch` (`ESPView.java:3240-3252`), đã có bản sao smali đầy đủ tại `extracted/apktool_out/smali_classes3/com/ninjakernel/view/ESPView.smali`. | **PASS** |
