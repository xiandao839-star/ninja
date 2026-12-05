package p145u3;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p139t3.AbstractC4173b;
import p161x1.AbstractC4367a;

/* JADX INFO: renamed from: u3.h */
/* JADX INFO: loaded from: classes3.dex */
public class CallableC4234h extends AbstractExecutorService implements Callable, AutoCloseable {

    /* JADX INFO: renamed from: a */
    private boolean f28257a = false;

    /* JADX INFO: renamed from: b */
    private ArrayDeque f28258b = new ArrayDeque();

    /* JADX INFO: renamed from: c */
    private FutureTask f28259c = null;

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Void call() {
        Runnable runnable;
        while (true) {
            synchronized (this) {
                try {
                    runnable = (Runnable) this.f28258b.poll();
                    if (runnable == null) {
                        this.f28259c = null;
                        return null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            runnable.run();
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public synchronized boolean awaitTermination(long j6, TimeUnit timeUnit) {
        FutureTask futureTask = this.f28259c;
        if (futureTask == null) {
            return true;
        }
        try {
            futureTask.get(j6, timeUnit);
        } catch (ExecutionException unused) {
        } catch (TimeoutException unused2) {
            return false;
        }
        return true;
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        AbstractC4367a.m30024a(this);
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        if (this.f28257a) {
            throw new RejectedExecutionException("Task " + runnable.toString() + " rejected from " + toString());
        }
        this.f28258b.offer(runnable);
        if (this.f28259c == null) {
            FutureTask futureTask = new FutureTask(this);
            this.f28259c = futureTask;
            AbstractC4173b.f27860a.execute(futureTask);
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public synchronized boolean isShutdown() {
        return this.f28257a;
    }

    @Override // java.util.concurrent.ExecutorService
    public synchronized boolean isTerminated() {
        return this.f28257a && this.f28259c == null;
    }

    @Override // java.util.concurrent.ExecutorService
    public synchronized void shutdown() {
        this.f28257a = true;
        this.f28258b.clear();
    }

    @Override // java.util.concurrent.ExecutorService
    public synchronized List shutdownNow() {
        ArrayList arrayList;
        this.f28257a = true;
        FutureTask futureTask = this.f28259c;
        if (futureTask != null) {
            futureTask.cancel(true);
        }
        try {
            arrayList = new ArrayList(this.f28258b);
            this.f28258b.clear();
        } catch (Throwable th) {
            this.f28258b.clear();
            throw th;
        }
        return arrayList;
    }
}
