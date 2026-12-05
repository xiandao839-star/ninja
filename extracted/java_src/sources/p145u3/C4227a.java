package p145u3;

import android.text.TextUtils;
import java.io.IOException;
import p139t3.AbstractC4173b;
import p139t3.C4172a;

/* JADX INFO: renamed from: u3.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C4227a extends AbstractC4173b.a {

    /* JADX INFO: renamed from: a */
    long f28234a = 20;

    /* JADX INFO: renamed from: b */
    private int f28235b = 0;

    /* JADX INFO: renamed from: c */
    private AbstractC4173b.b[] f28236c;

    @Override // p139t3.AbstractC4173b.a
    /* JADX INFO: renamed from: b */
    public AbstractC4173b.a mo29365b(int i6) {
        this.f28235b = i6;
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0021  */
    /* JADX INFO: renamed from: c */
    public C4236j m29629c() {
        C4236j c4236jM29631e;
        if (m29632f(1) || !m29632f(2)) {
            c4236jM29631e = null;
        } else {
            try {
                c4236jM29631e = m29631e("su", "--mount-master");
                try {
                    if (!c4236jM29631e.m29363d()) {
                        c4236jM29631e = null;
                    }
                } catch (C4172a unused) {
                }
            } catch (C4172a unused2) {
            }
        }
        if (c4236jM29631e == null && !m29632f(1)) {
            try {
                c4236jM29631e = m29631e("su");
                c4236jM29631e = c4236jM29631e.m29363d() ? c4236jM29631e : null;
            } catch (C4172a unused3) {
            }
        }
        if (c4236jM29631e != null) {
            return c4236jM29631e;
        }
        if (!m29632f(1)) {
            AbstractC4240n.m29664g(false);
        }
        return m29631e("sh");
    }

    /* JADX INFO: renamed from: d */
    public C4236j m29630d(Process process) {
        try {
            C4236j c4236j = new C4236j(this, process);
            AbstractC4230d.m29641e(c4236j);
            if (this.f28236c != null) {
                AbstractC4240n.m29660c();
                for (AbstractC4173b.b bVar : this.f28236c) {
                }
            }
            return c4236j;
        } catch (IOException e6) {
            throw new C4172a("Unable to create a shell!", e6);
        }
    }

    /* JADX INFO: renamed from: e */
    public C4236j m29631e(String... strArr) {
        try {
            TextUtils.join(" ", strArr);
            return m29630d(Runtime.getRuntime().exec(strArr));
        } catch (IOException e6) {
            throw new C4172a("Unable to create a shell!", e6);
        }
    }

    /* JADX INFO: renamed from: f */
    boolean m29632f(int i6) {
        return (this.f28235b & i6) == i6;
    }
}
