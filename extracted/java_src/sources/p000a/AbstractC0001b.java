package p000a;

/* JADX INFO: renamed from: a.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0001b {

    /* JADX INFO: renamed from: a */
    private static final String f0a = "_COROUTINE";

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final StackTraceElement m2b(Throwable th, String str) {
        StackTraceElement stackTraceElement = th.getStackTrace()[0];
        return new StackTraceElement(f0a + '.' + str, "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
    }
}
