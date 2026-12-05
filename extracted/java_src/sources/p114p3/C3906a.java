package p114p3;

import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.appcheck.AppCheckProvider;
import p000a.p001b.C0002c;

/* JADX INFO: renamed from: p3.a */
/* JADX INFO: loaded from: classes3.dex */
public class C3906a implements AppCheckProvider {
    static {
        C0002c.classes3Init0(30);
    }

    public C3906a(FirebaseApp firebaseApp) {
    }

    @Override // com.google.firebase.appcheck.AppCheckProvider
    /* JADX INFO: renamed from: a */
    public native Task mo21414a();
}
