package p145u3;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import p139t3.AbstractC4173b;

/* JADX INFO: renamed from: u3.c */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC4229c extends AbstractC4173b.c implements AbstractC4173b.e, Closeable {

    /* JADX INFO: renamed from: f */
    private static final List f28238f = new ArrayList(0);

    /* JADX INFO: renamed from: m */
    static final String f28239m;

    /* JADX INFO: renamed from: n */
    static final byte[] f28240n;

    /* JADX INFO: renamed from: c */
    protected List f28243c;

    /* JADX INFO: renamed from: e */
    protected C4236j f28245e;

    /* JADX INFO: renamed from: a */
    private final List f28241a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private final C4233g f28242b = new C4233g();

    /* JADX INFO: renamed from: d */
    protected List f28244d = f28238f;

    static {
        String string = UUID.randomUUID().toString();
        f28239m = string;
        f28240n = String.format("__RET=$?;echo %1$s;echo %1$s >&2;echo $__RET;unset __RET\n", string).getBytes(StandardCharsets.UTF_8);
    }

    AbstractC4229c() {
    }

    /* JADX INFO: renamed from: d */
    private C4233g m29634d() {
        List list = this.f28244d;
        boolean z5 = list == f28238f;
        C4233g c4233g = this.f28242b;
        List list2 = this.f28243c;
        c4233g.f28254a = list2;
        if (z5) {
            list = null;
        }
        c4233g.f28255b = list;
        if (z5 && this.f28245e.f28263e) {
            c4233g.f28255b = list2;
        }
        if (list2 != null && list2 == c4233g.f28255b && !AbstractC4240n.m29663f(list2)) {
            List listSynchronizedList = Collections.synchronizedList(this.f28242b.f28254a);
            C4233g c4233g2 = this.f28242b;
            c4233g2.f28254a = listSynchronizedList;
            c4233g2.f28255b = listSynchronizedList;
        }
        try {
            try {
                this.f28245e.m29651k(this);
                close();
                C4233g c4233g3 = this.f28242b;
                c4233g3.f28254a = this.f28243c;
                c4233g3.f28255b = z5 ? null : this.f28244d;
                return c4233g3;
            } catch (IOException e6) {
                if (e6 instanceof C4238l) {
                    C4233g c4233g4 = C4233g.f28253e;
                    close();
                    C4233g c4233g5 = this.f28242b;
                    c4233g5.f28254a = this.f28243c;
                    c4233g5.f28255b = z5 ? null : this.f28244d;
                    return c4233g4;
                }
                AbstractC4240n.m29659b(e6);
                C4233g c4233g6 = C4233g.f28252d;
                close();
                C4233g c4233g7 = this.f28242b;
                c4233g7.f28254a = this.f28243c;
                c4233g7.f28255b = z5 ? null : this.f28244d;
                return c4233g6;
            }
        } catch (Throwable th) {
            close();
            C4233g c4233g8 = this.f28242b;
            c4233g8.f28254a = this.f28243c;
            c4233g8.f28255b = z5 ? null : this.f28244d;
            throw th;
        }
    }

    @Override // p139t3.AbstractC4173b.e
    /* JADX INFO: renamed from: a */
    public void mo29370a(OutputStream outputStream, InputStream inputStream, InputStream inputStream2) throws IOException {
        Future futureSubmit = AbstractC4173b.f27860a.submit(new AbstractCallableC4239m.b(inputStream, this.f28242b.f28254a));
        Future futureSubmit2 = AbstractC4173b.f27860a.submit(new AbstractCallableC4239m.a(inputStream2, this.f28242b.f28255b));
        Iterator it = this.f28241a.iterator();
        while (it.hasNext()) {
            ((InterfaceC4237k) it.next()).mo29633D0(outputStream);
        }
        outputStream.write(f28240n);
        outputStream.flush();
        try {
            this.f28242b.f28256c = ((Integer) futureSubmit.get()).intValue();
            futureSubmit2.get();
        } catch (InterruptedException | ExecutionException e6) {
            throw ((InterruptedIOException) new InterruptedIOException().initCause(e6));
        }
    }

    @Override // p139t3.AbstractC4173b.c
    /* JADX INFO: renamed from: b */
    public AbstractC4173b.d mo29366b() {
        return m29634d();
    }

    /* JADX INFO: renamed from: c */
    public AbstractC4173b.c m29635c(String... strArr) {
        if (strArr != null && strArr.length > 0) {
            this.f28241a.add(new C4228b(strArr));
        }
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Iterator it = this.f28241a.iterator();
        while (it.hasNext()) {
            ((InterfaceC4237k) it.next()).close();
        }
    }

    /* JADX INFO: renamed from: e */
    public AbstractC4173b.c m29636e(List list) {
        this.f28243c = list;
        return this;
    }
}
