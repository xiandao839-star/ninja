package com.ninjakernel.view;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.VectorDrawable;
import android.media.MediaPlayer;
import android.os.Process;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import androidx.vectordrawable.graphics.drawable.C0830g;
import com.android.cncarsgh.R;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.ninjakernel.cncarsgh.Other.Startup;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.function.ToIntFunction;
import p038f.AbstractC3484a;
import p114p3.AbstractC3911f;

/* JADX INFO: loaded from: classes3.dex */
public class ESPView extends View implements Runnable {

    /* JADX INFO: renamed from: A0 */
    private static int f24003A0 = 1;

    /* JADX INFO: renamed from: B0 */
    private static int f24004B0 = 1;

    /* JADX INFO: renamed from: C0 */
    public static int f24005C0 = 3;

    /* JADX INFO: renamed from: D0 */
    private static int f24006D0 = 0;

    /* JADX INFO: renamed from: E0 */
    private static int f24007E0 = 0;

    /* JADX INFO: renamed from: F0 */
    public static int f24008F0 = 50;

    /* JADX INFO: renamed from: G0 */
    public static int f24009G0 = 50;

    /* JADX INFO: renamed from: H0 */
    public static float f24010H0 = 10.0f;

    /* JADX INFO: renamed from: I0 */
    public static float f24011I0 = 10.0f;

    /* JADX INFO: renamed from: J0 */
    public static float f24012J0 = 10.0f;

    /* JADX INFO: renamed from: M0 */
    public static MediaPlayer f24015M0 = null;

    /* JADX INFO: renamed from: V0 */
    static Paint f24024V0 = null;

    /* JADX INFO: renamed from: W0 */
    static Paint f24025W0 = null;

    /* JADX INFO: renamed from: X0 */
    static Bitmap f24026X0 = null;

    /* JADX INFO: renamed from: Y0 */
    static Bitmap f24027Y0 = null;

    /* JADX INFO: renamed from: u0 */
    static Paint f24030u0 = null;

    /* JADX INFO: renamed from: v0 */
    static Paint f24031v0 = null;

    /* JADX INFO: renamed from: w0 */
    static long f24032w0 = 16;

    /* JADX INFO: renamed from: y0 */
    private static boolean f24034y0 = false;

    /* JADX INFO: renamed from: z0 */
    private static int f24035z0 = 2;

    /* JADX INFO: renamed from: A */
    private long f24036A;

    /* JADX INFO: renamed from: B */
    Paint f24037B;

    /* JADX INFO: renamed from: C */
    Paint f24038C;

    /* JADX INFO: renamed from: D */
    Paint f24039D;

    /* JADX INFO: renamed from: E */
    int f24040E;

    /* JADX INFO: renamed from: F */
    private boolean f24041F;

    /* JADX INFO: renamed from: G */
    private long f24042G;

    /* JADX INFO: renamed from: H */
    TypedArray[] f24043H;

    /* JADX INFO: renamed from: I */
    Paint f24044I;

    /* JADX INFO: renamed from: J */
    Paint f24045J;

    /* JADX INFO: renamed from: K */
    Paint f24046K;

    /* JADX INFO: renamed from: L */
    Paint f24047L;

    /* JADX INFO: renamed from: M */
    Paint f24048M;

    /* JADX INFO: renamed from: N */
    int f24049N;

    /* JADX INFO: renamed from: O */
    int f24050O;

    /* JADX INFO: renamed from: P */
    boolean f24051P;

    /* JADX INFO: renamed from: Q */
    SharedPreferences f24052Q;

    /* JADX INFO: renamed from: R */
    SharedPreferences.Editor f24053R;

    /* JADX INFO: renamed from: S */
    private final SparseArray f24054S;

    /* JADX INFO: renamed from: T */
    private Rect f24055T;

    /* JADX INFO: renamed from: U */
    private GradientDrawable f24056U;

    /* JADX INFO: renamed from: V */
    private int[] f24057V;

    /* JADX INFO: renamed from: W */
    SharedPreferences f24058W;

    /* JADX INFO: renamed from: a */
    Paint f24059a;

    /* JADX INFO: renamed from: a0 */
    SharedPreferences.Editor f24060a0;

    /* JADX INFO: renamed from: b */
    Paint f24061b;

    /* JADX INFO: renamed from: b0 */
    String f24062b0;

    /* JADX INFO: renamed from: c */
    Paint f24063c;

    /* JADX INFO: renamed from: c0 */
    String f24064c0;

    /* JADX INFO: renamed from: d */
    Paint f24065d;

    /* JADX INFO: renamed from: d0 */
    String f24066d0;

    /* JADX INFO: renamed from: e */
    Paint f24067e;

    /* JADX INFO: renamed from: e0 */
    String f24068e0;

    /* JADX INFO: renamed from: f */
    Paint f24069f;

    /* JADX INFO: renamed from: f0 */
    String f24070f0;

    /* JADX INFO: renamed from: g0 */
    String f24071g0;

    /* JADX INFO: renamed from: h0 */
    String f24072h0;

    /* JADX INFO: renamed from: i0 */
    String f24073i0;

    /* JADX INFO: renamed from: j0 */
    String f24074j0;

    /* JADX INFO: renamed from: k0 */
    String f24075k0;

    /* JADX INFO: renamed from: l0 */
    String f24076l0;

    /* JADX INFO: renamed from: m */
    Paint f24077m;

    /* JADX INFO: renamed from: m0 */
    String f24078m0;

    /* JADX INFO: renamed from: n */
    Paint f24079n;

    /* JADX INFO: renamed from: n0 */
    String f24080n0;

    /* JADX INFO: renamed from: o */
    Paint f24081o;

    /* JADX INFO: renamed from: o0 */
    String f24082o0;

    /* JADX INFO: renamed from: p */
    Paint f24083p;

    /* JADX INFO: renamed from: p0 */
    String f24084p0;

    /* JADX INFO: renamed from: q */
    Paint f24085q;

    /* JADX INFO: renamed from: q0 */
    String f24086q0;

    /* JADX INFO: renamed from: r */
    Paint f24087r;

    /* JADX INFO: renamed from: r0 */
    private int f24088r0;

    /* JADX INFO: renamed from: s */
    Paint f24089s;

    /* JADX INFO: renamed from: s0 */
    private long f24090s0;

    /* JADX INFO: renamed from: t */
    Paint f24091t;

    /* JADX INFO: renamed from: t0 */
    private int f24092t0;

    /* JADX INFO: renamed from: u */
    Paint f24093u;

    /* JADX INFO: renamed from: v */
    Paint f24094v;

    /* JADX INFO: renamed from: w */
    Thread f24095w;

    /* JADX INFO: renamed from: x */
    int f24096x;

    /* JADX INFO: renamed from: y */
    private int f24097y;

    /* JADX INFO: renamed from: z */
    private int f24098z;

    /* JADX INFO: renamed from: x0 */
    private static int[] f24033x0 = new int[200];

    /* JADX INFO: renamed from: K0 */
    private static int[] f24013K0 = {R.drawable.aug, R.drawable.mg3, R.drawable.m762, R.drawable.scar, R.drawable.m416, R.drawable.m16a4, R.drawable.mk47, R.drawable.g36c, R.drawable.qbz, R.drawable.akm, R.drawable.groza, R.drawable.bizon, R.drawable.tommy, R.drawable.mp5k, R.drawable.ump, R.drawable.vector, R.drawable.uzi, R.drawable.dp28, R.drawable.m249, R.drawable.p90, R.drawable.famas, R.drawable.amr, R.drawable.mk12, R.drawable.awm, R.drawable.qbu, R.drawable.slr, R.drawable.sks, R.drawable.mini14, R.drawable.m24, R.drawable.kar98k, R.drawable.vss, R.drawable.win94, R.drawable.mk14, R.drawable.s12k, R.drawable.dbs, R.drawable.s686, R.drawable.s1897, R.drawable.sickle, R.drawable.machete, R.drawable.crowbar, R.drawable.crossbow, R.drawable.pan, R.drawable.m1014, R.drawable.sawed, R.drawable.r1895, R.drawable.skorpion, R.drawable.p92, R.drawable.p18c, R.drawable.r45, R.drawable.p1911, R.drawable.deserteagle, R.drawable.mosin, R.drawable.frag, R.drawable.smoke, R.drawable.molotov, R.drawable.ace32, R.drawable.honeybadger, R.drawable.asm, R.drawable.mortar, R.drawable.js9, R.drawable.dsr, R.drawable.dualmp7, R.drawable.m1garand, R.drawable.ns2000, R.drawable.sticky, R.drawable.tacticalcrossbow, R.drawable.huntingbow};

    /* JADX INFO: renamed from: L0 */
    public static Bitmap[] f24014L0 = new Bitmap[67];

    /* JADX INFO: renamed from: N0 */
    public static Bitmap[] f24016N0 = new Bitmap[143];

    /* JADX INFO: renamed from: O0 */
    public static Bitmap[] f24017O0 = new Bitmap[28];

    /* JADX INFO: renamed from: P0 */
    public static boolean f24018P0 = false;

    /* JADX INFO: renamed from: Q0 */
    public static boolean f24019Q0 = false;

    /* JADX INFO: renamed from: R0 */
    public static boolean f24020R0 = false;

    /* JADX INFO: renamed from: S0 */
    public static boolean f24021S0 = false;

    /* JADX INFO: renamed from: T0 */
    public static boolean f24022T0 = false;

    /* JADX INFO: renamed from: U0 */
    public static boolean f24023U0 = false;

    /* JADX INFO: renamed from: Z0 */
    private static int f24028Z0 = R.drawable.bg_grenade_warning;

    /* JADX INFO: renamed from: a1 */
    private static int f24029a1 = R.drawable.bg_grenade_warning;

    /* JADX INFO: renamed from: com.ninjakernel.view.ESPView$a */
    class RunnableC3390a implements Runnable {
        RunnableC3390a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ESPView.scaleimages(ESPView.this.f24058W.getInt("scaling", 0) / 5, ESPView.this.f24058W.getInt("itemssize", 50) / 2, ESPView.this.f24058W.getInt("vehiclessize", 50) / 2, ESPView.this.getContext());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESPView$b */
    private static final class C3391b {

        /* JADX INFO: renamed from: a */
        final String f24100a;

        /* JADX INFO: renamed from: b */
        final int f24101b;

        C3391b(String str, int i6) {
            this.f24100a = str;
            this.f24101b = i6;
        }
    }

    public ESPView(Context context) {
        super(context, null, 0);
        this.f24096x = 60;
        this.f24097y = 0;
        this.f24098z = 0;
        this.f24036A = 0L;
        this.f24040E = 999;
        this.f24041F = false;
        this.f24042G = 0L;
        this.f24043H = new TypedArray[8];
        this.f24049N = 999;
        this.f24050O = 999;
        this.f24051P = false;
        this.f24054S = new SparseArray(200);
        this.f24057V = new int[]{0, -16711936, 0};
        this.f24088r0 = 0;
        this.f24090s0 = 0L;
        this.f24092t0 = 0;
        String string = getContext().getSharedPreferences("stats", 0).getString("language_select", Locale.getDefault().getDisplayLanguage());
        if (string.contains("العربية")) {
            this.f24051P = true;
            AbstractC3911f.m28099d(getContext(), "ar");
        } else if (string.contains("中文")) {
            AbstractC3911f.m28099d(getContext(), "zh");
        } else if (string.contains("русский")) {
            AbstractC3911f.m28099d(getContext(), "ru");
        } else if (string.contains("Türkçe")) {
            AbstractC3911f.m28099d(getContext(), "tr");
        } else {
            AbstractC3911f.m28099d(getContext(), "en");
        }
        InitializePaints();
        setFocusableInTouchMode(false);
        setBackgroundColor(0);
        Thread thread = new Thread(this);
        this.f24095w = thread;
        thread.start();
    }

    public static void ChangeColorItemNameClr(int i6, int i7) {
        for (int i8 = 0; i8 < 200; i8++) {
            f24033x0[i7] = i6;
        }
    }

    public static void ChangeFightMode(boolean z5) {
        f24034y0 = z5;
    }

    public static void ChangeFps(int i6) {
        f24032w0 = 1000 / i6;
    }

    public static void ChangeItemScale(int i6) {
        f24008F0 = i6;
        f24025W0.setTextSize((i6 / 8) + 8);
        f24024V0.setTextSize((f24008F0 / 8) + 8);
        f24030u0.setTextSize((f24008F0 / 8) + 12);
        f24031v0.setTextSize((f24008F0 / 8) + 12);
    }

    public static void ChangeItemStyle(int i6) {
        f24035z0 = i6;
    }

    public static void ChangePosition(int i6) {
        f24007E0 = i6;
    }

    public static void ChangeScale(int i6) {
        f24006D0 = i6;
    }

    public static void ChangeVehicleScale(int i6) {
        f24009G0 = i6;
    }

    public static void ChangeVehicleStyle(int i6) {
        f24003A0 = i6;
    }

    public static void ChangeWeaponStyle(int i6) {
        f24004B0 = i6;
    }

    /* JADX INFO: renamed from: c */
    private String m25855c(int i6) {
        int i7 = i6 / 1000;
        int i8 = i6 / 10000;
        if (i7 == 101 || i8 == 101) {
            return "AR";
        }
        if (i7 == 102 || i8 == 102) {
            return "SMG";
        }
        if (i7 == 105 || i8 == 105) {
            return "LMG";
        }
        if (i7 == 103 || i8 == 103) {
            return "Sniper";
        }
        if (i7 == 104 || i8 == 104) {
            return "Shotgun";
        }
        if (i7 == 106 || i8 == 106) {
            return "Pistol";
        }
        if (i7 == 107 || i8 == 107) {
            return "Crossbow";
        }
        if (i7 == 108 || i8 == 108) {
            return "Melee";
        }
        if (i7 == 601 || i8 == 601) {
            return "Health";
        }
        if (i7 == 602 || i8 == 602) {
            return "Throwables";
        }
        if (i7 >= 301 && i7 <= 307) {
            return "Ammo";
        }
        if (i8 >= 301 && i8 <= 307) {
            return "Ammo";
        }
        if (i7 >= 501 && i7 <= 503) {
            return "Gear";
        }
        if (i8 >= 501 && i8 <= 503) {
            return "Gear";
        }
        if (i7 < 201 || i7 > 205) {
            return (i8 < 201 || i8 > 205) ? "Unknown" : "Attachment";
        }
        return "Attachment";
    }

    /* JADX INFO: renamed from: d */
    private String m25856d(String str) {
        if (str.contains("MZJ_8X") && m25860b("8x")) {
            this.f24049N = 0;
            f24025W0.setColor(this.f24058W.getInt("8x_color", Color.argb(255, 0, 162, 255)));
            return "8x";
        }
        if (str.contains("MZJ_2X") && m25860b("2x")) {
            this.f24049N = 1;
            f24025W0.setColor(this.f24058W.getInt("2x_color", Color.argb(255, 0, 162, 255)));
            return "2x";
        }
        if (str.contains("MZJ_HD") && m25860b("Red Dot")) {
            this.f24049N = 2;
            f24025W0.setColor(this.f24058W.getInt("Red Dot_color", Color.argb(255, 0, 162, 255)));
            return "Red Dot";
        }
        if (str.contains("MZJ_3X") && m25860b("3x")) {
            this.f24049N = 3;
            f24025W0.setColor(this.f24058W.getInt("3x_color", Color.argb(255, 0, 162, 255)));
            return "3X";
        }
        if (str.contains("MZJ_QX") && m25860b("Hollow")) {
            this.f24049N = 4;
            f24025W0.setColor(this.f24058W.getInt("Hollow_color", Color.argb(255, 0, 162, 255)));
            return "Hollow Sight";
        }
        if (str.contains("MZJ_6X") && m25860b("6x")) {
            this.f24049N = 5;
            f24025W0.setColor(this.f24058W.getInt("6x_color", Color.argb(255, 0, 162, 255)));
            return "6x";
        }
        if (str.contains("MZJ_4X") && m25860b("4x")) {
            this.f24049N = 6;
            f24025W0.setColor(this.f24058W.getInt("4x_color", Color.argb(255, 0, 162, 255)));
            return "4x";
        }
        if (str.contains("MZJ_SideRMR") && m25860b("Canted")) {
            this.f24049N = 7;
            f24025W0.setColor(this.f24058W.getInt("Canted_color", Color.argb(255, 0, 162, 255)));
            return "Canted Sight";
        }
        if (str.contains("AUG") && m25860b("AUG")) {
            this.f24049N = 8;
            f24025W0.setColor(this.f24058W.getInt("AUG_color", Color.argb(255, 144, 238, 0)));
            return "AUG";
        }
        if (str.contains("M762") && m25860b("M762")) {
            this.f24049N = 9;
            f24025W0.setColor(this.f24058W.getInt("M762_color", Color.argb(255, 255, 215, 0)));
            return "M762";
        }
        if (str.contains("SCAR") && m25860b("SCAR-L")) {
            this.f24049N = 10;
            f24025W0.setColor(this.f24058W.getInt("SCAR-L_color", Color.argb(255, 144, 238, 0)));
            return "SCAR-L";
        }
        if (str.contains("M416") && m25860b("M416")) {
            this.f24049N = 11;
            f24025W0.setColor(this.f24058W.getInt("M416_color", Color.argb(255, 230, 40, 40)));
            return "M416";
        }
        if (str.contains("M16A4") && m25860b("M16A4")) {
            this.f24049N = 12;
            f24025W0.setColor(this.f24058W.getInt("M16A4_color", Color.argb(255, 144, 238, 0)));
            return "M16A-4";
        }
        if (str.contains("Mk47") && m25860b("Mk47")) {
            this.f24049N = 13;
            f24025W0.setColor(this.f24058W.getInt("Mk47_color", Color.argb(255, 255, 204, 153)));
            return "Mk47 Mutant";
        }
        if (str.contains("G36") && m25860b("G36C")) {
            this.f24049N = 14;
            f24025W0.setColor(this.f24058W.getInt("G36C_color", Color.argb(255, 144, 238, 0)));
            return "G36C";
        }
        if (str.contains("QBZ") && m25860b("QBZ")) {
            this.f24049N = 15;
            f24025W0.setColor(this.f24058W.getInt("QBZ_color", Color.argb(255, 144, 238, 0)));
            return "QBZ";
        }
        if (str.contains("AKM") && m25860b("AKM")) {
            this.f24049N = 16;
            f24025W0.setColor(this.f24058W.getInt("AKM_color", Color.argb(255, 255, 215, 0)));
            return "AKM";
        }
        if (str.contains("Groza") && m25860b("Groza")) {
            this.f24049N = 17;
            f24025W0.setColor(this.f24058W.getInt("Groza_color", Color.argb(255, 255, 215, 0)));
            return "Groza";
        }
        if (str.contains("PP19") && m25860b("Bizon")) {
            this.f24049N = 18;
            f24025W0.setColor(this.f24058W.getInt("Bizon_color", Color.argb(255, 255, 150, 0)));
            return "Bizon";
        }
        if (str.contains("TommyGun") && m25860b("Tommy")) {
            this.f24049N = 19;
            f24025W0.setColor(this.f24058W.getInt("Tommy_color", Color.argb(255, 153, 255, 255)));
            return "TommyGun";
        }
        if (str.contains("MP5K") && m25860b("MP5K")) {
            this.f24049N = 20;
            f24025W0.setColor(this.f24058W.getInt("MP5K_color", Color.argb(255, 255, 150, 0)));
            return "MP5K";
        }
        if (str.contains("UMP9") && m25860b("UMP")) {
            this.f24049N = 21;
            f24025W0.setColor(this.f24058W.getInt("UMP_color", Color.argb(255, 153, 255, 255)));
            return "UMP";
        }
        if (str.contains("Vector") && m25860b("Vector")) {
            this.f24049N = 22;
            f24025W0.setColor(this.f24058W.getInt("Vector_color", Color.argb(255, 255, 150, 0)));
            return "Vector";
        }
        if (str.contains("MachineGun_Uzi") && m25860b("Uzi")) {
            this.f24049N = 23;
            f24025W0.setColor(this.f24058W.getInt("Uzi_color", Color.argb(255, 255, 150, 0)));
            return "Uzi";
        }
        if (str.contains("DP28") && m25860b("DP28")) {
            this.f24049N = 24;
            f24025W0.setColor(this.f24058W.getInt("DP28_color", Color.argb(255, 255, 215, 0)));
            return "DP28";
        }
        if (str.contains("M249") && m25860b("M249")) {
            this.f24049N = 25;
            f24025W0.setColor(this.f24058W.getInt("M249_color", Color.argb(255, 144, 238, 0)));
            return "M249";
        }
        if (str.contains("AWM") && m25860b("AWM")) {
            this.f24049N = 26;
            f24025W0.setColor(this.f24058W.getInt("AWM_color", Color.argb(255, 178, 61, 255)));
            return "AWM";
        }
        if (str.contains("QBU") && m25860b("QBU")) {
            this.f24049N = 27;
            f24025W0.setColor(this.f24058W.getInt("QBU_color", Color.argb(255, 255, 204, 153)));
            return "QBU";
        }
        if (str.contains("SLR") && m25860b("SLR")) {
            this.f24049N = 28;
            f24025W0.setColor(this.f24058W.getInt("SLR_color", Color.argb(255, 255, 204, 153)));
            return "SLR";
        }
        if (str.contains("SKS") && m25860b("SKS")) {
            this.f24049N = 29;
            f24025W0.setColor(this.f24058W.getInt("SKS_color", Color.argb(255, 255, 204, 153)));
            return "SKS";
        }
        if (str.contains("Mini14") && m25860b("Mini14")) {
            this.f24049N = 30;
            f24025W0.setColor(this.f24058W.getInt("Mini14_color", Color.argb(255, 255, 204, 153)));
            return "Mini14";
        }
        if (str.contains("Sniper_M24") && m25860b("M24")) {
            this.f24049N = 31;
            f24025W0.setColor(this.f24058W.getInt("M24_color", Color.argb(255, 178, 61, 255)));
            return "M24";
        }
        if (str.contains("Kar98k") && m25860b("Kar98k")) {
            this.f24049N = 32;
            f24025W0.setColor(this.f24058W.getInt("Kar98k_color", Color.argb(255, 178, 61, 255)));
            return "Kar98k";
        }
        if (str.contains("VSS") && m25860b("VSS")) {
            this.f24049N = 33;
            f24025W0.setColor(this.f24058W.getInt("VSS_color", Color.argb(255, 255, 150, 0)));
            return "VSS";
        }
        if (str.contains("Win94") && m25860b("Win94")) {
            this.f24049N = 34;
            f24025W0.setColor(this.f24058W.getInt("Win94_color", Color.argb(255, 153, 255, 255)));
            return "Win94";
        }
        if (str.contains("Mk14") && m25860b("Mk14")) {
            this.f24049N = 35;
            f24025W0.setColor(this.f24058W.getInt("Mk14_color", Color.argb(255, 255, 204, 153)));
            return "Mk14";
        }
        if (str.contains("S12K") && m25860b("S12K")) {
            this.f24049N = 36;
            f24025W0.setColor(this.f24058W.getInt("S12K_color", Color.argb(255, 230, 40, 40)));
            return "S12K";
        }
        if (str.contains("DP12") && m25860b("DBS")) {
            this.f24049N = 37;
            f24025W0.setColor(this.f24058W.getInt("DBS_color", Color.argb(255, 230, 40, 40)));
            return "DBS";
        }
        if (str.contains("S686") && m25860b("S686")) {
            this.f24049N = 38;
            f24025W0.setColor(this.f24058W.getInt("S686_color", Color.argb(255, 255, 102, 102)));
            return "S686";
        }
        if (str.contains("S1897") && m25860b("S1897")) {
            this.f24049N = 39;
            f24025W0.setColor(this.f24058W.getInt("S1897_color", Color.argb(255, 255, 102, 102)));
            return "S1897";
        }
        if (str.contains("Sickle") && m25860b("Sickle")) {
            this.f24049N = 40;
            f24025W0.setColor(this.f24058W.getInt("Sickle_color", Color.argb(255, 255, 192, 203)));
            return "Sickle";
        }
        if (str.contains("Machete") && m25860b("Machete")) {
            this.f24049N = 41;
            f24025W0.setColor(this.f24058W.getInt("Machete_color", Color.argb(255, 255, 192, 203)));
            return "Machete";
        }
        if (str.contains("Dagger") && m25860b("Dagger")) {
            this.f24049N = 131;
            f24025W0.setColor(this.f24058W.getInt("Dagger_color", Color.argb(255, 255, 192, 203)));
            return "Dagger";
        }
        if (str.contains("Cowbar") && m25860b("Crowbar")) {
            this.f24049N = 42;
            f24025W0.setColor(this.f24058W.getInt("Crowbar_color", Color.argb(255, 255, 192, 203)));
            return "Crowbar";
        }
        if (str.contains("CrossBow") && m25860b("Crossbow")) {
            this.f24049N = 43;
            f24025W0.setColor(this.f24058W.getInt("Crossbow_color", Color.argb(255, 255, 255, 255)));
            return "CrossBow";
        }
        if (str.contains("Pan") && m25860b("Pan")) {
            this.f24049N = 44;
            f24025W0.setColor(this.f24058W.getInt("Pan_color", Color.argb(255, 255, 192, 203)));
            return "Pan";
        }
        if (str.contains("SawedOff") && m25860b("SawedOff")) {
            this.f24049N = 45;
            f24025W0.setColor(this.f24058W.getInt("SawedOff_color", Color.argb(255, 255, 192, 203)));
            return "SawedOff";
        }
        if (str.contains("R1895") && m25860b("R1895")) {
            this.f24049N = 46;
            f24025W0.setColor(this.f24058W.getInt("R1895_color", Color.argb(255, 255, 192, 203)));
            return "R1895";
        }
        if (str.contains("Vz61") && m25860b("Skorpion")) {
            this.f24049N = 47;
            f24025W0.setColor(this.f24058W.getInt("Skorpion_color", Color.argb(255, 255, 192, 203)));
            return "Skorpion";
        }
        if (str.contains("P92") && m25860b("P92")) {
            this.f24049N = 48;
            f24025W0.setColor(this.f24058W.getInt("P92_color", Color.argb(255, 255, 192, 203)));
            return "P92";
        }
        if (str.contains("P18C") && m25860b("P18C")) {
            this.f24049N = 132;
            f24025W0.setColor(this.f24058W.getInt("P18C_color", Color.argb(255, 255, 192, 203)));
            return "P18C";
        }
        if (str.contains("R45") && m25860b("R45")) {
            this.f24049N = 50;
            f24025W0.setColor(this.f24058W.getInt("R45_color", Color.argb(255, 255, 192, 203)));
            return "R45";
        }
        if (str.contains("P1911") && m25860b("P1911")) {
            this.f24049N = 51;
            f24025W0.setColor(this.f24058W.getInt("P1911_color", Color.argb(255, 255, 192, 203)));
            return "P1911";
        }
        if (str.contains("DesertEagle") && m25860b("Desert Eagle")) {
            this.f24049N = 52;
            f24025W0.setColor(this.f24058W.getInt("Desert Eagle_color", Color.argb(255, 255, 192, 203)));
            return "DesertEagle";
        }
        if (str.contains("Ammo_762mm") && m25860b("7.62")) {
            this.f24049N = 53;
            f24025W0.setColor(this.f24058W.getInt("7.62_color", Color.argb(255, 255, 215, 0)));
            return "7.62";
        }
        if (str.contains("Ammo_45AC") && m25860b(".45 ACP")) {
            this.f24049N = 54;
            f24025W0.setColor(this.f24058W.getInt(".45 ACP_color", Color.argb(255, 153, 255, 255)));
            return ".45 ACP";
        }
        if (str.contains("Ammo_556mm") && m25860b("5.56")) {
            this.f24049N = 55;
            f24025W0.setColor(this.f24058W.getInt("5.56_color", Color.argb(255, 144, 238, 0)));
            return "5.56";
        }
        if (str.contains("Ammo_9mm") && m25860b("9mm")) {
            this.f24049N = 56;
            f24025W0.setColor(this.f24058W.getInt("9mm_color", Color.argb(255, 255, 150, 0)));
            return "9mm";
        }
        if (str.contains("Ammo_300Magnum") && m25860b(".300")) {
            this.f24049N = 57;
            f24025W0.setColor(this.f24058W.getInt(".300_color", Color.argb(255, 200, 200, 200)));
            return "300Magnum";
        }
        if (str.contains("Ammo_12Guage") && m25860b("12 Guage")) {
            this.f24049N = 58;
            f24025W0.setColor(this.f24058W.getInt("12 Guage_color", Color.argb(255, 255, 102, 102)));
            return "12 Guage";
        }
        if (str.contains("Ammo_Bolt") && m25860b("Arrow")) {
            this.f24049N = 59;
            f24025W0.setColor(this.f24058W.getInt("Arrow_color", Color.argb(255, 255, 255, 255)));
            return "Arrow";
        }
        if (str.contains("Bag_Lv3") && m25860b("Bag(3)")) {
            this.f24049N = 60;
            f24025W0.setColor(this.f24058W.getInt("Bag(3)_color", Color.argb(255, 255, 110, 200)));
            return "Bag lvl 3";
        }
        if (str.contains("Bag_Lv1") && m25860b("Bag(1)")) {
            this.f24049N = 61;
            f24025W0.setColor(this.f24058W.getInt("Bag(1)_color", Color.argb(255, 255, 110, 200)));
            return "Bag lvl 1";
        }
        if (str.contains("Bag_Lv2") && m25860b("Bag(2)")) {
            this.f24049N = 62;
            f24025W0.setColor(this.f24058W.getInt("Bag(2)_color", Color.argb(255, 255, 110, 200)));
            return "Bag lvl 2";
        }
        if (str.contains("Armor_Lv2") && m25860b("Armor(2)")) {
            this.f24049N = 63;
            f24025W0.setColor(this.f24058W.getInt("Armor(2)_color", Color.argb(255, 255, 110, 200)));
            return "Vest lvl 2";
        }
        if (str.contains("Armor_Lv1") && m25860b("Armor(1)")) {
            this.f24049N = 64;
            f24025W0.setColor(this.f24058W.getInt("Armor(1)_color", Color.argb(255, 255, 110, 200)));
            return "Vest lvl 1";
        }
        if (str.contains("Armor_Lv3") && m25860b("Armor(3)")) {
            this.f24049N = 65;
            f24025W0.setColor(this.f24058W.getInt("Armor(3)_color", Color.argb(255, 255, 110, 200)));
            return "Vest lvl 3";
        }
        if (str.contains("Helmet_Lv2") && m25860b("Helmet(2)")) {
            this.f24049N = 66;
            f24025W0.setColor(this.f24058W.getInt("Helmet(2)_color", Color.argb(255, 255, 110, 200)));
            return "Helmet lvl 2";
        }
        if (str.contains("Helmet_Lv1") && m25860b("Helmet(1)")) {
            this.f24049N = 67;
            f24025W0.setColor(this.f24058W.getInt("Helmet(1)_color", Color.argb(255, 255, 110, 200)));
            return "Helmet lvl 1";
        }
        if (str.contains("Helmet_Lv3") && m25860b("Helmet(3)")) {
            this.f24049N = 68;
            f24025W0.setColor(this.f24058W.getInt("Helmet(3)_color", Color.argb(255, 255, 110, 200)));
            return "Helmet lvl 3";
        }
        if (str.contains("Pills") && m25860b("Painkiller")) {
            this.f24049N = 69;
            f24025W0.setColor(this.f24058W.getInt("Painkiller_color", Color.argb(255, 144, 200, 155)));
            return "Painkiller";
        }
        if (str.contains("Injection") && m25860b("Adrenaline")) {
            this.f24049N = 70;
            f24025W0.setColor(this.f24058W.getInt("Adrenaline_color", Color.argb(255, 144, 200, 155)));
            return "Adrenaline";
        }
        if (str.contains("Drink") && m25860b("Energy Drink")) {
            this.f24049N = 71;
            f24025W0.setColor(this.f24058W.getInt("Energy Drink_color", Color.argb(255, 144, 200, 155)));
            return "Energy Drink";
        }
        if (str.contains("Firstaid") && m25860b("FirstAidKit")) {
            this.f24049N = 72;
            f24025W0.setColor(this.f24058W.getInt("FirstAidKit_color", Color.argb(255, 144, 200, 155)));
            return "FirstAidKit";
        }
        if (str.contains("Bandage") && m25860b("Bandage")) {
            this.f24049N = 73;
            f24025W0.setColor(this.f24058W.getInt("Bandage_color", Color.argb(255, 144, 200, 155)));
            return "Bandage";
        }
        if (str.contains("FirstAidbox") && m25860b("Medkit")) {
            this.f24049N = 74;
            f24025W0.setColor(this.f24058W.getInt("Medkit_color", Color.argb(255, 144, 200, 155)));
            return "Medkit";
        }
        if (str.contains("Grenade_Stun") && m25860b("Stun")) {
            this.f24049N = 75;
            f24025W0.setColor(this.f24058W.getInt("Stun_color", Color.argb(255, 255, 192, 203)));
            return "Stun";
        }
        if (str.contains("Grenade_Shoulei") && m25860b("Grenade")) {
            this.f24049N = 76;
            f24025W0.setColor(this.f24058W.getInt("Grenade_color", Color.argb(255, 255, 255, 153)));
            return "Grenade";
        }
        if (str.contains("Grenade_Smoke") && m25860b("Smoke")) {
            this.f24049N = 77;
            f24025W0.setColor(this.f24058W.getInt("Smoke_color", Color.argb(255, 255, 255, 153)));
            return "Smoke";
        }
        if (str.contains("Grenade_Burn") && m25860b("Molotov")) {
            this.f24049N = 78;
            f24025W0.setColor(this.f24058W.getInt("Molotov_color", Color.argb(255, 255, 255, 153)));
            return "Molotov";
        }
        if (str.contains("Large_FlashHider") && m25860b("Flash Hider Ar")) {
            this.f24049N = 79;
            f24025W0.setColor(this.f24058W.getInt("Flash Hider Ar_color", Color.argb(255, 255, 192, 203)));
            return "Flash Hider Ar";
        }
        if (str.contains("QK_Large_C") && m25860b("Comp Ar")) {
            this.f24049N = 80;
            f24025W0.setColor(this.f24058W.getInt("Comp Ar_color", Color.argb(255, 255, 192, 203)));
            return "Ar Compensator";
        }
        if (str.contains("Mid_FlashHider") && m25860b("FlashHider SMG")) {
            this.f24049N = 81;
            f24025W0.setColor(this.f24058W.getInt("FlashHider SMG_color", Color.argb(255, 255, 192, 203)));
            return "Flash Hider SMG";
        }
        if (str.contains("QT_A_") && m25860b("Tactical Stock")) {
            this.f24049N = 82;
            f24025W0.setColor(this.f24058W.getInt("Tactical Stock_color", Color.argb(255, 255, 192, 203)));
            return "Tactical Stock";
        }
        if (str.contains("DuckBill") && m25860b("Duckbill")) {
            this.f24049N = 83;
            f24025W0.setColor(this.f24058W.getInt("Duckbill_color", Color.argb(255, 255, 192, 203)));
            return "DuckBill";
        }
        if (str.contains("Sniper_FlashHider") && m25860b("FlashHider Snp")) {
            this.f24049N = 84;
            f24025W0.setColor(this.f24058W.getInt("FlashHider Snp_color", Color.argb(255, 255, 192, 203)));
            return "Flash Hider Sniper";
        }
        if (str.contains("Mid_Suppressor") && m25860b("Sup SMG")) {
            this.f24049N = 85;
            f24025W0.setColor(this.f24058W.getInt("Sup SMG_color", Color.argb(255, 255, 192, 203)));
            return "Suppressor SMG";
        }
        if (str.contains("HalfGrip") && m25860b("Half Grip")) {
            this.f24049N = 86;
            f24025W0.setColor(this.f24058W.getInt("Half Grip_color", Color.argb(255, 255, 192, 203)));
            return "Half Grip";
        }
        if (str.contains("Choke") && m25860b("Choke")) {
            this.f24049N = 87;
            f24025W0.setColor(this.f24058W.getInt("Choke_color", Color.argb(255, 255, 192, 203)));
            return "Choke";
        }
        if (str.contains("QT_UZI") && m25860b("StockMicro UZI")) {
            this.f24049N = 88;
            f24025W0.setColor(this.f24058W.getInt("StockMicro UZI_color", Color.argb(255, 255, 192, 203)));
            return "Stock Micro UZI";
        }
        if (str.contains("QK_Sniper_C") && m25860b("Comp Snp")) {
            this.f24049N = 89;
            f24025W0.setColor(this.f24058W.getInt("Comp Snp_color", Color.argb(255, 255, 192, 203)));
            return "Sniper Compensator";
        }
        if (str.contains("Sniper_Suppressor") && m25860b("Sup Snp")) {
            this.f24049N = 90;
            f24025W0.setColor(this.f24058W.getInt("Sup Snp_color", Color.argb(255, 255, 192, 203)));
            return "Suppressor Sniper";
        }
        if (str.contains("Large_Suppressor") && m25860b("Sup Ar")) {
            this.f24049N = 91;
            f24025W0.setColor(this.f24058W.getInt("Sup Ar_color", Color.argb(255, 255, 192, 203)));
            return "Suppressor Ar";
        }
        if (str.contains("Sniper_EQ_") && m25860b("Ex.Qd.Snp")) {
            this.f24049N = 92;
            f24025W0.setColor(this.f24058W.getInt("Ex.Qd.Snp_color", Color.argb(255, 255, 192, 203)));
            return "Ex.Qd.Sniper";
        }
        if (str.contains("Mid_Q_") && m25860b("Qd.SMG")) {
            this.f24049N = 93;
            f24025W0.setColor(this.f24058W.getInt("Qd.SMG_color", Color.argb(255, 255, 192, 203)));
            return "Qd.SMG";
        }
        if (str.contains("Mid_E_") && m25860b("Ex.SMG")) {
            this.f24049N = 94;
            f24025W0.setColor(this.f24058W.getInt("Ex.SMG_color", Color.argb(255, 255, 192, 203)));
            return "Ex.SMG";
        }
        if (str.contains("Sniper_Q_") && m25860b("Qd.Snp")) {
            this.f24049N = 95;
            f24025W0.setColor(this.f24058W.getInt("Qd.Snp_color", Color.argb(255, 255, 192, 203)));
            return "Qd.Sniper";
        }
        if (str.contains("Sniper_E_") && m25860b("Ex.Snp")) {
            this.f24049N = 96;
            f24025W0.setColor(this.f24058W.getInt("Ex.Snp_color", Color.argb(255, 255, 192, 203)));
            return "Ex.Sniper";
        }
        if (str.contains("Large_E_") && m25860b("Ex.Ar")) {
            this.f24049N = 97;
            f24025W0.setColor(this.f24058W.getInt("Ex.Ar_color", Color.argb(255, 255, 192, 203)));
            return "Ex.Ar";
        }
        if (str.contains("Large_EQ_") && m25860b("Ex.Qd.Ar")) {
            this.f24049N = 99;
            f24025W0.setColor(this.f24058W.getInt("Ex.Qd.Ar_color", Color.argb(255, 230, 40, 40)));
            return "Ex.Qd.Ar";
        }
        if (str.contains("Large_Q_") && m25860b("Qd.Ar")) {
            this.f24049N = 100;
            f24025W0.setColor(this.f24058W.getInt("Qd.Ar_color", Color.argb(255, 255, 192, 203)));
            return "Qd.Ar";
        }
        if (str.contains("Mid_EQ_") && m25860b("Ex.Qd.SMG")) {
            this.f24049N = 101;
            f24025W0.setColor(this.f24058W.getInt("Ex.Qd.SMG_color", Color.argb(255, 255, 192, 203)));
            return "Ex.Qd.SMG";
        }
        if (str.contains("Crossbow_Q") && m25860b("Quiver CrossBow")) {
            this.f24049N = 102;
            f24025W0.setColor(this.f24058W.getInt("Quiver CrossBow_color", Color.argb(255, 255, 192, 203)));
            return "Quiver CrossBow";
        }
        if (str.contains("ZDD_Sniper") && m25860b("Bullet Loop")) {
            this.f24049N = 103;
            f24025W0.setColor(this.f24058W.getInt("Bullet Loop_color", Color.argb(255, 255, 192, 203)));
            return "Bullet Loop";
        }
        if (str.contains("ThumbGrip") && m25860b("Thumb Grip")) {
            this.f24049N = 104;
            f24025W0.setColor(this.f24058W.getInt("Thumb Grip_color", Color.argb(255, 255, 192, 203)));
            return "Thumb Grip";
        }
        if (str.contains("Lasersight") && m25860b("Laser Sight")) {
            this.f24049N = 105;
            f24025W0.setColor(this.f24058W.getInt("Laser Sight_color", Color.argb(255, 255, 192, 203)));
            return "Laser Sight";
        }
        if (str.contains("Angled") && m25860b("Angled Grip")) {
            this.f24049N = 106;
            f24025W0.setColor(this.f24058W.getInt("Angled Grip_color", Color.argb(255, 255, 192, 203)));
            return "Angled Grip";
        }
        if (str.contains("LightGrip") && m25860b("Light Grip")) {
            this.f24049N = 107;
            f24025W0.setColor(this.f24058W.getInt("Light Grip_color", Color.argb(255, 255, 192, 203)));
            return "Light Grip";
        }
        if (str.contains("Vertical") && m25860b("Vertical Grip")) {
            this.f24049N = 108;
            f24025W0.setColor(this.f24058W.getInt("Vertical Grip_color", Color.argb(255, 255, 192, 203)));
            return "Vertical Grip";
        }
        if (str.contains("GasCan") && m25860b("Gas Can")) {
            this.f24049N = 109;
            f24025W0.setColor(this.f24058W.getInt("Gas Can_color", Color.argb(255, 255, 192, 203)));
            return "Gas Can";
        }
        if (str.contains("Mid_Compensator") && m25860b("Comp SMG")) {
            this.f24049N = 110;
            f24025W0.setColor(this.f24058W.getInt("Comp SMG_color", Color.argb(255, 255, 192, 203)));
            return "Compensator SMG";
        }
        if (str.contains("BP_Pistol_Flaregun_Wrapper") && m25860b("Flare Gun")) {
            this.f24049N = 111;
            f24025W0.setColor(this.f24058W.getInt("Flare Gun_color", Color.argb(255, 230, 40, 40)));
            return "Flare Gun";
        }
        if (str.contains("Ghillie") && m25860b("Ghillie Suit")) {
            this.f24049N = 112;
            f24025W0.setColor(this.f24058W.getInt("Ghillie Suit_color", Color.argb(255, 0, 255, 0)));
            return "Ghillie Suit";
        }
        if (str.contains("BP_QT_Sniper_Pickup") && m25860b("CheekPad")) {
            this.f24049N = 113;
            f24025W0.setColor(this.f24058W.getInt("CheekPad_color", Color.argb(255, 255, 192, 203)));
            return "CheekPad";
        }
        if ((str.contains("PlayerDeadBox") || str.contains("PlayerDeadInventoryBox")) && m25860b("Crate")) {
            this.f24049N = 114;
            f24025W0.setColor(this.f24058W.getInt("Crate_color", Color.argb(255, 0, 255, 0)));
            return "Crate";
        }
        if (str.contains("AirDropPlane") && m25860b("Drop Plane")) {
            this.f24049N = 115;
            f24025W0.setColor(this.f24058W.getInt("Drop Plane_color", Color.argb(255, 255, 192, 203)));
            return "DropPlane";
        }
        if (str.contains("AirDrop00") && m25860b("Air Drop")) {
            this.f24049N = 116;
            f24025W0.setColor(this.f24058W.getInt("Air Drop_color", Color.argb(255, 0, 255, 0)));
            return "Closed AirDrop";
        }
        if (str.contains("Mosin") && m25860b("Mosin")) {
            this.f24049N = 117;
            f24025W0.setColor(this.f24058W.getInt("Mosin_color", Color.argb(255, 178, 61, 255)));
            return "Mosin Rifle";
        }
        if (str.contains("MK12") && m25860b("Mk12")) {
            this.f24049N = 118;
            f24025W0.setColor(this.f24058W.getInt("Mk12_color", Color.argb(255, 255, 204, 153)));
            return "Mk12";
        }
        if (str.contains("FAMAS") && m25860b("Famas")) {
            this.f24049N = 119;
            f24025W0.setColor(this.f24058W.getInt("Famas_color", Color.argb(255, 144, 238, 0)));
            return "Famas";
        }
        if (str.contains("M1014") && m25860b("M1014")) {
            this.f24049N = 120;
            f24025W0.setColor(this.f24058W.getInt("M1014_color", Color.argb(255, 255, 102, 102)));
            return "M1014";
        }
        if (str.contains("BP_Ammo_Flare_Pickup") && m25860b("Flare")) {
            this.f24049N = 121;
            f24025W0.setColor(this.f24058W.getInt("Flare_color", Color.argb(255, 230, 40, 40)));
            return "Flare";
        }
        if (str.contains("SpikeTrap") && m25860b("SpikeTrap")) {
            this.f24049N = 122;
            f24025W0.setColor(this.f24058W.getInt("SpikeTrap_color", Color.argb(255, 255, 192, 203)));
            return "SpikeTrap";
        }
        if (str.contains("BP_Grenade_Apple_Weapon_Wrapper") && m25860b("Apple")) {
            this.f24049N = 123;
            f24025W0.setColor(this.f24058W.getInt("Apple_color", Color.argb(255, 255, 192, 203)));
            return "Apple";
        }
        if (str.contains("BP_MachineGun_P90_") && m25860b("P90")) {
            this.f24049N = 124;
            f24025W0.setColor(this.f24058W.getInt("P90_color", Color.argb(255, 230, 40, 40)));
            return "P90";
        }
        if (str.contains("GoldenTokenWrapper") && m25860b("Shop Token")) {
            this.f24049N = 125;
            f24025W0.setColor(this.f24058W.getInt("Shop Token_color", Color.argb(255, 255, 255, 255)));
            return "Shop Token";
        }
        if (str.contains("BP_Grenade_EmergencyC") && m25860b("Emergency Pickup")) {
            this.f24049N = 126;
            f24025W0.setColor(this.f24058W.getInt("Emergency Pickup_color", Color.argb(255, 255, 192, 203)));
            return "Emergency Pickup";
        }
        if (str.contains("AirDrop11") && m25860b("Air Drop")) {
            this.f24049N = 127;
            f24025W0.setColor(this.f24058W.getInt("Air Drop_color", Color.argb(255, 255, 0, 0)));
            return "Opened FlareDrop";
        }
        if (str.contains("AirDrop01") && m25860b("Air Drop")) {
            this.f24049N = 127;
            f24025W0.setColor(this.f24058W.getInt("Air Drop_color", Color.argb(255, 255, 0, 0)));
            return "Opened AirDrop";
        }
        if (str.contains("AirDrop10") && m25860b("Air Drop")) {
            this.f24049N = 128;
            f24025W0.setColor(this.f24058W.getInt("Air Drop_color", Color.argb(255, 255, 255, 0)));
            return "Closed FlareDrop";
        }
        if (str.contains("Ammo_57mm") && m25860b("5.7mm")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("5.7mm_color", Color.argb(255, 178, 102, 255)));
            return "5.7mm";
        }
        if (str.contains("BP_Bike") && m25860b("Bicycle")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Bicycle_color", Color.argb(255, 255, 192, 203)));
            return "Bicycle";
        }
        if (str.contains("BP_Rifle_AN94") && m25860b("ASM")) {
            this.f24049N = 133;
            f24025W0.setColor(this.f24058W.getInt("ASM_color", Color.argb(255, 144, 238, 0)));
            return "ASM";
        }
        if (str.contains("BP_Other_MG3") && m25860b("MG3")) {
            this.f24049N = 134;
            f24025W0.setColor(this.f24058W.getInt("MG3_color", Color.argb(255, 255, 215, 0)));
            return "MG3";
        }
        if (str.contains("AMR") && m25860b("AMR")) {
            this.f24049N = 135;
            f24025W0.setColor(this.f24058W.getInt("AMR_color", Color.argb(255, 178, 61, 255)));
            return "AMR";
        }
        if (str.contains("Ammo_50BMG") && m25860b(".50 BMG")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt(".50 BMG_color", Color.argb(255, 200, 200, 200)));
            return ".50 BMG";
        }
        if (str.contains("Neostead2000") && m25860b("NS2000")) {
            this.f24049N = 136;
            f24025W0.setColor(this.f24058W.getInt("NS2000_color", Color.argb(255, 230, 40, 40)));
            return "NS2000";
        }
        if (str.contains("CrossbowBorderland") && m25860b("Tactical Crossbow")) {
            this.f24049N = 137;
            f24025W0.setColor(this.f24058W.getInt("Tactical Crossbow_color", Color.argb(255, 255, 255, 255)));
            return "Tactical Crossbow";
        }
        if (str.contains("DrumMag") && m25860b("Drum Mag AR")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Drum Mag AR_color", Color.argb(255, 255, 192, 203)));
            return "Drum Mag AR";
        }
        if (str.contains("Large_ExtendedBarrel") && m25860b("Barrel Extender AR")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Barrel Extender AR_color", Color.argb(255, 255, 192, 203)));
            return "Barrel Extender AR, Sniper";
        }
        if (str.contains("Small_ExtendedBarrel") && m25860b("Barrel Extender SMG")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Barrel Extender SMG_color", Color.argb(255, 255, 192, 203)));
            return "Barrel Extender SMG";
        }
        if (str.contains("Mid_MuzzleBrake") && m25860b("Muzzle Brake SMG")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Muzzle Brake SMG_color", Color.argb(255, 255, 192, 203)));
            return "Muzzle Brake SMG";
        }
        if (str.contains("Sniper_MuzzleBrake") && m25860b("Muzzle Brake Snp")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Muzzle Brake Snp_color", Color.argb(255, 255, 192, 203)));
            return "Muzzle Brake Snp";
        }
        if (str.contains("Large_MuzzleBrake") && m25860b("Muzzle Brake AR")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Muzzle Brake AR_color", Color.argb(255, 255, 192, 203)));
            return "Muzzle Brake AR";
        }
        if (str.contains("ErgoGrip") && m25860b("Ergonomic Grip")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Ergonomic Grip_color", Color.argb(255, 255, 192, 203)));
            return "Ergonomic Grip";
        }
        if (str.contains("HoneyBadger") && m25860b("Honey Badger")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Honey Badger_color", Color.argb(255, 255, 215, 0)));
            return "Honey Badger";
        }
        if (str.contains("ACE32") && m25860b("ACE32")) {
            this.f24049N = 138;
            f24025W0.setColor(this.f24058W.getInt("ACE32_color", Color.argb(255, 255, 215, 0)));
            return "ACE32";
        }
        if (str.contains("DB_A_Pickup") && m25860b("Gun Shield")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Gun Shield_color", Color.argb(255, 255, 192, 203)));
            return "Gun Shield";
        }
        if (str.contains("GL_A_Pickup") && m25860b("Full-Auto Mod")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Full-Auto Mod_color", Color.argb(255, 255, 192, 203)));
            return "Full-Auto Mod";
        }
        if (str.contains("BP_TacticalAttach") && m25860b("Tactical Gunpowder Tool")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Tactical Gunpowder Tool_color", Color.argb(255, 255, 192, 203)));
            return "Tactical Gunpowder Tool";
        }
        if (str.contains("Weapon_Weld") && m25860b("Welding Gun")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Welding Gun_color", Color.argb(255, 255, 192, 203)));
            return "Welding Gun";
        }
        if (str.contains("Defibrillator") && m25860b("Self AED")) {
            this.f24049N = 129;
            f24025W0.setColor(this.f24058W.getInt("Self AED_color", Color.argb(255, 240, 75, 75)));
            return "Self AED";
        }
        if (str.contains("Pistol_Taser") && m25860b("Stun Gun")) {
            this.f24049N = 139;
            f24025W0.setColor(this.f24058W.getInt("Stun Gun_color", Color.argb(255, 255, 192, 203)));
            return "Stun Gun";
        }
        if (str.contains("Smoke_Launcher") && m25860b("M79 Smoke Grenade Launcher")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("M79 Smoke Grenade Launcher_color", Color.argb(255, 255, 192, 203)));
            return "M79 Smoke Grenade Launcher";
        }
        if (str.contains("Bag_Ele") && m25860b("Signal Jammer Backpack")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Signal Jammer Backpack_color", Color.argb(255, 255, 192, 203)));
            return "Signal Jammer Backpack";
        }
        if (str.contains("FlareGrenade") && m25860b("Emergency Cover Flare")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Emergency Cover Flare_color", Color.argb(255, 255, 192, 203)));
            return "Emergency Cover Flare";
        }
        if (str.contains("JS9") && m25860b("JS9")) {
            this.f24049N = ModuleDescriptor.MODULE_VERSION;
            f24025W0.setColor(this.f24058W.getInt("JS9_color", Color.argb(255, 255, 150, 0)));
            return "JS9";
        }
        if (str.contains("DSR") && m25860b("DSR")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("DSR_color", Color.argb(255, 178, 61, 255)));
            return "DSR";
        }
        if (str.contains("M1Garand") && m25860b("M1 Garand")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("M1 Garand_color", Color.argb(255, 255, 204, 153)));
            return "M1 Garand";
        }
        if (str.contains("HuntingBow") && m25860b("Explosive Bow")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Explosive Bow_color", Color.argb(255, 255, 255, 255)));
            return "Explosive Bow";
        }
        if (str.contains("SmokeBullet") && m25860b("Smoke Ammo")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Smoke Ammo_color", Color.argb(255, 255, 255, 255)));
            return "Smoke Ammo";
        }
        if (str.contains("Ammo_Taser") && m25860b("Electric Dart")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Electric Dart_color", Color.argb(255, 255, 192, 203)));
            return "Electric Dart";
        }
        if (str.contains("Dual_MP7") && m25860b("Dual MP7")) {
            this.f24049N = 141;
            f24025W0.setColor(this.f24058W.getInt("Dual MP7_color", Color.argb(255, 255, 192, 203)));
            return "Dual MP7";
        }
        if (str.contains("BattleReadyKit") && m25860b("Battle Ready Kit")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Battle Ready Kit_color", Color.argb(255, 144, 200, 155)));
            return "Battle Ready Kit";
        }
        if (str.contains("TreatmentDevice") && m25860b("Portable Med Pack")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Portable Med Pack_color", Color.argb(255, 144, 200, 155)));
            return "Portable Med Pack";
        }
        if (str.contains("StickyBomb") && m25860b("Sticky Bomb")) {
            this.f24049N = 130;
            f24025W0.setColor(this.f24058W.getInt("Sticky Bomb_color", Color.argb(255, 255, 255, 153)));
            return "Sticky Bomb";
        }
        if (str.contains("SpareTire") && m25860b("Spare Tire")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Spare Tire_color", Color.argb(255, 255, 192, 203)));
            return "Spare Tire";
        }
        if (str.contains("PickAxe") && m25860b("PickAxe")) {
            this.f24049N = 142;
            f24025W0.setColor(this.f24058W.getInt("PickAxe_color", Color.argb(255, 255, 192, 203)));
            return "PickAxe";
        }
        if (str.contains("QT_H_Pickup") && m25860b("Heavy Stock")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Heavy Stock_color", Color.argb(255, 255, 192, 203)));
            return "Heavy Stock";
        }
        if (str.contains("Other_Mortar_Wrapper") && m25860b("Mortar")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Mortar_color", Color.argb(255, 230, 40, 40)));
            return "Mortar";
        }
        if (str.contains("Ammo_60mm") && m25860b("Mortar Ammo")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Mortar Ammo_color", Color.argb(255, 200, 200, 200)));
            return "Mortar Ammo";
        }
        if (str.contains("PanzerFaust") && m25860b("Panzer Faust")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Panzer Faust_color", Color.argb(255, 230, 40, 40)));
            return "Panzer Faust";
        }
        if (str.contains("ItemBox_Lua_Lv1") && m25860b("Supply Crate(1)")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Supply Crate(1)_color", Color.argb(255, 255, 192, 203)));
            return "Supply Crate(1)";
        }
        if (str.contains("ItemBox_Lua_Lv2") && m25860b("Supply Crate(2)")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Supply Crate(2)_color", Color.argb(255, 255, 192, 203)));
            return "Supply Crate(2)";
        }
        if (str.contains("ItemBox_Lua_Lv3") && m25860b("Supply Crate(3)")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Supply Crate(3)_color", Color.argb(255, 255, 192, 203)));
            return "Supply Crate(3)";
        }
        if (str.contains("ItemBox_Lua_Lv4") && m25860b("Supply Crate(4)")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Supply Crate(4)_color", Color.argb(255, 255, 192, 203)));
            return "Supply Crate(4)";
        }
        if (str.contains("ItemBox_Lua_Lv5") && m25860b("Supply Crate(5)")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Supply Crate(5)_color", Color.argb(255, 255, 192, 203)));
            return "Supply Crate(5)";
        }
        if (str.contains("WeaponBox_Lua_Lv1") && m25860b("Weapon Crate(1)")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Weapon Crate(1)_color", Color.argb(255, 255, 192, 203)));
            return "Weapon Crate(1)";
        }
        if (str.contains("WeaponBox_Lua_Lv2") && m25860b("Weapon Crate(2)")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Weapon Crate(2)_color", Color.argb(255, 255, 192, 203)));
            return "Weapon Crate(2)";
        }
        if (str.contains("WeaponBox_Lua_Lv3") && m25860b("Weapon Crate(3)")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Weapon Crate(3)_color", Color.argb(255, 255, 192, 203)));
            return "Weapon Crate(3)";
        }
        if (str.contains("WeaponBox_Lua_Lv4") && m25860b("Weapon Crate(4)")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Weapon Crate(4)_color", Color.argb(255, 255, 192, 203)));
            return "Weapon Crate(4)";
        }
        if (str.contains("WeaponBox_Lua_Lv5") && m25860b("Weapon Crate(5)")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Weapon Crate(5)_color", Color.argb(255, 255, 192, 203)));
            return "Weapon Crate(5)";
        }
        if (str.contains("MedicineBox_Lua_Lv1") && m25860b("Medicine Crate(1)")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Medicine Crate(1)_color", Color.argb(255, 255, 192, 203)));
            return "Medicine Crate(1)";
        }
        if (str.contains("MedicineBox_Lua_Lv2") && m25860b("Medicine Crate(2)")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Medicine Crate(2)_color", Color.argb(255, 255, 192, 203)));
            return "Medicine Crate(2)";
        }
        if (str.contains("MedicineBox_Lua_Lv3") && m25860b("Medicine Crate(3)")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Medicine Crate(3)_color", Color.argb(255, 255, 192, 203)));
            return "Medicine Crate(3)";
        }
        if (str.contains("MedicineBox_Lua_Lv4") && m25860b("Medicine Crate(4)")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Medicine Crate(4)_color", Color.argb(255, 255, 192, 203)));
            return "Medicine Crate(4)";
        }
        if (str.contains("MedicineBox_Lua_Lv5") && m25860b("Medicine Crate(5)")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Medicine Crate(5)_color", Color.argb(255, 255, 192, 203)));
            return "Medicine Crate(5)";
        }
        if (str.contains("FileBox_Lua_Lv1") && m25860b("File Crate(1)")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("File Crate(1)_color", Color.argb(255, 255, 192, 203)));
            return "File Crate(1)";
        }
        if (str.contains("FileBox_Lua_Lv2") && m25860b("File Crate(2)")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("File Crate(2)_color", Color.argb(255, 255, 192, 203)));
            return "File Crate(2)";
        }
        if (str.contains("FileBox_Lua_Lv3") && m25860b("File Crate(3)")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("File Crate(3)_color", Color.argb(255, 255, 192, 203)));
            return "File Crate(3)";
        }
        if (str.contains("FileBox_Lua_Lv4") && m25860b("File Crate(4)")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("File Crate(4)_color", Color.argb(255, 255, 192, 203)));
            return "File Crate(4)";
        }
        if (str.contains("FileBox_Lua_Lv5") && m25860b("File Crate(5)")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("File Crate(5)_color", Color.argb(255, 255, 192, 203)));
            return "File Crate(5)";
        }
        if (str.contains("EggBox_Lua_Lv1") && m25860b("Egg Crate(1)")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Egg Crate(1)_color", Color.argb(255, 255, 192, 203)));
            return "Egg Crate(1)";
        }
        if (str.contains("EggBox_Lua_Lv2") && m25860b("Egg Crate(2)")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Egg Crate(2)_color", Color.argb(255, 255, 192, 203)));
            return "Egg Crate(2)";
        }
        if (str.contains("EggBox_Lua_Lv3") && m25860b("Egg Crate(3)")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Egg Crate(3)_color", Color.argb(255, 255, 192, 203)));
            return "Egg Crate(3)";
        }
        if (str.contains("EggBox_Lua_Lv4") && m25860b("Egg Crate(4)")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Egg Crate(4)_color", Color.argb(255, 255, 192, 203)));
            return "Egg Crate(4)";
        }
        if (str.contains("EggBox_Lua_Lv5") && m25860b("Egg Crate(5)")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Egg Crate(5)_color", Color.argb(255, 255, 192, 203)));
            return "Egg Crate(5)";
        }
        if (str.contains("BP_Token_Wrapper_C") && m25860b("Perk Voucher")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Perk Voucher_color", -16711681));
            return "Perk Voucher";
        }
        if (str.contains("SubstituteRescuer") && m25860b("Substitution Jutsu")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Substitution Jutsu_color", -16711681));
            return "Substitution Jutsu";
        }
        if (str.contains("NTBook") && m25860b("Make-Out Paradise")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Make-Out Paradise_color", -16711681));
            return "Make-Out Paradise";
        }
        if (str.contains("Ramen") && m25860b("Ichiraku Ramen")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Ichiraku Ramen_color", -16711681));
            return "Ichiraku Ramen";
        }
        if (str.contains("Shuriken") && m25860b("Shuriken")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Shuriken_color", -16711681));
            return "Shuriken";
        }
        if (str.contains("BuildDoryuheki") && m25860b("Earth Style: Mud Wall")) {
            this.f24049N = 999;
            f24025W0.setColor(this.f24058W.getInt("Earth Style: Mud Wall_color", -16711681));
            return "Earth Style: Mud Wall";
        }
        if (!str.contains("GreatFireball") || !m25860b("Fire Style: Great Fireball Jutsu")) {
            return "";
        }
        this.f24049N = 999;
        f24025W0.setColor(this.f24058W.getInt("Fire Style: Great Fireball Jutsu_color", -16711681));
        return "Fire Style: Great Fireball Jutsu";
    }

    /* JADX INFO: renamed from: e */
    private String m25857e(int i6) {
        C3391b c3391b = (C3391b) this.f24054S.get(i6);
        if (c3391b == null) {
            c3391b = (C3391b) this.f24054S.get(i6 / 10);
        }
        if (c3391b == null) {
            return null;
        }
        f24030u0.setColor(this.f24058W.getInt(c3391b.f24100a + "_color", c3391b.f24101b));
        return c3391b.f24100a;
    }

    /* JADX INFO: renamed from: f */
    private String m25858f(String str) {
        if (str.contains("Buggy") && m25860b("Buggy")) {
            this.f24045J.setColor(this.f24058W.getInt("Buggy_color", -1));
            this.f24050O = 0;
            return "Buggy";
        }
        if (str.contains("UAZ") && m25860b("UAZ")) {
            this.f24045J.setColor(this.f24058W.getInt("UAZ_color", -1));
            this.f24050O = 1;
            return "UAZ";
        }
        if (str.contains("MotorcycleC") && m25860b("Trike")) {
            this.f24045J.setColor(this.f24058W.getInt("Trike_color", -1));
            this.f24050O = 2;
            return "Trike";
        }
        if (str.contains("Motorcycle_") && m25860b("Bike")) {
            this.f24045J.setColor(this.f24058W.getInt("Bike_color", -1));
            this.f24050O = 3;
            return "Bike";
        }
        if ((str.contains("Dacia") || str.contains("DAcia")) && m25860b("Dacia")) {
            this.f24045J.setColor(this.f24058W.getInt("Dacia_color", -1));
            this.f24050O = 4;
            return "Dacia";
        }
        if (str.contains("AquaRail") && m25860b("AquaRail")) {
            this.f24045J.setColor(this.f24058W.getInt("AquaRail_color", -1));
            this.f24050O = 5;
            return "AquaRail";
        }
        if (str.contains("PG117") && m25860b("Boat")) {
            this.f24045J.setColor(this.f24058W.getInt("Boat_color", -1));
            this.f24050O = 6;
            return "Boat";
        }
        if ((str.contains("MiniBus") || str.contains("StoreBus")) && m25860b("Bus")) {
            this.f24045J.setColor(this.f24058W.getInt("Bus_color", -1));
            this.f24050O = 7;
            return "Bus";
        }
        if (str.contains("Mirado") && m25860b("Mirado")) {
            this.f24045J.setColor(this.f24058W.getInt("Mirado_color", -1));
            this.f24050O = 8;
            return "Mirado";
        }
        if (str.contains("Scooter") && m25860b("Scooter")) {
            this.f24045J.setColor(this.f24058W.getInt("Scooter_color", -1));
            this.f24050O = 9;
            return "Scooter";
        }
        if (str.contains("Rony") && m25860b("Rony")) {
            this.f24045J.setColor(this.f24058W.getInt("Rony_color", -1));
            this.f24050O = 10;
            return "Rony";
        }
        if (str.contains("Snowbike") && m25860b("Snowbike")) {
            this.f24045J.setColor(this.f24058W.getInt("Snowbike_color", -1));
            this.f24050O = 11;
            return "Snowbike";
        }
        if (str.contains("Snowmobile") && m25860b("Snowmobile")) {
            this.f24045J.setColor(this.f24058W.getInt("Snowmobile_color", -1));
            this.f24050O = 12;
            return "Snowmobile";
        }
        if (str.contains("Tuk") && m25860b("Rickshaw")) {
            this.f24045J.setColor(this.f24058W.getInt("Rickshaw_color", -1));
            this.f24050O = 13;
            return "Rickshaw";
        }
        if (str.contains("PickUp") && m25860b("PickUp")) {
            this.f24045J.setColor(this.f24058W.getInt("PickUp_color", -1));
            this.f24050O = 14;
            return "PickUp";
        }
        if ((str.contains("MTLB") || str.contains("BRDM")) && m25860b("BRDM")) {
            this.f24045J.setColor(this.f24058W.getInt("BRDM_color", -1));
            this.f24050O = 15;
            return "BRDM";
        }
        if (str.contains("CoupeRB") && m25860b("Coupe RB")) {
            this.f24045J.setColor(this.f24058W.getInt("Coupe RB_color", -1));
            this.f24050O = 16;
            return "Coupe RB";
        }
        if (str.contains("glider") && m25860b("Glider")) {
            this.f24045J.setColor(this.f24058W.getInt("Glider_color", -1));
            this.f24050O = 17;
            return "Glider";
        }
        if (str.contains("LadaNiva") && m25860b("LadaNiva")) {
            this.f24045J.setColor(this.f24058W.getInt("LadaNiva_color", -1));
            this.f24050O = 18;
            return "LadaNiva";
        }
        if (str.contains("Bigfoot") && m25860b("Monster Truck")) {
            this.f24045J.setColor(this.f24058W.getInt("Monster Truck_color", -1));
            this.f24050O = 19;
            return "Monster Truck";
        }
        if (str.contains("VH_UTV") && m25860b("UTV")) {
            this.f24045J.setColor(this.f24058W.getInt("UTV_color", -1));
            this.f24050O = 20;
            return "UTV";
        }
        if (str.contains("ATV") && m25860b("Quad Bike")) {
            this.f24045J.setColor(this.f24058W.getInt("Quad Bike_color", -1));
            this.f24050O = 21;
            return "Quad Bike";
        }
        if (str.contains("Horse") && m25860b("Horse")) {
            this.f24045J.setColor(this.f24058W.getInt("Horse_color", -1));
            this.f24050O = 22;
            return "Horse";
        }
        if (str.contains("Blanc") && m25860b("Blanc")) {
            this.f24045J.setColor(this.f24058W.getInt("Blanc_color", -1));
            this.f24050O = 23;
            return "Blanc";
        }
        if (str.contains("PicoBus") && m25860b("Pico Bus")) {
            this.f24045J.setColor(this.f24058W.getInt("Pico Bus_color", -1));
            this.f24050O = 24;
            return "Pico Bus";
        }
        if (str.contains("AmphibiousBoat") && m25860b("Hovercraft")) {
            this.f24045J.setColor(this.f24058W.getInt("Hovercraft_color", -1));
            this.f24050O = 25;
            return "Hovercraft";
        }
        if (str.contains("LootTruck") && m25860b("Loot Truck")) {
            this.f24045J.setColor(this.f24058W.getInt("Loot Truck_color", -1));
            this.f24050O = 26;
            return "Loot Truck";
        }
        if (!str.contains("Roadster") || !m25860b("Roadster")) {
            return "";
        }
        this.f24045J.setColor(this.f24058W.getInt("Roadster_color", -1));
        this.f24050O = 27;
        return "Roadster";
    }

    /* JADX INFO: renamed from: g */
    private void m25859g() {
        Resources resources = getResources();
        this.f24054S.put(101001, new C3391b(resources.getString(R.string.akm), Color.argb(255, 255, 215, 0)));
        this.f24054S.put(101002, new C3391b(resources.getString(R.string.m16a4), Color.argb(255, 144, 238, 0)));
        this.f24054S.put(101003, new C3391b(resources.getString(R.string.scar_l), Color.argb(255, 144, 238, 0)));
        this.f24054S.put(101004, new C3391b(resources.getString(R.string.m416), Color.argb(255, 230, 40, 40)));
        this.f24054S.put(101005, new C3391b(resources.getString(R.string.groza), Color.argb(255, 255, 215, 0)));
        this.f24054S.put(101006, new C3391b(resources.getString(R.string.aug), Color.argb(255, 144, 238, 0)));
        this.f24054S.put(101007, new C3391b(resources.getString(R.string.qbz), Color.argb(255, 144, 238, 0)));
        this.f24054S.put(101008, new C3391b(resources.getString(R.string.m762), Color.argb(255, 255, 215, 0)));
        this.f24054S.put(101009, new C3391b(resources.getString(R.string.mk47), Color.argb(255, 255, 204, 153)));
        this.f24054S.put(101010, new C3391b(resources.getString(R.string.g36c), Color.argb(255, 144, 238, 0)));
        this.f24054S.put(101012, new C3391b(resources.getString(R.string.honeybadger), Color.argb(255, 255, 215, 0)));
        this.f24054S.put(101100, new C3391b(resources.getString(R.string.famas), Color.argb(255, 144, 238, 0)));
        this.f24054S.put(101101, new C3391b(resources.getString(R.string.asm), Color.argb(255, 144, 238, 0)));
        this.f24054S.put(101102, new C3391b(resources.getString(R.string.ace32), Color.argb(255, 255, 215, 0)));
        this.f24054S.put(102001, new C3391b(resources.getString(R.string.uzi), Color.argb(255, 255, 150, 0)));
        this.f24054S.put(102002, new C3391b(resources.getString(R.string.ump), Color.argb(255, 153, 255, 255)));
        this.f24054S.put(102003, new C3391b(resources.getString(R.string.vector), Color.argb(255, 255, 150, 0)));
        this.f24054S.put(102004, new C3391b(resources.getString(R.string.tommy), Color.argb(255, 153, 255, 255)));
        this.f24054S.put(102005, new C3391b(resources.getString(R.string.bizon), Color.argb(255, 255, 150, 0)));
        this.f24054S.put(102007, new C3391b(resources.getString(R.string.mp5k), Color.argb(255, 255, 150, 0)));
        this.f24054S.put(102008, new C3391b(resources.getString(R.string.js9), Color.argb(255, 255, 150, 0)));
        this.f24054S.put(102105, new C3391b(resources.getString(R.string.p90), Color.argb(255, 230, 40, 40)));
        this.f24054S.put(103001, new C3391b(resources.getString(R.string.kar98k), Color.argb(255, 178, 61, 255)));
        this.f24054S.put(103002, new C3391b(resources.getString(R.string.m24), Color.argb(255, 178, 61, 255)));
        this.f24054S.put(103003, new C3391b(resources.getString(R.string.awm), Color.argb(255, 178, 61, 255)));
        this.f24054S.put(103004, new C3391b(resources.getString(R.string.sks), Color.argb(255, 255, 204, 153)));
        this.f24054S.put(103005, new C3391b(resources.getString(R.string.vss), Color.argb(255, 255, 150, 0)));
        this.f24054S.put(103006, new C3391b(resources.getString(R.string.mini14), Color.argb(255, 255, 204, 153)));
        this.f24054S.put(103007, new C3391b(resources.getString(R.string.mk14), Color.argb(255, 255, 204, 153)));
        this.f24054S.put(103008, new C3391b(resources.getString(R.string.win94), Color.argb(255, 153, 255, 255)));
        this.f24054S.put(103009, new C3391b(resources.getString(R.string.slr), Color.argb(255, 255, 204, 153)));
        this.f24054S.put(103010, new C3391b(resources.getString(R.string.qbu), Color.argb(255, 255, 204, 153)));
        this.f24054S.put(103011, new C3391b(resources.getString(R.string.mosin), Color.argb(255, 178, 61, 255)));
        this.f24054S.put(103012, new C3391b(resources.getString(R.string.amr), Color.argb(255, 178, 61, 255)));
        this.f24054S.put(103100, new C3391b(resources.getString(R.string.mk12), Color.argb(255, 255, 204, 153)));
        this.f24054S.put(103102, new C3391b(resources.getString(R.string.dsr), Color.argb(255, 178, 61, 255)));
        this.f24054S.put(103103, new C3391b(resources.getString(R.string.m1), Color.argb(255, 178, 61, 255)));
        this.f24054S.put(10310301, new C3391b(resources.getString(R.string.m1), Color.argb(255, 178, 61, 255)));
        this.f24054S.put(104001, new C3391b(resources.getString(R.string.s686), Color.argb(255, 255, 102, 102)));
        this.f24054S.put(104002, new C3391b(resources.getString(R.string.s1897), Color.argb(255, 255, 102, 102)));
        this.f24054S.put(104003, new C3391b(resources.getString(R.string.s12k), Color.argb(255, 230, 40, 40)));
        this.f24054S.put(104004, new C3391b(resources.getString(R.string.dbs), Color.argb(255, 230, 40, 40)));
        this.f24054S.put(104101, new C3391b(resources.getString(R.string.m1014), Color.argb(255, 255, 102, 102)));
        this.f24054S.put(104102, new C3391b(resources.getString(R.string.ns2000), Color.argb(255, 230, 40, 40)));
        this.f24054S.put(105001, new C3391b(resources.getString(R.string.m249), Color.argb(255, 144, 238, 0)));
        this.f24054S.put(105002, new C3391b(resources.getString(R.string.dp28), Color.argb(255, 255, 215, 0)));
        this.f24054S.put(105010, new C3391b(resources.getString(R.string.mg3), Color.argb(255, 255, 215, 0)));
        this.f24054S.put(106004, new C3391b(resources.getString(R.string.p18c), Color.argb(255, 255, 192, 203)));
        this.f24054S.put(106007, new C3391b(resources.getString(R.string.flare_gun), Color.argb(255, 230, 40, 40)));
        this.f24054S.put(106008, new C3391b(resources.getString(R.string.skorpion), Color.argb(255, 255, 192, 203)));
        this.f24054S.put(106011, new C3391b(resources.getString(R.string.dual_mp7), Color.argb(255, 255, 192, 203)));
        this.f24054S.put(106012, new C3391b(resources.getString(R.string.welding_gun), Color.argb(255, 255, 192, 203)));
        this.f24054S.put(106013, new C3391b(resources.getString(R.string.stun_gun), Color.argb(255, 255, 192, 203)));
        this.f24054S.put(107001, new C3391b(resources.getString(R.string.crossbow), Color.argb(255, 255, 255, 255)));
        this.f24054S.put(107007, new C3391b(resources.getString(R.string.tactical_crossbow), Color.argb(255, 255, 255, 255)));
        this.f24054S.put(107008, new C3391b(resources.getString(R.string.explosive_bow), Color.argb(255, 255, 255, 255)));
        this.f24054S.put(107010, new C3391b(resources.getString(R.string.M79_smoke_grenade_launcher), Color.argb(255, 255, 192, 203)));
        this.f24054S.put(107011, new C3391b(resources.getString(R.string.mortar), Color.argb(255, 230, 40, 40)));
        this.f24054S.put(107005, new C3391b(resources.getString(R.string.panzer_faust), Color.argb(255, 230, 40, 40)));
        this.f24054S.put(301001, new C3391b(resources.getString(R.string.am9m), Color.argb(255, 255, 150, 0)));
        this.f24054S.put(302001, new C3391b(resources.getString(R.string.am762), Color.argb(255, 255, 215, 0)));
        this.f24054S.put(303001, new C3391b(resources.getString(R.string.am556), Color.argb(255, 144, 238, 0)));
        this.f24054S.put(304001, new C3391b(resources.getString(R.string.am12), Color.argb(255, 255, 102, 102)));
        this.f24054S.put(305001, new C3391b(resources.getString(R.string.am45), Color.argb(255, 153, 255, 255)));
        this.f24054S.put(306001, new C3391b(resources.getString(R.string.am300), Color.argb(255, 200, 200, 200)));
        this.f24054S.put(307001, new C3391b(resources.getString(R.string.arrow), Color.argb(255, 255, 255, 255)));
        this.f24054S.put(307004, new C3391b(resources.getString(R.string.smoke_ammo), Color.argb(255, 255, 255, 255)));
        this.f24054S.put(307100, new C3391b(resources.getString(R.string.electric_dart), Color.argb(255, 255, 192, 203)));
        this.f24054S.put(308001, new C3391b(resources.getString(R.string.flare), Color.argb(255, 230, 40, 40)));
        this.f24054S.put(203001, new C3391b(resources.getString(R.string.reddot), Color.argb(255, 0, 162, 255)));
        this.f24054S.put(203002, new C3391b(resources.getString(R.string.hollow), Color.argb(255, 0, 162, 255)));
        this.f24054S.put(203003, new C3391b(resources.getString(R.string.x2), Color.argb(255, 0, 162, 255)));
        this.f24054S.put(203004, new C3391b(resources.getString(R.string.x4), Color.argb(255, 0, 162, 255)));
        this.f24054S.put(203005, new C3391b(resources.getString(R.string.x8), Color.argb(255, 0, 162, 255)));
        this.f24054S.put(203014, new C3391b(resources.getString(R.string.x3), Color.argb(255, 0, 162, 255)));
        this.f24054S.put(203015, new C3391b(resources.getString(R.string.x6), Color.argb(255, 0, 162, 255)));
        this.f24054S.put(204006, new C3391b(resources.getString(R.string.ex_qd_smg), Color.argb(255, 255, 192, 203)));
        this.f24054S.put(204008, new C3391b(resources.getString(R.string.ex_qd_snp), Color.argb(255, 255, 192, 203)));
        this.f24054S.put(204011, new C3391b(resources.getString(R.string.ex_qd_ar), Color.argb(255, 230, 40, 40)));
        this.f24054S.put(501003, new C3391b(resources.getString(R.string.bag3), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(501006, new C3391b(resources.getString(R.string.bag3), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(501103, new C3391b(resources.getString(R.string.bag3), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(501106, new C3391b(resources.getString(R.string.bag3), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(501001, new C3391b(resources.getString(R.string.bag1), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(501004, new C3391b(resources.getString(R.string.bag1), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(501101, new C3391b(resources.getString(R.string.bag1), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(501104, new C3391b(resources.getString(R.string.bag1), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(501002, new C3391b(resources.getString(R.string.bag2), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(501005, new C3391b(resources.getString(R.string.bag2), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(501102, new C3391b(resources.getString(R.string.bag2), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(501105, new C3391b(resources.getString(R.string.bag2), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(503002, new C3391b(resources.getString(R.string.armor2), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(503005, new C3391b(resources.getString(R.string.armor2), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(503102, new C3391b(resources.getString(R.string.armor2), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(503105, new C3391b(resources.getString(R.string.armor2), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(503114, new C3391b(resources.getString(R.string.armor2), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(503001, new C3391b(resources.getString(R.string.armor1), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(503004, new C3391b(resources.getString(R.string.armor1), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(503101, new C3391b(resources.getString(R.string.armor1), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(503104, new C3391b(resources.getString(R.string.armor1), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(503113, new C3391b(resources.getString(R.string.armor1), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(503003, new C3391b(resources.getString(R.string.armor3), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(503006, new C3391b(resources.getString(R.string.armor3), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(503103, new C3391b(resources.getString(R.string.armor3), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(503106, new C3391b(resources.getString(R.string.armor3), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(503115, new C3391b(resources.getString(R.string.armor3), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(502002, new C3391b(resources.getString(R.string.helm2), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(502005, new C3391b(resources.getString(R.string.helm2), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(502102, new C3391b(resources.getString(R.string.helm2), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(502105, new C3391b(resources.getString(R.string.helm2), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(502001, new C3391b(resources.getString(R.string.helm1), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(502004, new C3391b(resources.getString(R.string.helm1), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(502101, new C3391b(resources.getString(R.string.helm1), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(502104, new C3391b(resources.getString(R.string.helm1), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(502003, new C3391b(resources.getString(R.string.helm3), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(502006, new C3391b(resources.getString(R.string.helm3), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(502103, new C3391b(resources.getString(R.string.helm3), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(502106, new C3391b(resources.getString(R.string.helm3), Color.argb(255, 255, 110, 200)));
        this.f24054S.put(501201, new C3391b(resources.getString(R.string.signal_jammer_backpack), Color.argb(255, 255, 192, 203)));
        this.f24054S.put(602002, new C3391b(resources.getString(R.string.smoke), Color.argb(255, 255, 255, 153)));
        this.f24054S.put(602003, new C3391b(resources.getString(R.string.molotov), Color.argb(255, 255, 255, 153)));
        this.f24054S.put(602004, new C3391b(resources.getString(R.string.grenade), Color.argb(255, 255, 255, 153)));
        this.f24054S.put(602036, new C3391b(resources.getString(R.string.spike_trap), Color.argb(255, 255, 192, 203)));
        this.f24054S.put(602123, new C3391b(resources.getString(R.string.sticky_bomb), Color.argb(255, 255, 255, 153)));
        this.f24054S.put(602211, new C3391b(resources.getString(R.string.emergency_cover_flare), Color.argb(255, 255, 192, 203)));
        this.f24054S.put(601001, new C3391b(resources.getString(R.string.drink), Color.argb(255, 144, 200, 155)));
        this.f24054S.put(601002, new C3391b(resources.getString(R.string.adrenaline), Color.argb(255, 144, 200, 155)));
        this.f24054S.put(601003, new C3391b(resources.getString(R.string.painkiller), Color.argb(255, 144, 200, 155)));
        this.f24054S.put(601004, new C3391b(resources.getString(R.string.bandage), Color.argb(255, 144, 200, 155)));
        this.f24054S.put(601005, new C3391b(resources.getString(R.string.firstAid), Color.argb(255, 144, 200, 155)));
        this.f24054S.put(601006, new C3391b(resources.getString(R.string.medkit), Color.argb(255, 144, 200, 155)));
        this.f24054S.put(601095, new C3391b(resources.getString(R.string.self_aed), Color.argb(255, 240, 75, 75)));
        this.f24054S.put(601096, new C3391b(resources.getString(R.string.battle_ready_kit), Color.argb(255, 144, 200, 155)));
        this.f24054S.put(108035, new C3391b(resources.getString(R.string.portable_med_pack), Color.argb(255, 144, 200, 155)));
        this.f24054S.put(3000324, new C3391b(resources.getString(R.string.shop_token), Color.argb(255, 255, 255, 255)));
        this.f24054S.put(107005, new C3391b(resources.getString(R.string.panzer_faust), Color.argb(255, 230, 40, 40)));
        this.f24054S.put(602069, new C3391b(resources.getString(R.string.emergency_pickup), Color.argb(255, 255, 192, 203)));
        this.f24054S.put(403045, new C3391b(resources.getString(R.string.ghillie_suit), Color.argb(255, 0, 255, 0)));
        this.f24054S.put(403187, new C3391b(resources.getString(R.string.ghillie_suit), Color.argb(255, 0, 255, 0)));
        this.f24054S.put(403188, new C3391b(resources.getString(R.string.ghillie_suit), Color.argb(255, 0, 255, 0)));
        this.f24054S.put(403989, new C3391b(resources.getString(R.string.ghillie_suit), Color.argb(255, 0, 255, 0)));
        this.f24054S.put(403990, new C3391b(resources.getString(R.string.ghillie_suit), Color.argb(255, 0, 255, 0)));
        this.f24054S.put(1702915, new C3391b(resources.getString(R.string.perk_voucher), -16711681));
        this.f24054S.put(601460, new C3391b(resources.getString(R.string.substitution_jutsu), -16711681));
        this.f24054S.put(601452, new C3391b(resources.getString(R.string.makeout_paradise), -16711681));
        this.f24054S.put(601451, new C3391b(resources.getString(R.string.ichiraku_ramen), -16711681));
        this.f24054S.put(108451, new C3391b(resources.getString(R.string.shuriken), -16711681));
        this.f24054S.put(601457, new C3391b(resources.getString(R.string.earth_style_mud_wall), -16711681));
        this.f24054S.put(601459, new C3391b(resources.getString(R.string.fire_style_great_fireball_jutsu), -16711681));
    }

    public static Bitmap getBitmapFromDrawable(Context context, int i6, Bitmap bitmap) {
        Drawable drawableM26048b = AbstractC3484a.m26048b(context, i6);
        if (!(drawableM26048b instanceof C0830g) && !(drawableM26048b instanceof VectorDrawable)) {
            return bitmap;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawableM26048b.getIntrinsicWidth(), drawableM26048b.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawableM26048b.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawableM26048b.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static Bitmap scale(Bitmap bitmap, int i6, int i7) {
        float f6 = i6;
        float f7 = i7;
        if (bitmap.getWidth() / f6 >= bitmap.getHeight() / f7) {
            i7 = (int) ((f6 / bitmap.getWidth()) * bitmap.getHeight());
        } else {
            i6 = (int) ((f7 / bitmap.getHeight()) * bitmap.getWidth());
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i6, i7, Bitmap.Config.ARGB_8888);
        float f8 = i6;
        float width = f8 / bitmap.getWidth();
        float f9 = i7;
        float height = f9 / bitmap.getHeight();
        float f10 = f8 / 2.0f;
        float f11 = f9 / 2.0f;
        Matrix matrix = new Matrix();
        matrix.setScale(width, height, f10, f11);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.setMatrix(matrix);
        canvas.drawBitmap(bitmap, f10 - (bitmap.getWidth() / 2), f11 - (bitmap.getHeight() / 2), new Paint(2));
        bitmap.recycle();
        return bitmapCreateBitmap;
    }

    public static void scaleimages(int i6, int i7, int i8, Context context) {
        try {
            int i9 = (i6 * 15) + 800;
            int i10 = (int) ((((double) i6) * 1.5d) + 450.0d);
            f24026X0 = scale(getBitmapFromDrawable(context, f24028Z0, BitmapFactory.decodeResource(context.getResources(), f24028Z0)), i9, i10);
            f24027Y0 = scale(getBitmapFromDrawable(context, f24029a1, BitmapFactory.decodeResource(context.getResources(), f24029a1)), i9, i10);
            for (int i11 = 0; i11 < f24013K0.length; i11++) {
                Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), f24013K0[i11]);
                int i12 = (i6 * 3) + 70;
                f24014L0[i11] = scale(bitmapDecodeResource, i12, i12);
                bitmapDecodeResource.recycle();
            }
        } catch (Exception unused) {
        }
    }

    public void ClearCanvas(Canvas canvas) {
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
    }

    public void DrawAimTargetLine(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8, float f9, float f10) {
        try {
            this.f24059a.setColor(Color.argb(i6, i7, i8, i9));
            this.f24059a.setStrokeWidth(f6);
            canvas.drawLine(f7, f8, f9, f10, this.f24059a);
        } catch (Exception unused) {
        }
    }

    public void DrawAimWarning(Canvas canvas, int i6, int i7, int i8, int i9, String str, float f6, float f7, float f8) {
        try {
            String str2 = "";
            for (String str3 : str.split("] ")) {
                String[] strArrSplit = str3.split(":");
                char[] cArr = new char[strArrSplit.length];
                for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                    cArr[i10] = (char) Integer.parseInt(strArrSplit[i10]);
                }
                String str4 = str2 + "[";
                String str5 = new String(cArr);
                if (str5.equals("Bot")) {
                    str5 = "AI";
                }
                str2 = (str4 + str5) + "] ";
            }
            this.f24065d.setColor(this.f24058W.getInt("aim_warning_color", -1));
            this.f24065d.setTextSize((f24006D0 / 1.5f) + 24.0f);
            this.f24094v.setTextSize((f24006D0 / 1.5f) + 24.0f);
            String str6 = this.f24074j0 + " " + str2;
            canvas.drawText(str6, f6, f7 - (f24006D0 / 1.5f), this.f24094v);
            canvas.drawText(str6, f6, f7 - (f24006D0 / 1.5f), this.f24065d);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0025 A[Catch: Exception -> 0x0045, TryCatch #0 {Exception -> 0x0045, blocks: (B:11:0x0011, B:13:0x0015, B:15:0x002e, B:14:0x0025), top: B:18:0x0011 }] */
    public void DrawBox(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8, float f9, float f10) {
        if ((!(i7 == 255) || !(i8 == 0)) || i9 != 0) {
            this.f24059a.setColor(Color.argb(i6, i7, i8, i9));
        } else {
            try {
                if (Startup.f22992f) {
                    this.f24059a.setColor(Color.argb(i6, i7, i8, i9));
                } else {
                    this.f24059a.setColor(this.f24058W.getInt("box_color", -65536));
                }
            } catch (Exception unused) {
                return;
            }
        }
        this.f24059a.setStrokeWidth((f24012J0 / 10.0f) + 1.0f);
        canvas.drawRect(f7, f8, f9, f10, this.f24059a);
    }

    public void DrawBoxLine(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8, float f9, float f10) {
        try {
            if ((!(i7 == 255) || !(i8 == 0)) || i9 != 0) {
                this.f24059a.setColor(Color.argb(i6, i7, i8, i9));
            } else {
                this.f24059a.setColor(this.f24058W.getInt("box_color", -65536));
            }
            this.f24059a.setStrokeWidth((f24012J0 / 10.0f) + 1.0f);
            canvas.drawLine(f7, f8, f9, f10, this.f24059a);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0025 A[Catch: Exception -> 0x00b8, TryCatch #0 {Exception -> 0x00b8, blocks: (B:11:0x0011, B:13:0x0015, B:15:0x002e, B:14:0x0025), top: B:18:0x0011 }] */
    public void DrawBoxLineBatch(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8, float f9, float f10) {
        if ((!(i7 == 255) || !(i8 == 0)) || i9 != 0) {
            this.f24059a.setColor(Color.argb(i6, i7, i8, i9));
        } else {
            try {
                if (Startup.f22992f) {
                    this.f24059a.setColor(Color.argb(i6, i7, i8, i9));
                } else {
                    this.f24059a.setColor(this.f24058W.getInt("box_color", -65536));
                }
            } catch (Exception unused) {
                return;
            }
        }
        this.f24059a.setStrokeWidth((f24012J0 / 10.0f) + 1.0f);
        float f11 = f7 - f8;
        float f12 = (f10 - f9) / 4.0f;
        float f13 = f9 + f12;
        canvas.drawLine(f11, f9, f11, f13, this.f24059a);
        float f14 = f10 - f12;
        canvas.drawLine(f11, f10, f11, f14, this.f24059a);
        float f15 = f7 + f8;
        canvas.drawLine(f15, f9, f15, f13, this.f24059a);
        canvas.drawLine(f15, f10, f15, f14, this.f24059a);
        float f16 = (2.0f * f8) / 3.0f;
        float f17 = f11 + f16;
        canvas.drawLine(f11, f9, f17, f9, this.f24059a);
        float f18 = f15 - f16;
        canvas.drawLine(f15, f9, f18, f9, this.f24059a);
        canvas.drawLine(f11, f10, f17, f10, this.f24059a);
        canvas.drawLine(f15, f10, f18, f10, this.f24059a);
    }

    public void DrawCircle(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8, float f9) {
        this.f24059a.setARGB(i6, i7, i8, i9);
        this.f24059a.setStrokeWidth(f9);
        canvas.drawCircle(f6, f7, f8, this.f24059a);
    }

    public void DrawCircle1(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8, float f9) {
        try {
            this.f24059a.setARGB(i6, i7, i8, i9);
            this.f24059a.setStrokeWidth(f9);
            canvas.drawCircle(f6, f7, f8, this.f24059a);
        } catch (Exception unused) {
        }
    }

    public void DrawCrosshair(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8, float f9, float f10) {
        try {
            this.f24059a.setColor(getContext().getSharedPreferences("savedSettings", 0).getInt("crosshair_color", -16777216));
            this.f24059a.setStrokeWidth(f6);
            canvas.drawLine(f7 - 25.0f, f8, f9 + 25.0f, f10, this.f24059a);
            canvas.drawLine(f7, f8 - 25.0f, f9, f10 + 25.0f, this.f24059a);
        } catch (Exception unused) {
        }
    }

    public void DrawDropItems(Canvas canvas, int[] iArr, int[] iArr2, float f6, float f7, float f8) {
        if (f6 < 100.0f) {
            try {
                List listAsList = Arrays.asList("AR", "LMG", "SMG", "Sniper", "Shotgun", "Ammo", "Throwables", "Gear", "Health", "Pistol", "Crossbow", "Melee", "Attachment", "Unknown");
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < 32; i6++) {
                    String strM25857e = m25857e(iArr[i6]);
                    if (strM25857e != null && !strM25857e.equals("")) {
                        arrayList.add(new Object[]{strM25857e, Integer.valueOf(iArr2[i6]), Integer.valueOf(listAsList.indexOf(m25855c(iArr[i6]))), Integer.valueOf(f24030u0.getColor())});
                    }
                }
                arrayList.sort(Comparator.comparingInt(new ToIntFunction() { // from class: com.ninjakernel.view.g0
                    @Override // java.util.function.ToIntFunction
                    public final int applyAsInt(Object obj) {
                        return ((Integer) ((Object[]) obj)[2]).intValue();
                    }
                }));
                int size = arrayList.size();
                int i7 = 40;
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    Object[] objArr = (Object[]) obj;
                    String str = (String) objArr[0];
                    int iIntValue = ((Integer) objArr[1]).intValue();
                    int iIntValue2 = ((Integer) objArr[3]).intValue();
                    if (iIntValue > 1) {
                        str = str + " : " + iIntValue;
                    }
                    f24030u0.setColor(iIntValue2);
                    float f9 = f8 + 10.0f + i7;
                    canvas.drawText(str, f7, f9, f24031v0);
                    canvas.drawText(str, f7, f9, f24030u0);
                    i7 += (f24008F0 / 10) + 17;
                }
            } catch (Exception unused) {
            }
        }
    }

    public void DrawExplosionRange(Canvas canvas, int i6, int i7, int i8, int i9, float[] fArr) {
        if (fArr != null) {
            try {
                if (fArr.length < 4) {
                    return;
                }
                this.f24059a.setStrokeWidth(1.5f);
                this.f24059a.setColor(-65536);
                int i10 = 0;
                while (i10 < fArr.length - 2) {
                    int i11 = i10 + 2;
                    canvas.drawLine(fArr[i10], fArr[i10 + 1], fArr[i11], fArr[i10 + 3], this.f24059a);
                    i10 = i11;
                }
                canvas.drawLine(fArr[fArr.length - 2], fArr[fArr.length - 1], fArr[0], fArr[1], this.f24059a);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c A[Catch: Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:11:0x0013, B:13:0x0017, B:15:0x0035, B:14:0x002c), top: B:18:0x0013 }] */
    public void DrawFilledCircle(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8, int i10) {
        if ((!(i7 == 255) || !(i8 == 0)) || i9 != 0) {
            this.f24061b.setColor(Color.argb(130, i7, i8, i9));
        } else {
            try {
                if (Startup.f22992f) {
                    this.f24061b.setColor(Color.argb(130, i7, i8, i9));
                } else {
                    this.f24061b.setColor(this.f24058W.getInt("edgemark_color", -65536));
                    this.f24061b.setAlpha(130);
                }
            } catch (Exception unused) {
                return;
            }
        }
        canvas.drawCircle(f6, f7, f8 + f24006D0, this.f24061b);
    }

    public void DrawFilledCircleRadar(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8) {
        this.f24061b.setColor(Color.rgb(i7, i8, i9));
        this.f24061b.setAlpha(i6);
        canvas.drawCircle(f6, f7, f8, this.f24061b);
    }

    public void DrawFilledCircleRadarDots(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8) {
        this.f24061b.setColor(Color.rgb(i7, i8, i9));
        this.f24061b.setAlpha(255);
        if (i7 == 255 && i8 == 255 && i9 == 255) {
            this.f24089s.setColor(-16777216);
        } else {
            this.f24089s.setColor(-1);
        }
        canvas.drawCircle(f6, f7, 1.5f + f8, this.f24089s);
        canvas.drawCircle(f6, f7, f8, this.f24061b);
    }

    public void DrawFilledRect(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8, float f9) {
        try {
            this.f24061b.setColor(Color.rgb(i7, i8, i9));
            this.f24061b.setAlpha(i6);
            int i10 = f24006D0;
            this.f24055T = new Rect(((((((int) f6) - 15) - i10) - i10) - i10) + 12, ((int) f7) + 15, ((((((int) f8) + 15) + i10) + i10) + i10) - 12, ((((int) f9) + 10) + i10) - 4);
            GradientDrawable gradientDrawable = new GradientDrawable();
            this.f24056U = gradientDrawable;
            gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
            this.f24056U.setColors(this.f24057V);
            this.f24056U.setShape(0);
            this.f24056U.setBounds(this.f24055T);
            canvas.save();
            this.f24056U.setGradientType(0);
            this.f24056U.draw(canvas);
            canvas.restore();
        } catch (Exception unused) {
        }
    }

    public void DrawFilledRect3(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8, float f9, float f10) {
        try {
            if (i7 == 30 && i8 == 30 && i9 == 30) {
                this.f24061b.setColor(this.f24058W.getInt("knocked_health_color", Color.argb(150, 30, 30, 30)));
            } else if (i8 != 200 || Startup.f22993m == 2) {
                this.f24061b.setColor(Color.argb(i6, i7, i8, i9));
            } else {
                this.f24061b.setColor(this.f24058W.getInt("health_color", Color.argb(150, 0, 200, 70)));
            }
            int i10 = f24006D0;
            int i11 = f24006D0;
            int i12 = f24007E0;
            canvas.drawRoundRect(new RectF(((f6 - (i11 + 15)) - i11) - i11, (((f7 - (i11 + 36)) - i11) - i12) - 6.0f, (((f8 + (i11 + 15)) + i11) + i11) - ((((((i10 + 15) + i10) + i10) * (100.0f - f10)) / 100.0f) * 2.0f), (f9 - (i11 + 20)) - i12), 0.0f, 0.0f, this.f24061b);
        } catch (Exception unused) {
        }
    }

    public void DrawFilledRectBot(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8, float f9) {
        try {
            int i10 = f24006D0;
            this.f24055T = new Rect((int) f6, ((int) f7) + 15, (((((int) f8) + i10) + i10) + i10) - 12, ((((int) f9) + 10) + i10) - 4);
            GradientDrawable gradientDrawable = new GradientDrawable();
            this.f24056U = gradientDrawable;
            gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
            this.f24056U.setColors(new int[]{Color.argb(255, i7, i8, i9), Color.argb(255, i7, i8, i9), 0});
            this.f24056U.setShape(0);
            this.f24056U.setBounds(this.f24055T);
            canvas.save();
            this.f24056U.setGradientType(0);
            this.f24056U.draw(canvas);
            canvas.restore();
        } catch (Exception unused) {
        }
    }

    public void DrawFilledRectCount(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8, float f9) {
        try {
            int i10 = f24006D0;
            this.f24055T = new Rect((((((int) f6) - i10) - i10) - i10) + 12, ((int) f7) + 15, (((((int) f8) + i10) + i10) + i10) - 12, ((((int) f9) + 10) + i10) - 4);
            GradientDrawable gradientDrawable = new GradientDrawable();
            this.f24056U = gradientDrawable;
            gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
            this.f24056U.setColors(new int[]{0, Color.argb(255, i7, i8, i9), 0});
            this.f24056U.setShape(0);
            this.f24056U.setBounds(this.f24055T);
            canvas.save();
            this.f24056U.setGradientType(0);
            this.f24056U.draw(canvas);
            canvas.restore();
        } catch (Exception unused) {
        }
    }

    public void DrawFilledRectKnocked(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8, float f9) {
        try {
            int i10 = f24006D0;
            this.f24055T = new Rect(((int) f6) - i10, ((int) f7) + 15, ((int) f8) + i10, ((int) f9) + 10 + i10);
            this.f24061b.setARGB(i6, i7, i8, i9);
            canvas.drawRect(this.f24055T, this.f24061b);
        } catch (Exception unused) {
        }
    }

    public void DrawFilledRectPlayer(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8, float f9) {
        try {
            int i10 = f24006D0;
            this.f24055T = new Rect(((((((int) f6) - 15) - i10) - i10) - i10) + 12, ((int) f7) + 15, (int) f8, ((((int) f9) + 10) + i10) - 4);
            GradientDrawable gradientDrawable = new GradientDrawable();
            this.f24056U = gradientDrawable;
            gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
            this.f24056U.setColors(new int[]{0, Color.argb(255, i7, i8, i9), Color.argb(255, i7, i8, i9)});
            this.f24056U.setShape(0);
            this.f24056U.setBounds(this.f24055T);
            canvas.save();
            this.f24056U.setGradientType(0);
            this.f24056U.draw(canvas);
            canvas.restore();
        } catch (Exception unused) {
        }
    }

    public void DrawFilledRectVertical(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8, float f9) {
        try {
            if (i7 == 2) {
                this.f24061b.setColor(this.f24058W.getInt("knocked_health_color", Color.argb(200, 2, 204, 254)));
            } else if (i8 == 200) {
                this.f24061b.setColor(this.f24058W.getInt("health_color", Color.argb(200, 0, 255, 128)));
            } else {
                this.f24061b.setColor(Color.argb(i6, i7, i8, i9));
            }
            canvas.drawRect(f6, f7, f8, f9, this.f24061b);
        } catch (Exception unused) {
        }
    }

    public void DrawFilledRectt(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8, float f9) {
        try {
            int i10 = f24006D0;
            this.f24055T = new Rect(((((int) f6) - i10) - i10) - i10, ((((int) f7) + 15) - i10) + i10, ((int) f8) + i10 + i10 + i10, ((int) f9) + 1 + i10);
            GradientDrawable gradientDrawable = new GradientDrawable();
            this.f24056U = gradientDrawable;
            gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
            this.f24056U.setColors(new int[]{0, Color.argb(255, 255, 165, 0), 0});
            this.f24056U.setShape(0);
            this.f24056U.setBounds(this.f24055T);
            canvas.save();
            this.f24056U.setGradientType(0);
            this.f24056U.draw(canvas);
            canvas.restore();
        } catch (Exception unused) {
        }
    }

    public void DrawGameInfo(Canvas canvas, int i6, int i7, int i8, int i9, String str, float f6, float f7) {
        try {
            String[] strArrSplit = str.split("-");
            if (strArrSplit[0].equals("0")) {
                return;
            }
            this.f24063c.setARGB(i6, i7, i8, i9);
            this.f24063c.setTextSize((f24006D0 / 3) + 24);
            this.f24094v.setTextSize((f24006D0 / 3) + 24);
            Paint paint = this.f24063c;
            Paint.Align align = Paint.Align.LEFT;
            paint.setTextAlign(align);
            this.f24094v.setTextAlign(align);
            canvas.drawText(this.f24064c0 + " : " + strArrSplit[0], f6, f7, this.f24094v);
            canvas.drawText(this.f24064c0 + " : " + strArrSplit[0], f6, f7, this.f24063c);
            float f8 = f7 + 25.0f + ((float) (f24006D0 / 2));
            canvas.drawText(this.f24068e0 + " : " + strArrSplit[2], f6, f8, this.f24094v);
            canvas.drawText(this.f24068e0 + " : " + strArrSplit[2], f6, f8, this.f24063c);
            float f9 = f8 + 25.0f + ((float) (f24006D0 / 2));
            canvas.drawText(this.f24066d0 + " : " + strArrSplit[1], f6, f9, this.f24094v);
            canvas.drawText(this.f24066d0 + " : " + strArrSplit[1], f6, f9, this.f24063c);
            float f10 = f9 + 25.0f + ((float) (f24006D0 / 2));
            canvas.drawText(this.f24070f0 + " : " + strArrSplit[3], f6, f10, this.f24094v);
            canvas.drawText(this.f24070f0 + " : " + strArrSplit[3], f6, f10, this.f24063c);
            Paint paint2 = this.f24063c;
            Paint.Align align2 = Paint.Align.CENTER;
            paint2.setTextAlign(align2);
            this.f24094v.setTextAlign(align2);
        } catch (Exception unused) {
        }
    }

    public void DrawGrenade(Canvas canvas, int i6, int i7, int i8, int i9, String str, float f6, float f7, float f8, float f9, float f10, int i10) {
        try {
            int i11 = (f24006D0 / 4) + 15;
            if (f10 > 0.0f && f10 < 1.0f) {
                float f11 = i11;
                RectF rectF = new RectF(f7 - f11, f8 - f11, f7 + f11, f11 + f8);
                float f12 = f10 * 360.0f;
                this.f24083p.setStrokeWidth((f24006D0 / 4) + 10);
                if (i10 == 4) {
                    this.f24083p.setColor(-16777216);
                } else {
                    this.f24083p.setColor(-1);
                }
                canvas.drawArc(rectF, -90.0f, f12, false, this.f24083p);
            }
            this.f24061b.setARGB(i6, i7, i8, i9);
            if (i10 == 3 || i10 == 4 || i10 == 5) {
                this.f24067e.setColor(-16777216);
            } else {
                this.f24067e.setColor(-1);
            }
            this.f24067e.setTextSize((f24006D0 / 2) + 16);
            canvas.drawCircle(f7, f8, i11, this.f24061b);
            canvas.drawText("" + Math.round(f6), f7, 6.0f + f8 + (f24006D0 / 6), this.f24067e);
        } catch (Exception unused) {
        }
    }

    public void DrawGrenadeMolotoveLine(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8, float f9, float f10) {
        float f11 = f9 - f7;
        float f12 = f10 - f8;
        try {
            float fSqrt = (float) Math.sqrt((f11 * f11) + (f12 * f12));
            this.f24077m.setColor(Color.rgb(i7, i8, i9));
            this.f24077m.setAlpha(i6);
            this.f24077m.setStrokeWidth(2.0f);
            canvas.drawLine(f7, f8 + 60.0f + f24006D0, f9 - ((f11 / fSqrt) * 15.0f), f10 - ((f12 / fSqrt) * 15.0f), this.f24077m);
        } catch (Exception unused) {
        }
    }

    public void DrawHead(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8) {
        try {
            if (i7 == 255 && i8 == 0 && i9 == 0) {
                this.f24061b.setColor(this.f24058W.getInt("head_color", -65536));
            } else {
                this.f24061b.setARGB(i6, i7, i8, i9);
            }
            this.f24061b.setAlpha(150);
            canvas.drawCircle(f6, f7, f8, this.f24061b);
        } catch (Exception unused) {
        }
    }

    public void DrawHeadVIS(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8) {
        try {
            if (i7 == 255 && i8 == 0 && i9 == 0) {
                this.f24061b.setColor(this.f24058W.getInt("enemy_cover_skeleton_color", -16711936));
            } else if (i7 == 0 && i8 == 255 && i9 == 0) {
                this.f24061b.setColor(this.f24058W.getInt("enemy_visible_skeleton_color", -65536));
            } else if (i7 == 255 && i8 == 255 && i9 == 255) {
                this.f24061b.setColor(this.f24058W.getInt("bot_cover_skeleton_color", -1));
            } else {
                this.f24061b.setColor(this.f24058W.getInt("bot_visible_skeleton_color", -256));
            }
            this.f24061b.setAlpha(150);
            canvas.drawCircle(f6, f7, f8, this.f24061b);
        } catch (Exception unused) {
        }
    }

    public void DrawItemsBatch(Canvas canvas, int i6, String[] strArr, float[] fArr, float[] fArr2, float[] fArr3) {
        for (int i7 = 0; i7 < i6; i7++) {
            try {
                String strM25856d = m25856d(strArr[i7]);
                if (!strM25856d.isEmpty()) {
                    canvas.drawText(strM25856d + " [" + ((int) fArr[i7]) + "M]", fArr2[i7], fArr3[i7] + (f24008F0 / 3.5f), f24024V0);
                    canvas.drawText(strM25856d + " [" + ((int) fArr[i7]) + "M]", fArr2[i7], fArr3[i7] + (f24008F0 / 3.5f), f24025W0);
                }
            } catch (Exception unused) {
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0025 A[Catch: Exception -> 0x005b, TryCatch #0 {Exception -> 0x005b, blocks: (B:11:0x0011, B:13:0x0015, B:15:0x002e, B:14:0x0025), top: B:18:0x0011 }] */
    public void DrawLine(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8, float f9, float f10) {
        if ((!(i7 == 255) || !(i8 == 0)) || i9 != 0) {
            this.f24059a.setColor(Color.argb(i6, i7, i8, i9));
        } else {
            try {
                if (Startup.f22992f) {
                    this.f24059a.setColor(Color.argb(i6, i7, i8, i9));
                } else {
                    this.f24059a.setColor(this.f24058W.getInt("line_color", -65536));
                }
            } catch (Exception unused) {
                return;
            }
        }
        this.f24059a.setStrokeWidth((f24011I0 / 10.0f) + 1.0f);
        int i10 = f24006D0;
        canvas.drawLine(f7, i10 + f8 + 8.0f, f9, ((((f10 - 40.0f) - 4.0f) - i10) - i10) - f24007E0, this.f24059a);
    }

    public void DrawLineVertical(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8, float f9, float f10) {
        try {
            if ((!(i7 == 255) || !(i8 == 0)) || i9 != 0) {
                this.f24059a.setColor(Color.argb(i6, i7, i8, i9));
            } else {
                this.f24059a.setColor(this.f24058W.getInt("line_color", -65536));
            }
            this.f24059a.setStrokeWidth((f24011I0 / 10.0f) + 1.0f);
            canvas.drawLine(f7, f24006D0 + f8 + 8.0f, f9, f10, this.f24059a);
        } catch (Exception unused) {
        }
    }

    public void DrawMortar(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8) {
        try {
            this.f24063c.setColor(Color.argb(255, 240, 75, 75));
            this.f24063c.setTextSize((f24006D0 / 2) + 21);
            this.f24094v.setTextSize((f24006D0 / 2) + 21);
            this.f24059a.setStrokeWidth(1.5f);
            this.f24059a.setARGB(i6, i7, i8, i9);
            canvas.drawLine(getWidth() / 2, (getHeight() / 8) + 60 + f24006D0, f6, f7, this.f24059a);
            canvas.drawCircle(f6, f7, 5.0f, this.f24059a);
            canvas.drawText(" [" + ((int) f8) + "M]", f6, f7 + 25.0f, this.f24063c);
        } catch (Exception unused) {
        }
    }

    public void DrawMortarWarning(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, int i10, float f8, float f9) {
        try {
            this.f24081o.setColor(-1);
            this.f24081o.setTextSize(f24006D0 + 37);
            this.f24081o.setFakeBoldText(true);
            canvas.drawBitmap(f24026X0, (canvas.getWidth() - f24026X0.getWidth()) / 2.0f, f7, (Paint) null);
            canvas.drawText(i10 + " " + this.f24082o0 + " " + ((int) f8) + "m", canvas.getWidth() / 2, f7 + 45.0f + f24006D0, this.f24081o);
        } catch (Exception unused) {
        }
    }

    public void DrawName(Canvas canvas, int i6, int i7, int i8, int i9, String str, int i10, float f6, float f7, float f8) {
        try {
            String[] strArrSplit = str.split(":");
            char[] cArr = new char[strArrSplit.length];
            for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                cArr[i11] = (char) Integer.parseInt(strArrSplit[i11]);
            }
            String str2 = new String(cArr);
            this.f24047L.setColor(this.f24043H[i10 % 8].getColor(i10 % 8, -16711936));
            this.f24047L.setTextSize(f24006D0 + 16);
            this.f24048M.setTextSize(f24006D0 + 16);
            this.f24063c.setColor(this.f24058W.getInt("name_color", -1));
            this.f24063c.setTextSize(f24006D0 + 15);
            this.f24094v.setTextSize(f24006D0 + 15);
            int i12 = f24006D0;
            canvas.drawText(str2, f6, (((f7 - i12) - (i12 / 5)) - f24007E0) - 3.0f, this.f24094v);
            int i13 = f24006D0;
            canvas.drawText(str2, f6, (((f7 - i13) - (i13 / 5)) - f24007E0) - 3.0f, this.f24063c);
            float fMeasureText = this.f24063c.measureText(str2) / 2.0f;
            String strValueOf = String.valueOf(i10);
            float f9 = (f6 - fMeasureText) - 16.0f;
            int i14 = f24006D0;
            canvas.drawText(strValueOf, f9, (((f7 - i14) - (i14 / 5)) - f24007E0) - 3.0f, this.f24048M);
            String strValueOf2 = String.valueOf(i10);
            int i15 = f24006D0;
            canvas.drawText(strValueOf2, f9, (((f7 - i15) - (i15 / 5)) - f24007E0) - 3.0f, this.f24047L);
        } catch (Exception unused) {
        }
    }

    public void DrawNameBot(Canvas canvas, int i6, int i7, int i8, int i9, String str, int i10, float f6, float f7, float f8) {
        try {
            this.f24063c.setColor(this.f24058W.getInt("name_color", -1));
            this.f24063c.setTextSize(f24006D0 + 15);
            this.f24094v.setTextSize(f24006D0 + 15);
            int i11 = f24006D0;
            canvas.drawText("[AI]", f6, (((f7 - i11) - (i11 / 5)) - f24007E0) - 3.0f, this.f24094v);
            int i12 = f24006D0;
            canvas.drawText("[AI]", f6, (((f7 - i12) - (i12 / 5)) - f24007E0) - 3.0f, this.f24063c);
        } catch (Exception unused) {
        }
    }

    public void DrawNameBotVertical(Canvas canvas, int i6, int i7, int i8, int i9, String str, int i10, float f6, float f7, float f8) {
        try {
            this.f24063c.setColor(this.f24058W.getInt("name_color", -1));
            this.f24063c.setTextSize(f24006D0 + 15);
            this.f24094v.setTextSize(f24006D0 + 15);
            float f9 = f7 + 23.0f;
            canvas.drawText("[AI]", f6, f9 - f24007E0, this.f24094v);
            canvas.drawText("[AI]", f6, f9 - f24007E0, this.f24063c);
        } catch (Exception unused) {
        }
    }

    public void DrawNameTeam(Canvas canvas, int i6, int i7, int i8, int i9, String str, int i10, float f6, float f7, float f8) {
        try {
            String[] strArrSplit = str.split(":");
            char[] cArr = new char[strArrSplit.length];
            for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                cArr[i11] = (char) Integer.parseInt(strArrSplit[i11]);
            }
            String str2 = new String(cArr);
            this.f24047L.setColor(this.f24058W.getInt("name_color", -1));
            this.f24047L.setTextSize(f24006D0 + 15);
            this.f24048M.setTextSize(f24006D0 + 15);
            this.f24063c.setColor(this.f24058W.getInt("name_color", -1));
            this.f24063c.setTextSize(f24006D0 + 14);
            this.f24094v.setTextSize(f24006D0 + 14);
            int i12 = f24006D0;
            canvas.drawText(str2, f6, ((f7 - i12) - (i12 / 5)) - f24007E0, this.f24094v);
            int i13 = f24006D0;
            canvas.drawText(str2, f6, ((f7 - i13) - (i13 / 5)) - f24007E0, this.f24063c);
            float fMeasureText = this.f24063c.measureText(str2) / 2.0f;
            String strValueOf = String.valueOf(i10);
            float f9 = (f6 - fMeasureText) - 16.0f;
            int i14 = f24006D0;
            canvas.drawText(strValueOf, f9, ((f7 - i14) - (i14 / 5)) - f24007E0, this.f24048M);
            String strValueOf2 = String.valueOf(i10);
            int i15 = f24006D0;
            canvas.drawText(strValueOf2, f9, ((f7 - i15) - (i15 / 5)) - f24007E0, this.f24047L);
        } catch (Exception unused) {
        }
    }

    public void DrawNameVertical(Canvas canvas, int i6, int i7, int i8, int i9, String str, String str2, int i10, float f6, float f7, float f8) {
        try {
            String[] strArrSplit = str.split(":");
            char[] cArr = new char[strArrSplit.length];
            for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                cArr[i11] = (char) Integer.parseInt(strArrSplit[i11]);
            }
            String str3 = new String(cArr);
            this.f24047L.setColor(this.f24043H[i10 % 8].getColor(i10 % 8, -16711936));
            this.f24047L.setTextSize(f24006D0 + 15);
            this.f24048M.setTextSize(f24006D0 + 15);
            this.f24063c.setColor(this.f24058W.getInt("name_color", -1));
            this.f24063c.setTextSize(f24006D0 + 14);
            this.f24094v.setTextSize(f24006D0 + 14);
            float fMeasureText = this.f24063c.measureText(str3) / 2.0f;
            float f9 = (!f24022T0 || f24034y0) ? f6 + ((fMeasureText / 2.0f) - 5.0f) + ((f24006D0 / 6.0f) / 2.0f) : f6;
            float f10 = f7 + 23.0f;
            canvas.drawText(str3, f9, f10 - f24007E0, this.f24094v);
            canvas.drawText(str3, f9, f10 - f24007E0, this.f24063c);
            float f11 = f9 - fMeasureText;
            canvas.drawText(String.valueOf(i10), (f11 - (f24006D0 / 4.5f)) - 13.0f, f10 - f24007E0, this.f24048M);
            canvas.drawText(String.valueOf(i10), (f11 - (f24006D0 / 4.5f)) - 13.0f, f10 - f24007E0, this.f24047L);
            if (!f24022T0 || f24034y0) {
                return;
            }
            String[] strArrSplit2 = str2.split(":");
            char[] cArr2 = new char[strArrSplit2.length];
            for (int i12 = 0; i12 < strArrSplit2.length; i12++) {
                cArr2[i12] = (char) Integer.parseInt(strArrSplit2[i12]);
            }
            String str4 = new String(cArr2);
            this.f24063c.setTextSize(f24006D0 + 17.6f);
            canvas.drawText(AbstractC3409h0.m25877a(str4), f9 + fMeasureText + (f24006D0 / 4.0f) + 14.0f, (f7 + 24.0f) - f24007E0, this.f24063c);
        } catch (Exception unused) {
        }
    }

    public void DrawNation(Canvas canvas, int i6, int i7, int i8, int i9, String str, int i10, float f6, float f7, float f8) {
        try {
            String[] strArrSplit = str.split(":");
            char[] cArr = new char[strArrSplit.length];
            for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                cArr[i11] = (char) Integer.parseInt(strArrSplit[i11]);
            }
            String str2 = new String(cArr);
            this.f24063c.setARGB(i6, i7, i8, i9);
            this.f24063c.setTextSize((f8 + f24006D0) - 4.0f);
            String strM25877a = AbstractC3409h0.m25877a(str2);
            int i12 = f24006D0;
            canvas.drawText(strM25877a, ((float) (((double) f6) + (((double) i12) * 3.7d))) - 25.0f, ((f7 - i12) - (i12 / 5)) - f24007E0, this.f24063c);
        } catch (Exception unused) {
        }
    }

    public void DrawRadarLine(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8, float f9, float f10) {
        this.f24059a.setColor(Color.rgb(i7, i8, i9));
        this.f24059a.setAlpha(i6);
        this.f24059a.setStrokeWidth(f6);
        canvas.drawLine(f7, f8, f9, f10, this.f24059a);
    }

    public void DrawRect2(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8, float f9, float f10) {
        try {
            this.f24059a.setStrokeWidth(1.5f);
            this.f24059a.setColor(Color.rgb(i7, i8, i9));
            this.f24059a.setAlpha(180);
            int i10 = f24006D0;
            int i11 = f24007E0;
            canvas.drawRoundRect(new RectF(((f7 - (i10 + 15)) - i10) - i10, (((f8 - (i10 + 36)) - i10) - i11) - 6.0f, f9 + i10 + 15 + i10 + i10, (f10 - (i10 + 20)) - i11), 0.0f, 0.0f, this.f24059a);
        } catch (Exception unused) {
        }
    }

    public void DrawRectVertical(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8, float f9, float f10) {
        try {
            this.f24059a.setStrokeWidth(f6);
            this.f24059a.setColor(Color.argb(i6, i7, i8, i9));
            canvas.drawRect(f7, f8, f9, f10, this.f24059a);
        } catch (Exception unused) {
        }
    }

    public void DrawRedZoneLine(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8, float f9, float f10) {
        try {
            this.f24077m.setColor(Color.argb(i6, i7, i8, i9));
            this.f24077m.setStrokeWidth(2.0f);
            canvas.drawLine(f7, 60.0f + f8 + f24006D0, f9, f10, this.f24077m);
        } catch (Exception unused) {
        }
    }

    public void DrawRedZoneRocket(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8, float f9) {
        try {
            this.f24067e.setARGB(i6, i7, i8, i9);
            this.f24067e.setTextSize((f24006D0 / 2) + 20);
            this.f24059a.setStrokeWidth(1.5f);
            this.f24059a.setARGB(i6, i7, i8, i9);
            canvas.drawCircle(f7, f8, 5.0f, this.f24059a);
            canvas.drawText(this.f24084p0 + " [" + Math.round(f6) + "M]", f7, f8 + 25.0f + (f24006D0 / 10.0f), this.f24067e);
        } catch (Exception unused) {
        }
    }

    public void DrawRedZoneWarning(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7) {
        try {
            this.f24081o.setColor(-1);
            this.f24081o.setTextSize(f24006D0 + 37);
            this.f24081o.setFakeBoldText(true);
            canvas.drawBitmap(f24027Y0, (canvas.getWidth() - f24027Y0.getWidth()) / 2.0f, f7, (Paint) null);
            canvas.drawText(this.f24073i0, canvas.getWidth() / 2, f7 + 45.0f + f24006D0, this.f24081o);
        } catch (Exception unused) {
        }
    }

    public void DrawReddot(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8) {
        try {
            if ((!(i7 == 255) || !(i8 == 0)) || i9 != 0) {
                this.f24061b.setColor(Color.argb(i6, i7, i8, i9));
            } else {
                this.f24061b.setColor(this.f24058W.getInt("skeleton_color", -65536));
            }
            canvas.drawCircle(f6, f7, f8, this.f24061b);
        } catch (Exception unused) {
        }
    }

    public void DrawReviveTime(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8) {
        try {
            int i10 = f24006D0;
            int i11 = (i10 / 3) + 14;
            float f9 = f7 - (i10 * 2.7f);
            if (f8 > 0.0f && f8 < 1.0f) {
                float f10 = i11;
                this.f24083p.setStrokeWidth((f24006D0 / 4) + 11);
                this.f24083p.setColor(Color.rgb(255, 128, 0));
                canvas.drawArc(new RectF(f6 - f10, f9 - f10, f6 + f10, f10 + f9), -90.0f, f8 * 360.0f, false, this.f24083p);
            }
            this.f24061b.setColor(-1);
            canvas.drawCircle(f6, f9, i11, this.f24061b);
            int i12 = f24006D0;
            canvas.drawLine((f6 - 10.0f) - (i12 / 4), f9, f6 + 10.0f + (i12 / 4), f9, this.f24093u);
            int i13 = f24006D0;
            canvas.drawLine(f6, (f9 - 10.0f) - (i13 / 4), f6, f9 + 10.0f + (i13 / 4), this.f24093u);
        } catch (Exception unused) {
        }
    }

    public void DrawSkeleton(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8, float f9, float f10) {
        try {
            if (i7 == 255 && i8 == 0 && i9 == 0) {
                this.f24059a.setColor(this.f24058W.getInt("skeleton_color", -65536));
            } else {
                this.f24059a.setARGB(i6, i7, i8, i9);
            }
            this.f24059a.setStrokeWidth((f24010H0 / 10.0f) + 1.0f);
            canvas.drawLine(f7, f8, f9, f10, this.f24059a);
        } catch (Exception unused) {
        }
    }

    public void DrawSkeletonBatch(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
        try {
            if (i7 == 255 && i8 == 0 && i9 == 0) {
                this.f24059a.setColor(this.f24058W.getInt("skeleton_color", -65536));
                this.f24061b.setColor(this.f24058W.getInt("skeleton_color", -65536));
            } else {
                this.f24059a.setARGB(i6, i7, i8, i9);
                this.f24061b.setColor(Color.argb(i6, i7, i8, i9));
            }
            this.f24059a.setStrokeWidth((f24010H0 / 10.0f) + 1.0f);
            canvas.drawLine(fArr[0], fArr2[0], fArr3[0], fArr4[0], this.f24059a);
            canvas.drawLine(fArr[1], fArr2[1], fArr3[1], fArr4[1], this.f24059a);
            canvas.drawLine(fArr[2], fArr2[2], fArr3[2], fArr4[2], this.f24059a);
            canvas.drawLine(fArr[3], fArr2[3], fArr3[3], fArr4[3], this.f24059a);
            canvas.drawLine(fArr[4], fArr2[4], fArr3[4], fArr4[4], this.f24059a);
            canvas.drawLine(fArr[5], fArr2[5], fArr3[5], fArr4[5], this.f24059a);
            canvas.drawLine(fArr[6], fArr2[6], fArr3[6], fArr4[6], this.f24059a);
            canvas.drawLine(fArr[7], fArr2[7], fArr3[7], fArr4[7], this.f24059a);
            canvas.drawLine(fArr[8], fArr2[8], fArr3[8], fArr4[8], this.f24059a);
            canvas.drawLine(fArr[9], fArr2[9], fArr3[9], fArr4[9], this.f24059a);
            canvas.drawLine(fArr[10], fArr2[10], fArr3[10], fArr4[10], this.f24059a);
            canvas.drawLine(fArr[11], fArr2[11], fArr3[11], fArr4[11], this.f24059a);
            canvas.drawLine(fArr[12], fArr2[12], fArr3[12], fArr4[12], this.f24059a);
            canvas.drawLine(fArr[13], fArr2[13], fArr3[13], fArr4[13], this.f24059a);
            canvas.drawLine(fArr[14], fArr2[14], fArr3[14], fArr4[14], this.f24059a);
            canvas.drawCircle(fArr3[2], fArr4[2], 47.0f / f6, this.f24061b);
        } catch (Exception unused) {
        }
    }

    public void DrawSkeletonBatchVIS(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, boolean[] zArr, boolean z5) {
        try {
            this.f24059a.setStrokeWidth((f24010H0 / 10.0f) + 1.0f);
            for (int i10 = 0; i10 < 15; i10++) {
                this.f24059a.setColor(z5 ? zArr[i10] ? this.f24058W.getInt("bot_visible_skeleton_color", -256) : this.f24058W.getInt("bot_cover_skeleton_color", -1) : zArr[i10] ? this.f24058W.getInt("enemy_visible_skeleton_color", -65536) : this.f24058W.getInt("enemy_cover_skeleton_color", -16711936));
                canvas.drawLine(fArr[i10], fArr2[i10], fArr3[i10], fArr4[i10], this.f24059a);
            }
            this.f24061b.setColor(z5 ? zArr[2] ? this.f24058W.getInt("bot_visible_skeleton_color", -256) : this.f24058W.getInt("bot_cover_skeleton_color", -1) : zArr[2] ? this.f24058W.getInt("enemy_visible_skeleton_color", -65536) : this.f24058W.getInt("enemy_cover_skeleton_color", -16711936));
            canvas.drawCircle(fArr3[2], fArr4[2], 47.0f / f6, this.f24061b);
        } catch (Exception unused) {
        }
    }

    public void DrawTextAltert(Canvas canvas, int i6, int i7, int i8, int i9, String str, float f6, float f7, float f8, int i10) {
        try {
            this.f24067e.setARGB(i6, i7, i8, i9);
            this.f24067e.setTextSize((f24006D0 / 1.5f) + 26.0f);
            this.f24094v.setTextSize((f24006D0 / 1.5f) + 26.0f);
            if (i10 == 1) {
                this.f24094v.setColor(-1);
            }
            canvas.drawText(str, f6, f7, this.f24094v);
            canvas.drawText(str, f6, f7, this.f24067e);
            this.f24094v.setColor(-16777216);
        } catch (Exception unused) {
        }
    }

    public void DrawTextCount(Canvas canvas, int i6, int i7, int i8, int i9, String str, float f6, float f7, float f8) {
        try {
            if (str.equals("CLEAR")) {
                str = this.f24080n0;
            }
            this.f24069f.setColor(-16777216);
            this.f24069f.setShadowLayer(f24006D0 + 5.0f, 0.0f, 0.0f, Color.argb(255, 255, 165, 0));
            this.f24069f.setTextSize(f24006D0 + 28);
            canvas.drawText(str, f6, f7 + f24006D0, this.f24069f);
        } catch (Exception unused) {
        }
    }

    public void DrawTextCountCenter(Canvas canvas, int i6, int i7, int i8, int i9, String str, float f6, float f7, float f8) {
        try {
            this.f24069f.setARGB(i6, i7, i8, i9);
            this.f24069f.setTextSize(f24006D0 + 31);
            canvas.drawText(str, f6, f7 + f24006D0, this.f24069f);
        } catch (Exception unused) {
        }
    }

    public void DrawTextCountLeft(Canvas canvas, int i6, int i7, int i8, int i9, String str, float f6, float f7, float f8) {
        try {
            this.f24069f.setColor(-16777216);
            this.f24069f.setShadowLayer(f24006D0 + 5.0f, 0.0f, 0.0f, Color.argb(255, 255, 165, 0));
            this.f24069f.setTextSize(f24006D0 + 31);
            int i10 = f24006D0;
            canvas.drawText(str, (f6 - i10) + 4.0f, f7 + i10, this.f24069f);
        } catch (Exception unused) {
        }
    }

    public void DrawTextCountRight(Canvas canvas, int i6, int i7, int i8, int i9, String str, float f6, float f7, float f8) {
        try {
            this.f24069f.setColor(-16777216);
            this.f24069f.setShadowLayer(f24006D0 + 5.0f, 0.0f, 0.0f, Color.argb(255, 255, 165, 0));
            this.f24069f.setTextSize(f24006D0 + 31);
            int i10 = f24006D0;
            canvas.drawText(str, (f6 + i10) - 4.0f, f7 + i10, this.f24069f);
        } catch (Exception unused) {
        }
    }

    public void DrawTextDistance(Canvas canvas, int i6, int i7, int i8, int i9, String str, float f6, float f7, float f8) {
        try {
            this.f24065d.setColor(this.f24058W.getInt("distance_color", Color.argb(255, 255, 165, 0)));
            this.f24065d.setTextSize(f24006D0 + 15);
            this.f24094v.setTextSize(f24006D0 + 15);
            float f9 = f7 + 23.0f;
            canvas.drawText(str, f6, f9 - f24007E0, this.f24094v);
            canvas.drawText(str, f6, f9 - f24007E0, this.f24065d);
        } catch (Exception unused) {
        }
    }

    public void DrawTextDistanceVertical(Canvas canvas, int i6, int i7, int i8, int i9, String str, float f6, float f7, float f8) {
        try {
            this.f24065d.setColor(this.f24058W.getInt("distance_color", Color.argb(255, 255, 165, 0)));
            this.f24065d.setTextSize(f24006D0 + 15);
            this.f24094v.setTextSize(f24006D0 + 15);
            canvas.drawText(str, f6, f24006D0 + f7, this.f24094v);
            canvas.drawText(str, f6, f7 + f24006D0, this.f24065d);
        } catch (Exception unused) {
        }
    }

    public void DrawTextName(Canvas canvas, int i6, int i7, int i8, int i9, String str, float f6, float f7, float f8) {
        try {
            this.f24079n.setARGB(i6, i7, i8, i9);
            this.f24079n.setTextSize(f24006D0 + 30);
            if (SystemClock.uptimeMillis() - this.f24036A > 1000) {
                this.f24036A = SystemClock.uptimeMillis();
                this.f24097y = this.f24098z;
                this.f24098z = 0;
            } else {
                this.f24098z++;
            }
            this.f24079n.setColor(this.f24058W.getInt("fps_display_color", -65536));
            canvas.drawText(str + (new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date()) + "    FPS: " + this.f24097y), f6, f7, this.f24079n);
        } catch (Exception unused) {
        }
    }

    public void DrawTextknok(Canvas canvas, int i6, int i7, int i8, int i9, String str, float f6, float f7, float f8) {
        try {
            this.f24063c.setARGB(i6, i7, i8, i9);
            this.f24063c.setTextSize(f24006D0 + 15);
            this.f24094v.setTextSize(f24006D0 + 15);
            String str2 = this.f24071g0;
            if (str.equals("Reviving")) {
                str2 = this.f24072h0;
            }
            double d6 = f7 + 15.0f;
            canvas.drawText(str2, f6, (float) ((d6 - (((double) f24006D0) * 1.8d)) - ((double) f24007E0)), this.f24094v);
            canvas.drawText(str2, f6, (float) ((d6 - (((double) f24006D0) * 1.8d)) - ((double) f24007E0)), this.f24063c);
        } catch (Exception unused) {
        }
    }

    public void DrawTriangle(Canvas canvas, int i6, int i7, int i8, int i9, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, int i10) {
        try {
            float[] fArr = {f7, f9, f11};
            float[] fArr2 = {f8, f10, f12};
            scaleTriangle(fArr, fArr2, (f24005C0 / 40.0f) + 0.8f);
            if (f24020R0) {
                this.f24065d.setColor(this.f24058W.getInt("triangle_distance_color", -1));
                this.f24065d.setTextSize((f24005C0 / 1.5f) + 18.0f);
                canvas.drawText(String.valueOf(i10), f13, f14 + 6.0f + (f24005C0 / 3.0f), this.f24065d);
            }
            if ((!(i7 == 255) || !(i8 == 0)) || i9 != 0 || Startup.f22992f) {
                this.f24037B.setColor(Color.argb(190, i7, i8, i9));
            } else {
                this.f24037B.setColor(this.f24058W.getInt("triangle_color", -65536));
                this.f24037B.setAlpha(190);
            }
            Path path = new Path();
            path.moveTo(fArr[0], fArr2[0]);
            path.lineTo(fArr[1], fArr2[1]);
            path.lineTo(fArr[2], fArr2[2]);
            path.close();
            canvas.drawPath(path, this.f24037B);
        } catch (Exception unused) {
        }
    }

    public void DrawUID(Canvas canvas, int i6, int i7, int i8, int i9, String str, float f6, float f7, float f8) {
        try {
            String[] strArrSplit = str.split(":");
            char[] cArr = new char[strArrSplit.length];
            for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                cArr[i10] = (char) Integer.parseInt(strArrSplit[i10]);
            }
            String str2 = new String(cArr);
            this.f24063c.setColor(this.f24058W.getInt("uid_color", -1));
            this.f24063c.setTextSize(f24006D0 + 14);
            this.f24094v.setTextSize(f24006D0 + 14);
            canvas.drawText(str2, f6, f24006D0 + f7, this.f24094v);
            canvas.drawText(str2, f6, f7 + f24006D0, this.f24063c);
        } catch (Exception unused) {
        }
    }

    public void DrawUIDVertical(Canvas canvas, int i6, int i7, int i8, int i9, String str, float f6, float f7, float f8) {
        try {
            String[] strArrSplit = str.split(":");
            char[] cArr = new char[strArrSplit.length];
            for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                cArr[i10] = (char) Integer.parseInt(strArrSplit[i10]);
            }
            String str2 = new String(cArr);
            this.f24063c.setColor(this.f24058W.getInt("uid_color", -1));
            this.f24063c.setTextSize(f24006D0 + 14);
            this.f24094v.setTextSize(f24006D0 + 14);
            canvas.drawText(str2, f6, (f24006D0 * 1.7f) + f7, this.f24094v);
            canvas.drawText(str2, f6, f7 + (f24006D0 * 1.7f), this.f24063c);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r12v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v3 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v4 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r22v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v0 ??, new type: android.graphics.Canvas
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r27v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v0 ??, new type: float[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v7 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v8 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v9 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v16 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v21 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v22 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v22 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v8 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v9 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v11 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v12 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v13 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v17 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v0 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v0 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v12 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v13 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v4 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v7 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v8 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r22v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v0 ??, new type: android.graphics.Canvas
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r27v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v0 ??, new type: float[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v0 ??, new type: float
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public void DrawVehiclesBatch(android.graphics.Canvas r22, int r23, java.lang.String[] r24, float[] r25, float[] r26, float[] r27, float[] r28, float[] r29) {
        /*
            Method dump skipped, instruction units count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninjakernel.view.ESPView.DrawVehiclesBatch(android.graphics.Canvas, int, java.lang.String[], float[], float[], float[], float[], float[]):void");
    }

    public void DrawWarning(Canvas canvas, int i6, int i7, int i8, int i9, String str, float f6, float f7, int i10, float f8, int i11, float f9, float f10) {
        try {
            this.f24081o.setColor(-1);
            this.f24081o.setTextSize(f24006D0 + 37);
            this.f24081o.setFakeBoldText(true);
            canvas.drawBitmap(f24026X0, (canvas.getWidth() - f24026X0.getWidth()) / 2.0f, f7, (Paint) null);
            StringBuilder sb = new StringBuilder();
            sb.append(this.f24075k0);
            sb.append("...");
            sb.append(i10);
            sb.append(" ");
            sb.append(this.f24076l0);
            sb.append(" ");
            sb.append((int) f8);
            sb.append("m");
            if (i11 == 1 && f9 < 7.0f && f9 > 0.0f) {
                sb.append(" ");
                sb.append(this.f24078m0);
                sb.append(" ");
                sb.append(7 - ((int) f9));
                sb.append("s");
            }
            canvas.drawText(sb.toString(), (canvas.getWidth() / 2) + (i11 == 1 ? 35 : 0), f7 + 45.0f + f24006D0, this.f24081o);
        } catch (Exception unused) {
        }
    }

    public void DrawWeapon(Canvas canvas, int i6, int i7, int i8, int i9, int i10, int i11, int i12, float f6, float f7, float f8, int i13) {
        int i14;
        try {
            String weapon = getWeapon(i10);
            try {
                if (f24004B0 != 2 && (i14 = this.f24040E) != 999) {
                    int i15 = (i14 == 52 || i14 == 53 || i14 == 54 || i14 == 64) ? f24006D0 + 30 : 0;
                    Bitmap bitmap = f24014L0[i14];
                    try {
                        canvas.drawBitmap(bitmap, f6 - (bitmap.getWidth() / 2), ((((f7 - (f24006D0 * 3)) - f24007E0) - 6.0f) - 6.0f) - i15, (Paint) null);
                        if (f24021S0 && !weapon.isEmpty() && !weapon.equals("Sickle") && !weapon.equals("Machete") && !weapon.equals("Crowbar") && !weapon.equals("Pan") && !weapon.equals("Dagger") && !weapon.equals("PickAxe") && !weapon.equals("Grenade") && !weapon.equals("Molotov") && !weapon.equals("Smoke") && !weapon.equals("Sticky Bomb")) {
                            int i16 = f24006D0;
                            float f9 = f6 + 55.0f + (i16 * 2);
                            float f10 = (((f7 + 5.0f) - (i16 * 2.7f)) - f24007E0) - 6.0f;
                            float f11 = (i16 / 3) + 12;
                            RectF rectF = new RectF(f9 - f11, f10 - f11, f9 + f11, f10 + f11);
                            float f12 = 2;
                            RectF rectF2 = new RectF(rectF.left + f12, rectF.top + f12, rectF.right - f12, rectF.bottom - f12);
                            float f13 = (i11 * 360) / i12;
                            this.f24083p.setColor(-1);
                            this.f24083p.setStrokeWidth((f24006D0 / 4) + 10);
                            canvas.drawCircle(f9, f10, f11, this.f24087r);
                            canvas.drawArc(rectF2, -90.0f, f13, true, this.f24085q);
                            if (i13 == 1) {
                                this.f24045J.setTextSize((f24006D0 / 2) + 22);
                                this.f24046K.setTextSize((f24006D0 / 2) + 22);
                                this.f24045J.setColor(-16711681);
                                float f14 = f10 + 8.0f;
                                canvas.drawText("R", f9, (f24006D0 / 8) + f14, this.f24046K);
                                canvas.drawText("R", f9, f14 + (f24006D0 / 8), this.f24045J);
                                return;
                            }
                            return;
                        }
                    } catch (Exception unused) {
                    }
                    return;
                }
                if (weapon.isEmpty()) {
                    return;
                }
                if (f24021S0 && !weapon.equals("Sickle") && !weapon.equals("Machete") && !weapon.equals("Crowbar") && !weapon.equals("Pan") && !weapon.equals("Dagger") && !weapon.equals("PickAxe") && !weapon.equals("Grenade") && !weapon.equals("Molotov") && !weapon.equals("Smoke") && !weapon.equals("Sticky Bomb")) {
                    if (i13 == 1) {
                        weapon = weapon + " [" + this.f24086q0 + "]";
                    } else {
                        weapon = (weapon + " [" + i11) + "/" + i12 + "]";
                    }
                }
                this.f24063c.setColor(this.f24058W.getInt("weapon_color", Color.argb(255, 255, 165, 0)));
                this.f24063c.setTextSize(f24006D0 + 16);
                this.f24094v.setTextSize(f24006D0 + 16);
                float f15 = f6 + 10.0f;
                canvas.drawText(weapon, f15, (((f7 - (f24006D0 * 2)) - f24007E0) + 15.0f) - 6.0f, this.f24094v);
                canvas.drawText(weapon, f15, (((f7 - (f24006D0 * 2)) - f24007E0) + 15.0f) - 6.0f, this.f24063c);
            } catch (Exception unused2) {
            }
        } catch (Exception unused3) {
        }
    }

    public void DrawWeaponVertical(Canvas canvas, int i6, int i7, int i8, int i9, int i10, int i11, int i12, float f6, float f7, float f8, int i13) {
        int i14;
        int i15;
        try {
            String weapon = getWeapon(i10);
            try {
                if (f24004B0 == 2 || (i14 = this.f24040E) == 999) {
                    if (weapon.isEmpty()) {
                        return;
                    }
                    if (f24021S0 && !weapon.equals("Sickle") && !weapon.equals("Machete") && !weapon.equals("Crowbar") && !weapon.equals("Pan") && !weapon.equals("Dagger") && !weapon.equals("PickAxe") && !weapon.equals("Grenade") && !weapon.equals("Molotov") && !weapon.equals("Smoke") && !weapon.equals("Sticky Bomb")) {
                        weapon = (weapon + " : " + i11) + " / " + i12;
                    }
                    this.f24063c.setColor(this.f24058W.getInt("weapon_color", Color.argb(255, 255, 165, 0)));
                    this.f24063c.setTextSize(f24006D0 + 16);
                    this.f24094v.setTextSize(f24006D0 + 16);
                    float f9 = f6 + 10.0f;
                    canvas.drawText(weapon, f9, ((f7 - f24006D0) - f24007E0) + 15.0f, this.f24094v);
                    canvas.drawText(weapon, f9, ((f7 - f24006D0) - f24007E0) + 15.0f, this.f24063c);
                    return;
                }
                if (i14 < 44 || i14 > 50) {
                    i15 = (i14 == 52 || i14 == 53 || i14 == 54) ? f24006D0 + 30 : 0;
                } else {
                    i15 = f24006D0 + 40;
                }
                Bitmap bitmap = f24014L0[i14];
                try {
                    canvas.drawBitmap(bitmap, f6 - (bitmap.getWidth() / 2), (((f7 - (f24006D0 * 2)) - f24007E0) - 4.0f) - i15, (Paint) null);
                    if (f24021S0 && !weapon.isEmpty() && !weapon.equals("Sickle") && !weapon.equals("Machete") && !weapon.equals("Crowbar") && !weapon.equals("Pan") && !weapon.equals("Dagger") && !weapon.equals("PickAxe") && !weapon.equals("Grenade") && !weapon.equals("Molotov") && !weapon.equals("Smoke") && !weapon.equals("Sticky Bomb")) {
                        int i16 = f24006D0;
                        float f10 = f6 + 54.0f + (i16 * 2);
                        float f11 = ((f7 + 7.0f) - (i16 * 1.55f)) - f24007E0;
                        float f12 = (i16 / 3) + 12;
                        RectF rectF = new RectF(f10 - f12, f11 - f12, f10 + f12, f11 + f12);
                        float f13 = 2;
                        RectF rectF2 = new RectF(rectF.left + f13, rectF.top + f13, rectF.right - f13, rectF.bottom - f13);
                        float f14 = (i11 * 360) / i12;
                        this.f24083p.setColor(-1);
                        this.f24083p.setStrokeWidth((f24006D0 / 4) + 10);
                        canvas.drawCircle(f10, f11, f12, this.f24087r);
                        canvas.drawArc(rectF2, -90.0f, f14, true, this.f24085q);
                        if (i13 == 1) {
                            this.f24045J.setTextSize((f24006D0 / 2) + 22);
                            this.f24046K.setTextSize((f24006D0 / 2) + 22);
                            this.f24045J.setColor(-16711681);
                            float f15 = f11 + 8.0f;
                            canvas.drawText("R", f10, (f24006D0 / 8) + f15, this.f24046K);
                            canvas.drawText("R", f10, f15 + (f24006D0 / 8), this.f24045J);
                        }
                    }
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
            }
        } catch (Exception unused3) {
        }
    }

    public void DrawZoneCenter(Canvas canvas, int i6, int i7, int i8, int i9, String str, float f6, float f7, float f8) {
        try {
            this.f24063c.setARGB(i6, i7, i8, i9);
            this.f24063c.setTextSize((f24006D0 / 2) + 19);
            this.f24094v.setTextSize((f24006D0 / 2) + 19);
            String str2 = this.f24062b0;
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append(" [");
            int i10 = (int) f8;
            sb.append(i10);
            sb.append("]");
            canvas.drawText(sb.toString(), f6, f7, this.f24094v);
            canvas.drawText(str2 + " [" + i10 + "]", f6, f7, this.f24063c);
        } catch (Exception unused) {
        }
    }

    public void InitializePaints() {
        this.f24064c0 = getResources().getString(R.string.aliveplayers);
        this.f24066d0 = getResources().getString(R.string.aliveteams);
        this.f24068e0 = getResources().getString(R.string.realplayers);
        this.f24070f0 = getResources().getString(R.string.elapsedtime);
        this.f24071g0 = getResources().getString(R.string.knocked);
        this.f24072h0 = getResources().getString(R.string.reviving);
        this.f24073i0 = getResources().getString(R.string.redzonewarning);
        this.f24074j0 = getResources().getString(R.string.aiming_at_you);
        this.f24075k0 = getResources().getString(R.string._warning);
        this.f24076l0 = getResources().getString(R.string.bomb_at);
        this.f24078m0 = getResources().getString(R.string.in);
        this.f24080n0 = getResources().getString(R.string.clear);
        this.f24062b0 = getResources().getString(R.string.zonecenter);
        this.f24082o0 = getResources().getString(R.string.mortar_fired_at);
        this.f24084p0 = getResources().getString(R.string.aerialbombs);
        this.f24086q0 = getResources().getString(R.string.reloading);
        m25859g();
        SharedPreferences sharedPreferences = getContext().getSharedPreferences("savedSettings", 0);
        this.f24058W = sharedPreferences;
        this.f24060a0 = sharedPreferences.edit();
        MediaPlayer mediaPlayerCreate = MediaPlayer.create(getContext(), R.raw.en_behind);
        f24015M0 = mediaPlayerCreate;
        mediaPlayerCreate.setVolume(0.15f, 0.15f);
        new Thread(new RunnableC3390a()).start();
        Paint paint = new Paint(1);
        this.f24059a = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.f24059a.setAntiAlias(true);
        this.f24059a.setColor(Color.rgb(0, 0, 0));
        Paint paint2 = new Paint(1);
        this.f24079n = paint2;
        Paint.Style style2 = Paint.Style.FILL;
        paint2.setStyle(style2);
        this.f24079n.setAntiAlias(true);
        this.f24079n.setColor(Color.rgb(0, 0, 0));
        Paint paint3 = this.f24079n;
        Paint.Align align = Paint.Align.CENTER;
        paint3.setTextAlign(align);
        this.f24079n.setStrokeWidth(1.1f);
        Paint paint4 = new Paint(1);
        this.f24081o = paint4;
        paint4.setStyle(style2);
        this.f24081o.setAntiAlias(true);
        this.f24081o.setColor(Color.rgb(0, 0, 0));
        this.f24081o.setTextAlign(align);
        this.f24081o.setStrokeWidth(1.1f);
        Paint paint5 = new Paint();
        this.f24083p = paint5;
        paint5.setAntiAlias(true);
        this.f24083p.setStyle(style);
        this.f24083p.setStrokeWidth(10.0f);
        this.f24083p.setColor(-1);
        Paint paint6 = new Paint();
        this.f24093u = paint6;
        paint6.setAntiAlias(true);
        this.f24093u.setStyle(style);
        this.f24093u.setStrokeWidth(5.0f);
        this.f24093u.setColor(-16777216);
        Paint paint7 = new Paint();
        this.f24085q = paint7;
        paint7.setAntiAlias(true);
        this.f24085q.setStyle(style2);
        this.f24085q.setStrokeWidth(30.0f);
        this.f24085q.setColor(-65536);
        Paint paint8 = new Paint();
        this.f24091t = paint8;
        paint8.setAntiAlias(true);
        this.f24091t.setStyle(style2);
        this.f24091t.setStrokeWidth(30.0f);
        this.f24091t.setColor(-16711681);
        Paint paint9 = new Paint();
        this.f24087r = paint9;
        paint9.setAntiAlias(true);
        this.f24087r.setStyle(style2);
        this.f24087r.setStrokeWidth(30.0f);
        this.f24087r.setColor(-1);
        Paint paint10 = new Paint(1);
        this.f24061b = paint10;
        paint10.setStyle(style2);
        this.f24061b.setAntiAlias(true);
        this.f24061b.setColor(Color.rgb(0, 0, 0));
        Paint paint11 = new Paint();
        this.f24063c = paint11;
        paint11.setStyle(style2);
        this.f24063c.setAntiAlias(true);
        this.f24063c.setColor(Color.rgb(0, 0, 0));
        this.f24063c.setTextAlign(align);
        Paint paint12 = this.f24063c;
        Typeface typeface = Typeface.DEFAULT_BOLD;
        paint12.setTypeface(typeface);
        Paint paint13 = new Paint();
        this.f24065d = paint13;
        paint13.setStyle(style2);
        this.f24065d.setAntiAlias(true);
        this.f24065d.setColor(Color.rgb(0, 0, 0));
        this.f24065d.setTextAlign(align);
        this.f24065d.setTypeface(typeface);
        Paint paint14 = new Paint();
        this.f24067e = paint14;
        paint14.setStyle(style2);
        this.f24067e.setAntiAlias(true);
        this.f24067e.setColor(Color.rgb(0, 0, 0));
        this.f24067e.setTextAlign(align);
        this.f24067e.setTypeface(typeface);
        Paint paint15 = new Paint(1);
        this.f24069f = paint15;
        paint15.setStyle(style2);
        this.f24069f.setAntiAlias(true);
        this.f24069f.setColor(Color.rgb(0, 0, 0));
        this.f24069f.setTextAlign(align);
        this.f24069f.setTypeface(typeface);
        Paint paint16 = new Paint(1);
        this.f24077m = paint16;
        paint16.setStyle(style);
        this.f24077m.setAntiAlias(true);
        this.f24077m.setColor(Color.rgb(0, 0, 0));
        this.f24077m.setTextAlign(align);
        this.f24077m.setStrokeWidth(1.1f);
        Paint paint17 = new Paint();
        this.f24094v = paint17;
        paint17.setStrokeWidth(3.0f);
        this.f24094v.setStyle(style);
        this.f24094v.setColor(-16777216);
        this.f24094v.setTextAlign(align);
        this.f24094v.setTypeface(typeface);
        this.f24094v.setAntiAlias(true);
        Paint paint18 = new Paint();
        f24030u0 = paint18;
        paint18.setColor(-16711681);
        f24030u0.setAntiAlias(true);
        f24030u0.setStyle(style2);
        f24030u0.setTypeface(typeface);
        f24030u0.setTextAlign(align);
        Paint paint19 = new Paint();
        f24031v0 = paint19;
        paint19.setStrokeWidth(3.0f);
        f24031v0.setStyle(style);
        f24031v0.setColor(-16777216);
        f24031v0.setTextAlign(align);
        f24031v0.setTypeface(typeface);
        f24031v0.setAntiAlias(true);
        Paint paint20 = new Paint(1);
        this.f24037B = paint20;
        paint20.setColor(Color.argb(120, 255, 0, 0));
        this.f24037B.setStyle(style2);
        Paint paint21 = new Paint(1);
        this.f24038C = paint21;
        paint21.setColor(Color.argb(120, 255, 255, 255));
        this.f24038C.setStyle(style);
        this.f24038C.setStrokeWidth(4.0f);
        Paint paint22 = new Paint();
        this.f24039D = paint22;
        paint22.setStyle(style);
        this.f24039D.setStrokeWidth(2.0f);
        this.f24039D.setColor(-1);
        Paint paint23 = new Paint();
        this.f24089s = paint23;
        paint23.setStyle(style2);
        this.f24089s.setColor(-1);
        this.f24089s.setAntiAlias(true);
        Paint paint24 = new Paint();
        f24025W0 = paint24;
        paint24.setColor(Color.rgb(0, 0, 0));
        f24025W0.setAntiAlias(true);
        f24025W0.setStyle(style2);
        f24025W0.setTypeface(typeface);
        f24025W0.setTextAlign(align);
        Paint paint25 = new Paint();
        f24024V0 = paint25;
        paint25.setStyle(style);
        f24024V0.setStrokeWidth(3.0f);
        f24024V0.setColor(-16777216);
        f24024V0.setTextAlign(align);
        f24024V0.setTypeface(typeface);
        f24024V0.setAntiAlias(true);
        Paint paint26 = new Paint();
        this.f24045J = paint26;
        paint26.setColor(Color.rgb(0, 0, 0));
        this.f24045J.setAntiAlias(true);
        this.f24045J.setStyle(style2);
        this.f24045J.setTypeface(typeface);
        this.f24045J.setTextAlign(align);
        Paint paint27 = new Paint();
        this.f24044I = paint27;
        paint27.setStyle(style);
        this.f24044I.setStrokeWidth(3.0f);
        this.f24044I.setColor(-16777216);
        this.f24044I.setTextAlign(align);
        this.f24044I.setTypeface(typeface);
        this.f24044I.setAntiAlias(true);
        Paint paint28 = new Paint();
        this.f24046K = paint28;
        paint28.setColor(Color.rgb(0, 0, 0));
        this.f24046K.setAntiAlias(true);
        this.f24046K.setStyle(style);
        this.f24046K.setStrokeWidth(2.0f);
        this.f24046K.setTextAlign(align);
        this.f24046K.setTypeface(typeface);
        Paint paint29 = new Paint();
        this.f24047L = paint29;
        paint29.setColor(Color.rgb(0, 0, 0));
        this.f24047L.setAntiAlias(true);
        this.f24047L.setStyle(style2);
        Paint paint30 = this.f24047L;
        Typeface typeface2 = Typeface.DEFAULT;
        paint30.setTypeface(typeface2);
        this.f24047L.setTextAlign(align);
        this.f24047L.setStrokeWidth(2.0f);
        Paint paint31 = new Paint();
        this.f24048M = paint31;
        paint31.setStyle(style);
        this.f24048M.setAntiAlias(true);
        this.f24048M.setStrokeWidth(2.8f);
        this.f24048M.setColor(-16777216);
        this.f24048M.setTextAlign(align);
        this.f24048M.setTypeface(typeface2);
        f24025W0.setTextSize((f24008F0 / 8) + 8);
        f24024V0.setTextSize((f24008F0 / 8) + 8);
        for (int i6 = 0; i6 < 8; i6++) {
            try {
                this.f24043H[i6] = getResources().obtainTypedArray(R.array.loading_colors);
            } catch (Exception unused) {
            }
        }
        SharedPreferences sharedPreferences2 = getContext().getSharedPreferences("stats", 0);
        this.f24052Q = sharedPreferences2;
        this.f24053R = sharedPreferences2.edit();
        ChangeItemScale(getContext().getSharedPreferences("savedSettings", 0).getInt("itemssize", 50));
    }

    public void PlayAudio(Canvas canvas) {
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f24041F || jElapsedRealtime - this.f24042G <= 5000) {
                this.f24041F = false;
                return;
            }
            this.f24042G = jElapsedRealtime;
            this.f24041F = true;
            if (f24015M0.isPlaying()) {
                f24015M0.pause();
                f24015M0.seekTo(0);
            }
            f24015M0.setVolume(0.15f, 0.15f);
            f24015M0.start();
            this.f24041F = false;
        } catch (Exception unused) {
        }
    }

    public void PlayAudioAhead(Canvas canvas) {
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f24041F || jElapsedRealtime - this.f24042G <= 5000) {
                this.f24041F = false;
                return;
            }
            this.f24042G = jElapsedRealtime;
            this.f24041F = true;
            if (f24015M0.isPlaying()) {
                f24015M0.pause();
                f24015M0.seekTo(0);
            }
            if (this.f24051P) {
                f24015M0 = MediaPlayer.create(getContext(), R.raw.ar_ahead);
            } else {
                f24015M0 = MediaPlayer.create(getContext(), R.raw.en_ahead);
            }
            f24015M0.start();
            this.f24041F = false;
        } catch (Exception unused) {
        }
    }

    public void PlayAudioBehind(Canvas canvas) {
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f24041F || jElapsedRealtime - this.f24042G <= 5000) {
                this.f24041F = false;
                return;
            }
            this.f24042G = jElapsedRealtime;
            this.f24041F = true;
            if (f24015M0.isPlaying()) {
                f24015M0.pause();
                f24015M0.seekTo(0);
            }
            if (this.f24051P) {
                f24015M0 = MediaPlayer.create(getContext(), R.raw.ar_behind);
            } else {
                f24015M0 = MediaPlayer.create(getContext(), R.raw.en_behind);
            }
            f24015M0.start();
            this.f24041F = false;
        } catch (Exception unused) {
        }
    }

    public void PlayAudioLeft(Canvas canvas) {
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f24041F || jElapsedRealtime - this.f24042G <= 5000) {
                this.f24041F = false;
                return;
            }
            this.f24042G = jElapsedRealtime;
            this.f24041F = true;
            if (f24015M0.isPlaying()) {
                f24015M0.pause();
                f24015M0.seekTo(0);
            }
            if (this.f24051P) {
                f24015M0 = MediaPlayer.create(getContext(), R.raw.ar_left);
            } else {
                f24015M0 = MediaPlayer.create(getContext(), R.raw.en_left);
            }
            f24015M0.start();
            this.f24041F = false;
        } catch (Exception unused) {
        }
    }

    public void PlayAudioRight(Canvas canvas) {
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f24041F || jElapsedRealtime - this.f24042G <= 5000) {
                this.f24041F = false;
                return;
            }
            this.f24042G = jElapsedRealtime;
            this.f24041F = true;
            if (f24015M0.isPlaying()) {
                f24015M0.pause();
                f24015M0.seekTo(0);
            }
            if (this.f24051P) {
                f24015M0 = MediaPlayer.create(getContext(), R.raw.ar_right);
            } else {
                f24015M0 = MediaPlayer.create(getContext(), R.raw.en_right);
            }
            f24015M0.start();
            this.f24041F = false;
        } catch (Exception unused) {
        }
    }

    public void SendWeaponID(Canvas canvas, int i6) {
        ESP.f23011i0 = i6;
        if (i6 == 0) {
            ESP.f23012j0 = "";
        } else {
            ESP.f23012j0 = getRecoilWeaponName(i6);
        }
    }

    public void SendWeaponType(Canvas canvas, int i6) {
        if (i6 != 0) {
            ESP.f23009g0 = i6;
            ESP.f23010h0 = getWeaponTypeName(i6);
        }
    }

    /* JADX INFO: renamed from: b */
    boolean m25860b(String str) {
        return this.f24058W.getBoolean(str, false);
    }

    public String getRecoilWeaponName(int i6) {
        int i7;
        if (i6 == 101006 || (i7 = i6 / 10) == 101006) {
            return "AUG";
        }
        if (i6 == 105010 || i7 == 105010) {
            return "MG3";
        }
        if (i6 == 101008 || i7 == 101008) {
            return "M762";
        }
        if (i6 == 101003 || i7 == 101003) {
            return "SCAR-L";
        }
        if (i6 == 101004 || i7 == 101004) {
            return "M416";
        }
        if (i6 == 101002 || i7 == 101002) {
            return "M16A-4";
        }
        if (i6 == 101009 || i7 == 101009) {
            return "Mk47 Mutant";
        }
        if (i6 == 101010 || i7 == 101010) {
            return "G36C";
        }
        if (i6 == 101007 || i7 == 101007) {
            return "QBZ";
        }
        if (i6 == 101001 || i7 == 101001) {
            return "AKM";
        }
        if (i6 == 101005 || i7 == 101005) {
            return "Groza";
        }
        if (i6 == 102005 || i7 == 102005) {
            return "Bizon";
        }
        if (i6 == 102004 || i7 == 102004) {
            return "TommyGun";
        }
        if (i6 == 102007 || i7 == 102007) {
            return "MP5K";
        }
        if (i6 == 102002 || i7 == 102002) {
            return "UMP";
        }
        if (i6 == 102003 || i7 == 102003) {
            return "Vector";
        }
        if (i6 == 102001 || i7 == 102001) {
            return "Uzi";
        }
        if (i6 == 105002 || i7 == 105002) {
            return "DP28";
        }
        if (i6 == 105001 || i7 == 105001) {
            return "M249";
        }
        if (i6 == 102105 || i7 == 102105) {
            return "P90";
        }
        if (i6 == 101100 || i7 == 101100) {
            return "Famas";
        }
        if (i6 == 103012 || i7 == 103012) {
            return "AMR";
        }
        if (i6 == 103100 || i7 == 103100) {
            return "Mk12";
        }
        if (i6 == 103003 || i7 == 103003) {
            return "AWM";
        }
        if (i6 == 103010 || i7 == 103010) {
            return "QBU";
        }
        if (i6 == 103009 || i7 == 103009) {
            return "SLR";
        }
        if (i6 == 103004 || i7 == 103004) {
            return "SKS";
        }
        if (i6 == 103006 || i7 == 103006) {
            return "Mini14";
        }
        if (i6 == 103002 || i7 == 103002) {
            return "M24";
        }
        if (i6 == 103001 || i7 == 103001) {
            return "Kar98k";
        }
        if (i6 == 103005 || i7 == 103005) {
            return "VSS";
        }
        if (i6 == 103008 || i7 == 103008) {
            return "Win94";
        }
        if (i6 == 103007 || i7 == 103007) {
            return "Mk14";
        }
        if (i6 == 104003 || i7 == 104003) {
            return "S12K";
        }
        if (i6 == 104004 || i7 == 104004) {
            return "DBS";
        }
        if (i6 == 104001 || i7 == 104001) {
            return "S686";
        }
        if (i6 == 104002 || i7 == 104002) {
            return "S1897";
        }
        if (i6 == 108001 || i7 == 108001) {
            return "Machete";
        }
        if (i6 == 108002 || i7 == 108002) {
            return "Crowbar";
        }
        if (i6 == 108003 || i7 == 108003) {
            return "Sickle";
        }
        if (i6 == 107001 || i7 == 107001) {
            return "CrossBow";
        }
        if (i6 == 104101 || i7 == 104101) {
            return "M1014";
        }
        if (i6 == 106006 || i7 == 106006) {
            return "SawedOff";
        }
        if (i6 == 106003 || i7 == 106003) {
            return "R1895";
        }
        if (i6 == 106008 || i7 == 106008) {
            return "Skorpion";
        }
        if (i6 == 106001 || i7 == 106001) {
            return "P92";
        }
        if (i6 == 106004 || i7 == 106004) {
            return "P18C";
        }
        if (i6 == 106005 || i7 == 106005) {
            return "R45";
        }
        if (i6 == 106002 || i7 == 106002) {
            return "P1911";
        }
        if (i6 == 106010 || i7 == 106010) {
            return "DesertEagle";
        }
        if (i6 == 103011 || i7 == 103011) {
            return "Mosin";
        }
        if (i6 == 101102 || i7 == 101102) {
            return "ACE32";
        }
        if (i6 == 101012 || i7 == 101012) {
            return "Honey Badger";
        }
        if (i6 == 103102 || i7 == 103102) {
            return "DSR";
        }
        if (i6 == 102008 || i7 == 102008) {
            return "JS9";
        }
        if (i6 == 104102 || i7 == 104102) {
            return "NS2000";
        }
        if (i6 == 106011 || i7 == 106011) {
            return "Dual MP7";
        }
        if (i6 == 101101 || i7 == 101101) {
            return "ASM Abakan";
        }
        if (i6 == 107007 || i7 == 107007) {
            return "Tactical Crossbow";
        }
        return (i6 == 103103 || i7 == 103103) ? "M1 Garand" : "";
    }

    public String getWeapon(int i6) {
        int i7;
        if (i6 == 101006 || (i7 = i6 / 10) == 101006) {
            this.f24040E = 0;
            return "AUG";
        }
        if (i6 == 105010 || i7 == 105010) {
            this.f24040E = 1;
            return "MG3";
        }
        if (i6 == 101008 || i7 == 101008) {
            this.f24040E = 2;
            return "M762";
        }
        if (i6 == 101003 || i7 == 101003) {
            this.f24040E = 3;
            return "SCAR-L";
        }
        if (i6 == 101004 || i7 == 101004) {
            this.f24040E = 4;
            return "M416";
        }
        if (i6 == 101002 || i7 == 101002) {
            this.f24040E = 5;
            return "M16A-4";
        }
        if (i6 == 101009 || i7 == 101009) {
            this.f24040E = 6;
            return "Mk47 Mutant";
        }
        if (i6 == 101010 || i7 == 101010) {
            this.f24040E = 7;
            return "G36C";
        }
        if (i6 == 101007 || i7 == 101007) {
            this.f24040E = 8;
            return "QBZ";
        }
        if (i6 == 101001 || i7 == 101001) {
            this.f24040E = 9;
            return "AKM";
        }
        if (i6 == 101005 || i7 == 101005) {
            this.f24040E = 10;
            return "Groza";
        }
        if (i6 == 102005 || i7 == 102005) {
            this.f24040E = 11;
            return "Bizon";
        }
        if (i6 == 102004 || i7 == 102004) {
            this.f24040E = 12;
            return "TommyGun";
        }
        if (i6 == 102007 || i7 == 102007) {
            this.f24040E = 13;
            return "MP5K";
        }
        if (i6 == 102002 || i7 == 102002) {
            this.f24040E = 14;
            return "UMP";
        }
        if (i6 == 102003 || i7 == 102003) {
            this.f24040E = 15;
            return "Vector";
        }
        if (i6 == 102001 || i7 == 102001) {
            this.f24040E = 16;
            return "Uzi";
        }
        if (i6 == 105002 || i7 == 105002) {
            this.f24040E = 17;
            return "DP28";
        }
        if (i6 == 105001 || i7 == 105001) {
            this.f24040E = 18;
            return "M249";
        }
        if (i6 == 102105 || i7 == 102105) {
            this.f24040E = 19;
            return "P90";
        }
        if (i6 == 101100 || i7 == 101100) {
            this.f24040E = 20;
            return "Famas";
        }
        if (i6 == 103012 || i7 == 103012) {
            this.f24040E = 21;
            return "AMR";
        }
        if (i6 == 103100 || i7 == 103100) {
            this.f24040E = 22;
            return "Mk12";
        }
        if (i6 == 103003 || i7 == 103003) {
            this.f24040E = 23;
            return "AWM";
        }
        if (i6 == 103010 || i7 == 103010) {
            this.f24040E = 24;
            return "QBU";
        }
        if (i6 == 103009 || i7 == 103009) {
            this.f24040E = 25;
            return "SLR";
        }
        if (i6 == 103004 || i7 == 103004) {
            this.f24040E = 26;
            return "SKS";
        }
        if (i6 == 103006 || i7 == 103006) {
            this.f24040E = 27;
            return "Mini14";
        }
        if (i6 == 103002 || i7 == 103002) {
            this.f24040E = 28;
            return "M24";
        }
        if (i6 == 103001 || i7 == 103001) {
            this.f24040E = 29;
            return "Kar98k";
        }
        if (i6 == 103005 || i7 == 103005) {
            this.f24040E = 30;
            return "VSS";
        }
        if (i6 == 103008 || i7 == 103008) {
            this.f24040E = 31;
            return "Win94";
        }
        if (i6 == 103007 || i7 == 103007) {
            this.f24040E = 32;
            return "Mk14";
        }
        if (i6 == 104003 || i7 == 104003) {
            this.f24040E = 33;
            return "S12K";
        }
        if (i6 == 104004 || i7 == 104004) {
            this.f24040E = 34;
            return "DBS";
        }
        if (i6 == 104001 || i7 == 104001) {
            this.f24040E = 35;
            return "S686";
        }
        if (i6 == 104002 || i7 == 104002) {
            this.f24040E = 36;
            return "S1897";
        }
        if (i6 == 108001 || i7 == 108001) {
            this.f24040E = 38;
            return "Machete";
        }
        if (i6 == 108002 || i7 == 108002) {
            this.f24040E = 999;
            return "Crowbar";
        }
        if (i6 == 108003 || i7 == 108003) {
            this.f24040E = 37;
            return "Sickle";
        }
        if (i6 == 107001 || i7 == 107001) {
            this.f24040E = 40;
            return "CrossBow";
        }
        if (i6 == 108004 || i7 == 108004) {
            this.f24040E = 41;
            return "Pan";
        }
        if (i6 == 108005 || i7 == 108005) {
            this.f24040E = 999;
            return "Dagger";
        }
        if (i6 == 104101 || i7 == 104101) {
            this.f24040E = 42;
            return "M1014";
        }
        if (i6 == 106006 || i7 == 106006) {
            this.f24040E = 43;
            return "SawedOff";
        }
        if (i6 == 106003 || i7 == 106003) {
            this.f24040E = 44;
            return "R1895";
        }
        if (i6 == 106008 || i7 == 106008) {
            this.f24040E = 45;
            return "Skorpion";
        }
        if (i6 == 106001 || i7 == 106001) {
            this.f24040E = 46;
            return "P92";
        }
        if (i6 == 106004 || i7 == 106004) {
            this.f24040E = 47;
            return "P18C";
        }
        if (i6 == 106005 || i7 == 106005) {
            this.f24040E = 48;
            return "R45";
        }
        if (i6 == 106002 || i7 == 106002) {
            this.f24040E = 49;
            return "P1911";
        }
        if (i6 == 106010 || i7 == 106010) {
            this.f24040E = 50;
            return "DesertEagle";
        }
        if (i6 == 103011 || i7 == 103011) {
            this.f24040E = 51;
            return "Mosin";
        }
        if (i6 == 602004 || i7 == 602004) {
            this.f24040E = 52;
            return "Grenade";
        }
        if (i6 == 602002 || i7 == 602002) {
            this.f24040E = 53;
            return "Smoke";
        }
        if (i6 == 602003 || i7 == 602003) {
            this.f24040E = 54;
            return "Molotov";
        }
        if (i6 == 101102 || i7 == 101102) {
            this.f24040E = 55;
            return "ACE32";
        }
        if (i6 == 101012 || i7 == 101012) {
            this.f24040E = 56;
            return "Honey Badger";
        }
        if (i6 == 107010 || i7 == 107010) {
            this.f24040E = 999;
            return "Smoke Launcher";
        }
        if (i6 == 103102 || i7 == 103102) {
            this.f24040E = 60;
            return "DSR";
        }
        if (i6 == 102008 || i7 == 102008) {
            this.f24040E = 59;
            return "JS9";
        }
        if (i6 == 107008 || i7 == 107008) {
            this.f24040E = 66;
            return "Explosive Bow";
        }
        if (i6 == 106013 || i7 == 106013) {
            this.f24040E = 999;
            return "Stun Gun";
        }
        if (i6 == 104102 || i7 == 104102) {
            this.f24040E = 63;
            return "NS2000";
        }
        if (i6 == 106011 || i7 == 106011) {
            this.f24040E = 61;
            return "Dual MP7";
        }
        if (i6 == 602123 || i7 == 602123) {
            this.f24040E = 64;
            return "Sticky Bomb";
        }
        if (i6 == 101101 || i7 == 101101) {
            this.f24040E = 57;
            return "ASM Abakan";
        }
        if (i6 == 107011 || i7 == 107011) {
            this.f24040E = 58;
            return "Mortar";
        }
        if (i6 == 103103 || i7 == 103103) {
            this.f24040E = 62;
            return "M1 Garand";
        }
        if (i6 == 107007 || i7 == 107007) {
            this.f24040E = 65;
            return "Tactical Crossbow";
        }
        if (i6 == 106012 || i7 == 106012) {
            this.f24040E = 999;
            return "Welding Gun";
        }
        this.f24040E = 999;
        return "";
    }

    public String getWeaponTypeName(int i6) {
        if (i6 == 1) {
            return getContext().getString(R.string.ar_guns);
        }
        if (i6 == 6) {
            return getContext().getString(R.string.lmg_guns);
        }
        if (i6 == 4) {
            return getContext().getString(R.string.smg_guns);
        }
        if (i6 == 5) {
            return getContext().getString(R.string.shot_gun);
        }
        if (i6 == 7 || i6 == 11) {
            return getContext().getString(R.string.pistol);
        }
        if (i6 == 2) {
            return getContext().getString(R.string.sniper_bolt);
        }
        if (i6 == 3) {
            return getContext().getString(R.string.marksman_guns);
        }
        return i6 == 9 ? getContext().getString(R.string.crossbows) : getContext().getString(R.string.other_weapons);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (canvas == null || getVisibility() != 0) {
            return;
        }
        ClearCanvas(canvas);
        Overlay.DrawOn(this, canvas);
    }

    @Override // java.lang.Runnable
    public void run() {
        Process.setThreadPriority(-4);
        while (this.f24095w.isAlive() && !this.f24095w.isInterrupted()) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                postInvalidateOnAnimation();
                Thread.sleep(Math.max(5L, f24032w0 - (System.currentTimeMillis() - jCurrentTimeMillis)));
            } catch (Exception unused) {
                return;
            }
        }
    }

    public void scaleTriangle(float[] fArr, float[] fArr2, float f6) {
        float f7 = ((fArr[0] + fArr[1]) + fArr[2]) / 3.0f;
        float f8 = ((fArr2[0] + fArr2[1]) + fArr2[2]) / 3.0f;
        for (int i6 = 0; i6 < 3; i6++) {
            fArr[i6] = ((fArr[i6] - f7) * f6) + f7;
            fArr2[i6] = ((fArr2[i6] - f8) * f6) + f8;
        }
    }

    public void DrawAirbombWarning(Canvas canvas, int i6, int i7, int i8, int i9, String str, float f6, float f7, float f8) {
    }
}
