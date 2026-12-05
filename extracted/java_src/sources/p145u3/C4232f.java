package p145u3;

import java.util.ArrayList;
import p139t3.AbstractC4173b;
import p139t3.C4172a;

/* JADX INFO: renamed from: u3.f */
/* JADX INFO: loaded from: classes3.dex */
class C4232f extends AbstractC4229c {

    /* JADX INFO: renamed from: o */
    private final boolean f28250o;

    /* JADX INFO: renamed from: p */
    private boolean f28251p = true;

    C4232f(boolean z5) {
        this.f28250o = z5;
        m29636e(C4231e.m29642e());
    }

    @Override // p145u3.AbstractC4229c, p139t3.AbstractC4173b.c
    /* JADX INFO: renamed from: b */
    public AbstractC4173b.d mo29366b() {
        try {
            C4236j c4236jM29637a = AbstractC4230d.m29637a();
            this.f28245e = c4236jM29637a;
            if (this.f28250o && !c4236jM29637a.m29363d()) {
                close();
                return C4233g.f28252d;
            }
            if (this.f28243c instanceof C4231e) {
                this.f28243c = new ArrayList();
            }
            AbstractC4173b.d dVarMo29366b = super.mo29366b();
            if (!this.f28251p || dVarMo29366b != C4233g.f28253e) {
                return dVarMo29366b;
            }
            this.f28251p = false;
            return mo29366b();
        } catch (C4172a unused) {
            close();
            return C4233g.f28252d;
        }
    }
}
