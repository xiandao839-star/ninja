package p145u3;

import java.io.Closeable;
import java.io.OutputStream;

/* JADX INFO: renamed from: u3.k */
/* JADX INFO: loaded from: classes3.dex */
interface InterfaceC4237k extends Closeable {
    /* JADX INFO: renamed from: D0 */
    void mo29633D0(OutputStream outputStream);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    default void close() {
    }
}
