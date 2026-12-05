package com.ninjakernel.view;

import android.view.View;

/* JADX INFO: renamed from: com.ninjakernel.view.l0 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class RunnableC3417l0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Overlay f24160a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f24161b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f24162c;

    public /* synthetic */ RunnableC3417l0(Overlay overlay, View view, int i6) {
        this.f24160a = overlay;
        this.f24161b = view;
        this.f24162c = i6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Overlay.m25862b(this.f24160a, this.f24161b, this.f24162c);
    }
}
