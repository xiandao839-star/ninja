package p145u3;

import android.text.TextUtils;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.FilterInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p139t3.AbstractC4173b;
import p139t3.AbstractC4174c;

/* JADX INFO: renamed from: u3.j */
/* JADX INFO: loaded from: classes3.dex */
class C4236j extends AbstractC4173b {

    /* JADX INFO: renamed from: c */
    private int f28261c;

    /* JADX INFO: renamed from: d */
    final ExecutorService f28262d;

    /* JADX INFO: renamed from: e */
    final boolean f28263e;

    /* JADX INFO: renamed from: f */
    private final Process f28264f;

    /* JADX INFO: renamed from: m */
    private final b f28265m;

    /* JADX INFO: renamed from: n */
    private final a f28266n;

    /* JADX INFO: renamed from: o */
    private final a f28267o;

    /* JADX INFO: renamed from: u3.j$b */
    private static class b extends FilterOutputStream {
        b(OutputStream outputStream) {
            super(outputStream instanceof BufferedOutputStream ? outputStream : new BufferedOutputStream(outputStream));
        }

        /* JADX INFO: renamed from: a */
        void m29653a() throws IOException {
            super.close();
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            ((FilterOutputStream) this).out.flush();
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i6, int i7) throws IOException {
            ((FilterOutputStream) this).out.write(bArr, i6, i7);
        }
    }

    C4236j(C4227a c4227a, Process process) throws IOException {
        this.f28261c = -1;
        this.f28263e = c4227a.m29632f(8);
        this.f28264f = process;
        this.f28265m = new b(process.getOutputStream());
        this.f28266n = new a(process.getInputStream());
        this.f28267o = new a(process.getErrorStream());
        CallableC4234h callableC4234h = new CallableC4234h();
        this.f28262d = callableC4234h;
        try {
            try {
                this.f28261c = ((Integer) callableC4234h.submit(new Callable() { // from class: u3.i
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return this.f28260a.m29650m();
                    }
                }).get(c4227a.f28234a, TimeUnit.SECONDS)).intValue();
            } catch (InterruptedException e6) {
                throw new IOException("Shell check interrupted", e6);
            } catch (ExecutionException e7) {
                Throwable cause = e7.getCause();
                if (!(cause instanceof IOException)) {
                    throw new IOException("Unknown ExecutionException", cause);
                }
                throw ((IOException) cause);
            } catch (TimeoutException e8) {
                throw new IOException("Shell check timeout", e8);
            }
        } catch (IOException e9) {
            this.f28262d.shutdownNow();
            m29649l();
            throw e9;
        }
    }

    /* JADX INFO: renamed from: l */
    private void m29649l() {
        this.f28261c = -1;
        try {
            this.f28265m.m29653a();
        } catch (IOException unused) {
        }
        try {
            this.f28267o.m29652a();
        } catch (IOException unused2) {
        }
        try {
            this.f28266n.m29652a();
        } catch (IOException unused3) {
        }
        this.f28264f.destroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public Integer m29650m() throws IOException {
        int i6;
        try {
            this.f28264f.exitValue();
            throw new IOException("Created process has terminated");
        } catch (IllegalThreadStateException unused) {
            AbstractC4174c.m29371a(this.f28266n);
            AbstractC4174c.m29371a(this.f28267o);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f28266n));
            try {
                b bVar = this.f28265m;
                Charset charset = StandardCharsets.UTF_8;
                bVar.write("echo SHELL_TEST\n".getBytes(charset));
                this.f28265m.flush();
                String line = bufferedReader.readLine();
                if (TextUtils.isEmpty(line) || !line.contains("SHELL_TEST")) {
                    throw new IOException("Created process is not a shell");
                }
                this.f28265m.write("id\n".getBytes(charset));
                this.f28265m.flush();
                String line2 = bufferedReader.readLine();
                if (TextUtils.isEmpty(line2) || !line2.contains("uid=0")) {
                    i6 = 0;
                } else {
                    i6 = 1;
                    AbstractC4240n.m29664g(true);
                    String strM29372b = AbstractC4174c.m29372b(System.getProperty("user.dir"));
                    this.f28265m.write(("cd " + strM29372b + "\n").getBytes(charset));
                    this.f28265m.flush();
                }
                bufferedReader.close();
                return Integer.valueOf(i6);
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    @Override // p139t3.AbstractC4173b
    /* JADX INFO: renamed from: b */
    public int mo29362b() {
        return this.f28261c;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f28261c < 0) {
            return;
        }
        this.f28262d.shutdownNow();
        m29649l();
    }

    /* JADX INFO: renamed from: k */
    public synchronized void m29651k(AbstractC4173b.e eVar) {
        if (this.f28261c < 0) {
            throw new C4238l();
        }
        AbstractC4174c.m29371a(this.f28266n);
        AbstractC4174c.m29371a(this.f28267o);
        try {
            this.f28265m.write(10);
            this.f28265m.flush();
            eVar.mo29370a(this.f28265m, this.f28266n, this.f28267o);
        } catch (IOException unused) {
            m29649l();
            throw new C4238l();
        }
    }

    /* JADX INFO: renamed from: u3.j$a */
    private static class a extends FilterInputStream {
        a(InputStream inputStream) {
            super(inputStream);
        }

        /* JADX INFO: renamed from: a */
        void m29652a() throws IOException {
            ((FilterInputStream) this).in.close();
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
