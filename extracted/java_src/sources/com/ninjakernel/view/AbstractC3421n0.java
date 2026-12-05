package com.ninjakernel.view;

import android.os.Build;
import android.text.TextUtils;
import android.view.WindowManager;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninjakernel.view.n0 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3421n0 {

    /* JADX INFO: renamed from: a */
    private static String f24172a;

    /* JADX INFO: renamed from: a */
    private static boolean m25878a(String str) {
        String str2 = f24172a;
        if (str2 != null) {
            return str2.equals(str);
        }
        if (!TextUtils.isEmpty(m25880c("ro.miui.ui.version.name"))) {
            f24172a = "MIUI";
        } else if (!TextUtils.isEmpty(m25880c("ro.blackshark.rom"))) {
            f24172a = "JOYUI";
        } else if (!TextUtils.isEmpty(m25880c("ro.build.version.emui"))) {
            f24172a = "EMUI";
        } else if (!TextUtils.isEmpty(m25880c("ro.build.version.opporom"))) {
            f24172a = "OPPO";
        } else if (!TextUtils.isEmpty(m25880c("ro.vivo.os.version"))) {
            f24172a = "VIVO";
        } else if (!TextUtils.isEmpty(m25880c("ro.smartisan.version"))) {
            f24172a = "SMARTISAN";
        } else if (!TextUtils.isEmpty(m25880c("ro.build.nubia.rom.name"))) {
            f24172a = "NUBIAUI";
        } else if (!TextUtils.isEmpty(m25880c("ro.build.ota.versionname")) && m25880c("ro.build.ota.versionname").toLowerCase().contains("hydrogen")) {
            f24172a = "HYDROGEN";
        } else if (!TextUtils.isEmpty(m25880c("ro.build.fota.version")) && m25880c("ro.build.fota.version").toLowerCase().contains("CN_Phone")) {
            f24172a = "REPLIBLIC";
        } else if (!TextUtils.isEmpty(m25880c("ro.channel.officehubrow"))) {
            f24172a = "ONEUI";
        } else if (Build.DISPLAY.toUpperCase().contains("FLYME")) {
            f24172a = "FLYME";
        } else {
            f24172a = Build.MANUFACTURER.toUpperCase();
        }
        return f24172a.equals(str);
    }

    /* JADX INFO: renamed from: b */
    private static String m25879b() {
        if (f24172a == null) {
            m25878a("");
        }
        String str = f24172a;
        if (str == null) {
            return "";
        }
        str.getClass();
        switch (str) {
            case "REPLIBLIC":
                return "com.asus.force.layer.transparent.SR.floatingpanel";
            case "NUBIAUI":
                return "NubiaScreenDecorOverlay";
            case "EMUI":
                return "ScreenRecoderTimer";
            case "MIUI":
                return "com.miui.screenrecorder";
            case "OPPO":
                return "com.coloros.screenrecorder.FloatView";
            case "VIVO":
                return "screen_record_menu";
            case "FLYME":
                return "SysScreenRecorder";
            case "JOYUI":
                return "com.blackshark.screenrecorder";
            case "HYDROGEN":
                return "op_screenrecord";
            default:
                return "";
        }
    }

    /* JADX INFO: renamed from: c */
    private static String m25880c(String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                try {
                    bufferedReader.close();
                    return line;
                } catch (IOException e6) {
                    e6.printStackTrace();
                    return line;
                }
            } catch (IOException unused) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e7) {
                        e7.printStackTrace();
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e8) {
                        e8.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException unused2) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m25881d() {
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m25882e() {
        return m25878a("ONEUI");
    }

    /* JADX INFO: renamed from: f */
    public static void m25883f(WindowManager.LayoutParams layoutParams) {
        try {
            layoutParams.setTitle(m25879b());
            if (m25878a("FLYME")) {
                if (m25884g(layoutParams, 8192) || !m25881d()) {
                    return;
                }
                m25885h(layoutParams, 1024);
                return;
            }
            if (!m25878a("MIUI") && !m25878a("JOYUI")) {
                if (m25878a("HYDROGEN") && (m25881d() || Build.VERSION.SDK_INT == 30)) {
                    Field declaredField = layoutParams.getClass().getDeclaredField("PRIVATE_FLAG_IS_ROUNDED_CORNERS_OVERLAY");
                    declaredField.setAccessible(true);
                    m25886i(layoutParams, ((Integer) declaredField.get(layoutParams.getClass())).intValue());
                    return;
                } else if (m25882e()) {
                    m25887j(layoutParams);
                    return;
                } else {
                    if (m25878a("REPLIBLIC")) {
                        layoutParams.memoryType |= 268435456;
                        return;
                    }
                    return;
                }
            }
            m25888k(layoutParams, 6666);
        } catch (Exception e6) {
            e6.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: g */
    private static boolean m25884g(WindowManager.LayoutParams layoutParams, int i6) {
        try {
            Class<?> cls = Class.forName("android.view.MeizuLayoutParams");
            Field declaredField = cls.getDeclaredField("flags");
            declaredField.setAccessible(true);
            Object objNewInstance = cls.newInstance();
            declaredField.setInt(objNewInstance, i6);
            layoutParams.getClass().getField("meizuParams").set(layoutParams, objNewInstance);
            return true;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchFieldException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: h */
    private static boolean m25885h(WindowManager.LayoutParams layoutParams, int i6) {
        try {
            Field declaredField = layoutParams.getClass().getDeclaredField("meizuFlags");
            declaredField.setAccessible(true);
            declaredField.setInt(layoutParams, i6);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    private static void m25886i(WindowManager.LayoutParams layoutParams, int i6) {
        try {
            Field declaredField = layoutParams.getClass().getDeclaredField("privateFlags");
            declaredField.setAccessible(true);
            declaredField.set(layoutParams, Integer.valueOf(i6));
        } catch (Exception e6) {
            e6.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: j */
    private static void m25887j(WindowManager.LayoutParams layoutParams) {
        try {
            Class<?> cls = layoutParams.getClass();
            Class cls2 = Integer.TYPE;
            Method method = cls.getMethod("semAddExtensionFlags", cls2);
            Method method2 = layoutParams.getClass().getMethod("semAddPrivateFlags", cls2);
            method.invoke(layoutParams, -2147352576);
            method2.invoke(layoutParams, Integer.valueOf(layoutParams.flags));
        } catch (Exception e6) {
            e6.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: k */
    private static boolean m25888k(WindowManager.LayoutParams layoutParams, int i6) {
        try {
            layoutParams.flags |= 4096;
            return true;
        } catch (Exception e6) {
            e6.printStackTrace();
            return false;
        }
    }
}
