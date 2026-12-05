package com.ninjakernel.cncarsgh.Activities;

import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AbstractActivityC0094c;
import androidx.appcompat.app.DialogInterfaceC0093b;
import androidx.appcompat.widget.hijklmnvwxyzhijklmnvwxyzabcdefghijklmnopqrstu;
import androidx.browser.browseractions.hijklmnabcdefghijklmnabcdefghijklmn;
import com.google.android.gms.fido.u2f.api.common.opqrstuhijklmnabcdefgvwxyzopqrstuabcdefg;
import com.google.android.gms.security.opqrstuhijklmnvwxyzopqrstuhijklmnvwxyzabcdefg;
import com.google.android.gms.signin.abcdefgopqrstuvwxyzhijklmnabcdefgopqrstuhijklmn;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.materialswitch.abcdefghijklmnopqrstuabcdefghijklmnopqrstuhijklmn;
import com.google.android.material.snackbar.Snackbar;
import com.google.crypto.tink.daead.abcdefgopqrstuhijklmnopqrstuopqrstuopqrstu;
import com.google.crypto.tink.mac.opqrstuabcdefgabcdefgvwxyzabcdefgabcdefghijklmn;
import com.google.firebase.appcheck.AppCheckToken;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.database.core.persistence.opqrstuabcdefghijklmnopqrstuhijklmnhijklmnabcdefg;
import java.io.IOException;
import java.util.Date;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import okhttp3.internal.cache.abcdefgopqrstuopqrstuabcdefghijklmnvwxyzvwxyz;
import p000a.p001b.C0002c;
import p114p3.C3909d;
import p156w2.C4321a;
import p156w2.C4328h;
import p156w2.InterfaceC4322b;
import p156w2.InterfaceC4324d;
import p169y3.opqrstuvwxyzabcdefgabcdefgvwxyz;

/* JADX INFO: loaded from: classes3.dex */
public class LoginActivity extends AbstractActivityC0094c {

    /* JADX INFO: renamed from: s0 */
    public static String f22738s0;

    /* JADX INFO: renamed from: short, reason: not valid java name */
    private static final short[] f29016short;

    /* JADX INFO: renamed from: t0 */
    public static long f22739t0;

    /* JADX INFO: renamed from: u0 */
    public static boolean f22740u0;

    /* JADX INFO: renamed from: v0 */
    public static String f22741v0;

    /* JADX INFO: renamed from: J */
    EditText f22742J;

    /* JADX INFO: renamed from: K */
    EditText f22743K;

    /* JADX INFO: renamed from: L */
    ImageButton f22744L;

    /* JADX INFO: renamed from: M */
    ImageView f22745M;

    /* JADX INFO: renamed from: N */
    TextView f22746N;

    /* JADX INFO: renamed from: O */
    ImageButton f22747O;

    /* JADX INFO: renamed from: P */
    TextView f22748P;

    /* JADX INFO: renamed from: Q */
    Button f22749Q;

    /* JADX INFO: renamed from: R */
    ProgressBar f22750R;

    /* JADX INFO: renamed from: S */
    ImageView f22751S;

    /* JADX INFO: renamed from: T */
    Boolean f22752T;

    /* JADX INFO: renamed from: U */
    Boolean f22753U;

    /* JADX INFO: renamed from: V */
    String f22754V;

    /* JADX INFO: renamed from: W */
    String f22755W;

    /* JADX INFO: renamed from: X */
    String f22756X;

    /* JADX INFO: renamed from: Y */
    String f22757Y;

    /* JADX INFO: renamed from: Z */
    String f22758Z;

    /* JADX INFO: renamed from: a0 */
    Date f22759a0;

    /* JADX INFO: renamed from: b0 */
    Date f22760b0;

    /* JADX INFO: renamed from: c0 */
    int f22761c0;

    /* JADX INFO: renamed from: d0 */
    DialogInterfaceC0093b f22762d0;

    /* JADX INFO: renamed from: e0 */
    TextView f22763e0;

    /* JADX INFO: renamed from: f0 */
    SharedPreferences f22764f0;

    /* JADX INFO: renamed from: g0 */
    SharedPreferences.Editor f22765g0;

    /* JADX INFO: renamed from: h0 */
    DialogInterfaceC0093b f22766h0;

    /* JADX INFO: renamed from: i0 */
    ProgressBar f22767i0;

    /* JADX INFO: renamed from: j0 */
    TextView f22768j0;

    /* JADX INFO: renamed from: k0 */
    TextView f22769k0;

    /* JADX INFO: renamed from: l0 */
    boolean f22770l0;

    /* JADX INFO: renamed from: m0 */
    Date f22771m0;

    /* JADX INFO: renamed from: n0 */
    C3909d f22772n0;

    /* JADX INFO: renamed from: o0 */
    long f22773o0;

    /* JADX INFO: renamed from: p0 */
    String f22774p0;

    /* JADX INFO: renamed from: q0 */
    String f22775q0;

    /* JADX INFO: renamed from: r0 */
    boolean f22776r0;

    /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$a */
    class C3155a implements OnCompleteListener {

        /* JADX INFO: renamed from: short, reason: not valid java name */
        private static final short[] f29017short;

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f22777a;

        /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$a$a */
        class a implements ValueEventListener {

            /* JADX INFO: renamed from: short, reason: not valid java name */
            private static final short[] f29018short;

            /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$a$a$a, reason: collision with other inner class name */
            class C4566a implements ValueEventListener {

                /* JADX INFO: renamed from: short, reason: not valid java name */
                private static final short[] f29019short;

                static {
                    C0002c.classes3Init0(53);
                    f29019short = new short[]{1925, 1925, 1998, 1964, 1964, 1998, 1944, 1944, 1985, 1961, 1961, 2011, 1932, 1932, 1118, 1103, 1111, 1122, 1089, 1103, 1098, 1126};
                }

                C4566a() {
                }

                public static native void abcdefghijklmnvwxyzabcdefghijklmnhijklmnhijklmn(Object obj);

                public static native short[] hijklmnhijklmnhijklmnabcdefgvwxyz();

                public static native a opqrstuabcdefgopqrstuabcdefgopqrstuopqrstuhijklmn(Object obj);

                public static native C3155a opqrstuhijklmnhijklmnvwxyzhijklmnhijklmn(Object obj);

                public static native LoginActivity vwxyzhijklmnabcdefgabcdefghijklmn(Object obj);

                @Override // com.google.firebase.database.ValueEventListener
                /* JADX INFO: renamed from: a */
                public native void mo23050a(DatabaseError databaseError);

                @Override // com.google.firebase.database.ValueEventListener
                /* JADX INFO: renamed from: b */
                public native void mo23051b(DataSnapshot dataSnapshot);
            }

            /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$a$a$b */
            class b implements ValueEventListener {
                static {
                    C0002c.classes3Init0(62);
                }

                b() {
                }

                public static native void abcdefgopqrstuopqrstuvwxyzopqrstuhijklmnopqrstu(Object obj, Object obj2);

                public static native String abcdefgvwxyzabcdefgvwxyzabcdefgvwxyzhijklmn(Object obj);

                public static native C3155a hijklmnhijklmnhijklmnopqrstuopqrstuabcdefgabcdefg(Object obj);

                public static native LoginActivity hijklmnvwxyzvwxyzvwxyzabcdefghijklmnopqrstu(Object obj);

                public static native a vwxyzvwxyzhijklmnhijklmnopqrstuopqrstu(Object obj);

                @Override // com.google.firebase.database.ValueEventListener
                /* JADX INFO: renamed from: a */
                public native void mo23050a(DatabaseError databaseError);

                @Override // com.google.firebase.database.ValueEventListener
                /* JADX INFO: renamed from: b */
                public native void mo23051b(DataSnapshot dataSnapshot);
            }

            static {
                C0002c.classes3Init0(6);
                f29018short = new short[]{1451, 1471, 1448, 1448, 2557, 2555, 2541, 2554, 2555, 604, 635, 636, 632, 627, 601, 631, 608, 636, 631, 638, 2409, 2415, 2425, 2414, 2371, 2418, 2429, 2417, 2425, 1495, 1489, 1479, 1488, 1533, 1490, 1475, 1489, 1489};
            }

            a() {
            }

            public static native String abcdefgabcdefgabcdefgabcdefghijklmnopqrstuopqrstu(Object obj);

            public static native LoginActivity abcdefgabcdefgopqrstuvwxyzvwxyzhijklmn(Object obj);

            public static native short[] abcdefgopqrstuabcdefgabcdefgabcdefgvwxyz();

            public static native String abcdefgopqrstuhijklmnopqrstuopqrstuhijklmnopqrstu(Object obj);

            public static native C3155a opqrstuabcdefghijklmnopqrstuvwxyzabcdefgabcdefg(Object obj);

            @Override // com.google.firebase.database.ValueEventListener
            /* JADX INFO: renamed from: a */
            public native void mo23050a(DatabaseError databaseError);

            @Override // com.google.firebase.database.ValueEventListener
            /* JADX INFO: renamed from: b */
            public native void mo23051b(DataSnapshot dataSnapshot);
        }

        static {
            C0002c.classes3Init0(63);
            f29017short = new short[]{974, 1001, 1006, 1002, 993, 971, 997, 1010, 1006, 997, 1004, 2818, 2831, 2822, 2833, 2839};
        }

        C3155a(String str) {
            this.f22777a = str;
        }

        public static native LoginActivity hijklmnabcdefgabcdefgabcdefgopqrstuabcdefghijklmn(Object obj);

        public static native short[] opqrstuhijklmnabcdefghijklmnhijklmnhijklmnopqrstu();

        public static native int opqrstuopqrstuhijklmnabcdefgvwxyzabcdefg(Object obj);

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public native void onComplete(Task task);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$b */
    public class C3156b implements Callback {

        /* JADX INFO: renamed from: short, reason: not valid java name */
        private static final short[] f29020short;

        /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$b$a */
        class a implements Runnable {
            static {
                C0002c.classes3Init0(64);
            }

            a() {
            }

            public static native LoginActivity abcdefgabcdefghijklmnabcdefgvwxyzhijklmnopqrstu(Object obj);

            public static native ProgressBar abcdefgabcdefgopqrstuopqrstuabcdefgvwxyzvwxyz(Object obj);

            public static native int abcdefgopqrstuhijklmnvwxyz(Object obj);

            public static native Button hijklmnhijklmnabcdefgabcdefgabcdefgopqrstuabcdefg(Object obj);

            public static native TextView opqrstuabcdefgopqrstuvwxyzvwxyzabcdefgabcdefg(Object obj);

            public static native C3156b vwxyzhijklmnopqrstuopqrstuhijklmnvwxyz(Object obj);

            @Override // java.lang.Runnable
            public native void run();
        }

        /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$b$b */
        class b implements OnFailureListener {
            static {
                C0002c.classes3Init0(54);
            }

            b() {
            }

            public static native C3156b hijklmnabcdefgabcdefgabcdefgopqrstuopqrstuabcdefg(Object obj);

            public static native LoginActivity opqrstuabcdefgabcdefgopqrstuopqrstuopqrstuabcdefg(Object obj);

            public static native void opqrstuhijklmnopqrstuabcdefghijklmnopqrstu(Object obj);

            @Override // com.google.android.gms.tasks.OnFailureListener
            public native void onFailure(Exception exc);
        }

        /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$b$c */
        class c implements OnSuccessListener {
            static {
                C0002c.classes3Init0(51);
            }

            c() {
            }

            public static native C3156b abcdefgopqrstuhijklmnopqrstuvwxyzhijklmnvwxyz(Object obj);

            public static native void abcdefgvwxyzvwxyzhijklmnabcdefghijklmn(Object obj);

            public static native LoginActivity hijklmnabcdefgopqrstuvwxyzabcdefgvwxyzvwxyz(Object obj);

            public static native void hijklmnhijklmnvwxyzopqrstuvwxyzvwxyzvwxyz(Object obj, Object obj2);

            /* JADX INFO: renamed from: a */
            public native void m25608a(AppCheckToken appCheckToken);

            @Override // com.google.android.gms.tasks.OnSuccessListener
            public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                hijklmnhijklmnvwxyzopqrstuvwxyzvwxyzvwxyz(this, (AppCheckToken) obj);
            }
        }

        /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$b$d */
        class d implements Runnable {
            static {
                C0002c.classes3Init0(58);
            }

            d() {
            }

            public static native ProgressBar abcdefghijklmnopqrstuabcdefgopqrstuhijklmnhijklmn(Object obj);

            public static native Button abcdefghijklmnvwxyzopqrstuhijklmnhijklmnvwxyz(Object obj);

            public static native int hijklmnhijklmnopqrstuabcdefgvwxyzhijklmnabcdefg(Object obj);

            public static native LoginActivity opqrstuabcdefghijklmnopqrstuopqrstuvwxyz(Object obj);

            public static native C3156b opqrstuhijklmnvwxyzhijklmnabcdefgvwxyzopqrstu(Object obj);

            public static native TextView opqrstuvwxyzhijklmnopqrstuvwxyzvwxyz(Object obj);

            @Override // java.lang.Runnable
            public native void run();
        }

        static {
            C0002c.classes3Init0(61);
            f29020short = new short[]{1573, 1598, 1594, 1588, 1599, 1415, 1436, 1432, 1430, 1437, 1489, 1481, 1489, 929, 943, 929, 1015, 1015, 1007, 974, 1002, 1007, 1007, 1002, 1008, 830, 830, 806, 775, 803, 806, 806, 803, 825, 872, 880};
        }

        C3156b() {
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m25605c(C3156b c3156b) {
            opqrstuabcdefghijklmnopqrstuhijklmnhijklmnabcdefg.opqrstuhijklmnopqrstuhijklmnvwxyzhijklmnhijklmn(c3156b);
            opqrstuhijklmnvwxyzopqrstuhijklmnvwxyzabcdefg.hijklmnabcdefgabcdefgvwxyzopqrstuhijklmnopqrstu(hijklmnvwxyzhijklmnvwxyzabcdefghijklmnopqrstu.hijklmnopqrstuopqrstuhijklmnopqrstuabcdefgopqrstu(opqrstuvwxyzabcdefgabcdefgvwxyz.vwxyzhijklmnhijklmnopqrstuvwxyzopqrstu(abcdefghijklmnopqrstuabcdefghijklmnopqrstuhijklmn.opqrstuabcdefgopqrstuopqrstuvwxyzhijklmnopqrstu(), true), c3156b.new c()), c3156b.new b());
        }

        public static native short[] opqrstuhijklmnabcdefgabcdefgvwxyz();

        @Override // okhttp3.Callback
        /* JADX INFO: renamed from: a */
        public native void mo25606a(Call call, Response response);

        @Override // okhttp3.Callback
        /* JADX INFO: renamed from: b */
        public native void mo25607b(Call call, IOException iOException);
    }

    /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$c */
    class C3157c implements Callback {
        static {
            C0002c.classes3Init0(60);
        }

        C3157c() {
        }

        public static native LoginActivity hijklmnopqrstuhijklmnabcdefghijklmn(Object obj);

        @Override // okhttp3.Callback
        /* JADX INFO: renamed from: a */
        public native void mo25606a(Call call, Response response);

        @Override // okhttp3.Callback
        /* JADX INFO: renamed from: b */
        public native void mo25607b(Call call, IOException iOException);
    }

    /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$d */
    class C3158d implements ValueEventListener {

        /* JADX INFO: renamed from: short, reason: not valid java name */
        private static final short[] f29021short;

        /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$d$a */
        class a implements ValueEventListener {

            /* JADX INFO: renamed from: short, reason: not valid java name */
            private static final short[] f29022short;

            /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$d$a$a, reason: collision with other inner class name */
            class ViewOnClickListenerC4567a implements View.OnClickListener {

                /* JADX INFO: renamed from: a */
                final /* synthetic */ Snackbar f22790a;

                static {
                    C0002c.classes3Init0(76);
                }

                ViewOnClickListenerC4567a(Snackbar snackbar) {
                    this.f22790a = snackbar;
                }

                public static native a abcdefgabcdefgabcdefgvwxyzabcdefgvwxyz(Object obj);

                public static native void abcdefgabcdefghijklmnabcdefghijklmnabcdefg(Object obj, Object obj2);

                public static native LoginActivity abcdefgabcdefgopqrstuvwxyzopqrstuhijklmnopqrstu(Object obj);

                public static native Snackbar hijklmnabcdefgabcdefghijklmnvwxyzvwxyzvwxyz(Object obj);

                public static native C3158d hijklmnvwxyzvwxyzvwxyzhijklmnopqrstuvwxyz(Object obj);

                @Override // android.view.View.OnClickListener
                public native void onClick(View view);
            }

            static {
                C0002c.classes3Init0(86);
                f29022short = new short[]{620, 620, 551, 581, 581, 551, 625, 625, 552, 576, 576, 562, 613, 613, 562, 635, 635, 1059, 1058, 1077, 2957, 2972, 2948, 2993, 2962, 2972, 2969, 3000, 1663, 1646, 1654, 1603, 1632, 1646, 1643, 1629, 2120, 2127, 2114, 2141, 2123, 1647, 1662, 1638, 1619, 1648, 1662, 1659, 1582, 1416, 1433, 1409, 1460, 1431, 1433, 1436, 1482};
            }

            a() {
            }

            public static native int abcdefgabcdefgopqrstuopqrstuhijklmnabcdefgabcdefg(Object obj);

            public static native short[] abcdefgabcdefgvwxyzopqrstuopqrstuhijklmnvwxyz();

            public static native long abcdefghijklmnvwxyzopqrstuopqrstuvwxyzvwxyz(Object obj);

            public static native LoginActivity abcdefghijklmnvwxyzvwxyzabcdefghijklmnopqrstu(Object obj);

            /* JADX INFO: renamed from: c */
            public static /* synthetic */ void m25609c(Snackbar snackbar) {
                if (snackbar == null || !opqrstuabcdefgabcdefgvwxyzabcdefgabcdefghijklmn.abcdefgabcdefgvwxyzabcdefgabcdefgvwxyz(snackbar)) {
                    return;
                }
                abcdefgopqrstuvwxyzhijklmnabcdefgopqrstuhijklmn.hijklmnvwxyzhijklmnopqrstu(snackbar);
            }

            public static native void hijklmnabcdefgabcdefgopqrstuhijklmnhijklmn(Object obj);

            public static native Date hijklmnhijklmnabcdefghijklmnhijklmnabcdefgabcdefg(Object obj);

            public static native Date opqrstuabcdefghijklmnabcdefgabcdefgabcdefgvwxyz(Object obj);

            public static native C3158d vwxyzvwxyzabcdefgabcdefgabcdefgopqrstu(Object obj);

            @Override // com.google.firebase.database.ValueEventListener
            /* JADX INFO: renamed from: a */
            public native void mo23050a(DatabaseError databaseError);

            @Override // com.google.firebase.database.ValueEventListener
            /* JADX INFO: renamed from: b */
            public native void mo23051b(DataSnapshot dataSnapshot);
        }

        static {
            C0002c.classes3Init0(59);
            f29021short = new short[]{1782, 1783, 1760, 2498, 2515, 2507, 2558, 2525, 2515, 2518, 2548, 2289, 2294, 2299, 2276, 2290, 2910, 2904, 2894, 2905, 2904, 3297, 3270, 3265, 3269, 3278, 3300, 3274, 3293, 3265, 3274, 3267, 2515, 2498, 2522, 2543, 2508, 2498, 2503, 2539, 1974, 1974, 2045, 1951, 1951, 2045, 1963, 1963, 2034, 1946, 1946, 2024, 1983, 1983, 2024, 1953, 1953, 2837, 2872, 2871, 2871};
        }

        C3158d() {
        }

        public static native LoginActivity abcdefgabcdefghijklmnvwxyzabcdefgabcdefghijklmn(Object obj);

        public static native long hijklmnabcdefghijklmnhijklmnabcdefgabcdefgabcdefg(Object obj);

        public static native void opqrstuhijklmnabcdefgvwxyzhijklmnvwxyzopqrstu(Object obj);

        public static native int vwxyzhijklmnhijklmnhijklmnvwxyz(Object obj);

        public static native short[] vwxyzopqrstuhijklmnhijklmnvwxyzopqrstu();

        @Override // com.google.firebase.database.ValueEventListener
        /* JADX INFO: renamed from: a */
        public native void mo23050a(DatabaseError databaseError);

        @Override // com.google.firebase.database.ValueEventListener
        /* JADX INFO: renamed from: b */
        public native void mo23051b(DataSnapshot dataSnapshot);
    }

    /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$e */
    class C3159e implements ValueEventListener {

        /* JADX INFO: renamed from: short, reason: not valid java name */
        private static final short[] f29023short;

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Snackbar f22792a;

        /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$e$a */
        class a implements OnCompleteListener {

            /* JADX INFO: renamed from: short, reason: not valid java name */
            private static final short[] f29024short;

            static {
                C0002c.classes3Init0(106);
                f29024short = new short[]{585, 622, 617, 621, 614, 588, 610, 629, 617, 610, 619, 2535, 2529, 2551, 2528, 2529, 2709, 2692, 2716, 2729, 2698, 2692, 2689, 2743, 1470, 1465, 1460, 1451, 1469};
            }

            a() {
            }

            public static native short[] abcdefghijklmnvwxyzvwxyzhijklmnhijklmnabcdefg();

            public static native C3159e abcdefgvwxyzopqrstuvwxyzvwxyzabcdefghijklmn(Object obj);

            public static native int abcdefgvwxyzvwxyzvwxyzabcdefgvwxyz(Object obj);

            public static native LoginActivity hijklmnabcdefgopqrstuopqrstuhijklmnhijklmnhijklmn(Object obj);

            public static native Snackbar opqrstuvwxyzopqrstuopqrstuopqrstuopqrstu(Object obj);

            @Override // com.google.android.gms.tasks.OnCompleteListener
            public native void onComplete(Task task);
        }

        static {
            C0002c.classes3Init0(56);
            f29023short = new short[]{1040, 1046, 1024, 1047, 1046, 2780, 2811, 2812, 2808, 2803, 2777, 2807, 2784, 2812, 2807, 2814, 2255, 2270, 2246, 2291, 2256, 2270, 2267, 2298, 2631, 2635, 2635, 2632, 2656, 2635, 2643, 2634, 274, 274, 345, 315, 315, 345, 271, 271, 342, 318, 318, 332, 283, 283, 332, 261, 261, 1032, 1033, 1054};
        }

        C3159e(Snackbar snackbar) {
            this.f22792a = snackbar;
        }

        public static native LoginActivity abcdefgvwxyzvwxyzopqrstuvwxyzabcdefgabcdefg(Object obj);

        public static native long hijklmnhijklmnopqrstuopqrstuabcdefghijklmnabcdefg(Object obj);

        public static native Snackbar hijklmnvwxyzabcdefgvwxyzabcdefgvwxyzvwxyz(Object obj);

        public static native int opqrstuvwxyzvwxyzopqrstuopqrstuhijklmn(Object obj);

        public static native short[] vwxyzvwxyzvwxyzabcdefg();

        @Override // com.google.firebase.database.ValueEventListener
        /* JADX INFO: renamed from: a */
        public native void mo23050a(DatabaseError databaseError);

        @Override // com.google.firebase.database.ValueEventListener
        /* JADX INFO: renamed from: b */
        public native void mo23051b(DataSnapshot dataSnapshot);
    }

    /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$f */
    class C3160f implements OnSuccessListener {

        /* JADX INFO: renamed from: short, reason: not valid java name */
        private static final short[] f29025short;

        /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$f$a */
        class a implements OnSuccessListener {

            /* JADX INFO: renamed from: short, reason: not valid java name */
            private static final short[] f29026short;

            /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$f$a$a, reason: collision with other inner class name */
            class C4568a implements OnSuccessListener {
                static {
                    C0002c.classes3Init0(75);
                }

                C4568a() {
                }

                public static native C3160f abcdefgopqrstuopqrstuhijklmnvwxyzabcdefgopqrstu(Object obj);

                public static native a hijklmnabcdefgopqrstuabcdefgopqrstuvwxyzvwxyz(Object obj);

                public static native LoginActivity hijklmnhijklmnabcdefghijklmnabcdefghijklmn(Object obj);

                public static native void hijklmnhijklmnopqrstuopqrstuhijklmnvwxyzopqrstu(Object obj);

                public static native void opqrstuopqrstuvwxyzvwxyzhijklmn(Object obj, Object obj2);

                /* JADX INFO: renamed from: a */
                public native void m25612a(Void r5);

                @Override // com.google.android.gms.tasks.OnSuccessListener
                public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                    opqrstuopqrstuvwxyzvwxyzhijklmn(this, (Void) obj);
                }
            }

            static {
                C0002c.classes3Init0(57);
                f29026short = new short[]{2928, 2903, 2896, 2900, 2911, 2933, 2907, 2892, 2896, 2907, 2898, 1689, 1695, 1673, 1694, 1695, 2941, 2924, 2932, 2881, 2914, 2924, 2921, 2876};
            }

            a() {
            }

            public static native void hijklmnabcdefghijklmnabcdefgvwxyzvwxyz(Object obj, Object obj2);

            public static native C3160f hijklmnhijklmnopqrstuhijklmnopqrstuabcdefgopqrstu(Object obj);

            public static native short[] hijklmnopqrstuabcdefgabcdefghijklmnabcdefghijklmn();

            public static native LoginActivity opqrstuabcdefghijklmnvwxyzvwxyzopqrstuopqrstu(Object obj);

            /* JADX INFO: renamed from: a */
            public native void m25611a(Void r5);

            @Override // com.google.android.gms.tasks.OnSuccessListener
            public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                hijklmnabcdefghijklmnabcdefgvwxyzvwxyz(this, (Void) obj);
            }
        }

        static {
            C0002c.classes3Init0(55);
            f29025short = new short[]{2388, 2419, 2420, 2416, 2427, 2385, 2431, 2408, 2420, 2431, 2422, 3138, 3140, 3154, 3141, 3140, 446, 431, 439, 386, 417, 431, 426, 508};
        }

        C3160f() {
        }

        public static native short[] abcdefgvwxyzabcdefghijklmnhijklmnvwxyz();

        public static native void hijklmnabcdefgopqrstuabcdefgopqrstuvwxyzopqrstu(Object obj, Object obj2);

        public static native LoginActivity hijklmnopqrstuabcdefgopqrstuhijklmnhijklmnopqrstu(Object obj);

        /* JADX INFO: renamed from: a */
        public native void m25610a(Void r5);

        @Override // com.google.android.gms.tasks.OnSuccessListener
        public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
            hijklmnabcdefgopqrstuabcdefgopqrstuvwxyzopqrstu(this, (Void) obj);
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$g */
    class C3161g implements ValueEventListener {

        /* JADX INFO: renamed from: short, reason: not valid java name */
        private static final short[] f29027short;

        static {
            C0002c.classes3Init0(52);
            f29027short = new short[]{256, 307, 292, 293, 319, 313, 312, 265, 280, 291, 315, 308, 307, 292, 659, 1512, 1485, 1482, 1487, 2064, 2093, 2096, 2088, 2081, 1142, 1111, 1089, 1105, 1088, 1115, 1090, 1094, 1115, 1117, 1116, 734, 749, 704, 715, 758, 747, 755, 762, 2569, 2618, 2583, 2572, 2605, 2619, 2603, 2618, 2593, 2616, 2620, 2593, 2599, 2598, 1968, 1947, 1964, 1959, 1946, 1927, 1951, 1942, 3023, 3044, 3027, 3016, 3049, 3071, 3055, 3070, 3045, 3068, 3064, 3045, 3043, 3042, 2886, 2913, 2891, 2880, 2941, 2912, 2936, 2929, 486, 449, 491, 496, 465, 455, 471, 454, 477, 452, 448, 477, 475, 474, 1499, 1533, 1488, 1499, 1510, 1531, 1507, 1514, 2499, 2533, 2504, 2515, 2546, 2532, 2548, 2533, 2558, 2535, 2531, 2558, 2552, 2553};
        }

        C3161g() {
        }

        public static native LoginActivity abcdefghijklmnvwxyzvwxyzvwxyzhijklmn(Object obj);

        public static native short[] hijklmnopqrstuabcdefgabcdefgabcdefgopqrstuabcdefg();

        public static native void opqrstuopqrstuhijklmnhijklmnopqrstuabcdefg(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12);

        public static native String vwxyzhijklmnabcdefgopqrstuvwxyzhijklmn(Object obj);

        @Override // com.google.firebase.database.ValueEventListener
        /* JADX INFO: renamed from: a */
        public native void mo23050a(DatabaseError databaseError);

        @Override // com.google.firebase.database.ValueEventListener
        /* JADX INFO: renamed from: b */
        public native void mo23051b(DataSnapshot dataSnapshot);
    }

    /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$h */
    class C3162h implements ValueEventListener {

        /* JADX INFO: renamed from: short, reason: not valid java name */
        private static final short[] f29028short;

        /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$h$a */
        class a implements InterfaceC4322b {

            /* JADX INFO: renamed from: short, reason: not valid java name */
            private static final short[] f29029short;

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f22800a;

            static {
                C0002c.classes3Init0(87);
                f29029short = new short[]{2527, 2500, 2450, 2463, 2516, 2450, 2461, 2518, 2515, 2502, 2515, 2461, 2518, 2515, 2502, 2515, 2461, 2049, 2120, 2119, 2114, 2123, 2141, 2048, 2132, 2119, 2142, 2514, 2492, 2451, 2457, 2447, 2450, 2452, 2457, 2514, 2457, 2460, 2441, 2460, 2514, 724, 735, 730, 728, 723, 663, 640, 640, 640, 663, 664, 723, 726, 707, 726, 664, 723, 726, 707, 726, 664, 1375, 1302, 1305, 1308, 1301, 1283, 1375, 1370, 3100, 3157, 3162, 3167, 3158, 3136, 3100, 3184, 3197, 3192, 3192, 3101, 3145, 3162, 3139, 3091, 2078, 2135, 2136, 2141, 2132, 2114, 2078, 2162, 2175, 2170, 2170, 2170, 2079, 2123, 2136, 2113, 2065, 1025, 1054, 1107, 1118, 1025, 1045, 1107, 1116, 1047, 1042, 1031, 1042, 1116, 1054, 1046, 1047, 1050, 1042, 1116, 1091, 1116, 1074, 1053, 1047, 1025, 1052, 1050, 1047, 1116, 1047, 1042, 1031, 1042, 1116, 2360, 2355, 2347, 2354, 2352, 2355, 2365, 2360, 3030, 3020, 3040, 3035, 3024, 3016, 3025, 3027, 3024, 3038, 3035, 3034, 3035};
            }

            a(String str) {
                this.f22800a = str;
            }

            public static native String abcdefgvwxyzabcdefgopqrstuabcdefgopqrstuabcdefg(Object obj);

            public static native short[] abcdefgvwxyzvwxyzopqrstuabcdefgabcdefgvwxyz();

            public static native DialogInterfaceC0093b hijklmnabcdefgopqrstuhijklmnopqrstuvwxyzabcdefg(Object obj);

            public static native C3162h hijklmnhijklmnhijklmnhijklmnabcdefgvwxyzopqrstu(Object obj);

            public static native ProgressBar hijklmnopqrstuabcdefgvwxyzhijklmnabcdefg(Object obj);

            public static native String opqrstuhijklmnhijklmnabcdefgvwxyzvwxyzabcdefg(Object obj);

            public static native int opqrstuhijklmnvwxyzvwxyzhijklmnvwxyzhijklmn(Object obj);

            public static native LoginActivity opqrstuvwxyzhijklmnvwxyzopqrstuabcdefg(Object obj);

            public static native Button vwxyzvwxyzhijklmnvwxyzabcdefgabcdefg(Object obj);

            public static native TextView vwxyzvwxyzvwxyzabcdefgvwxyzvwxyz(Object obj);

            @Override // p156w2.InterfaceC4322b
            /* JADX INFO: renamed from: a */
            public native void mo25613a(C4321a c4321a);

            @Override // p156w2.InterfaceC4322b
            /* JADX INFO: renamed from: b */
            public native void mo25614b();
        }

        /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$h$b */
        class b implements InterfaceC4324d {

            /* JADX INFO: renamed from: short, reason: not valid java name */
            private static final short[] f29030short;

            static {
                C0002c.classes3Init0(91);
                f29030short = new short[]{1986};
            }

            b() {
            }

            public static native TextView abcdefgabcdefgvwxyzopqrstuvwxyzvwxyzabcdefg(Object obj);

            public static native LoginActivity abcdefghijklmnvwxyzabcdefgabcdefghijklmnabcdefg(Object obj);

            public static native short[] abcdefgvwxyzabcdefgvwxyzhijklmnvwxyzabcdefg();

            public static native ProgressBar opqrstuabcdefgabcdefgabcdefgopqrstuabcdefg(Object obj);

            public static native C3162h vwxyzhijklmnabcdefgvwxyz(Object obj);

            @Override // p156w2.InterfaceC4324d
            /* JADX INFO: renamed from: a */
            public native void mo25615a(C4328h c4328h);
        }

        static {
            C0002c.classes3Init0(50);
            f29028short = new short[]{763, 752, 744, 753, 755, 752, 766, 763, 1486, 1492, 1528, 1475, 1480, 1488, 1481, 1483, 1480, 1478, 1475, 1474, 1475, 355, 2339, 2361, 2325, 2350, 2341, 2365, 2340, 2342, 2341, 2347, 2350, 2351, 2350, 2325, 2430, 2431, 768, 843, 846, 859, 846, 768, 843, 846, 859, 846, 768, 2944, 3017, 3014, 3011, 3018, 3036, 2944, 3052, 3041, 3044, 3044, 3044, 2103, 2098, 2101, 2096, 2052, 2159, 2158, 2282, 2273, 2297, 2272, 2772, 2787, 2813, 2803, 2724, 2752, 714, 662, 657, 650, 663, 644, 642, 640, 714, 640, 648, 656, 649, 644, 657, 640, 641, 714, 725, 714, 676, 651, 641, 663, 650, 652, 641, 714, 641, 644, 657, 644, 714, 1237, 2946, 2957, 2952, 2945, 2967, 3018, 2974, 2957, 2964};
        }

        C3162h() {
        }

        public static native DialogInterfaceC0093b abcdefghijklmnvwxyzabcdefgopqrstuhijklmnabcdefg(Object obj);

        public static native short[] abcdefgvwxyzabcdefghijklmnvwxyzopqrstuabcdefg();

        public static native int hijklmnabcdefgabcdefgvwxyzvwxyzopqrstuhijklmn(Object obj);

        public static native ProgressBar hijklmnvwxyzabcdefgabcdefghijklmnhijklmn(Object obj);

        public static native LoginActivity hijklmnvwxyzabcdefgabcdefgvwxyzabcdefghijklmn(Object obj);

        public static native String hijklmnvwxyzhijklmnhijklmnvwxyzopqrstuvwxyz(Object obj);

        @Override // com.google.firebase.database.ValueEventListener
        /* JADX INFO: renamed from: a */
        public native void mo23050a(DatabaseError databaseError);

        @Override // com.google.firebase.database.ValueEventListener
        /* JADX INFO: renamed from: b */
        public native void mo23051b(DataSnapshot dataSnapshot);
    }

    /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$i */
    class DialogInterfaceOnClickListenerC3163i implements DialogInterface.OnClickListener {
        static {
            C0002c.classes3Init0(48);
        }

        DialogInterfaceOnClickListenerC3163i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public native void onClick(DialogInterface dialogInterface, int i6);
    }

    /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$j */
    class RunnableC3164j implements Runnable {

        /* JADX INFO: renamed from: short, reason: not valid java name */
        private static final short[] f29031short;

        static {
            C0002c.classes3Init0(47);
            f29031short = new short[]{1442, 1444, 1521, 1532, 1458, 1521, 1442, 1460, 1445, 1445, 1464, 1471, 1462, 1442, 1521, 1441, 1444, 1445, 1521, 1462, 1469, 1470, 1459, 1456, 1469, 1521, 1456, 1444, 1445, 1470, 1422, 1445, 1464, 1468, 1460, 1521, 1504, 3147, 3149, 3096, 3093, 3163, 3096, 3147, 3165, 3148, 3148, 3153, 3158, 3167, 3147, 3096, 3144, 3149, 3148, 3096, 3167, 3156, 3159, 3162, 3161, 3156, 3096, 3161, 3149, 3148, 3159, 3175, 3148, 3153, 3157, 3165, 3175, 3138, 3159, 3158, 3165, 3096, 3081, 1924, 1922, 2007, 2010, 1940, 2007, 1927, 1946, 2007, 1936, 1925, 1942, 1945, 1923, 2007, 2468, 2533, 2538, 2528, 2550, 2539, 2541, 2528, 2474, 2548, 2529, 2550, 2537, 2541, 2551, 2551, 2541, 2539, 2538, 2474, 2516, 2507, 2519, 2512, 2523, 2506, 2507, 2512, 2509, 2498, 2509, 2503, 2501, 2512, 2509, 2507, 2506, 2519};
        }

        RunnableC3164j() {
        }

        public static native LoginActivity hijklmnabcdefgvwxyzabcdefghijklmn(Object obj);

        public static native short[] hijklmnopqrstuvwxyzopqrstuabcdefgopqrstuvwxyz();

        @Override // java.lang.Runnable
        public native void run();
    }

    /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$k */
    class DialogInterfaceOnClickListenerC3165k implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f22805a;

        static {
            C0002c.classes3Init0(46);
        }

        DialogInterfaceOnClickListenerC3165k(String str) {
            this.f22805a = str;
        }

        public static native LoginActivity abcdefgabcdefghijklmnabcdefgabcdefg(Object obj);

        public static native ProgressBar abcdefgopqrstuabcdefgvwxyzopqrstuabcdefgabcdefg(Object obj);

        public static native String abcdefgopqrstuvwxyzabcdefgopqrstu(Object obj);

        public static native TextView abcdefgvwxyzopqrstuopqrstuvwxyzhijklmnopqrstu(Object obj);

        public static native int hijklmnvwxyzabcdefgabcdefgvwxyzopqrstuhijklmn(Object obj);

        public static native DialogInterfaceC0093b vwxyzabcdefgopqrstuopqrstuopqrstuopqrstu(Object obj);

        @Override // android.content.DialogInterface.OnClickListener
        public native void onClick(DialogInterface dialogInterface, int i6);
    }

    /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$l */
    class RunnableC3166l implements Runnable {
        static {
            C0002c.classes3Init0(45);
        }

        RunnableC3166l() {
        }

        public static native LoginActivity abcdefgopqrstuabcdefgopqrstuabcdefgopqrstuhijklmn(Object obj);

        @Override // java.lang.Runnable
        public native void run();
    }

    /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$m */
    class DialogInterfaceOnClickListenerC3167m implements DialogInterface.OnClickListener {
        static {
            C0002c.classes3Init0(44);
        }

        DialogInterfaceOnClickListenerC3167m() {
        }

        public static native LoginActivity abcdefgvwxyzabcdefgabcdefgopqrstuhijklmnabcdefg(Object obj);

        @Override // android.content.DialogInterface.OnClickListener
        public native void onClick(DialogInterface dialogInterface, int i6);
    }

    /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$n */
    class ViewOnClickListenerC3168n implements View.OnClickListener {
        static {
            C0002c.classes3Init0(43);
        }

        ViewOnClickListenerC3168n() {
        }

        @Override // android.view.View.OnClickListener
        public native void onClick(View view);
    }

    /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$o */
    class ViewOnClickListenerC3169o implements View.OnClickListener {
        static {
            C0002c.classes3Init0(42);
        }

        ViewOnClickListenerC3169o() {
        }

        @Override // android.view.View.OnClickListener
        public native void onClick(View view);
    }

    /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$p */
    class ViewOnClickListenerC3170p implements View.OnClickListener {

        /* JADX INFO: renamed from: short, reason: not valid java name */
        private static final short[] f29032short;

        static {
            C0002c.classes3Init0(41);
            f29032short = new short[]{2753, 1067, 1060, 1057, 1080, 1066, 1063, 1065, 1082, 1068};
        }

        ViewOnClickListenerC3170p() {
        }

        public static native EditText abcdefghijklmnabcdefgopqrstuvwxyzvwxyzopqrstu(Object obj);

        public static native short[] abcdefgvwxyzopqrstuhijklmnabcdefghijklmnabcdefg();

        public static native LoginActivity abcdefgvwxyzopqrstuhijklmnopqrstuabcdefghijklmn(Object obj);

        public static native ImageView hijklmnhijklmnopqrstuvwxyzhijklmn(Object obj);

        public static native EditText hijklmnvwxyzvwxyzabcdefgabcdefgopqrstuvwxyz(Object obj);

        public static native ImageButton vwxyzvwxyzhijklmnvwxyz(Object obj);

        @Override // android.view.View.OnClickListener
        public native void onClick(View view);
    }

    /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$q */
    class ViewOnClickListenerC3171q implements View.OnClickListener {
        static {
            C0002c.classes3Init0(40);
        }

        ViewOnClickListenerC3171q() {
        }

        public static native ImageView hijklmnopqrstuabcdefgvwxyzhijklmnopqrstu(Object obj);

        public static native LoginActivity hijklmnvwxyzabcdefgabcdefgabcdefgvwxyzvwxyz(Object obj);

        public static native EditText opqrstuabcdefgabcdefghijklmnhijklmnopqrstuopqrstu(Object obj);

        public static native ImageButton opqrstuabcdefgvwxyzabcdefghijklmnopqrstuopqrstu(Object obj);

        public static native EditText vwxyzvwxyzhijklmnvwxyzvwxyzvwxyz(Object obj);

        @Override // android.view.View.OnClickListener
        public native void onClick(View view);
    }

    /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$r */
    class C3172r implements TextWatcher {
        static {
            C0002c.classes3Init0(39);
        }

        C3172r() {
        }

        public static native LoginActivity abcdefghijklmnopqrstuhijklmnhijklmnvwxyzopqrstu(Object obj);

        public static native ImageButton hijklmnabcdefgvwxyzhijklmnopqrstuabcdefgabcdefg(Object obj);

        public static native ImageView hijklmnopqrstuhijklmnopqrstuabcdefgopqrstuabcdefg(Object obj);

        @Override // android.text.TextWatcher
        public native void afterTextChanged(Editable editable);

        @Override // android.text.TextWatcher
        public native void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8);

        @Override // android.text.TextWatcher
        public native void onTextChanged(CharSequence charSequence, int i6, int i7, int i8);
    }

    /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$s */
    class C3173s implements TextWatcher {
        static {
            C0002c.classes3Init0(38);
        }

        C3173s() {
        }

        public static native ImageButton abcdefgabcdefghijklmnabcdefgvwxyzabcdefg(Object obj);

        public static native ImageView abcdefghijklmnhijklmnopqrstuabcdefgvwxyz(Object obj);

        public static native LoginActivity opqrstuhijklmnvwxyzopqrstuhijklmnhijklmnopqrstu(Object obj);

        @Override // android.text.TextWatcher
        public native void afterTextChanged(Editable editable);

        @Override // android.text.TextWatcher
        public native void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8);

        @Override // android.text.TextWatcher
        public native void onTextChanged(CharSequence charSequence, int i6, int i7, int i8);
    }

    /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$t */
    class ViewOnClickListenerC3174t implements View.OnClickListener {

        /* JADX INFO: renamed from: short, reason: not valid java name */
        private static final short[] f29033short;

        /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$t$a */
        class a implements View.OnClickListener {

            /* JADX INFO: renamed from: short, reason: not valid java name */
            private static final short[] f29034short;

            /* JADX INFO: renamed from: a */
            final /* synthetic */ LinearLayout f22816a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ CheckBox f22817b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ CheckBox f22818c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ CheckBox f22819d;

            /* JADX INFO: renamed from: e */
            final /* synthetic */ LinearLayout f22820e;

            /* JADX INFO: renamed from: f */
            final /* synthetic */ LinearLayout f22821f;

            /* JADX INFO: renamed from: m */
            final /* synthetic */ BottomSheetDialog f22822m;

            static {
                C0002c.classes3Init0(82);
                f29034short = new short[]{2150, 2127, 2125, 2117, 2147, 2113, 2122, 2123};
            }

            a(LinearLayout linearLayout, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, LinearLayout linearLayout2, LinearLayout linearLayout3, BottomSheetDialog bottomSheetDialog) {
                this.f22816a = linearLayout;
                this.f22817b = checkBox;
                this.f22818c = checkBox2;
                this.f22819d = checkBox3;
                this.f22820e = linearLayout2;
                this.f22821f = linearLayout3;
                this.f22822m = bottomSheetDialog;
            }

            public static native CheckBox abcdefgabcdefgabcdefghijklmnvwxyzopqrstu(Object obj);

            public static native SharedPreferences.Editor abcdefghijklmnvwxyzabcdefghijklmnabcdefghijklmn(Object obj);

            public static native void hijklmnabcdefgopqrstuabcdefgabcdefgvwxyzvwxyz(Object obj, Object obj2, Object obj3);

            public static native LinearLayout hijklmnopqrstuhijklmnhijklmnhijklmnabcdefg(Object obj);

            public static native BottomSheetDialog hijklmnopqrstuvwxyzabcdefghijklmnhijklmnhijklmn(Object obj);

            public static native CheckBox hijklmnvwxyzhijklmnvwxyzabcdefgopqrstu(Object obj);

            public static native ViewOnClickListenerC3174t opqrstuhijklmnabcdefgabcdefghijklmn(Object obj);

            public static native LoginActivity opqrstuhijklmnopqrstuabcdefgopqrstuhijklmnvwxyz(Object obj);

            public static native LinearLayout opqrstuopqrstuabcdefgabcdefgopqrstuvwxyz(Object obj);

            public static native short[] vwxyzhijklmnhijklmnabcdefgabcdefgabcdefg();

            public static native CheckBox vwxyzopqrstuvwxyzopqrstuhijklmnopqrstu(Object obj);

            public static native LinearLayout vwxyzvwxyzhijklmnvwxyzvwxyz(Object obj);

            @Override // android.view.View.OnClickListener
            public native void onClick(View view);
        }

        static {
            C0002c.classes3Init0(36);
            f29033short = new short[]{2444, 2469, 2471, 2479, 2441, 2475, 2464, 2465};
        }

        ViewOnClickListenerC3174t() {
        }

        public static native int abcdefgabcdefgabcdefgabcdefghijklmnvwxyz(Object obj);

        public static native SharedPreferences abcdefgabcdefgabcdefghijklmnhijklmnhijklmnvwxyz(Object obj);

        public static native void abcdefghijklmnvwxyzvwxyzvwxyzabcdefgopqrstu(Object obj, Object obj2, Object obj3);

        public static native LoginActivity hijklmnabcdefgabcdefghijklmnvwxyzopqrstuopqrstu(Object obj);

        public static native short[] vwxyzhijklmnopqrstuhijklmnvwxyz();

        @Override // android.view.View.OnClickListener
        public native void onClick(View view);
    }

    /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$u */
    class ViewOnClickListenerC3175u implements View.OnClickListener {
        static {
            C0002c.classes3Init0(33);
        }

        ViewOnClickListenerC3175u() {
        }

        public static native LoginActivity abcdefgvwxyzopqrstuhijklmnhijklmnopqrstuhijklmn(Object obj);

        public static native void opqrstuhijklmnabcdefgvwxyzabcdefgabcdefg(Object obj);

        @Override // android.view.View.OnClickListener
        public native void onClick(View view);
    }

    /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$v */
    public class AsyncTaskC3176v extends AsyncTask {

        /* JADX INFO: renamed from: short, reason: not valid java name */
        private static final short[] f29035short;

        /* JADX INFO: renamed from: com.ninjakernel.cncarsgh.Activities.LoginActivity$v$a */
        class a implements Runnable {
            static {
                C0002c.classes3Init0(34);
            }

            a() {
            }

            public static native AsyncTaskC3176v abcdefgvwxyzopqrstuvwxyzabcdefghijklmnvwxyz(Object obj);

            public static native int hijklmnopqrstuabcdefghijklmnopqrstuabcdefgvwxyz(Object obj);

            public static native LoginActivity hijklmnopqrstuopqrstuabcdefghijklmnvwxyzhijklmn(Object obj);

            public static native DialogInterfaceC0093b hijklmnvwxyzabcdefghijklmnvwxyzvwxyzhijklmn(Object obj);

            @Override // java.lang.Runnable
            public native void run();
        }

        static {
            C0002c.classes3Init0(31);
            f29035short = new short[]{664, 647, 714, 711, 664, 652, 714, 709, 665, 670, 645, 664, 651, 653, 655, 709, 655, 647, 671, 646, 651, 670, 655, 654, 709, 730, 709, 686, 645, 669, 644, 646, 645, 651, 654, 709, 676, 643, 644, 640, 651, 673, 655, 664, 644, 655, 646, 708, 651, 666, 641, 2649, 2615, 2576, 2583, 2579, 2584, 2610, 2588, 2571, 2583, 2588, 2581, 2647, 2584, 2569, 2578, 2176, 2215, 2208, 2212, 2223, 2181, 2219, 2236, 2208, 2219, 2210, 2272, 2223, 2238, 2213, 2490, 2481, 2473, 2480, 2482, 2481, 2495, 2490, 2271, 2244, 2249, 2264, 2254, 2274, 2254, 2258, 2274, 2267, 2268, 2255, 531, 520, 531, 518, 523, 568, 532, 526, 541, 514, 3076, 3075, 3094, 3075, 3074, 3076, 1417, 1434, 1482, 1479, 1432, 1420, 1482, 1485, 1477, 1433, 1438, 1413, 1432, 1419, 1421, 1423, 1477, 1423, 1415, 1439, 1414, 1419, 1438, 1423, 1422, 1477, 1498, 1477, 1454, 1413, 1437, 1412, 1414, 1413, 1419, 1422, 1477, 1444, 1411, 1412, 1408, 1419, 1441, 1423, 1432, 1412, 1423, 1414, 1476, 1419, 1434, 1409, 1485, 1482, 1477, 1422, 1419, 1438, 1419, 1477, 1414, 1413, 1417, 1419, 1414, 1477, 1438, 1415, 1434, 1477, 2435, 2462, 2515, 2458, 2461, 2432, 2439, 2450, 2463, 2463, 2515, 2526, 2433, 2515, 2524, 2455, 2450, 2439, 2450, 2524, 2463, 2460, 2448, 2450, 2463, 2524, 2439, 2462, 2435, 2524, 2493, 2458, 2461, 2457, 2450, 2488, 2454, 2433, 2461, 2454, 2463, 2525, 2450, 2435, 2456, 1626};
        }

        public AsyncTaskC3176v() {
        }

        public static native void abcdefgvwxyzhijklmnopqrstuvwxyzopqrstu(Object obj, Object obj2);

        public static native void hijklmnhijklmnabcdefgopqrstuhijklmnvwxyzvwxyz(Object obj, Object obj2);

        public static native void hijklmnopqrstuvwxyzabcdefghijklmnopqrstuabcdefg(Object obj, Object obj2);

        public static native String hijklmnvwxyzabcdefgvwxyzhijklmnopqrstuabcdefg(Object obj, Object obj2);

        public static native int hijklmnvwxyzhijklmnabcdefgopqrstuopqrstuhijklmn(Object obj);

        public static native DialogInterfaceC0093b hijklmnvwxyzvwxyzhijklmnabcdefgopqrstuabcdefg(Object obj);

        public static native ProgressBar opqrstuabcdefgabcdefgopqrstuvwxyzhijklmnabcdefg(Object obj);

        public static native TextView opqrstuabcdefgvwxyzvwxyzhijklmnhijklmnabcdefg(Object obj);

        public static native short[] opqrstuvwxyzvwxyzopqrstuopqrstuhijklmn();

        public static native LoginActivity vwxyzvwxyzhijklmnabcdefghijklmnabcdefg(Object obj);

        /* JADX INFO: renamed from: a */
        protected native String m25616a(String... strArr);

        /* JADX INFO: renamed from: b */
        protected native void m25617b(String str);

        /* JADX INFO: renamed from: c */
        protected native void m25618c(String... strArr);

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
            return hijklmnvwxyzabcdefgvwxyzhijklmnopqrstuabcdefg(this, (String[]) objArr);
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
            abcdefgvwxyzhijklmnopqrstuvwxyzopqrstu(this, (String) obj);
        }

        @Override // android.os.AsyncTask
        protected native void onPreExecute();

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ void onProgressUpdate(Object[] objArr) {
            hijklmnopqrstuvwxyzabcdefghijklmnopqrstuabcdefg(this, (String[]) objArr);
        }
    }

    static {
        C0002c.classes3Init0(0);
        f29016short = new short[]{2188, 2179, 2198, 2187, 2196, 2183, 2255, 2190, 2187, 2176, 658, 660, 642, 661, 696, 649, 646, 650, 642, 1711, 1705, 1727, 1704, 1669, 1706, 1723, 1705, 1705, 384, 404, 387, 387, 2846, 2864, 2869, 2862, 2866, 2859, 2861, 2928, 2877, 2865, 2867, 763, 725, 722, 725, 721, 730, 720, 734, 713, 725, 734, 727, 661, 728, 724, 726, 994, 994, 937, 971, 971, 937, 1023, 1023, 934, 974, 974, 956, 1003, 1003, 956, 1013, 1013, 3324, 3278, 3284, 3292, 3218, 3321, 3272, 3295, 3292, 3284, 2617, 2590, 2585, 2589, 2582, 2620, 2578, 2565, 2585, 2578, 2587, 768, 819, 804, 805, 831, 825, 824, 1449, 1415, 1424, 1420, 1415, 1422, 1774, 1801, 1822, 1801, 428, 432, 432, 436, 439, 510, 491, 491, 435, 435, 435, 490, 418, 429, 438, 417, 489, 429, 426, 418, 427, 432, 417, 423, 428, 490, 427, 426, 424, 429, 426, 417, 491, 426, 429, 426, 430, 421, 431, 417, 438, 426, 417, 424, 434, 502, 1509, 1475, 1493, 1474, 1437, 1489, 1495, 1493, 1502, 1476, 2662, 2665, 2674, 2661, 2658, 2657, 2675, 2648, 2676, 2677, 2671, 2686, 2677, 2671, 2614, 2639, 2658, 2667, 2686, 1211, 1194, 1194, 1206, 1203, 1209, 1211, 1198, 1203, 1205, 1204, 1269, 1186, 1271, 1197, 1197, 1197, 1271, 1212, 1205, 1192, 1207, 1271, 1199, 1192, 1206, 1215, 1204, 1209, 1205, 1214, 1215, 1214, 1693, 1713, 1712, 1712, 1723, 1725, 1706, 1719, 1713, 1712, 1776, 1790, 1790, 1771, 1718, 1786, 1783, 1778, 1773, 1790, 711, 720, 711, 1481, 1493, 1493, 1489, 1490, 1435, 1422, 1422, 1494, 1494, 1494, 1423, 1479, 1480, 1491, 1476, 1420, 1480, 1487, 1479, 1486, 1493, 1476, 1474, 1481, 1423, 1486, 1487, 1485, 1480, 1487, 1476, 1422, 1487, 1480, 1487, 1483, 1472, 1482, 1476, 1491, 1487, 1476, 1485, 844, 874, 892, 875, 820, 888, 894, 892, 887, 877, 3184, 3199, 3172, 3187, 3188, 3191, 3173, 2201, 2229, 2228, 2222, 2239, 2228, 2222, 2295, 2190, 2211, 2218, 2239, 1511, 1526, 1526, 1514, 1519, 1509, 1511, 1522, 1519, 1513, 1512, 1449, 1534, 1451, 1521, 1521, 1521, 1451, 1504, 1513, 1524, 1515, 1451, 1523, 1524, 1514, 1507, 1512, 1509, 1513, 1506, 1507, 1506, 2129, 2173, 2172, 2172, 2167, 2161, 2150, 2171, 2173, 2172, 1108, 1114, 1114, 1103, 1042, 1118, 1107, 1110, 1097, 1114, 2200, 2206, 2193, 2204, 2183, 2261, 2264, 2181, 2261, 2266, 2193, 2196, 2177, 2196, 2266, 2201, 2202, 2198, 2196, 2201, 2266, 2177, 2200, 2181, 2462, 2456, 2455, 2458, 2433, 2515, 2524, 2432, 2439, 2460, 2433, 2450, 2452, 2454, 2524, 2454, 2462, 2438, 2463, 2450, 2439, 2454, 2455, 2524, 2499, 2524, 2487, 2460, 2436, 2461, 2463, 2460, 2450, 2455, 1735, 1729, 1742, 1731, 1752, 1674, 1669, 1753, 1758, 1733, 1752, 1739, 1741, 1743, 1669, 1743, 1735, 1759, 1734, 1739, 1758, 1743, 1742, 1669, 1690, 1669, 1771, 1732, 1742, 1752, 1733, 1731, 1742, 1669, 1733, 1736, 1736, 1450, 1411, 1409, 1417, 1455, 1421, 1414, 1415, 3020, 3031, 3032, 3028, 3036, 2969, 2964, 3019, 2969, 3013, 2969, 3034, 3020, 3021, 2969, 2964, 3037, 2969, 2974, 2964, 2974, 2969, 2964, 3039, 2952, 2462, 2540, 3318, 3321, 3315, 3301, 3320, 3326, 3315, 3257, 3303, 3314, 3301, 3322, 3326, 3300, 3300, 3326, 3320, 3321, 3257, 3271, 3288, 3268, 3267, 3272, 3289, 3288, 3267, 3294, 3281, 3294, 3284, 3286, 3267, 3294, 3288, 3289, 3268, 1966, 1960, 2265, 2269, 543, 530, 541, 532, 518, 530, 532, 534, 556, 512, 534, 543, 534, 528, 519, 636, 543, 610, 618, 627, 529, 626, 16915, 27065, 666, 665, 667, 667, 736, 738, 739, 2483, 2331, 2453, 2444, 2304, 2434, 1786, 1781, 1791, 1769, 1780, 1778, 1791, 1717, 1771, 1790, 1769, 1782, 1778, 1768, 1768, 1778, 1780, 1781, 1717, 1740, 1737, 1746, 1743, 1758, 1732, 1758, 1731, 1743, 1758, 1737, 1749, 1754, 1751, 1732, 1736, 1743, 1748, 1737, 1754, 1756, 1758, 1491, 1524, 1523, 1527, 1532, 1494, 1528, 1519, 1523, 1528, 1521, 1299, 1301, 1283, 1300, 1301, 1082, 1053, 1050, 1054, 1045, 1087, 1041, 1030, 1050, 1041, 1048, 853, 851, 837, 850, 851, 1904, 1886, 1883, 1856, 1884, 1861, 1859, 2748, 2728, 2751, 2751, 882, 849, 857, 855, 848, 2066, 2057, 2061, 2051, 2056, 2188, 2203, 2188, 2203, 2188, 2203, 2210, 2191, 1134, 1097, 1102, 1098, 1089, 1131, 1093, 1106, 1102, 1093, 1100, 2121, 2170, 2147, 2124, 2135, 2172, 2148, 2173, 2175, 2172, 2162, 2167, 738, 709, 706, 710, 717, 743, 713, 734, 706, 713, 704, 1527, 1521, 1511, 1520, 1521, 581, 596, 588, 633, 602, 596, 593, 627, 2947, 2949, 2946, 2962, 3287, 3270, 3294, 3307, 3272, 3270, 3267, 3298, 1515, 1517, 1531, 1516, 1517, 1990, 2017, 2022, 2018, 2025, 1987, 2029, 2042, 2022, 2029, 2020, 2875, 2837, 2818, 2846, 2837, 2844, 2863, 2854, 2837, 2818, 2819, 2841, 2847, 2846, 488, 455, 461, 475, 454, 448, 461, 502, 511, 460, 475, 474, 448, 454, 455, 972, 989, 965, 1008, 979, 989, 984, 1006, 2889, 2895, 2888, 2904, 1513, 1518, 1531, 1518, 1513, 1161, 1156, 1163, 1154, 1168, 1156, 1154, 1152, 1210, 1174, 1152, 1161, 1152, 1158, 1169, 4030, 4061, 4000, 4008, 4017, 4051, 4016, 2957, 2974, 18238, 27796, 2385, 2371, 751, 748, 750, 750, 661, 663, 662, 1362, 1365, 1366, 1534, 1392, 1385, 1509, 1383, 674, 676, 3066, 3057, 1166, 1161, 1180, 1161, 1166, 590, 579, 588, 581, 599, 579, 581, 583, 637, 593, 583, 590, 583, 577, 598, 3479, 3572, 3465, 3457, 3480, 3578, 3481, 307, 312, 1726, 1709, 17048, 26930, 2619, 2601, 3419, 3416, 3418, 3418, 3361, 3363, 3362, 1440, 1447, 3301, 3149, 3267, 3290, 3158, 3284, 535, 529, 918, 909, 905, 903, 908, 2989, 3000, 3002, 2989, 3001, 3000, 3002, 2989, 3001, 3000, 1503, 1435, 1458, 1496, 1446, 1436, 1454, 1503, 1453, 1448, 1441, 1503, 1471, 1465, 1497, 1445, 1440, 1447, 1425, 1440, 1411, 1432, 1438, 1432, 1464, 1425, 1408, 1494, 2486, 2477, 2466, 2478, 2470, 2531, 2542, 2481, 3162, 2424, 2356, 2343, 2360, 2403, 2401, 2424, 2342, 2337, 2356, 2363, 2353, 2356, 2343, 2353, 1964, 2016, 2035, 2028, 1975, 1973, 1964, 2033, 2029, 2036, 2034, 897, 903, 913, 902, 939, 922, 917, 921, 913, 443, 445, 427, 444, 401, 446, 431, 445, 445, 2459, 2442, 2440, 
        2432, 2442, 2444, 2446, 2513, 2156, 2147, 2153, 2175, 2146, 2148, 2153, 2083, 2174, 2152, 2169, 2169, 2148, 2147, 2154, 2174, 2083, 2112, 2124, 2115, 2124, 2122, 2120, 2130, 2124, 2141, 2141, 2130, 2124, 2113, 2113, 2130, 2123, 2116, 2113, 2120, 2142, 2130, 2124, 2126, 2126, 2120, 2142, 2142, 2130, 2141, 2120, 2143, 2112, 2116, 2142, 2142, 2116, 2114, 2115, 1270, 1257, 1265, 1251, 1268, 3101, 3090, 3096, 3086, 3091, 3093, 3096, 3154, 3087, 3097, 3080, 3080, 3093, 3090, 3099, 3087, 3154, 3118, 3129, 3117, 3113, 3129, 3119, 3112, 3107, 3125, 3131, 3122, 3123, 3118, 3129, 3107, 3134, 3133, 3112, 3112, 3129, 3118, 3109, 3107, 3123, 3116, 3112, 3125, 3121, 3125, 3110, 3133, 3112, 3125, 3123, 3122, 3119, 1216, 1231, 1221, 1235, 1230, 1224, 1221, 1167, 1234, 1220, 1237, 1237, 1224, 1231, 1222, 1234, 1167, 1216, 1218, 1237, 1224, 1230, 1231, 1167, 1260, 1248, 1263, 1248, 1254, 1252, 1278, 1262, 1271, 1252, 1267, 1261, 1248, 1272, 1278, 1265, 1252, 1267, 1260, 1256, 1266, 1266, 1256, 1262, 1263, 2350, 2311, 2309, 2317, 2347, 2313, 2306, 2307, 2227, 2228, 2209, 2228, 2227, 2290, 2303, 2288, 2297, 2283, 2303, 2297, 2299, 2241, 2285, 2299, 2290, 2299, 2301, 2282, 3611, 3704, 3589, 3597, 3604, 3702, 3605, 1379, 1392, 19478, 26556, 1507, 1521, 1834, 1833, 1835, 1835, 1872, 1874, 1875, 1435, 1436, 2953, 2849, 2991, 2998, 2874, 3000, 633, 639, 1189, 1198};
        hijklmnabcdefghijklmnabcdefghijklmn.hijklmnopqrstuopqrstuhijklmn(abcdefgopqrstuhijklmnopqrstuopqrstuopqrstu.hijklmnopqrstuvwxyzopqrstuvwxyzvwxyzopqrstu(abcdefghijklmnopqrstuhijklmnopqrstuopqrstuopqrstu(), 0, 10, 2274));
        f22738s0 = null;
        f22739t0 = 0L;
        f22740u0 = false;
        f22741v0 = abcdefgopqrstuopqrstuabcdefghijklmnvwxyzvwxyz.opqrstuopqrstuhijklmnhijklmnopqrstuopqrstu();
    }

    public LoginActivity() {
        Boolean boolHijklmnabcdefgvwxyzopqrstuvwxyzvwxyzvwxyz = opqrstuhijklmnabcdefgvwxyzopqrstuabcdefg.hijklmnabcdefgvwxyzopqrstuvwxyzvwxyzvwxyz();
        this.f22752T = boolHijklmnabcdefgvwxyzopqrstuvwxyzvwxyzvwxyz;
        this.f22753U = boolHijklmnabcdefgvwxyzopqrstuvwxyzvwxyzvwxyz;
        this.f22770l0 = true;
        this.f22773o0 = 0L;
        String strOpqrstuopqrstuhijklmnhijklmnopqrstuopqrstu = abcdefgopqrstuopqrstuabcdefghijklmnvwxyzvwxyz.opqrstuopqrstuhijklmnhijklmnopqrstuopqrstu();
        this.f22774p0 = strOpqrstuopqrstuhijklmnhijklmnopqrstuopqrstu;
        this.f22775q0 = strOpqrstuopqrstuhijklmnhijklmnopqrstuopqrstu;
        this.f22776r0 = false;
    }

    /* JADX INFO: renamed from: A */
    public static native boolean m25564A();

    /* JADX INFO: renamed from: B0 */
    private native void m25565B0(String str);

    /* JADX INFO: renamed from: D0 */
    private native void m25566D0();

    /* JADX INFO: renamed from: E0 */
    private native void m25567E0();

    /* JADX INFO: renamed from: F0 */
    private native void m25568F0();

    /* JADX INFO: renamed from: R */
    public static native boolean m25579R(boolean z5);

    /* JADX INFO: renamed from: R0 */
    public static native String m25580R0(String str);

    /* JADX INFO: renamed from: S0 */
    private native boolean m25581S0();

    /* JADX INFO: renamed from: V */
    public static native boolean m25582V(String str, boolean z5);

    /* JADX INFO: renamed from: V0 */
    public static native String m25583V0(String str, Context context);

    /* JADX INFO: renamed from: W0 */
    public static native String m25584W0();

    /* JADX INFO: renamed from: X0 */
    private native void m25585X0();

    /* JADX INFO: renamed from: Y0 */
    private native void m25586Y0();

    /* JADX INFO: renamed from: Z0 */
    private native void m25587Z0();

    /* JADX INFO: renamed from: a1 */
    public static native boolean m25588a1(String str, int i6, int i7);

    public static native String abcdefgabcdefgopqrstuabcdefghijklmnhijklmnopqrstu(Object obj);

    public static native Date abcdefgabcdefgopqrstuhijklmnabcdefgabcdefgabcdefg(Object obj);

    public static native Boolean abcdefgabcdefgopqrstuopqrstuabcdefgopqrstuopqrstu(Object obj);

    public static native TextView abcdefgabcdefgopqrstuopqrstuhijklmnvwxyzopqrstu(Object obj);

    public static native ImageView abcdefghijklmnabcdefgopqrstuhijklmnopqrstu(Object obj);

    public static native short[] abcdefghijklmnopqrstuhijklmnopqrstuopqrstuopqrstu();

    public static native Button abcdefgopqrstuabcdefgabcdefghijklmnvwxyzabcdefg(Object obj);

    public static native void abcdefgopqrstuabcdefgvwxyzhijklmnhijklmn(Object obj);

    public static native void abcdefgvwxyzabcdefgabcdefgvwxyzopqrstuhijklmn(Object obj, Object obj2);

    public static native EditText abcdefgvwxyzabcdefghijklmnvwxyzhijklmnopqrstu(Object obj);

    public static native void abcdefgvwxyzopqrstuvwxyzabcdefgabcdefgvwxyz(Object obj);

    /* JADX INFO: renamed from: b1 */
    private native void m25589b1();

    /* JADX INFO: renamed from: c1 */
    private native void m25590c1();

    /* JADX INFO: renamed from: e1 */
    private native void m25591e1(CheckBox checkBox, CheckBox... checkBoxArr);

    /* JADX INFO: renamed from: f1 */
    public static native void m25592f1(String str, Boolean bool, Context context);

    /* JADX INFO: renamed from: g1 */
    public static native void m25593g1(String str, String str2, Context context);

    public static native void hijklmnabcdefgabcdefgvwxyzvwxyzhijklmnvwxyz(Object obj, Object obj2);

    public static native TextView hijklmnabcdefghijklmnabcdefgvwxyzvwxyzhijklmn(Object obj);

    public static native String hijklmnhijklmnabcdefgabcdefghijklmnvwxyzopqrstu(Object obj);

    public static native String hijklmnhijklmnabcdefghijklmnopqrstuopqrstuabcdefg(Object obj);

    public static native void hijklmnhijklmnhijklmnhijklmnopqrstuhijklmnabcdefg(Object obj);

    public static native ImageButton hijklmnhijklmnvwxyzabcdefgopqrstuabcdefg(Object obj);

    public static native void hijklmnopqrstuabcdefghijklmnvwxyzvwxyz(Object obj, Object obj2, Object obj3);

    public static native void hijklmnopqrstuhijklmnhijklmnhijklmnabcdefgabcdefg(Object obj);

    public static native EditText hijklmnvwxyzabcdefgabcdefghijklmnhijklmnhijklmn(Object obj);

    public static native ImageView hijklmnvwxyzhijklmnhijklmnabcdefghijklmnopqrstu(Object obj);

    public static native boolean hijklmnvwxyzhijklmnhijklmnopqrstuabcdefg(Object obj);

    public static native void hijklmnvwxyzopqrstuabcdefgabcdefghijklmnhijklmn(Object obj);

    public static native SharedPreferences hijklmnvwxyzopqrstuabcdefghijklmnhijklmnabcdefg(Object obj);

    public static native void hijklmnvwxyzopqrstuopqrstuabcdefgabcdefgvwxyz(Object obj);

    public static native String hijklmnvwxyzopqrstuvwxyz(Object obj);

    public static native int hijklmnvwxyzvwxyzhijklmnhijklmnabcdefgopqrstu(Object obj);

    public static native DialogInterfaceC0093b hijklmnvwxyzvwxyzhijklmnvwxyzhijklmn(Object obj);

    /* JADX INFO: renamed from: i1 */
    private native void m25594i1(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11);

    /* JADX INFO: renamed from: k1 */
    private native void m25595k1();

    /* JADX INFO: renamed from: l1 */
    private native void m25596l1(Snackbar snackbar);

    public static native void opqrstuabcdefgabcdefgopqrstuabcdefgopqrstuopqrstu(Object obj);

    public static native void opqrstuabcdefgopqrstuabcdefgopqrstuvwxyz(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12);

    public static native boolean opqrstuhijklmnabcdefgabcdefgvwxyzopqrstuvwxyz(Object obj);

    public static native TextView opqrstuhijklmnabcdefghijklmnhijklmnhijklmnvwxyz(Object obj);

    public static native void opqrstuhijklmnabcdefgvwxyzabcdefgvwxyzhijklmn(Object obj);

    public static native void opqrstuopqrstuvwxyz(Object obj);

    public static native ImageButton opqrstuopqrstuvwxyzabcdefghijklmn(Object obj);

    public static native String vwxyzabcdefghijklmnabcdefgvwxyzopqrstu(Object obj);

    public static native ProgressBar vwxyzopqrstuopqrstuopqrstuhijklmnvwxyz(Object obj);

    /* JADX INFO: renamed from: A0 */
    public native void m25597A0();

    /* JADX INFO: renamed from: C0 */
    public native void m25598C0();

    /* JADX INFO: renamed from: Q0 */
    public native void m25599Q0();

    /* JADX INFO: renamed from: T0 */
    public native void m25600T0();

    /* JADX INFO: renamed from: U0 */
    public native void m25601U0();

    /* JADX INFO: renamed from: d1 */
    public native void m25602d1();

    /* JADX INFO: renamed from: h1 */
    public native void m25603h1();

    /* JADX INFO: renamed from: j1 */
    public native void m25604j1();

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public native void onBackPressed();

    @Override // androidx.appcompat.app.AbstractActivityC0094c, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public native void onConfigurationChanged(Configuration configuration);

    @Override // androidx.fragment.app.AbstractActivityC0615j, androidx.activity.ComponentActivity, androidx.core.app.AbstractActivityC0283h, android.app.Activity
    protected native void onCreate(Bundle bundle);

    @Override // androidx.appcompat.app.AbstractActivityC0094c, androidx.fragment.app.AbstractActivityC0615j, android.app.Activity
    protected native void onStart();
}
