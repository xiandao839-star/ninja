package com.ninjakernel.cncarsgh.Services;

import android.net.Uri;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import p000a.p001b.C0002c;

/* JADX INFO: loaded from: classes3.dex */
public class FirebaseMessageReceiver extends FirebaseMessagingService {

    /* JADX INFO: renamed from: short, reason: not valid java name */
    private static final short[] f29073short;

    static {
        C0002c.classes3Init0(14);
        f29073short = new short[]{2402, 2403, 2424, 2405, 2410, 2405, 2415, 2413, 2424, 2405, 2403, 2402, 2387, 2415, 2404, 2413, 2402, 2402, 2409, 2400, 2921, 2920, 2931, 2926, 2913, 2926, 2916, 2918, 2931, 2926, 2920, 2921, 1296, 1282, 1285, 1336, 1286, 1303, 1303};
    }

    public static native short[] vwxyzhijklmnabcdefgopqrstuhijklmnvwxyz();

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    /* JADX INFO: renamed from: p */
    public native void mo24664p(RemoteMessage remoteMessage);

    /* JADX INFO: renamed from: u */
    public native void m25717u(String str, String str2, Uri uri);
}
