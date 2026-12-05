package p145u3;

import p139t3.AbstractC4173b;

/* JADX INFO: renamed from: u3.d */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC4230d {

    /* JADX INFO: renamed from: a */
    private static final C4236j[] f28246a = new C4236j[1];

    /* JADX INFO: renamed from: b */
    private static boolean f28247b;

    /* JADX INFO: renamed from: c */
    private static C4227a f28248c;

    /* JADX INFO: renamed from: a */
    public static synchronized C4236j m29637a() {
        C4236j c4236jM29638b;
        try {
            c4236jM29638b = m29638b();
            if (c4236jM29638b == null) {
                f28247b = true;
                if (f28248c == null) {
                    f28248c = new C4227a();
                }
                c4236jM29638b = f28248c.m29629c();
                f28247b = false;
            }
        } catch (Throwable th) {
            throw th;
        }
        return c4236jM29638b;
    }

    /* JADX INFO: renamed from: b */
    public static C4236j m29638b() {
        C4236j c4236j;
        C4236j[] c4236jArr = f28246a;
        synchronized (c4236jArr) {
            try {
                c4236j = c4236jArr[0];
                if (c4236j != null && c4236j.mo29362b() < 0) {
                    c4236jArr[0] = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4236j;
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC4173b.c m29639c(boolean z5, String... strArr) {
        return new C4232f(z5).m29635c(strArr);
    }

    /* JADX INFO: renamed from: d */
    public static synchronized void m29640d(AbstractC4173b.a aVar) {
        if (f28247b || m29638b() != null) {
            throw new IllegalStateException("The main shell was already created");
        }
        f28248c = (C4227a) aVar;
    }

    /* JADX INFO: renamed from: e */
    static synchronized void m29641e(C4236j c4236j) {
        if (f28247b) {
            C4236j[] c4236jArr = f28246a;
            synchronized (c4236jArr) {
                c4236jArr[0] = c4236j;
            }
        }
    }
}
