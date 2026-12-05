package com.ninjakernel.view;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.os.IBinder;
import android.view.View;
import android.view.WindowManager;
import androidx.browser.browseractions.hijklmnabcdefghijklmnabcdefghijklmn;
import androidx.preference.abcdefghijklmnabcdefgabcdefghijklmnabcdefg;
import com.bumptech.glide.manager.hijklmnvwxyzhijklmnhijklmnopqrstuabcdefg;
import com.google.android.datatransport.hijklmnopqrstuabcdefgvwxyzvwxyzvwxyzhijklmn;
import com.google.android.material.math.hijklmnvwxyzabcdefghijklmnopqrstuabcdefghijklmn;
import com.google.crypto.tink.util.abcdefghijklmnvwxyzvwxyzopqrstuvwxyzopqrstu;
import com.google.firebase.crashlytics.abcdefgabcdefghijklmnhijklmnhijklmnvwxyzabcdefg;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.database.core.persistence.opqrstuabcdefghijklmnopqrstuhijklmnhijklmnabcdefg;
import p000a.p001b.C0002c;
import p044f5.hijklmnabcdefg;
import p064i4.hijklmnhijklmnopqrstuabcdefgabcdefgabcdefghijklmn;
import p103o1.hijklmnopqrstuabcdefghijklmnhijklmnvwxyz;
import p144u2.hijklmnhijklmnvwxyzvwxyzhijklmnabcdefghijklmn;
import p150v2.opqrstuhijklmnopqrstuhijklmnopqrstuopqrstuopqrstu;

/* JADX INFO: loaded from: classes3.dex */
public class Overlay extends Service {

    /* JADX INFO: renamed from: a */
    private static Overlay f24102a;

    /* JADX INFO: renamed from: b */
    public static boolean f24103b;

    /* JADX INFO: renamed from: c */
    static Process f24104c;

    /* JADX INFO: renamed from: d */
    static Context f24105d;

    /* JADX INFO: renamed from: e */
    public static ESPView f24106e;

    /* JADX INFO: renamed from: f */
    public static WindowManager f24107f;

    /* JADX INFO: renamed from: short, reason: not valid java name */
    private static final short[] f29074short;

    /* JADX INFO: renamed from: com.ninjakernel.view.Overlay$a */
    class C3392a implements ValueEventListener {

        /* JADX INFO: renamed from: short, reason: not valid java name */
        private static final short[] f29075short;

        static {
            C0002c.classes3Init0(95);
            f29075short = new short[]{3175, 3169, 3174, 3190, 3190, 3190};
        }

        C3392a() {
        }

        public static native void abcdefghijklmnhijklmnabcdefghijklmnhijklmnabcdefg(Object obj, Object obj2);

        public static native short[] abcdefgopqrstuopqrstuabcdefgopqrstuhijklmn();

        public static native Overlay vwxyzopqrstuhijklmnhijklmnvwxyz(Object obj);

        @Override // com.google.firebase.database.ValueEventListener
        /* JADX INFO: renamed from: a */
        public native void mo23050a(DatabaseError databaseError);

        @Override // com.google.firebase.database.ValueEventListener
        /* JADX INFO: renamed from: b */
        public native void mo23051b(DataSnapshot dataSnapshot);
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.Overlay$b */
    class RunnableC3393b implements Runnable {

        /* JADX INFO: renamed from: short, reason: not valid java name */
        private static final short[] f29076short;

        static {
            C0002c.classes3Init0(96);
            f29076short = new short[]{3274, 3276, 3225, 3220, 3290, 3225, 3230, 3275, 3284, 3225, 3220, 3275, 3295, 3225, 3222, 3293, 3288, 3277, 3288, 3222, 3290, 3288, 3290, 3281, 3292, 3222, 2519, 1165, 1163, 1246, 1235, 1181, 1246, 1241, 1162, 1169, 1163, 1181, 1174, 1246, 1235, 1178, 1246, 1214, 2117, 2122, 2049, 2052, 2065, 2052, 2122, 2054, 2052, 2054, 2061, 2048, 2114};
        }

        RunnableC3393b() {
        }

        public static native short[] vwxyzopqrstuabcdefgabcdefgvwxyzhijklmn();

        @Override // java.lang.Runnable
        public native void run();
    }

    static {
        C0002c.classes3Init0(79);
        f29074short = new short[]{2788, 2795, 2814, 2787, 2812, 2799, 2727, 2790, 2787, 2792, 1868, 1874, 1877, 1887, 1876, 1868, 1771, 1770, 1767, 1766, 1756, 1766, 1776, 1779, 551, 554, 558, 550, 557, 971, 964, 974, 984, 965, 963, 974, 2714, 2709, 2690, 2717, 2707, 2709, 2688, 2717, 2715, 2714, 2731, 2710, 2709, 2694, 2731, 2716, 2705, 2717, 2707, 2716, 2688, 1543, 1553, 1554, 1597, 1553, 1543, 1552, 1556, 1547, 1537, 1543, 1597, 1537, 1546, 1539, 1548, 1548, 1543, 1550, 1147, 1133, 1134, 1054, 1146, 1100, 1119, 1097, 1111, 1104, 1113, 1054, 1133, 1115, 1100, 1096, 1111, 1117, 1115, 2833, 2832, 2827, 2838, 2841, 2838, 2844, 2846, 2827, 2838, 2832, 2833, 2754, 2757, 2768, 2757, 2754, 791, 777, 782, 772, 783, 791, 1725, 1705, 1716, 1718, 1718, 1718, 1718, 1718, 1718, 611, 590, 589, 602, 589, 602, 589, 602, 858, 893, 890, 894, 885, 863, 881, 870, 890, 881, 888, 1683, 1726, 1726, 1725, 1716, 1712, 1727, 1698, 1295, 1313, 1334, 1322, 1313, 1320, 1307, 1296, 1323, 1329, 1319, 1324, 1307, 1285, 1325, 1321, 1318, 1323, 1328, 2356, 2344, 2344, 2348, 2351, 2406, 2419, 2419, 2367, 2356, 2361, 2365, 2344, 2417, 2354, 2357, 2354, 2358, 2365, 2417, 2359, 2361, 2350, 2354, 2361, 2352, 2417, 827, 828, 809, 828, 827, 273, 312, 314, 306, 276, 310, 317, 316, 1343, 1313, 1318, 1324, 1319, 1343, 3303, 3321, 3326, 3316, 3327, 3303};
        try {
            hijklmnabcdefghijklmnabcdefghijklmn.hijklmnopqrstuopqrstuhijklmn(hijklmnabcdefg.abcdefgvwxyzvwxyzabcdefghijklmnopqrstu(opqrstuabcdefgvwxyzvwxyzhijklmn(), 0, 10, 2698));
        } catch (Exception unused) {
        }
    }

    private native void Close();

    public static native void DrawOn(ESPView eSPView, Canvas canvas);

    private native String Initialization();

    private native void Orientation(String str);

    public static native void abcdefgabcdefgabcdefgabcdefgopqrstuabcdefgabcdefg(Object obj);

    public static native boolean abcdefgabcdefghijklmnopqrstuabcdefgopqrstu(int i6, int i7, boolean z5);

    public static native boolean abcdefghijklmnabcdefghijklmnhijklmnopqrstuopqrstu(Object obj, Object obj2);

    public static native Process abcdefghijklmnopqrstuopqrstuabcdefgvwxyzhijklmn();

    public static native void abcdefgopqrstuopqrstuvwxyzabcdefgabcdefgabcdefg(Object obj, Object obj2);

    public static native void abcdefgvwxyzabcdefgopqrstuabcdefgvwxyzopqrstu(Object obj, Object obj2);

    public static native int abcdefgvwxyzopqrstuvwxyzvwxyzvwxyzopqrstu(Object obj);

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m25862b(final Overlay overlay, final View view, final int i6) {
        opqrstuabcdefghijklmnopqrstuhijklmnhijklmnabcdefg.opqrstuhijklmnopqrstuhijklmnvwxyzhijklmnhijklmn(overlay);
        if (abcdefghijklmnabcdefgabcdefghijklmnabcdefg.opqrstuabcdefghijklmnabcdefgopqrstuopqrstuopqrstu(view, abcdefghijklmnvwxyzvwxyzopqrstuvwxyzopqrstu.abcdefgvwxyzvwxyzopqrstuopqrstuvwxyz())) {
            abcdefgabcdefghijklmnhijklmnhijklmnvwxyzabcdefg.opqrstuhijklmnopqrstuhijklmnabcdefgabcdefgabcdefg(hijklmnopqrstuabcdefgvwxyzvwxyzvwxyzhijklmn.opqrstuhijklmnabcdefgvwxyzvwxyzabcdefg(hijklmnhijklmnopqrstuabcdefgabcdefgabcdefghijklmn.abcdefgvwxyzopqrstuvwxyzvwxyzopqrstuhijklmn(hijklmnvwxyzhijklmnhijklmnopqrstuabcdefg.abcdefghijklmnvwxyzabcdefghijklmnhijklmnvwxyz(view), 1.0f), 125L));
        } else {
            hijklmnvwxyzabcdefghijklmnopqrstuabcdefghijklmn.opqrstuhijklmnopqrstuvwxyzabcdefgabcdefgvwxyz(view, new Runnable() { // from class: com.ninjakernel.view.m0
                @Override // java.lang.Runnable
                public final void run() {
                    Overlay.opqrstuabcdefgopqrstuvwxyzabcdefghijklmn(this.f24167a, view, i6 - 1);
                }
            }, 200L);
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m25863c(Context context) {
        try {
            opqrstuhijklmnopqrstuhijklmnopqrstuopqrstuopqrstu.opqrstuabcdefgabcdefgopqrstuabcdefgopqrstuhijklmn(100L);
        } catch (InterruptedException e6) {
            hijklmnhijklmnvwxyzvwxyzhijklmnabcdefghijklmn.abcdefgvwxyzvwxyzopqrstuhijklmnopqrstu(e6);
        }
        hijklmnopqrstuabcdefghijklmnhijklmnvwxyz.hijklmnopqrstuopqrstuopqrstuabcdefghijklmn(context);
    }

    /* JADX INFO: renamed from: f */
    private native void m25866f();

    /* JADX INFO: renamed from: g */
    public static native void m25867g(String str);

    static native boolean getReady(int i6, int i7, boolean z5);

    public static native Overlay hijklmnhijklmnhijklmnabcdefgabcdefghijklmnhijklmn();

    /* JADX INFO: renamed from: i */
    public static native void m25868i(Context context);

    /* JADX INFO: renamed from: l */
    private native int m25870l();

    /* JADX INFO: renamed from: m */
    private native void m25871m(View view, int i6);

    /* JADX INFO: renamed from: n */
    private native void m25872n(View view);

    /* JADX INFO: renamed from: o */
    private native void m25873o();

    public static native void opqrstuabcdefgopqrstuvwxyzabcdefghijklmn(Object obj, Object obj2, int i6);

    public static native short[] opqrstuabcdefgvwxyzvwxyzhijklmn();

    public static native String opqrstuhijklmnvwxyzvwxyzvwxyzvwxyzvwxyz(Object obj);

    public static native void opqrstuopqrstuopqrstuopqrstuvwxyzvwxyz(Object obj);

    public static native int opqrstuvwxyzhijklmnabcdefgabcdefgvwxyz(Object obj);

    public static native void opqrstuvwxyzvwxyzopqrstuopqrstuvwxyz(Object obj);

    public static native Context vwxyzvwxyzopqrstuabcdefgopqrstuopqrstu();

    /* JADX INFO: renamed from: h */
    public native void m25874h(Context context, int i6, int i7, boolean z5);

    /* JADX INFO: renamed from: k */
    native boolean m25875k(String str);

    @Override // android.app.Service
    public native IBinder onBind(Intent intent);

    @Override // android.app.Service
    public native void onCreate();

    @Override // android.app.Service
    public native void onDestroy();

    @Override // android.app.Service
    public native int onStartCommand(Intent intent, int i6, int i7);

    @Override // android.app.Service
    public native void onTaskRemoved(Intent intent);
}
