package p145u3;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Process;
import android.util.Log;
import java.io.File;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: renamed from: u3.n */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC4240n {

    /* JADX INFO: renamed from: a */
    private static Class f28270a = null;

    /* JADX INFO: renamed from: b */
    private static int f28271b = -1;

    /* JADX INFO: renamed from: c */
    public static Context f28272c;

    /* JADX INFO: renamed from: a */
    public static void m29658a(String str, Throwable th) {
        Log.d(str, "", th);
    }

    /* JADX INFO: renamed from: b */
    public static void m29659b(Throwable th) {
        m29658a("LIBSU", th);
    }

    /* JADX INFO: renamed from: c */
    public static Context m29660c() {
        if (f28272c == null) {
            try {
                f28272c = m29661d((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null));
            } catch (Exception e6) {
                m29659b(e6);
            }
        }
        return f28272c;
    }

    /* JADX INFO: renamed from: d */
    public static Context m29661d(Context context) {
        while (context instanceof ContextWrapper) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        return context;
    }

    /* JADX INFO: renamed from: e */
    public static synchronized Boolean m29662e() {
        int i6 = f28271b;
        if (i6 >= 0) {
            if (i6 == 0) {
                return Boolean.FALSE;
            }
            if (i6 != 2) {
                return null;
            }
            return Boolean.TRUE;
        }
        if (Process.myUid() == 0) {
            f28271b = 2;
            return Boolean.TRUE;
        }
        for (String str : System.getenv("PATH").split(":")) {
            if (new File(str, "su").canExecute()) {
                f28271b = 1;
                return null;
            }
        }
        f28271b = 0;
        return Boolean.FALSE;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m29663f(Collection collection) {
        if (f28270a == null) {
            f28270a = Collections.synchronizedCollection(C4231e.m29642e()).getClass();
        }
        return f28270a.isInstance(collection);
    }

    /* JADX INFO: renamed from: g */
    static synchronized void m29664g(boolean z5) {
        f28271b = z5 ? 2 : 0;
    }
}
