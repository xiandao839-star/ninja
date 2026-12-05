package np;

import android.content.Context;
import java.lang.reflect.Constructor;

/* JADX INFO: renamed from: np.̖ */
/* JADX INFO: loaded from: classes3.dex */
public class C3806 {

    /* JADX INFO: renamed from: ̅ */
    public static boolean f25888;

    /* JADX INFO: renamed from: ̅ */
    public static String m27102(Object obj) {
        return ((StringBuilder) obj).toString();
    }

    /* JADX INFO: renamed from: ̍ */
    public static String m27103(Object obj) {
        return ((Context) obj).getPackageCodePath();
    }

    /* JADX INFO: renamed from: ̎ */
    public static int m27104() {
        return -45;
    }

    /* JADX INFO: renamed from: ̐ */
    public static Integer m27105(int i6) {
        return Integer.valueOf(i6);
    }

    /* JADX INFO: renamed from: ̒ */
    public static boolean m27106(Object obj, Object obj2) {
        return ((String) obj).equals(obj2);
    }

    /* JADX INFO: renamed from: ̓ */
    public static String m27107(Object obj) {
        return C3799.m27028((String) obj);
    }

    /* JADX INFO: renamed from: ̔ */
    public static Object m27108(Object obj, Object obj2) {
        return ((Constructor) obj).newInstance((Object[]) obj2);
    }
}
