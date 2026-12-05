package p145u3;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: u3.m */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractCallableC4239m implements Callable {

    /* JADX INFO: renamed from: a */
    protected final InputStream f28268a;

    /* JADX INFO: renamed from: b */
    protected final List f28269b;

    /* JADX INFO: renamed from: u3.m$a */
    static class a extends AbstractCallableC4239m {
        a(InputStream inputStream, List list) {
            super(inputStream, list);
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Void call() {
            m29655b(false);
            return null;
        }
    }

    /* JADX INFO: renamed from: u3.m$b */
    static class b extends AbstractCallableC4239m {
        b(InputStream inputStream, List list) {
            super(inputStream, list);
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Integer call() {
            int i6;
            String strM29655b = m29655b(true);
            if (strM29655b == null) {
                i6 = 1;
            } else {
                try {
                    i6 = Integer.parseInt(strM29655b);
                } catch (NumberFormatException unused) {
                    return 1;
                }
            }
            return Integer.valueOf(i6);
        }
    }

    AbstractCallableC4239m(InputStream inputStream, List list) {
        this.f28268a = inputStream;
        this.f28269b = list;
    }

    /* JADX INFO: renamed from: a */
    private boolean m29654a(String str) {
        if (str == null) {
            return false;
        }
        int length = str.length();
        int i6 = length - 36;
        boolean zStartsWith = str.startsWith(AbstractC4229c.f28239m, i6);
        if (zStartsWith) {
            if (length == 36) {
                return false;
            }
            str = str.substring(0, i6);
        }
        List list = this.f28269b;
        if (list != null) {
            list.add(str);
        }
        return !zStartsWith;
    }

    /* JADX INFO: renamed from: b */
    protected String m29655b(boolean z5) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f28268a, StandardCharsets.UTF_8));
        while (m29654a(bufferedReader.readLine())) {
        }
        if (z5) {
            return bufferedReader.readLine();
        }
        return null;
    }
}
