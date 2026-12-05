package np;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.lang.reflect.Constructor;

/* JADX INFO: renamed from: np.̗ */
/* JADX INFO: loaded from: classes3.dex */
public class C3807 {

    /* JADX INFO: renamed from: ̅ */
    public static boolean f25889;

    /* JADX INFO: renamed from: ̅ */
    public static ApplicationInfo m27109(Object obj) {
        return ((Context) obj).getApplicationInfo();
    }

    /* JADX INFO: renamed from: ̍ */
    public static Constructor m27110(Object obj, Object obj2) {
        return ((Class) obj).getConstructor((Class[]) obj2);
    }

    /* JADX INFO: renamed from: ̎ */
    public static boolean m27111(Object obj, Object obj2) {
        return ((String) obj).startsWith((String) obj2);
    }

    /* JADX INFO: renamed from: ̐ */
    public static boolean m27112() {
        return true;
    }

    /* JADX INFO: renamed from: ̒ */
    public static String m27113(Object obj, int i6) {
        return ((String) obj).substring(i6);
    }

    /* JADX INFO: renamed from: ̓ */
    public static Class m27114(Object obj) {
        return Class.forName((String) obj);
    }

    /* JADX INFO: renamed from: ̔ */
    public static int m27115(Object obj, Object obj2) {
        return ((String) obj).indexOf((String) obj2);
    }
}
