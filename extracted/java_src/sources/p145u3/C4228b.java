package p145u3;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

/* JADX INFO: renamed from: u3.b */
/* JADX INFO: loaded from: classes3.dex */
class C4228b implements InterfaceC4237k {

    /* JADX INFO: renamed from: a */
    private final String[] f28237a;

    C4228b(String[] strArr) {
        this.f28237a = strArr;
    }

    @Override // p145u3.InterfaceC4237k
    /* JADX INFO: renamed from: D0 */
    public void mo29633D0(OutputStream outputStream) throws IOException {
        for (String str : this.f28237a) {
            outputStream.write(str.getBytes(StandardCharsets.UTF_8));
            outputStream.write(10);
        }
    }
}
