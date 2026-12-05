package com.ninjakernel.view;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Color;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Vibrator;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.ToggleButton;
import com.alimaddi.segmentedbutton.SegmentedButtonGroup;
import com.android.cncarsgh.R;
import com.gigamole.navigationtabbar.ntb.NavigationTabBar;
import com.jaredrummler.android.colorpicker.ColorPanelView;
import com.jaredrummler.android.colorpicker.ColorPickerView;
import com.ninjakernel.cncarsgh.Activities.MainActivity;
import com.ninjakernel.cncarsgh.Other.Startup;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p038f.AbstractC3484a;
import p114p3.AbstractC3911f;
import p139t3.AbstractC4173b;

/* JADX INFO: loaded from: classes3.dex */
public class ESP extends Service {

    /* JADX INFO: renamed from: T */
    public static WindowManager.LayoutParams f22996T = null;

    /* JADX INFO: renamed from: U */
    static View f22997U = null;

    /* JADX INFO: renamed from: V */
    static View f22998V = null;

    /* JADX INFO: renamed from: W */
    static View f22999W = null;

    /* JADX INFO: renamed from: X */
    static View f23000X = null;

    /* JADX INFO: renamed from: Y */
    static View f23001Y = null;

    /* JADX INFO: renamed from: Z */
    static Context f23002Z = null;

    /* JADX INFO: renamed from: a0 */
    public static SharedPreferences f23003a0 = null;

    /* JADX INFO: renamed from: b0 */
    public static SharedPreferences.Editor f23004b0 = null;

    /* JADX INFO: renamed from: c0 */
    public static SharedPreferences f23005c0 = null;

    /* JADX INFO: renamed from: d0 */
    public static SharedPreferences.Editor f23006d0 = null;

    /* JADX INFO: renamed from: e0 */
    public static SharedPreferences f23007e0 = null;

    /* JADX INFO: renamed from: f0 */
    public static SharedPreferences.Editor f23008f0 = null;

    /* JADX INFO: renamed from: g0 */
    public static int f23009g0 = 1;

    /* JADX INFO: renamed from: h0 */
    public static String f23010h0 = "";

    /* JADX INFO: renamed from: i0 */
    public static int f23011i0 = 0;

    /* JADX INFO: renamed from: j0 */
    public static String f23012j0 = "";

    /* JADX INFO: renamed from: k0 */
    static int[] f23013k0 = {R.id.buggy, R.id.dacia, R.id.uaz, R.id.couperb, R.id.trike, R.id.motorbike, R.id.boat, R.id.aquarail, R.id.brdm, R.id.mirado, R.id.monstertruck, R.id.utv, R.id.snowbike, R.id.snowmobile, R.id.scooter, R.id.tuk, R.id.pickup, R.id.rony, R.id.ladaniva, R.id.glider, R.id.bus, R.id.quadbike, R.id.horse, R.id.blanc, R.id.pico_bus, R.id.hovercraft, R.id.loottruck, R.id.roadster, R.id.perk_voucher, R.id.substitution_jutsu, R.id.makeout_paradise, R.id.ichiraku_ramen, R.id.shuriken, R.id.earth_style_mud_wall, R.id.fire_style_great_fireball_jutsu, R.id.supplycrate1, R.id.supplycrate2, R.id.supplycrate3, R.id.supplycrate4, R.id.supplycrate5, R.id.weaponcrate1, R.id.weaponcrate2, R.id.weaponcrate3, R.id.weaponcrate4, R.id.weaponcrate5, R.id.medicalcrate1, R.id.medicalcrate2, R.id.medicalcrate3, R.id.medicalcrate4, R.id.medicalcrate5, R.id.filecrate1, R.id.filecrate2, R.id.filecrate3, R.id.filecrate4, R.id.filecrate5, R.id.eggcrate1, R.id.eggcrate2, R.id.eggcrate3, R.id.eggcrate4, R.id.eggcrate5, R.id.airdrop, R.id.dropplane, R.id.crate, R.id.ghillie_suit, R.id.flaregun, R.id.self_aed, R.id.shop_token, R.id.emergency_pickup, R.id.mortar, R.id.stun_gun, R.id.welding_gun, R.id.spare_tire, R.id.M79_smoke_grenade_launcher, R.id.signal_jammer_backpack, R.id.emergency_cover_flare, R.id.panzer_faust, R.id.dot, R.id.canted, R.id.hollo, R.id.x2, R.id.x3, R.id.x4, R.id.x6, R.id.x8, R.id.am556, R.id.am762, R.id.am9, R.id.am300, R.id.am45, R.id.amG12, R.id.arrow, R.id.am50, R.id.ff7, R.id.flare, R.id.smoke_ammo, R.id.electric_dart, R.id.mortar_ammo, R.id.scar, R.id.m4, R.id.m16, R.id.qbz, R.id.aug, R.id.m249, R.id.famas, R.id.g36, R.id.akm, R.id.m762, R.id.dp28, R.id.mg3, R.id.groza, R.id.mp5k, R.id.uzi, R.id.pp19, R.id.vector, R.id.p90, R.id.tomm, R.id.ump, R.id.asm, R.id.ace32, R.id.js9, R.id.honeybadger, R.id.awm, R.id.m24, R.id.kar98, R.id.mosin, R.id.mk47, R.id.mk14, R.id.slr, R.id.sks, R.id.mini14, R.id.qbu, R.id.mk12, R.id.vss, R.id.win94, R.id.amr, R.id.dsr, R.id.m1, R.id.dp12, R.id.s12k, R.id.s686, R.id.s1897, R.id.m1014, R.id.crossbo, R.id.ns2000, R.id.tactical_crossbow, R.id.explosive_bow, R.id.skorpion, R.id.p18c, R.id.p92, R.id.deagle, R.id.r45, R.id.p1911, R.id.sawedoff, R.id.r1895, R.id.dual_mp7, R.id.pan, R.id.crowbar, R.id.machete, R.id.sickle, R.id.dagger, R.id.pickaxe, R.id.armorv2, R.id.armorv3, R.id.helmetv2, R.id.helmetv3, R.id.bagv2, R.id.bagv3, R.id.bandag, R.id.firstaid, R.id.drink, R.id.pills, R.id.injection, R.id.medkit, R.id.battle_ready_kit, R.id.portable_med_pack, R.id.grenade, R.id.molotov, R.id.smoke, R.id.stun, R.id.apple, R.id.spike_trap, R.id.sticky_bomb, R.id.ex_qd_ar, R.id.ex_ar, R.id.qd_ar, R.id.ex_qd_snp, R.id.ex_snp, R.id.qd_snp, R.id.ex_qd_smg, R.id.ex_smg, R.id.qd_smg, R.id.comp_ar, R.id.sup_ar, R.id.fh_ar, R.id.comp_snp, R.id.sup_snp, R.id.fh_snp, R.id.comp_smg, R.id.sup_smg, R.id.fh_smg, R.id.half_grip, R.id.vertical_grip, R.id.thumb_grip, R.id.laser_sight, R.id.angled_grip, R.id.light_grip, R.id.duckbill, R.id.tactical_stock, R.id.bullet_loop, R.id.cheekpad, R.id.choke, R.id.gas_can, R.id.quiver_crossbow, R.id.stockmicro_uzi, R.id.mini_drum_mag_ar, R.id.muzzle_brake, R.id.ergonomic_grip, R.id.gun_shield, R.id.full_auto_mod, R.id.tactical_gunpowder_tool, R.id.heavy_stock};

    /* JADX INFO: renamed from: A */
    private WindowManager f23014A;

    /* JADX INFO: renamed from: B */
    private WindowManager f23015B;

    /* JADX INFO: renamed from: C */
    private int f23016C;

    /* JADX INFO: renamed from: D */
    public View[] f23017D;

    /* JADX INFO: renamed from: E */
    public View[] f23018E;

    /* JADX INFO: renamed from: F */
    public View[] f23019F;

    /* JADX INFO: renamed from: G */
    public WindowManager[] f23020G;

    /* JADX INFO: renamed from: H */
    public WindowManager.LayoutParams[] f23021H;

    /* JADX INFO: renamed from: J */
    ColorStateList f23023J;

    /* JADX INFO: renamed from: K */
    View f23024K;

    /* JADX INFO: renamed from: L */
    View f23025L;

    /* JADX INFO: renamed from: N */
    Thread f23027N;

    /* JADX INFO: renamed from: O */
    Thread f23028O;

    /* JADX INFO: renamed from: P */
    Thread f23029P;

    /* JADX INFO: renamed from: Q */
    Thread f23030Q;

    /* JADX INFO: renamed from: R */
    Thread f23031R;

    /* JADX INFO: renamed from: d */
    NavigationTabBar f23036d;

    /* JADX INFO: renamed from: e */
    public WindowManager.LayoutParams f23037e;

    /* JADX INFO: renamed from: f */
    public WindowManager.LayoutParams f23038f;

    /* JADX INFO: renamed from: m */
    public WindowManager.LayoutParams f23039m;

    /* JADX INFO: renamed from: n */
    public WindowManager.LayoutParams[] f23040n;

    /* JADX INFO: renamed from: o */
    ToggleButton f23041o;

    /* JADX INFO: renamed from: p */
    ToggleButton f23042p;

    /* JADX INFO: renamed from: q */
    private WindowManager f23043q;

    /* JADX INFO: renamed from: r */
    private View f23044r;

    /* JADX INFO: renamed from: s */
    private View f23045s;

    /* JADX INFO: renamed from: t */
    private View f23046t;

    /* JADX INFO: renamed from: u */
    private WindowManager.LayoutParams f23047u;

    /* JADX INFO: renamed from: v */
    private WindowManager.LayoutParams f23048v;

    /* JADX INFO: renamed from: w */
    private WindowManager.LayoutParams f23049w;

    /* JADX INFO: renamed from: x */
    private WindowManager f23050x;

    /* JADX INFO: renamed from: y */
    private WindowManager f23051y;

    /* JADX INFO: renamed from: z */
    private WindowManager f23052z;

    /* JADX INFO: renamed from: a */
    boolean f23033a = false;

    /* JADX INFO: renamed from: b */
    boolean f23034b = false;

    /* JADX INFO: renamed from: c */
    int f23035c = 0;

    /* JADX INFO: renamed from: I */
    int f23022I = 1;

    /* JADX INFO: renamed from: M */
    boolean f23026M = false;

    /* JADX INFO: renamed from: S */
    private volatile boolean f23032S = true;

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$a */
    class C3216a implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23053a;

        C3216a(CheckBox checkBox) {
            this.f23053a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23053a.getText()), this.f23053a.isChecked());
            ESPView.f24018P0 = this.f23053a.isChecked();
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$a0 */
    class C3217a0 implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23055a;

        C3217a0(CheckBox checkBox) {
            this.f23055a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23055a.getText()), this.f23055a.isChecked());
            ESP.SettingValue(32, this.f23055a.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$a1 */
    class C3218a1 implements RadioGroup.OnCheckedChangeListener {
        C3218a1() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i6) {
            ESP.this.m25779M0(Integer.parseInt(((RadioButton) ESP.f22997U.findViewById(i6)).getTag().toString()));
            ESP.AimbotConfig(40, ESP.this.m25797W());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$a2 */
    class ViewOnTouchListenerC3219a2 implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        private float f23058a;

        /* JADX INFO: renamed from: b */
        private float f23059b;

        /* JADX INFO: renamed from: c */
        private int f23060c;

        /* JADX INFO: renamed from: d */
        private int f23061d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ GestureDetector f23062e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ int f23063f;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ String f23064m;

        ViewOnTouchListenerC3219a2(GestureDetector gestureDetector, int i6, String str) {
            this.f23062e = gestureDetector;
            this.f23063f = i6;
            this.f23064m = str;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (this.f23062e.onTouchEvent(motionEvent)) {
                ESP.this.f23018E[this.f23063f].setVisibility(0);
                ESP.this.f23017D[this.f23063f].setVisibility(8);
                ESPView.ChangeFightMode(false);
                ESP.SettingValue(45, false);
                return true;
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                WindowManager.LayoutParams layoutParams = ESP.this.f23040n[this.f23063f];
                this.f23060c = layoutParams.x;
                this.f23061d = layoutParams.y;
                this.f23058a = motionEvent.getRawX();
                this.f23059b = motionEvent.getRawY();
                return true;
            }
            if (action != 2) {
                return false;
            }
            ESP.this.f23040n[this.f23063f].x = this.f23060c + ((int) (motionEvent.getRawX() - this.f23058a));
            ESP.this.f23040n[this.f23063f].y = this.f23061d + ((int) (motionEvent.getRawY() - this.f23059b));
            ESP.f23004b0.putInt(this.f23064m + "_x", ESP.this.f23040n[this.f23063f].x).apply();
            ESP.f23004b0.putInt(this.f23064m + "_y", ESP.this.f23040n[this.f23063f].y).apply();
            ESP esp = ESP.this;
            WindowManager[] windowManagerArr = esp.f23020G;
            int i6 = this.f23063f;
            windowManagerArr[i6].updateViewLayout(esp.f23019F[i6], esp.f23040n[i6]);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$a3 */
    class ViewOnClickListenerC3220a3 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23066a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23067b;

        ViewOnClickListenerC3220a3(CheckBox checkBox, SharedPreferences.Editor editor) {
            this.f23066a = checkBox;
            this.f23067b = editor;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23066a.isChecked()) {
                this.f23066a.setChecked(false);
                this.f23067b.putBoolean("gyroshotgunaimbot", this.f23066a.isChecked()).apply();
                ESP.SettingValue(54, false);
            } else {
                this.f23066a.setChecked(true);
                this.f23067b.putBoolean("gyroshotgunaimbot", this.f23066a.isChecked()).apply();
                ESP.SettingValue(54, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$a4 */
    class RunnableC3221a4 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SeekBar f23069a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ TextView f23070b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ TextView f23071c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ SeekBar f23072d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ TextView f23073e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ TextView f23074f;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ SharedPreferences f23075m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ SharedPreferences.Editor f23076n;

        /* JADX INFO: renamed from: com.ninjakernel.view.ESP$a4$a */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String string;
                String string2;
                if (ESP.f23011i0 == 0 && ESP.f23012j0.isEmpty()) {
                    string = ESP.this.getResources().getString(R.string.recoilcompensation) + " (" + ESP.this.getResources().getString(R.string.no_gun) + ")";
                    RunnableC3221a4.this.f23069a.setProgress(0);
                    RunnableC3221a4.this.f23070b.setText("0");
                } else if (ESP.f23012j0.isEmpty()) {
                    string = ESP.this.getResources().getString(R.string.recoilcompensation);
                } else {
                    string = ESP.this.getResources().getString(R.string.recoilcompensation) + " (" + ESP.f23012j0 + ")";
                }
                RunnableC3221a4.this.f23071c.setText(string);
                if (ESP.f23011i0 == 0 && ESP.f23012j0.isEmpty()) {
                    string2 = ESP.this.getResources().getString(R.string.pronerecoilcompensation) + " (" + ESP.this.getResources().getString(R.string.no_gun) + ")";
                    RunnableC3221a4.this.f23072d.setProgress(0);
                    RunnableC3221a4.this.f23073e.setText("0");
                } else if (ESP.f23012j0.isEmpty()) {
                    string2 = ESP.this.getResources().getString(R.string.pronerecoilcompensation);
                } else {
                    string2 = ESP.this.getResources().getString(R.string.pronerecoilcompensation) + " (" + ESP.f23012j0 + ")";
                }
                RunnableC3221a4.this.f23074f.setText(string2);
                if (ESP.f23011i0 != 0) {
                    String str = "GRC" + ESP.f23011i0;
                    int i6 = 85;
                    if (RunnableC3221a4.this.f23075m.contains(str)) {
                        i6 = RunnableC3221a4.this.f23075m.getInt(str, 85);
                    } else {
                        RunnableC3221a4.this.f23076n.putInt(str, 85).apply();
                    }
                    ESP.AimbotConfig(12, RunnableC3221a4.this.f23075m.getInt(str, i6));
                    RunnableC3221a4 runnableC3221a4 = RunnableC3221a4.this;
                    runnableC3221a4.f23069a.setProgress(runnableC3221a4.f23075m.getInt(str, i6));
                    RunnableC3221a4 runnableC3221a5 = RunnableC3221a4.this;
                    runnableC3221a5.f23070b.setText(String.valueOf(runnableC3221a5.f23075m.getInt(str, i6)));
                    String str2 = "GLRC" + ESP.f23011i0;
                    int i7 = 95;
                    if (RunnableC3221a4.this.f23075m.contains(str2)) {
                        i7 = RunnableC3221a4.this.f23075m.getInt(str2, 95);
                    } else {
                        RunnableC3221a4.this.f23076n.putInt(str2, 95).apply();
                    }
                    ESP.AimbotConfig(18, RunnableC3221a4.this.f23075m.getInt(str2, i7));
                    RunnableC3221a4 runnableC3221a6 = RunnableC3221a4.this;
                    runnableC3221a6.f23072d.setProgress(runnableC3221a6.f23075m.getInt(str2, i7));
                    RunnableC3221a4 runnableC3221a7 = RunnableC3221a4.this;
                    runnableC3221a7.f23073e.setText(String.valueOf(runnableC3221a7.f23075m.getInt(str2, i7)));
                }
            }
        }

        RunnableC3221a4(SeekBar seekBar, TextView textView, TextView textView2, SeekBar seekBar2, TextView textView3, TextView textView4, SharedPreferences sharedPreferences, SharedPreferences.Editor editor) {
            this.f23069a = seekBar;
            this.f23070b = textView;
            this.f23071c = textView2;
            this.f23072d = seekBar2;
            this.f23073e = textView3;
            this.f23074f = textView4;
            this.f23075m = sharedPreferences;
            this.f23076n = editor;
        }

        @Override // java.lang.Runnable
        public void run() {
            while (ESP.this.f23032S) {
                try {
                    new Handler(Looper.getMainLooper()).post(new a());
                    Thread.sleep(200L);
                } catch (Exception unused) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$a5 */
    class ViewOnLongClickListenerC3222a5 implements View.OnLongClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f23079a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f23080b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ RadioButton f23081c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ RadioButton f23082d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ RadioButton f23083e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ RadioButton f23084f;

        ViewOnLongClickListenerC3222a5(String str, int i6, RadioButton radioButton, RadioButton radioButton2, RadioButton radioButton3, RadioButton radioButton4) {
            this.f23079a = str;
            this.f23080b = i6;
            this.f23081c = radioButton;
            this.f23082d = radioButton2;
            this.f23083e = radioButton3;
            this.f23084f = radioButton4;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m25833a(ViewOnLongClickListenerC3222a5 viewOnLongClickListenerC3222a5, LinearLayout linearLayout, View view) {
            viewOnLongClickListenerC3222a5.getClass();
            linearLayout.setVisibility(8);
            ESP.this.f23025L.setVisibility(0);
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m25835c(ViewOnLongClickListenerC3222a5 viewOnLongClickListenerC3222a5, String str, ColorPickerView colorPickerView, LinearLayout linearLayout, RadioButton radioButton, RadioButton radioButton2, RadioButton radioButton3, RadioButton radioButton4, View view) {
            viewOnLongClickListenerC3222a5.getClass();
            ESP.f23004b0.putInt(str, colorPickerView.getColor()).apply();
            linearLayout.setVisibility(8);
            new ColorStateList(new int[][]{new int[]{-16842912}, new int[]{android.R.attr.state_checked}}, new int[]{colorPickerView.getColor(), colorPickerView.getColor()});
            radioButton.setTextColor(colorPickerView.getColor());
            radioButton2.setTextColor(colorPickerView.getColor());
            radioButton3.setTextColor(colorPickerView.getColor());
            radioButton4.setTextColor(colorPickerView.getColor());
            ESP.this.f23025L.setVisibility(0);
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            final LinearLayout linearLayout = (LinearLayout) ESP.f22997U.findViewById(R.id.colorpicker);
            final ColorPickerView colorPickerView = (ColorPickerView) linearLayout.findViewById(R.id.cpv_color_picker_view);
            ColorPanelView colorPanelView = (ColorPanelView) linearLayout.findViewById(R.id.cpv_color_panel_old);
            final ColorPanelView colorPanelView2 = (ColorPanelView) linearLayout.findViewById(R.id.cpv_color_panel_new);
            Button button = (Button) linearLayout.findViewById(R.id.okButton);
            Button button2 = (Button) linearLayout.findViewById(R.id.cancelButton);
            ESP.this.f23025L.setVisibility(8);
            linearLayout.setVisibility(0);
            colorPickerView.m25496n(ESP.f23003a0.getInt(this.f23079a, this.f23080b), true);
            colorPanelView.setColor(ESP.f23003a0.getInt(this.f23079a, this.f23080b));
            colorPanelView2.setColor(ESP.f23003a0.getInt(this.f23079a, this.f23080b));
            colorPickerView.setOnColorChangedListener(new ColorPickerView.InterfaceC3145c() { // from class: com.ninjakernel.view.u
                @Override // com.jaredrummler.android.colorpicker.ColorPickerView.InterfaceC3145c
                /* JADX INFO: renamed from: f */
                public final void mo25497f(int i6) {
                    colorPanelView2.setColor(colorPickerView.getColor());
                }
            });
            final String str = this.f23079a;
            final RadioButton radioButton = this.f23081c;
            final RadioButton radioButton2 = this.f23082d;
            final RadioButton radioButton3 = this.f23083e;
            final RadioButton radioButton4 = this.f23084f;
            button.setOnClickListener(new View.OnClickListener() { // from class: com.ninjakernel.view.v
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ESP.ViewOnLongClickListenerC3222a5.m25835c(this.f24199a, str, colorPickerView, linearLayout, radioButton, radioButton2, radioButton3, radioButton4, view2);
                }
            });
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.ninjakernel.view.w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ESP.ViewOnLongClickListenerC3222a5.m25833a(this.f24207a, linearLayout, view2);
                }
            });
            return true;
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$b */
    class C3223b implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23086a;

        C3223b(CheckBox checkBox) {
            this.f23086a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23086a.getText()), this.f23086a.isChecked());
            ESPView.f24019Q0 = this.f23086a.isChecked();
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$b0 */
    class C3224b0 implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23088a;

        C3224b0(CheckBox checkBox) {
            this.f23088a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23088a.getText()), this.f23088a.isChecked());
            ESP.SettingValue(52, this.f23088a.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$b1 */
    class ViewOnClickListenerC3225b1 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23090a;

        ViewOnClickListenerC3225b1(CheckBox checkBox) {
            this.f23090a = checkBox;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23090a.isChecked()) {
                this.f23090a.setChecked(false);
                ESP.f22997U.findViewById(R.id.layoutCollapsed).setAlpha(1.0f);
                View view2 = ESP.f23000X;
                if (view2 != null) {
                    view2.setAlpha(1.0f);
                }
                View view3 = ESP.f22998V;
                if (view3 != null) {
                    view3.setAlpha(1.0f);
                }
                View view4 = ESP.this.f23019F[0];
                if (view4 != null) {
                    view4.setAlpha(1.0f);
                    return;
                }
                return;
            }
            this.f23090a.setChecked(true);
            ESP.f22997U.findViewById(R.id.layoutCollapsed).setAlpha(0.0f);
            View view5 = ESP.f23000X;
            if (view5 != null) {
                view5.setAlpha(0.0f);
            }
            View view6 = ESP.f22998V;
            if (view6 != null) {
                view6.setAlpha(0.0f);
            }
            View view7 = ESP.this.f23019F[0];
            if (view7 != null) {
                view7.setAlpha(0.0f);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$b2 */
    class ViewOnTouchListenerC3226b2 implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        private int f23092a;

        /* JADX INFO: renamed from: b */
        private int f23093b;

        /* JADX INFO: renamed from: c */
        private float f23094c;

        /* JADX INFO: renamed from: d */
        private float f23095d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ GestureDetector f23096e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ WindowManager.LayoutParams f23097f;

        ViewOnTouchListenerC3226b2(GestureDetector gestureDetector, WindowManager.LayoutParams layoutParams) {
            this.f23096e = gestureDetector;
            this.f23097f = layoutParams;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (this.f23096e.onTouchEvent(motionEvent)) {
                return false;
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                WindowManager.LayoutParams layoutParams = this.f23097f;
                this.f23092a = layoutParams.x;
                this.f23093b = layoutParams.y;
                this.f23094c = motionEvent.getRawX();
                this.f23095d = motionEvent.getRawY();
                return true;
            }
            if (action != 2) {
                return false;
            }
            this.f23097f.x = this.f23092a + ((int) (motionEvent.getRawX() - this.f23094c));
            this.f23097f.y = this.f23093b + ((int) (motionEvent.getRawY() - this.f23095d));
            ESP.this.f23052z.updateViewLayout(ESP.f22999W, this.f23097f);
            ESP.AimbotConfig(9, (ESP.f23003a0.getInt("width", ESP.this.m25832u0()) / 2) + this.f23097f.x);
            ESP.AimbotConfig(10, (ESP.f23003a0.getInt("height", ESP.this.m25804a0()) / 2) + this.f23097f.y);
            ESP.f23006d0.putInt("touch_x", this.f23097f.x).apply();
            ESP.f23006d0.putInt("touch_y", this.f23097f.y).apply();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$b3 */
    class ViewOnClickListenerC3227b3 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23099a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23100b;

        ViewOnClickListenerC3227b3(CheckBox checkBox, SharedPreferences.Editor editor) {
            this.f23099a = checkBox;
            this.f23100b = editor;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23099a.isChecked()) {
                this.f23099a.setChecked(false);
                this.f23100b.putBoolean("gyroaimlockshotgun", this.f23099a.isChecked()).apply();
                ESP.SettingValue(75, false);
            } else {
                this.f23099a.setChecked(true);
                this.f23100b.putBoolean("gyroaimlockshotgun", this.f23099a.isChecked()).apply();
                ESP.SettingValue(75, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$b5 */
    class ViewOnLongClickListenerC3229b5 implements View.OnLongClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f23105a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f23106b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ RadioButton f23107c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ RadioButton f23108d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ RadioButton f23109e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ RadioButton f23110f;

        ViewOnLongClickListenerC3229b5(String str, int i6, RadioButton radioButton, RadioButton radioButton2, RadioButton radioButton3, RadioButton radioButton4) {
            this.f23105a = str;
            this.f23106b = i6;
            this.f23107c = radioButton;
            this.f23108d = radioButton2;
            this.f23109e = radioButton3;
            this.f23110f = radioButton4;
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m25837b(ViewOnLongClickListenerC3229b5 viewOnLongClickListenerC3229b5, LinearLayout linearLayout, View view) {
            viewOnLongClickListenerC3229b5.getClass();
            linearLayout.setVisibility(8);
            ESP.this.f23025L.setVisibility(0);
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m25838c(ViewOnLongClickListenerC3229b5 viewOnLongClickListenerC3229b5, String str, ColorPickerView colorPickerView, LinearLayout linearLayout, RadioButton radioButton, RadioButton radioButton2, RadioButton radioButton3, RadioButton radioButton4, View view) {
            viewOnLongClickListenerC3229b5.getClass();
            ESP.f23004b0.putInt(str, colorPickerView.getColor()).apply();
            linearLayout.setVisibility(8);
            new ColorStateList(new int[][]{new int[]{-16842912}, new int[]{android.R.attr.state_checked}}, new int[]{colorPickerView.getColor(), colorPickerView.getColor()});
            radioButton.setTextColor(colorPickerView.getColor());
            radioButton2.setTextColor(colorPickerView.getColor());
            radioButton3.setTextColor(colorPickerView.getColor());
            radioButton4.setTextColor(colorPickerView.getColor());
            ESP.this.f23025L.setVisibility(0);
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            final LinearLayout linearLayout = (LinearLayout) ESP.f22997U.findViewById(R.id.colorpicker);
            final ColorPickerView colorPickerView = (ColorPickerView) linearLayout.findViewById(R.id.cpv_color_picker_view);
            ColorPanelView colorPanelView = (ColorPanelView) linearLayout.findViewById(R.id.cpv_color_panel_old);
            final ColorPanelView colorPanelView2 = (ColorPanelView) linearLayout.findViewById(R.id.cpv_color_panel_new);
            Button button = (Button) linearLayout.findViewById(R.id.okButton);
            Button button2 = (Button) linearLayout.findViewById(R.id.cancelButton);
            ESP.this.f23025L.setVisibility(8);
            linearLayout.setVisibility(0);
            colorPickerView.m25496n(ESP.f23003a0.getInt(this.f23105a, this.f23106b), true);
            colorPanelView.setColor(ESP.f23003a0.getInt(this.f23105a, this.f23106b));
            colorPanelView2.setColor(ESP.f23003a0.getInt(this.f23105a, this.f23106b));
            colorPickerView.setOnColorChangedListener(new ColorPickerView.InterfaceC3145c() { // from class: com.ninjakernel.view.x
                @Override // com.jaredrummler.android.colorpicker.ColorPickerView.InterfaceC3145c
                /* JADX INFO: renamed from: f */
                public final void mo25497f(int i6) {
                    colorPanelView2.setColor(colorPickerView.getColor());
                }
            });
            final String str = this.f23105a;
            final RadioButton radioButton = this.f23107c;
            final RadioButton radioButton2 = this.f23108d;
            final RadioButton radioButton3 = this.f23109e;
            final RadioButton radioButton4 = this.f23110f;
            button.setOnClickListener(new View.OnClickListener() { // from class: com.ninjakernel.view.y
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ESP.ViewOnLongClickListenerC3229b5.m25838c(this.f24211a, str, colorPickerView, linearLayout, radioButton, radioButton2, radioButton3, radioButton4, view2);
                }
            });
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.ninjakernel.view.z
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ESP.ViewOnLongClickListenerC3229b5.m25837b(this.f24219a, linearLayout, view2);
                }
            });
            return true;
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$c */
    class C3230c implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23112a;

        C3230c(CheckBox checkBox) {
            this.f23112a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23112a.getText()), this.f23112a.isChecked());
            ESP.SettingValue(40, this.f23112a.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$c0 */
    class ViewOnClickListenerC3231c0 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Switch f23114a;

        ViewOnClickListenerC3231c0(Switch r5) {
            this.f23114a = r5;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23114a.isChecked()) {
                this.f23114a.setChecked(false);
                ESP.this.f23018E[0].setVisibility(8);
                ESP.this.f23017D[0].setVisibility(8);
                ESP.this.m25734d1("fight_mode", false);
                ESP.SettingValue(45, false);
                ESP.this.f23019F[0].setVisibility(8);
                return;
            }
            this.f23114a.setChecked(true);
            ESP.this.f23019F[0].setAlpha(0.0f);
            ESP.this.f23019F[0].setVisibility(0);
            ESP.this.f23018E[0].setVisibility(0);
            if (ESP.this.m25789S("hide_esp")) {
                ESP esp = ESP.this;
                esp.m25763z0(esp.f23019F[0]);
            } else {
                ESP esp2 = ESP.this;
                esp2.f23019F[0].setAlpha(esp2.m25806b0() / 10.0f);
            }
            ESP.this.f23017D[0].setVisibility(8);
            ESP.this.m25734d1("fight_mode", true);
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$c1 */
    class ViewOnClickListenerC3232c1 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Switch f23116a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23117b;

        ViewOnClickListenerC3232c1(Switch r5, SharedPreferences.Editor editor) {
            this.f23116a = r5;
            this.f23117b = editor;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23116a.isChecked()) {
                this.f23116a.setChecked(false);
                this.f23117b.putBoolean("AimbotKnock", this.f23116a.isChecked()).apply();
                ESP.SettingValue(23, false);
            } else {
                this.f23116a.setChecked(true);
                this.f23117b.putBoolean("AimbotKnock", this.f23116a.isChecked()).apply();
                ESP.SettingValue(23, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$c2 */
    class ViewOnTouchListenerC3233c2 implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        private int f23119a;

        /* JADX INFO: renamed from: b */
        private int f23120b;

        /* JADX INFO: renamed from: c */
        private float f23121c;

        /* JADX INFO: renamed from: d */
        private float f23122d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ GestureDetector f23123e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ WindowManager.LayoutParams f23124f;

        ViewOnTouchListenerC3233c2(GestureDetector gestureDetector, WindowManager.LayoutParams layoutParams) {
            this.f23123e = gestureDetector;
            this.f23124f = layoutParams;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (this.f23123e.onTouchEvent(motionEvent)) {
                return false;
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                WindowManager.LayoutParams layoutParams = this.f23124f;
                this.f23119a = layoutParams.x;
                this.f23120b = layoutParams.y;
                this.f23121c = motionEvent.getRawX();
                this.f23122d = motionEvent.getRawY();
                return true;
            }
            if (action != 2) {
                return false;
            }
            this.f23124f.x = this.f23119a + ((int) (motionEvent.getRawX() - this.f23121c));
            this.f23124f.y = this.f23120b + ((int) (motionEvent.getRawY() - this.f23122d));
            ESP.this.f23015B.updateViewLayout(ESP.f23001Y, this.f23124f);
            ESP.AimbotConfig(29, (ESP.f23003a0.getInt("width", ESP.this.m25832u0()) / 2) + this.f23124f.x);
            ESP.AimbotConfig(30, (ESP.f23003a0.getInt("height", ESP.this.m25804a0()) / 2) + this.f23124f.y);
            ESP.f23006d0.putInt("touch_x_shotgun", this.f23124f.x).apply();
            ESP.f23006d0.putInt("touch_y_shotgun", this.f23124f.y).apply();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$c3 */
    class ViewOnClickListenerC3234c3 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23126a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23127b;

        ViewOnClickListenerC3234c3(CheckBox checkBox, SharedPreferences.Editor editor) {
            this.f23126a = checkBox;
            this.f23127b = editor;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23126a.isChecked()) {
                this.f23126a.setChecked(false);
                this.f23127b.putBoolean("gyro_isaimbotFOV", this.f23126a.isChecked()).apply();
                ESP.SettingValue(35, false);
            } else {
                this.f23126a.setChecked(true);
                this.f23127b.putBoolean("gyro_isaimbotFOV", this.f23126a.isChecked()).apply();
                ESP.SettingValue(35, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$c5 */
    class ViewOnLongClickListenerC3236c5 implements View.OnLongClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f23132a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f23133b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ CheckBox f23134c;

        ViewOnLongClickListenerC3236c5(String str, int i6, CheckBox checkBox) {
            this.f23132a = str;
            this.f23133b = i6;
            this.f23134c = checkBox;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m25839a(ViewOnLongClickListenerC3236c5 viewOnLongClickListenerC3236c5, String str, ColorPickerView colorPickerView, LinearLayout linearLayout, CheckBox checkBox, View view) {
            viewOnLongClickListenerC3236c5.getClass();
            ESP.f23004b0.putInt(str, colorPickerView.getColor()).apply();
            linearLayout.setVisibility(8);
            new ColorStateList(new int[][]{new int[]{-16842912}, new int[]{android.R.attr.state_checked}}, new int[]{colorPickerView.getColor(), colorPickerView.getColor()});
            checkBox.setTextColor(colorPickerView.getColor());
            ESP.this.f23025L.setVisibility(0);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m25840b(ViewOnLongClickListenerC3236c5 viewOnLongClickListenerC3236c5, LinearLayout linearLayout, View view) {
            viewOnLongClickListenerC3236c5.getClass();
            linearLayout.setVisibility(8);
            ESP.this.f23025L.setVisibility(0);
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            final LinearLayout linearLayout = (LinearLayout) ESP.f22997U.findViewById(R.id.colorpicker);
            final ColorPickerView colorPickerView = (ColorPickerView) linearLayout.findViewById(R.id.cpv_color_picker_view);
            ColorPanelView colorPanelView = (ColorPanelView) linearLayout.findViewById(R.id.cpv_color_panel_old);
            final ColorPanelView colorPanelView2 = (ColorPanelView) linearLayout.findViewById(R.id.cpv_color_panel_new);
            Button button = (Button) linearLayout.findViewById(R.id.okButton);
            Button button2 = (Button) linearLayout.findViewById(R.id.cancelButton);
            ESP.this.f23025L.setVisibility(8);
            linearLayout.setVisibility(0);
            colorPickerView.m25496n(ESP.f23003a0.getInt(this.f23132a, this.f23133b), true);
            colorPanelView.setColor(ESP.f23003a0.getInt(this.f23132a, this.f23133b));
            colorPanelView2.setColor(ESP.f23003a0.getInt(this.f23132a, this.f23133b));
            colorPickerView.setOnColorChangedListener(new ColorPickerView.InterfaceC3145c() { // from class: com.ninjakernel.view.a0
                @Override // com.jaredrummler.android.colorpicker.ColorPickerView.InterfaceC3145c
                /* JADX INFO: renamed from: f */
                public final void mo25497f(int i6) {
                    colorPanelView2.setColor(colorPickerView.getColor());
                }
            });
            final String str = this.f23132a;
            final CheckBox checkBox = this.f23134c;
            button.setOnClickListener(new View.OnClickListener() { // from class: com.ninjakernel.view.b0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ESP.ViewOnLongClickListenerC3236c5.m25839a(this.f24114a, str, colorPickerView, linearLayout, checkBox, view2);
                }
            });
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.ninjakernel.view.c0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ESP.ViewOnLongClickListenerC3236c5.m25840b(this.f24121a, linearLayout, view2);
                }
            });
            return true;
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$d */
    class C3237d implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23136a;

        C3237d(CheckBox checkBox) {
            this.f23136a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23136a.getText()), this.f23136a.isChecked());
            ESP.SettingValue(46, this.f23136a.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$d1 */
    class C3239d1 implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ LinearLayout f23142a;

        C3239d1(LinearLayout linearLayout) {
            this.f23142a = linearLayout;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1("showallitem", true);
            int childCount = this.f23142a.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                ViewGroup viewGroup = (ViewGroup) this.f23142a.getChildAt(i6);
                int childCount2 = viewGroup.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    if (viewGroup.getChildAt(i7) instanceof LinearLayout) {
                        ViewGroup viewGroup2 = (ViewGroup) viewGroup.getChildAt(i7);
                        int childCount3 = viewGroup2.getChildCount();
                        for (int i8 = 0; i8 < childCount3; i8++) {
                            CheckBox checkBox = (CheckBox) viewGroup2.getChildAt(i8);
                            checkBox.setChecked(z5);
                            ESP.this.m25734d1(checkBox.getText().toString(), z5);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$d2 */
    class ViewOnTouchListenerC3240d2 implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        private int f23144a;

        /* JADX INFO: renamed from: b */
        private int f23145b;

        /* JADX INFO: renamed from: c */
        private float f23146c;

        /* JADX INFO: renamed from: d */
        private float f23147d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ WindowManager.LayoutParams f23148e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ View f23149f;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ int f23150m;

        ViewOnTouchListenerC3240d2(WindowManager.LayoutParams layoutParams, View view, int i6) {
            this.f23148e = layoutParams;
            this.f23149f = view;
            this.f23150m = i6;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                WindowManager.LayoutParams layoutParams = this.f23148e;
                this.f23144a = layoutParams.x;
                this.f23145b = layoutParams.y;
                this.f23146c = motionEvent.getRawX();
                this.f23147d = motionEvent.getRawY();
                return true;
            }
            if (action != 2) {
                return false;
            }
            this.f23148e.x = this.f23144a + ((int) (motionEvent.getRawX() - this.f23146c));
            this.f23148e.y = this.f23145b + ((int) (motionEvent.getRawY() - this.f23147d));
            ESP.this.f23043q.updateViewLayout(this.f23149f, this.f23148e);
            if (this.f23150m == 1) {
                ESP.AimbotConfig(19, (ESP.f23003a0.getInt("width", ESP.this.m25832u0()) / 2) + ESP.this.f23047u.x);
                ESP.AimbotConfig(20, (ESP.f23003a0.getInt("height", ESP.this.m25804a0()) / 2) + ESP.this.f23047u.y);
                ESP.f23006d0.putInt("trigger1_x", ESP.this.f23047u.x).apply();
                ESP.f23006d0.putInt("trigger1_y", ESP.this.f23047u.y).apply();
            } else {
                ESP.AimbotConfig(21, (ESP.f23003a0.getInt("width", ESP.this.m25832u0()) / 2) + ESP.this.f23048v.x);
                ESP.AimbotConfig(22, (ESP.f23003a0.getInt("height", ESP.this.m25804a0()) / 2) + ESP.this.f23048v.y);
                ESP.f23006d0.putInt("trigger2_x", ESP.this.f23048v.x).apply();
                ESP.f23006d0.putInt("trigger2_y", ESP.this.f23048v.y).apply();
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$d3 */
    class ViewOnClickListenerC3241d3 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23152a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23153b;

        ViewOnClickListenerC3241d3(CheckBox checkBox, SharedPreferences.Editor editor) {
            this.f23152a = checkBox;
            this.f23153b = editor;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23152a.isChecked()) {
                this.f23152a.setChecked(false);
                this.f23153b.putBoolean("shotgunaimbot", this.f23152a.isChecked()).apply();
                ESP.SettingValue(54, false);
            } else {
                this.f23152a.setChecked(true);
                this.f23153b.putBoolean("shotgunaimbot", this.f23152a.isChecked()).apply();
                ESP.SettingValue(54, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$d5 */
    class ViewOnClickListenerC3243d5 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SharedPreferences f23158a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f23159b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f23160c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ SharedPreferences.Editor f23161d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ ImageView f23162e;

        ViewOnClickListenerC3243d5(SharedPreferences sharedPreferences, String str, int i6, SharedPreferences.Editor editor, ImageView imageView) {
            this.f23158a = sharedPreferences;
            this.f23159b = str;
            this.f23160c = i6;
            this.f23161d = editor;
            this.f23162e = imageView;
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m25843b(ViewOnClickListenerC3243d5 viewOnClickListenerC3243d5, SharedPreferences.Editor editor, String str, ColorPickerView colorPickerView, LinearLayout linearLayout, ImageView imageView, View view) {
            viewOnClickListenerC3243d5.getClass();
            editor.putInt(str, colorPickerView.getColor()).apply();
            linearLayout.setVisibility(8);
            imageView.setColorFilter(colorPickerView.getColor());
            ESP.this.f23025L.setVisibility(0);
            int color = colorPickerView.getColor();
            if (str.equals("enemy_visible_skeleton_color")) {
                ESP.this.EnemyVisibleColor(Color.alpha(color), Color.red(color), Color.green(color), Color.blue(color));
                return;
            }
            if (str.equals("enemy_cover_skeleton_color")) {
                ESP.this.EnemyCoverColor(Color.alpha(color), Color.red(color), Color.green(color), Color.blue(color));
            } else if (str.equals("bot_visible_skeleton_color")) {
                ESP.this.BotVisibleColor(Color.alpha(color), Color.red(color), Color.green(color), Color.blue(color));
            } else if (str.equals("bot_cover_skeleton_color")) {
                ESP.this.BotCoverColor(Color.alpha(color), Color.red(color), Color.green(color), Color.blue(color));
            }
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m25844c(ViewOnClickListenerC3243d5 viewOnClickListenerC3243d5, LinearLayout linearLayout, View view) {
            viewOnClickListenerC3243d5.getClass();
            linearLayout.setVisibility(8);
            ESP.this.f23025L.setVisibility(0);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            final LinearLayout linearLayout = (LinearLayout) ESP.f22997U.findViewById(R.id.colorpicker);
            final ColorPickerView colorPickerView = (ColorPickerView) linearLayout.findViewById(R.id.cpv_color_picker_view);
            ColorPanelView colorPanelView = (ColorPanelView) linearLayout.findViewById(R.id.cpv_color_panel_old);
            final ColorPanelView colorPanelView2 = (ColorPanelView) linearLayout.findViewById(R.id.cpv_color_panel_new);
            Button button = (Button) linearLayout.findViewById(R.id.okButton);
            Button button2 = (Button) linearLayout.findViewById(R.id.cancelButton);
            ESP.this.f23025L.setVisibility(8);
            linearLayout.setVisibility(0);
            colorPickerView.m25496n(this.f23158a.getInt(this.f23159b, this.f23160c), true);
            colorPanelView.setColor(this.f23158a.getInt(this.f23159b, this.f23160c));
            colorPanelView2.setColor(this.f23158a.getInt(this.f23159b, this.f23160c));
            colorPickerView.setOnColorChangedListener(new ColorPickerView.InterfaceC3145c() { // from class: com.ninjakernel.view.d0
                @Override // com.jaredrummler.android.colorpicker.ColorPickerView.InterfaceC3145c
                /* JADX INFO: renamed from: f */
                public final void mo25497f(int i6) {
                    colorPanelView2.setColor(colorPickerView.getColor());
                }
            });
            final SharedPreferences.Editor editor = this.f23161d;
            final String str = this.f23159b;
            final ImageView imageView = this.f23162e;
            button.setOnClickListener(new View.OnClickListener() { // from class: com.ninjakernel.view.e0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ESP.ViewOnClickListenerC3243d5.m25843b(this.f24129a, editor, str, colorPickerView, linearLayout, imageView, view2);
                }
            });
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.ninjakernel.view.f0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ESP.ViewOnClickListenerC3243d5.m25844c(this.f24137a, linearLayout, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$e */
    class C3244e implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23164a;

        C3244e(CheckBox checkBox) {
            this.f23164a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23164a.getText()), this.f23164a.isChecked());
            ESP.SettingValue(55, this.f23164a.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$e2 */
    class ViewOnClickListenerC3247e2 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Switch f23177a;

        ViewOnClickListenerC3247e2(Switch r5) {
            this.f23177a = r5;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23177a.isChecked()) {
                this.f23177a.setChecked(false);
                ESP.this.m25736e1("IgnoreSmoke", this.f23177a.isChecked());
                ESP.SettingValue(64, false);
            } else {
                this.f23177a.setChecked(true);
                ESP.this.m25736e1("IgnoreSmoke", this.f23177a.isChecked());
                ESP.SettingValue(64, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$e3 */
    class ViewOnClickListenerC3248e3 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23179a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23180b;

        ViewOnClickListenerC3248e3(CheckBox checkBox, SharedPreferences.Editor editor) {
            this.f23179a = checkBox;
            this.f23180b = editor;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23179a.isChecked()) {
                this.f23179a.setChecked(false);
                this.f23180b.putBoolean("gyro_isaimbottargetline", this.f23179a.isChecked()).apply();
                ESP.SettingValue(58, false);
            } else {
                this.f23179a.setChecked(true);
                this.f23180b.putBoolean("gyro_isaimbottargetline", this.f23179a.isChecked()).apply();
                ESP.SettingValue(58, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$e4 */
    class ViewOnClickListenerC3249e4 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Switch f23182a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23183b;

        ViewOnClickListenerC3249e4(Switch r5, SharedPreferences.Editor editor) {
            this.f23182a = r5;
            this.f23183b = editor;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23182a.isChecked()) {
                this.f23182a.setChecked(false);
                this.f23183b.putBoolean("BT", this.f23182a.isChecked()).apply();
                ESP.SettingValue(24, false);
                ESP.this.f23041o.setChecked(false);
                ESP.this.f23041o.startAnimation(AnimationUtils.loadAnimation(ESP.this.getApplicationContext(), R.anim.animone));
                ESP.f22998V.setVisibility(8);
                ESP.this.f23041o.setVisibility(8);
                return;
            }
            this.f23182a.setChecked(true);
            this.f23183b.putBoolean("BT", this.f23182a.isChecked()).apply();
            ESP.this.f23041o.setChecked(false);
            ESP.this.f23041o.startAnimation(AnimationUtils.loadAnimation(ESP.this.getApplicationContext(), R.anim.animone));
            ESP.f22998V.setAlpha(0.0f);
            ESP.f22998V.setVisibility(0);
            ESP.this.f23041o.setVisibility(0);
            if (ESP.this.m25789S("hide_esp")) {
                ESP.this.m25763z0(ESP.f22998V);
            } else {
                ESP.f22998V.setAlpha(ESP.this.m25806b0() / 10.0f);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$e5 */
    class C3250e5 implements RadioGroup.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RadioGroup f23185a;

        C3250e5(RadioGroup radioGroup) {
            this.f23185a = radioGroup;
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i6) {
            RadioButton radioButton = (RadioButton) ESP.f22997U.findViewById(this.f23185a.getCheckedRadioButtonId());
            ESPView.ChangeFps(Integer.parseInt(radioButton.getTag().toString()));
            ESP.this.m25784P0(Integer.parseInt(radioButton.getTag().toString()));
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$f */
    class C3251f implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23187a;

        C3251f(CheckBox checkBox) {
            this.f23187a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23187a.getText()), this.f23187a.isChecked());
            ESP.SettingValue(65, this.f23187a.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$f1 */
    class ViewOnClickListenerC3253f1 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ LinearLayout f23191a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ColorPickerView f23192b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ SharedPreferences f23193c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ ColorPanelView f23194d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ ColorPanelView f23195e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ Button f23196f;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ SharedPreferences.Editor f23197m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Button f23198n;

        ViewOnClickListenerC3253f1(LinearLayout linearLayout, ColorPickerView colorPickerView, SharedPreferences sharedPreferences, ColorPanelView colorPanelView, ColorPanelView colorPanelView2, Button button, SharedPreferences.Editor editor, Button button2) {
            this.f23191a = linearLayout;
            this.f23192b = colorPickerView;
            this.f23193c = sharedPreferences;
            this.f23194d = colorPanelView;
            this.f23195e = colorPanelView2;
            this.f23196f = button;
            this.f23197m = editor;
            this.f23198n = button2;
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m25846b(ViewOnClickListenerC3253f1 viewOnClickListenerC3253f1, LinearLayout linearLayout, View view) {
            viewOnClickListenerC3253f1.getClass();
            linearLayout.setVisibility(8);
            ESP.this.f23025L.setVisibility(0);
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m25847c(ViewOnClickListenerC3253f1 viewOnClickListenerC3253f1, SharedPreferences.Editor editor, ColorPickerView colorPickerView, LinearLayout linearLayout, View view) {
            viewOnClickListenerC3253f1.getClass();
            editor.putInt("vehicle_color", colorPickerView.getColor()).apply();
            ViewGroup viewGroup = (ViewGroup) ((LinearLayout) ESP.f22997U.findViewById(R.id.items_menu)).getChildAt(ESP.this.f23022I - 1);
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                if (viewGroup.getChildAt(i6) instanceof LinearLayout) {
                    ViewGroup viewGroup2 = (ViewGroup) viewGroup.getChildAt(i6);
                    int childCount2 = viewGroup2.getChildCount();
                    for (int i7 = 0; i7 < childCount2; i7++) {
                        CheckBox checkBox = (CheckBox) viewGroup2.getChildAt(i7);
                        if (ESP.f23003a0.getBoolean(String.valueOf(checkBox.getText()), false)) {
                            checkBox.setTextColor(colorPickerView.getColor());
                            editor.putInt(((Object) checkBox.getText()) + "_color", colorPickerView.getColor()).apply();
                        }
                    }
                }
            }
            linearLayout.setVisibility(8);
            ESP.this.f23025L.setVisibility(0);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ESP.this.f23025L.setVisibility(8);
            this.f23191a.setVisibility(0);
            this.f23192b.m25496n(this.f23193c.getInt("item_color", Color.parseColor("#FFCD02")), true);
            this.f23194d.setColor(this.f23193c.getInt("item_color", Color.parseColor("#FFCD02")));
            this.f23195e.setColor(this.f23193c.getInt("item_color", Color.parseColor("#FFCD02")));
            final ColorPickerView colorPickerView = this.f23192b;
            final ColorPanelView colorPanelView = this.f23195e;
            colorPickerView.setOnColorChangedListener(new ColorPickerView.InterfaceC3145c() { // from class: com.ninjakernel.view.l
                @Override // com.jaredrummler.android.colorpicker.ColorPickerView.InterfaceC3145c
                /* JADX INFO: renamed from: f */
                public final void mo25497f(int i6) {
                    colorPanelView.setColor(colorPickerView.getColor());
                }
            });
            Button button = this.f23196f;
            final SharedPreferences.Editor editor = this.f23197m;
            final ColorPickerView colorPickerView2 = this.f23192b;
            final LinearLayout linearLayout = this.f23191a;
            button.setOnClickListener(new View.OnClickListener() { // from class: com.ninjakernel.view.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ESP.ViewOnClickListenerC3253f1.m25847c(this.f24163a, editor, colorPickerView2, linearLayout, view2);
                }
            });
            Button button2 = this.f23198n;
            final LinearLayout linearLayout2 = this.f23191a;
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.ninjakernel.view.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ESP.ViewOnClickListenerC3253f1.m25846b(this.f24170a, linearLayout2, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$f2 */
    class ViewOnClickListenerC3254f2 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23200a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23201b;

        ViewOnClickListenerC3254f2(CheckBox checkBox, SharedPreferences.Editor editor) {
            this.f23200a = checkBox;
            this.f23201b = editor;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23200a.isChecked()) {
                this.f23200a.setChecked(false);
                this.f23201b.putBoolean("invert_touch", false).apply();
            } else {
                this.f23200a.setChecked(true);
                this.f23201b.putBoolean("invert_touch", true).apply();
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$f3 */
    class C3255f3 implements SegmentedButtonGroup.InterfaceC0940c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SharedPreferences.Editor f23203a;

        C3255f3(SharedPreferences.Editor editor) {
            this.f23203a = editor;
        }

        @Override // com.alimaddi.segmentedbutton.SegmentedButtonGroup.InterfaceC0940c
        /* JADX INFO: renamed from: a */
        public void mo6685a(int i6) {
            this.f23203a.putInt("savedSettings", i6).apply();
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$f4 */
    class ViewOnClickListenerC3256f4 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23205a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23206b;

        ViewOnClickListenerC3256f4(CheckBox checkBox, SharedPreferences.Editor editor) {
            this.f23205a = checkBox;
            this.f23206b = editor;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23205a.isChecked()) {
                this.f23205a.setChecked(false);
                this.f23206b.putBoolean("isbtFOV", this.f23205a.isChecked()).apply();
                ESP.SettingValue(74, false);
            } else {
                this.f23205a.setChecked(true);
                this.f23206b.putBoolean("isbtFOV", this.f23205a.isChecked()).apply();
                ESP.SettingValue(74, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$g */
    class C3258g implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23211a;

        C3258g(CheckBox checkBox) {
            this.f23211a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23211a.getText()), this.f23211a.isChecked());
            ESP.SettingValue(41, this.f23211a.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$g0 */
    class C3259g0 implements RadioGroup.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SharedPreferences.Editor f23213a;

        C3259g0(SharedPreferences.Editor editor) {
            this.f23213a = editor;
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i6) {
            ESP.this.Target(Integer.parseInt(((RadioButton) ESP.f22997U.findViewById(radioGroup.getCheckedRadioButtonId())).getTag().toString()));
            this.f23213a.putInt("target", Integer.parseInt(ESP.f22997U.findViewById(radioGroup.getCheckedRadioButtonId()).getTag().toString())).apply();
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$g1 */
    class ViewOnClickListenerC3260g1 implements View.OnClickListener {

        /* JADX INFO: renamed from: A */
        final /* synthetic */ TextView f23215A;

        /* JADX INFO: renamed from: B */
        final /* synthetic */ TextView f23216B;

        /* JADX INFO: renamed from: C */
        final /* synthetic */ TextView f23217C;

        /* JADX INFO: renamed from: D */
        final /* synthetic */ TextView f23218D;

        /* JADX INFO: renamed from: E */
        final /* synthetic */ TextView f23219E;

        /* JADX INFO: renamed from: F */
        final /* synthetic */ TextView f23220F;

        /* JADX INFO: renamed from: G */
        final /* synthetic */ TextView f23221G;

        /* JADX INFO: renamed from: H */
        final /* synthetic */ TextView f23222H;

        /* JADX INFO: renamed from: I */
        final /* synthetic */ LinearLayout f23223I;

        /* JADX INFO: renamed from: J */
        final /* synthetic */ TextView f23224J;

        /* JADX INFO: renamed from: a */
        final /* synthetic */ LinearLayout f23226a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ LinearLayout f23227b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ LinearLayout f23228c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ LinearLayout f23229d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ LinearLayout f23230e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ LinearLayout f23231f;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ LinearLayout f23232m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ LinearLayout f23233n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ LinearLayout f23234o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ LinearLayout f23235p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ LinearLayout f23236q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ LinearLayout f23237r;

        /* JADX INFO: renamed from: s */
        final /* synthetic */ LinearLayout f23238s;

        /* JADX INFO: renamed from: t */
        final /* synthetic */ LinearLayout f23239t;

        /* JADX INFO: renamed from: u */
        final /* synthetic */ TextView f23240u;

        /* JADX INFO: renamed from: v */
        final /* synthetic */ TextView f23241v;

        /* JADX INFO: renamed from: w */
        final /* synthetic */ TextView f23242w;

        /* JADX INFO: renamed from: x */
        final /* synthetic */ TextView f23243x;

        /* JADX INFO: renamed from: y */
        final /* synthetic */ TextView f23244y;

        /* JADX INFO: renamed from: z */
        final /* synthetic */ TextView f23245z;

        ViewOnClickListenerC3260g1(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, LinearLayout linearLayout7, LinearLayout linearLayout8, LinearLayout linearLayout9, LinearLayout linearLayout10, LinearLayout linearLayout11, LinearLayout linearLayout12, LinearLayout linearLayout13, LinearLayout linearLayout14, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, LinearLayout linearLayout15, TextView textView15) {
            this.f23226a = linearLayout;
            this.f23227b = linearLayout2;
            this.f23228c = linearLayout3;
            this.f23229d = linearLayout4;
            this.f23230e = linearLayout5;
            this.f23231f = linearLayout6;
            this.f23232m = linearLayout7;
            this.f23233n = linearLayout8;
            this.f23234o = linearLayout9;
            this.f23235p = linearLayout10;
            this.f23236q = linearLayout11;
            this.f23237r = linearLayout12;
            this.f23238s = linearLayout13;
            this.f23239t = linearLayout14;
            this.f23240u = textView;
            this.f23241v = textView2;
            this.f23242w = textView3;
            this.f23243x = textView4;
            this.f23244y = textView5;
            this.f23245z = textView6;
            this.f23215A = textView7;
            this.f23216B = textView8;
            this.f23217C = textView9;
            this.f23218D = textView10;
            this.f23219E = textView11;
            this.f23220F = textView12;
            this.f23221G = textView13;
            this.f23222H = textView14;
            this.f23223I = linearLayout15;
            this.f23224J = textView15;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ESP esp = ESP.this;
            esp.f23022I = 1;
            esp.m25726F0(this.f23226a, this.f23227b, this.f23228c, this.f23229d, this.f23230e, this.f23231f, this.f23232m, this.f23233n, this.f23234o, this.f23235p, this.f23236q, this.f23237r, this.f23238s, this.f23239t, this.f23240u, this.f23241v, this.f23242w, this.f23243x, this.f23244y, this.f23245z, this.f23215A, this.f23216B, this.f23217C, this.f23218D, this.f23219E, this.f23220F, this.f23221G, this.f23222H, this.f23223I, this.f23224J);
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$g4 */
    class ViewOnClickListenerC3263g4 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Switch f23252a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23253b;

        ViewOnClickListenerC3263g4(Switch r5, SharedPreferences.Editor editor) {
            this.f23252a = r5;
            this.f23253b = editor;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23252a.isChecked()) {
                this.f23252a.setChecked(false);
                this.f23253b.putBoolean("BTKnock", this.f23252a.isChecked()).apply();
                ESP.SettingValue(25, false);
            } else {
                this.f23252a.setChecked(true);
                this.f23253b.putBoolean("BTKnock", this.f23252a.isChecked()).apply();
                ESP.SettingValue(25, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$g5 */
    class C3264g5 implements RadioGroup.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RadioGroup f23255a;

        C3264g5(RadioGroup radioGroup) {
            this.f23255a = radioGroup;
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i6) {
            RadioButton radioButton = (RadioButton) ESP.f22997U.findViewById(this.f23255a.getCheckedRadioButtonId());
            ESP.this.m25777L0(Integer.parseInt(radioButton.getTag().toString()));
            ESP.this.BoxStyle(Integer.parseInt(radioButton.getTag().toString()));
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$h */
    class C3265h implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23257a;

        C3265h(CheckBox checkBox) {
            this.f23257a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23257a.getText()), this.f23257a.isChecked());
            ESP.SettingValue(2, this.f23257a.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$h1 */
    class ViewOnClickListenerC3267h1 implements View.OnClickListener {

        /* JADX INFO: renamed from: A */
        final /* synthetic */ TextView f23261A;

        /* JADX INFO: renamed from: B */
        final /* synthetic */ TextView f23262B;

        /* JADX INFO: renamed from: C */
        final /* synthetic */ TextView f23263C;

        /* JADX INFO: renamed from: D */
        final /* synthetic */ TextView f23264D;

        /* JADX INFO: renamed from: E */
        final /* synthetic */ TextView f23265E;

        /* JADX INFO: renamed from: F */
        final /* synthetic */ TextView f23266F;

        /* JADX INFO: renamed from: G */
        final /* synthetic */ TextView f23267G;

        /* JADX INFO: renamed from: H */
        final /* synthetic */ TextView f23268H;

        /* JADX INFO: renamed from: I */
        final /* synthetic */ LinearLayout f23269I;

        /* JADX INFO: renamed from: J */
        final /* synthetic */ TextView f23270J;

        /* JADX INFO: renamed from: a */
        final /* synthetic */ LinearLayout f23272a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ LinearLayout f23273b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ LinearLayout f23274c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ LinearLayout f23275d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ LinearLayout f23276e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ LinearLayout f23277f;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ LinearLayout f23278m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ LinearLayout f23279n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ LinearLayout f23280o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ LinearLayout f23281p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ LinearLayout f23282q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ LinearLayout f23283r;

        /* JADX INFO: renamed from: s */
        final /* synthetic */ LinearLayout f23284s;

        /* JADX INFO: renamed from: t */
        final /* synthetic */ LinearLayout f23285t;

        /* JADX INFO: renamed from: u */
        final /* synthetic */ TextView f23286u;

        /* JADX INFO: renamed from: v */
        final /* synthetic */ TextView f23287v;

        /* JADX INFO: renamed from: w */
        final /* synthetic */ TextView f23288w;

        /* JADX INFO: renamed from: x */
        final /* synthetic */ TextView f23289x;

        /* JADX INFO: renamed from: y */
        final /* synthetic */ TextView f23290y;

        /* JADX INFO: renamed from: z */
        final /* synthetic */ TextView f23291z;

        ViewOnClickListenerC3267h1(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, LinearLayout linearLayout7, LinearLayout linearLayout8, LinearLayout linearLayout9, LinearLayout linearLayout10, LinearLayout linearLayout11, LinearLayout linearLayout12, LinearLayout linearLayout13, LinearLayout linearLayout14, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, LinearLayout linearLayout15, TextView textView15) {
            this.f23272a = linearLayout;
            this.f23273b = linearLayout2;
            this.f23274c = linearLayout3;
            this.f23275d = linearLayout4;
            this.f23276e = linearLayout5;
            this.f23277f = linearLayout6;
            this.f23278m = linearLayout7;
            this.f23279n = linearLayout8;
            this.f23280o = linearLayout9;
            this.f23281p = linearLayout10;
            this.f23282q = linearLayout11;
            this.f23283r = linearLayout12;
            this.f23284s = linearLayout13;
            this.f23285t = linearLayout14;
            this.f23286u = textView;
            this.f23287v = textView2;
            this.f23288w = textView3;
            this.f23289x = textView4;
            this.f23290y = textView5;
            this.f23291z = textView6;
            this.f23261A = textView7;
            this.f23262B = textView8;
            this.f23263C = textView9;
            this.f23264D = textView10;
            this.f23265E = textView11;
            this.f23266F = textView12;
            this.f23267G = textView13;
            this.f23268H = textView14;
            this.f23269I = linearLayout15;
            this.f23270J = textView15;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ESP esp = ESP.this;
            esp.f23022I = 2;
            esp.m25726F0(this.f23272a, this.f23273b, this.f23274c, this.f23275d, this.f23276e, this.f23277f, this.f23278m, this.f23279n, this.f23280o, this.f23281p, this.f23282q, this.f23283r, this.f23284s, this.f23285t, this.f23286u, this.f23287v, this.f23288w, this.f23289x, this.f23290y, this.f23291z, this.f23261A, this.f23262B, this.f23263C, this.f23264D, this.f23265E, this.f23266F, this.f23267G, this.f23268H, this.f23269I, this.f23270J);
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$h2 */
    class RunnableC3268h2 implements Runnable {
        RunnableC3268h2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (ESP.this.f23032S) {
                try {
                    ESP.this.m25729X("invert_touch", "savedSettings");
                    Thread.sleep(500L);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$h4 */
    class ViewOnClickListenerC3270h4 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Switch f23296a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23297b;

        ViewOnClickListenerC3270h4(Switch r5, SharedPreferences.Editor editor) {
            this.f23296a = r5;
            this.f23297b = editor;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23296a.isChecked()) {
                this.f23296a.setChecked(false);
                this.f23297b.putBoolean("BTBots", this.f23296a.isChecked()).apply();
                ESP.SettingValue(37, false);
            } else {
                this.f23296a.setChecked(true);
                this.f23297b.putBoolean("BTBots", this.f23296a.isChecked()).apply();
                ESP.SettingValue(37, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$h5 */
    class C3271h5 implements RadioGroup.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RadioGroup f23299a;

        C3271h5(RadioGroup radioGroup) {
            this.f23299a = radioGroup;
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i6) {
            RadioButton radioButton = (RadioButton) ESP.f22997U.findViewById(this.f23299a.getCheckedRadioButtonId());
            int i7 = Integer.parseInt(radioButton.getTag().toString());
            ESP.AimbotConfig(39, i7);
            Startup.f22993m = i7;
            ESP.this.m25782O0(Integer.parseInt(radioButton.getTag().toString()));
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$i */
    class C3272i implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23301a;

        C3272i(CheckBox checkBox) {
            this.f23301a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23301a.getText()), this.f23301a.isChecked());
            ESP.SettingValue(9, this.f23301a.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$i1 */
    class ViewOnClickListenerC3274i1 implements View.OnClickListener {

        /* JADX INFO: renamed from: A */
        final /* synthetic */ TextView f23306A;

        /* JADX INFO: renamed from: B */
        final /* synthetic */ TextView f23307B;

        /* JADX INFO: renamed from: C */
        final /* synthetic */ TextView f23308C;

        /* JADX INFO: renamed from: D */
        final /* synthetic */ TextView f23309D;

        /* JADX INFO: renamed from: E */
        final /* synthetic */ TextView f23310E;

        /* JADX INFO: renamed from: F */
        final /* synthetic */ TextView f23311F;

        /* JADX INFO: renamed from: G */
        final /* synthetic */ TextView f23312G;

        /* JADX INFO: renamed from: H */
        final /* synthetic */ TextView f23313H;

        /* JADX INFO: renamed from: I */
        final /* synthetic */ LinearLayout f23314I;

        /* JADX INFO: renamed from: J */
        final /* synthetic */ TextView f23315J;

        /* JADX INFO: renamed from: a */
        final /* synthetic */ LinearLayout f23317a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ LinearLayout f23318b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ LinearLayout f23319c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ LinearLayout f23320d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ LinearLayout f23321e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ LinearLayout f23322f;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ LinearLayout f23323m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ LinearLayout f23324n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ LinearLayout f23325o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ LinearLayout f23326p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ LinearLayout f23327q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ LinearLayout f23328r;

        /* JADX INFO: renamed from: s */
        final /* synthetic */ LinearLayout f23329s;

        /* JADX INFO: renamed from: t */
        final /* synthetic */ LinearLayout f23330t;

        /* JADX INFO: renamed from: u */
        final /* synthetic */ TextView f23331u;

        /* JADX INFO: renamed from: v */
        final /* synthetic */ TextView f23332v;

        /* JADX INFO: renamed from: w */
        final /* synthetic */ TextView f23333w;

        /* JADX INFO: renamed from: x */
        final /* synthetic */ TextView f23334x;

        /* JADX INFO: renamed from: y */
        final /* synthetic */ TextView f23335y;

        /* JADX INFO: renamed from: z */
        final /* synthetic */ TextView f23336z;

        ViewOnClickListenerC3274i1(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, LinearLayout linearLayout7, LinearLayout linearLayout8, LinearLayout linearLayout9, LinearLayout linearLayout10, LinearLayout linearLayout11, LinearLayout linearLayout12, LinearLayout linearLayout13, LinearLayout linearLayout14, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, LinearLayout linearLayout15, TextView textView15) {
            this.f23317a = linearLayout;
            this.f23318b = linearLayout2;
            this.f23319c = linearLayout3;
            this.f23320d = linearLayout4;
            this.f23321e = linearLayout5;
            this.f23322f = linearLayout6;
            this.f23323m = linearLayout7;
            this.f23324n = linearLayout8;
            this.f23325o = linearLayout9;
            this.f23326p = linearLayout10;
            this.f23327q = linearLayout11;
            this.f23328r = linearLayout12;
            this.f23329s = linearLayout13;
            this.f23330t = linearLayout14;
            this.f23331u = textView;
            this.f23332v = textView2;
            this.f23333w = textView3;
            this.f23334x = textView4;
            this.f23335y = textView5;
            this.f23336z = textView6;
            this.f23306A = textView7;
            this.f23307B = textView8;
            this.f23308C = textView9;
            this.f23309D = textView10;
            this.f23310E = textView11;
            this.f23311F = textView12;
            this.f23312G = textView13;
            this.f23313H = textView14;
            this.f23314I = linearLayout15;
            this.f23315J = textView15;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ESP esp = ESP.this;
            esp.f23022I = 3;
            esp.m25726F0(this.f23317a, this.f23318b, this.f23319c, this.f23320d, this.f23321e, this.f23322f, this.f23323m, this.f23324n, this.f23325o, this.f23326p, this.f23327q, this.f23328r, this.f23329s, this.f23330t, this.f23331u, this.f23332v, this.f23333w, this.f23334x, this.f23335y, this.f23336z, this.f23306A, this.f23307B, this.f23308C, this.f23309D, this.f23310E, this.f23311F, this.f23312G, this.f23313H, this.f23314I, this.f23315J);
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$i4 */
    class ViewOnClickListenerC3277i4 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Switch f23343a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23344b;

        ViewOnClickListenerC3277i4(Switch r5, SharedPreferences.Editor editor) {
            this.f23343a = r5;
            this.f23344b = editor;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23343a.isChecked()) {
                this.f23343a.setChecked(false);
                this.f23344b.putBoolean("BTIgnoreHidden", this.f23343a.isChecked()).apply();
                ESP.SettingValue(73, false);
            } else {
                this.f23343a.setChecked(true);
                this.f23344b.putBoolean("BTIgnoreHidden", this.f23343a.isChecked()).apply();
                ESP.SettingValue(73, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$i5 */
    class C3278i5 implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23346a;

        C3278i5(CheckBox checkBox) {
            this.f23346a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23346a.getText()), this.f23346a.isChecked());
            ESP.SettingValue(42, this.f23346a.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$j */
    class C3279j implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23348a;

        C3279j(CheckBox checkBox) {
            this.f23348a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23348a.getText()), this.f23348a.isChecked());
            ESP.SettingValue(12, this.f23348a.isChecked());
            ESPView.f24022T0 = this.f23348a.isChecked();
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$j1 */
    class ViewOnClickListenerC3281j1 implements View.OnClickListener {

        /* JADX INFO: renamed from: A */
        final /* synthetic */ TextView f23352A;

        /* JADX INFO: renamed from: B */
        final /* synthetic */ TextView f23353B;

        /* JADX INFO: renamed from: C */
        final /* synthetic */ TextView f23354C;

        /* JADX INFO: renamed from: D */
        final /* synthetic */ TextView f23355D;

        /* JADX INFO: renamed from: E */
        final /* synthetic */ TextView f23356E;

        /* JADX INFO: renamed from: F */
        final /* synthetic */ TextView f23357F;

        /* JADX INFO: renamed from: G */
        final /* synthetic */ TextView f23358G;

        /* JADX INFO: renamed from: H */
        final /* synthetic */ TextView f23359H;

        /* JADX INFO: renamed from: I */
        final /* synthetic */ LinearLayout f23360I;

        /* JADX INFO: renamed from: J */
        final /* synthetic */ TextView f23361J;

        /* JADX INFO: renamed from: a */
        final /* synthetic */ LinearLayout f23363a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ LinearLayout f23364b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ LinearLayout f23365c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ LinearLayout f23366d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ LinearLayout f23367e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ LinearLayout f23368f;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ LinearLayout f23369m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ LinearLayout f23370n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ LinearLayout f23371o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ LinearLayout f23372p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ LinearLayout f23373q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ LinearLayout f23374r;

        /* JADX INFO: renamed from: s */
        final /* synthetic */ LinearLayout f23375s;

        /* JADX INFO: renamed from: t */
        final /* synthetic */ LinearLayout f23376t;

        /* JADX INFO: renamed from: u */
        final /* synthetic */ TextView f23377u;

        /* JADX INFO: renamed from: v */
        final /* synthetic */ TextView f23378v;

        /* JADX INFO: renamed from: w */
        final /* synthetic */ TextView f23379w;

        /* JADX INFO: renamed from: x */
        final /* synthetic */ TextView f23380x;

        /* JADX INFO: renamed from: y */
        final /* synthetic */ TextView f23381y;

        /* JADX INFO: renamed from: z */
        final /* synthetic */ TextView f23382z;

        ViewOnClickListenerC3281j1(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, LinearLayout linearLayout7, LinearLayout linearLayout8, LinearLayout linearLayout9, LinearLayout linearLayout10, LinearLayout linearLayout11, LinearLayout linearLayout12, LinearLayout linearLayout13, LinearLayout linearLayout14, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, LinearLayout linearLayout15, TextView textView15) {
            this.f23363a = linearLayout;
            this.f23364b = linearLayout2;
            this.f23365c = linearLayout3;
            this.f23366d = linearLayout4;
            this.f23367e = linearLayout5;
            this.f23368f = linearLayout6;
            this.f23369m = linearLayout7;
            this.f23370n = linearLayout8;
            this.f23371o = linearLayout9;
            this.f23372p = linearLayout10;
            this.f23373q = linearLayout11;
            this.f23374r = linearLayout12;
            this.f23375s = linearLayout13;
            this.f23376t = linearLayout14;
            this.f23377u = textView;
            this.f23378v = textView2;
            this.f23379w = textView3;
            this.f23380x = textView4;
            this.f23381y = textView5;
            this.f23382z = textView6;
            this.f23352A = textView7;
            this.f23353B = textView8;
            this.f23354C = textView9;
            this.f23355D = textView10;
            this.f23356E = textView11;
            this.f23357F = textView12;
            this.f23358G = textView13;
            this.f23359H = textView14;
            this.f23360I = linearLayout15;
            this.f23361J = textView15;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ESP esp = ESP.this;
            esp.f23022I = 4;
            esp.m25726F0(this.f23363a, this.f23364b, this.f23365c, this.f23366d, this.f23367e, this.f23368f, this.f23369m, this.f23370n, this.f23371o, this.f23372p, this.f23373q, this.f23374r, this.f23375s, this.f23376t, this.f23377u, this.f23378v, this.f23379w, this.f23380x, this.f23381y, this.f23382z, this.f23352A, this.f23353B, this.f23354C, this.f23355D, this.f23356E, this.f23357F, this.f23358G, this.f23359H, this.f23360I, this.f23361J);
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$j3 */
    class C3283j3 implements RadioGroup.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SharedPreferences.Editor f23386a;

        C3283j3(SharedPreferences.Editor editor) {
            this.f23386a = editor;
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i6) {
            ESP.this.AimWhen(Integer.parseInt(((RadioButton) ESP.f22997U.findViewById(radioGroup.getCheckedRadioButtonId())).getTag().toString()));
            this.f23386a.putInt("gyro_aimbot_when", Integer.parseInt(ESP.f22997U.findViewById(radioGroup.getCheckedRadioButtonId()).getTag().toString())).apply();
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$j4 */
    class ViewOnClickListenerC3284j4 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Switch f23388a;

        ViewOnClickListenerC3284j4(Switch r5) {
            this.f23388a = r5;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23388a.isChecked()) {
                this.f23388a.setChecked(false);
                ESP.this.m25736e1("BTIgnoreSmoke", this.f23388a.isChecked());
                ESP.SettingValue(72, false);
            } else {
                this.f23388a.setChecked(true);
                ESP.this.m25736e1("BTIgnoreSmoke", this.f23388a.isChecked());
                ESP.SettingValue(72, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$j5 */
    class C3285j5 implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23390a;

        C3285j5(CheckBox checkBox) {
            this.f23390a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23390a.getText()), this.f23390a.isChecked());
            ESP.SettingValue(43, this.f23390a.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$k1 */
    class ViewOnClickListenerC3288k1 implements View.OnClickListener {

        /* JADX INFO: renamed from: A */
        final /* synthetic */ TextView f23398A;

        /* JADX INFO: renamed from: B */
        final /* synthetic */ TextView f23399B;

        /* JADX INFO: renamed from: C */
        final /* synthetic */ TextView f23400C;

        /* JADX INFO: renamed from: D */
        final /* synthetic */ TextView f23401D;

        /* JADX INFO: renamed from: E */
        final /* synthetic */ TextView f23402E;

        /* JADX INFO: renamed from: F */
        final /* synthetic */ TextView f23403F;

        /* JADX INFO: renamed from: G */
        final /* synthetic */ TextView f23404G;

        /* JADX INFO: renamed from: H */
        final /* synthetic */ TextView f23405H;

        /* JADX INFO: renamed from: I */
        final /* synthetic */ LinearLayout f23406I;

        /* JADX INFO: renamed from: J */
        final /* synthetic */ TextView f23407J;

        /* JADX INFO: renamed from: a */
        final /* synthetic */ LinearLayout f23409a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ LinearLayout f23410b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ LinearLayout f23411c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ LinearLayout f23412d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ LinearLayout f23413e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ LinearLayout f23414f;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ LinearLayout f23415m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ LinearLayout f23416n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ LinearLayout f23417o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ LinearLayout f23418p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ LinearLayout f23419q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ LinearLayout f23420r;

        /* JADX INFO: renamed from: s */
        final /* synthetic */ LinearLayout f23421s;

        /* JADX INFO: renamed from: t */
        final /* synthetic */ LinearLayout f23422t;

        /* JADX INFO: renamed from: u */
        final /* synthetic */ TextView f23423u;

        /* JADX INFO: renamed from: v */
        final /* synthetic */ TextView f23424v;

        /* JADX INFO: renamed from: w */
        final /* synthetic */ TextView f23425w;

        /* JADX INFO: renamed from: x */
        final /* synthetic */ TextView f23426x;

        /* JADX INFO: renamed from: y */
        final /* synthetic */ TextView f23427y;

        /* JADX INFO: renamed from: z */
        final /* synthetic */ TextView f23428z;

        ViewOnClickListenerC3288k1(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, LinearLayout linearLayout7, LinearLayout linearLayout8, LinearLayout linearLayout9, LinearLayout linearLayout10, LinearLayout linearLayout11, LinearLayout linearLayout12, LinearLayout linearLayout13, LinearLayout linearLayout14, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, LinearLayout linearLayout15, TextView textView15) {
            this.f23409a = linearLayout;
            this.f23410b = linearLayout2;
            this.f23411c = linearLayout3;
            this.f23412d = linearLayout4;
            this.f23413e = linearLayout5;
            this.f23414f = linearLayout6;
            this.f23415m = linearLayout7;
            this.f23416n = linearLayout8;
            this.f23417o = linearLayout9;
            this.f23418p = linearLayout10;
            this.f23419q = linearLayout11;
            this.f23420r = linearLayout12;
            this.f23421s = linearLayout13;
            this.f23422t = linearLayout14;
            this.f23423u = textView;
            this.f23424v = textView2;
            this.f23425w = textView3;
            this.f23426x = textView4;
            this.f23427y = textView5;
            this.f23428z = textView6;
            this.f23398A = textView7;
            this.f23399B = textView8;
            this.f23400C = textView9;
            this.f23401D = textView10;
            this.f23402E = textView11;
            this.f23403F = textView12;
            this.f23404G = textView13;
            this.f23405H = textView14;
            this.f23406I = linearLayout15;
            this.f23407J = textView15;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ESP esp = ESP.this;
            esp.f23022I = 5;
            esp.m25726F0(this.f23409a, this.f23410b, this.f23411c, this.f23412d, this.f23413e, this.f23414f, this.f23415m, this.f23416n, this.f23417o, this.f23418p, this.f23419q, this.f23420r, this.f23421s, this.f23422t, this.f23423u, this.f23424v, this.f23425w, this.f23426x, this.f23427y, this.f23428z, this.f23398A, this.f23399B, this.f23400C, this.f23401D, this.f23402E, this.f23403F, this.f23404G, this.f23405H, this.f23406I, this.f23407J);
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$k3 */
    class C3290k3 implements RadioGroup.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SharedPreferences.Editor f23432a;

        C3290k3(SharedPreferences.Editor editor) {
            this.f23432a = editor;
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i6) {
            ESP.this.Target(Integer.parseInt(((RadioButton) ESP.f22997U.findViewById(radioGroup.getCheckedRadioButtonId())).getTag().toString()));
            this.f23432a.putInt("gyro_target", Integer.parseInt(ESP.f22997U.findViewById(radioGroup.getCheckedRadioButtonId()).getTag().toString())).apply();
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$k4 */
    class ViewOnClickListenerC3291k4 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23434a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23435b;

        ViewOnClickListenerC3291k4(CheckBox checkBox, SharedPreferences.Editor editor) {
            this.f23434a = checkBox;
            this.f23435b = editor;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23434a.isChecked()) {
                this.f23434a.setChecked(false);
                this.f23435b.putBoolean("isaimbottargetline", this.f23434a.isChecked()).apply();
                ESP.SettingValue(58, false);
            } else {
                this.f23434a.setChecked(true);
                this.f23435b.putBoolean("isaimbottargetline", this.f23434a.isChecked()).apply();
                ESP.SettingValue(58, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$k5 */
    class C3292k5 implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23437a;

        C3292k5(CheckBox checkBox) {
            this.f23437a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23437a.getText()), this.f23437a.isChecked());
            ESP.SettingValue(44, this.f23437a.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$l */
    class C3293l implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23439a;

        C3293l(CheckBox checkBox) {
            this.f23439a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            if (this.f23439a.isChecked()) {
                ESP.this.m25734d1(String.valueOf(this.f23439a.getText()), this.f23439a.isChecked());
                ESP.SettingValue(5, this.f23439a.isChecked());
            } else {
                ESP.this.m25734d1(String.valueOf(this.f23439a.getText()), this.f23439a.isChecked());
                ESP.SettingValue(5, this.f23439a.isChecked());
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$l1 */
    class ViewOnClickListenerC3295l1 implements View.OnClickListener {

        /* JADX INFO: renamed from: A */
        final /* synthetic */ TextView f23443A;

        /* JADX INFO: renamed from: B */
        final /* synthetic */ TextView f23444B;

        /* JADX INFO: renamed from: C */
        final /* synthetic */ TextView f23445C;

        /* JADX INFO: renamed from: D */
        final /* synthetic */ TextView f23446D;

        /* JADX INFO: renamed from: E */
        final /* synthetic */ TextView f23447E;

        /* JADX INFO: renamed from: F */
        final /* synthetic */ TextView f23448F;

        /* JADX INFO: renamed from: G */
        final /* synthetic */ TextView f23449G;

        /* JADX INFO: renamed from: H */
        final /* synthetic */ TextView f23450H;

        /* JADX INFO: renamed from: I */
        final /* synthetic */ LinearLayout f23451I;

        /* JADX INFO: renamed from: J */
        final /* synthetic */ TextView f23452J;

        /* JADX INFO: renamed from: a */
        final /* synthetic */ LinearLayout f23454a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ LinearLayout f23455b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ LinearLayout f23456c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ LinearLayout f23457d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ LinearLayout f23458e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ LinearLayout f23459f;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ LinearLayout f23460m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ LinearLayout f23461n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ LinearLayout f23462o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ LinearLayout f23463p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ LinearLayout f23464q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ LinearLayout f23465r;

        /* JADX INFO: renamed from: s */
        final /* synthetic */ LinearLayout f23466s;

        /* JADX INFO: renamed from: t */
        final /* synthetic */ LinearLayout f23467t;

        /* JADX INFO: renamed from: u */
        final /* synthetic */ TextView f23468u;

        /* JADX INFO: renamed from: v */
        final /* synthetic */ TextView f23469v;

        /* JADX INFO: renamed from: w */
        final /* synthetic */ TextView f23470w;

        /* JADX INFO: renamed from: x */
        final /* synthetic */ TextView f23471x;

        /* JADX INFO: renamed from: y */
        final /* synthetic */ TextView f23472y;

        /* JADX INFO: renamed from: z */
        final /* synthetic */ TextView f23473z;

        ViewOnClickListenerC3295l1(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, LinearLayout linearLayout7, LinearLayout linearLayout8, LinearLayout linearLayout9, LinearLayout linearLayout10, LinearLayout linearLayout11, LinearLayout linearLayout12, LinearLayout linearLayout13, LinearLayout linearLayout14, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, LinearLayout linearLayout15, TextView textView15) {
            this.f23454a = linearLayout;
            this.f23455b = linearLayout2;
            this.f23456c = linearLayout3;
            this.f23457d = linearLayout4;
            this.f23458e = linearLayout5;
            this.f23459f = linearLayout6;
            this.f23460m = linearLayout7;
            this.f23461n = linearLayout8;
            this.f23462o = linearLayout9;
            this.f23463p = linearLayout10;
            this.f23464q = linearLayout11;
            this.f23465r = linearLayout12;
            this.f23466s = linearLayout13;
            this.f23467t = linearLayout14;
            this.f23468u = textView;
            this.f23469v = textView2;
            this.f23470w = textView3;
            this.f23471x = textView4;
            this.f23472y = textView5;
            this.f23473z = textView6;
            this.f23443A = textView7;
            this.f23444B = textView8;
            this.f23445C = textView9;
            this.f23446D = textView10;
            this.f23447E = textView11;
            this.f23448F = textView12;
            this.f23449G = textView13;
            this.f23450H = textView14;
            this.f23451I = linearLayout15;
            this.f23452J = textView15;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ESP esp = ESP.this;
            esp.f23022I = 6;
            esp.m25726F0(this.f23454a, this.f23455b, this.f23456c, this.f23457d, this.f23458e, this.f23459f, this.f23460m, this.f23461n, this.f23462o, this.f23463p, this.f23464q, this.f23465r, this.f23466s, this.f23467t, this.f23468u, this.f23469v, this.f23470w, this.f23471x, this.f23472y, this.f23473z, this.f23443A, this.f23444B, this.f23445C, this.f23446D, this.f23447E, this.f23448F, this.f23449G, this.f23450H, this.f23451I, this.f23452J);
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$l3 */
    class C3297l3 implements RadioGroup.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SharedPreferences.Editor f23477a;

        C3297l3(SharedPreferences.Editor editor) {
            this.f23477a = editor;
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i6) {
            ESP.this.AimBy(Integer.parseInt(((RadioButton) ESP.f22997U.findViewById(radioGroup.getCheckedRadioButtonId())).getTag().toString()));
            this.f23477a.putInt("gyro_aimbot_aimby", Integer.parseInt(ESP.f22997U.findViewById(radioGroup.getCheckedRadioButtonId()).getTag().toString())).apply();
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$l4 */
    class C3298l4 implements RadioGroup.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SharedPreferences.Editor f23479a;

        C3298l4(SharedPreferences.Editor editor) {
            this.f23479a = editor;
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i6) {
            ESP.this.BTTarget(Integer.parseInt(((RadioButton) ESP.f22997U.findViewById(radioGroup.getCheckedRadioButtonId())).getTag().toString()));
            this.f23479a.putInt("bt_target", Integer.parseInt(ESP.f22997U.findViewById(radioGroup.getCheckedRadioButtonId()).getTag().toString())).apply();
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$l5 */
    class C3299l5 implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23481a;

        C3299l5(CheckBox checkBox) {
            this.f23481a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23481a.getText()), this.f23481a.isChecked());
            ESP.SettingValue(51, this.f23481a.isChecked());
            ESPView.f24020R0 = ESP.this.m25787R((String) this.f23481a.getText());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$m */
    class C3300m implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23483a;

        C3300m(CheckBox checkBox) {
            this.f23483a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23483a.getText()), this.f23483a.isChecked());
            ESP.SettingValue(3, this.f23483a.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$m1 */
    class ViewOnClickListenerC3302m1 implements View.OnClickListener {

        /* JADX INFO: renamed from: A */
        final /* synthetic */ TextView f23487A;

        /* JADX INFO: renamed from: B */
        final /* synthetic */ TextView f23488B;

        /* JADX INFO: renamed from: C */
        final /* synthetic */ TextView f23489C;

        /* JADX INFO: renamed from: D */
        final /* synthetic */ TextView f23490D;

        /* JADX INFO: renamed from: E */
        final /* synthetic */ TextView f23491E;

        /* JADX INFO: renamed from: F */
        final /* synthetic */ TextView f23492F;

        /* JADX INFO: renamed from: G */
        final /* synthetic */ TextView f23493G;

        /* JADX INFO: renamed from: H */
        final /* synthetic */ TextView f23494H;

        /* JADX INFO: renamed from: I */
        final /* synthetic */ LinearLayout f23495I;

        /* JADX INFO: renamed from: J */
        final /* synthetic */ TextView f23496J;

        /* JADX INFO: renamed from: a */
        final /* synthetic */ LinearLayout f23498a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ LinearLayout f23499b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ LinearLayout f23500c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ LinearLayout f23501d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ LinearLayout f23502e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ LinearLayout f23503f;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ LinearLayout f23504m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ LinearLayout f23505n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ LinearLayout f23506o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ LinearLayout f23507p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ LinearLayout f23508q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ LinearLayout f23509r;

        /* JADX INFO: renamed from: s */
        final /* synthetic */ LinearLayout f23510s;

        /* JADX INFO: renamed from: t */
        final /* synthetic */ LinearLayout f23511t;

        /* JADX INFO: renamed from: u */
        final /* synthetic */ TextView f23512u;

        /* JADX INFO: renamed from: v */
        final /* synthetic */ TextView f23513v;

        /* JADX INFO: renamed from: w */
        final /* synthetic */ TextView f23514w;

        /* JADX INFO: renamed from: x */
        final /* synthetic */ TextView f23515x;

        /* JADX INFO: renamed from: y */
        final /* synthetic */ TextView f23516y;

        /* JADX INFO: renamed from: z */
        final /* synthetic */ TextView f23517z;

        ViewOnClickListenerC3302m1(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, LinearLayout linearLayout7, LinearLayout linearLayout8, LinearLayout linearLayout9, LinearLayout linearLayout10, LinearLayout linearLayout11, LinearLayout linearLayout12, LinearLayout linearLayout13, LinearLayout linearLayout14, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, LinearLayout linearLayout15, TextView textView15) {
            this.f23498a = linearLayout;
            this.f23499b = linearLayout2;
            this.f23500c = linearLayout3;
            this.f23501d = linearLayout4;
            this.f23502e = linearLayout5;
            this.f23503f = linearLayout6;
            this.f23504m = linearLayout7;
            this.f23505n = linearLayout8;
            this.f23506o = linearLayout9;
            this.f23507p = linearLayout10;
            this.f23508q = linearLayout11;
            this.f23509r = linearLayout12;
            this.f23510s = linearLayout13;
            this.f23511t = linearLayout14;
            this.f23512u = textView;
            this.f23513v = textView2;
            this.f23514w = textView3;
            this.f23515x = textView4;
            this.f23516y = textView5;
            this.f23517z = textView6;
            this.f23487A = textView7;
            this.f23488B = textView8;
            this.f23489C = textView9;
            this.f23490D = textView10;
            this.f23491E = textView11;
            this.f23492F = textView12;
            this.f23493G = textView13;
            this.f23494H = textView14;
            this.f23495I = linearLayout15;
            this.f23496J = textView15;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ESP esp = ESP.this;
            esp.f23022I = 7;
            esp.m25726F0(this.f23498a, this.f23499b, this.f23500c, this.f23501d, this.f23502e, this.f23503f, this.f23504m, this.f23505n, this.f23506o, this.f23507p, this.f23508q, this.f23509r, this.f23510s, this.f23511t, this.f23512u, this.f23513v, this.f23514w, this.f23515x, this.f23516y, this.f23517z, this.f23487A, this.f23488B, this.f23489C, this.f23490D, this.f23491E, this.f23492F, this.f23493G, this.f23494H, this.f23495I, this.f23496J);
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$m3 */
    class ViewOnClickListenerC3304m3 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Switch f23521a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23522b;

        ViewOnClickListenerC3304m3(Switch r5, SharedPreferences.Editor editor) {
            this.f23521a = r5;
            this.f23522b = editor;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23521a.isChecked()) {
                this.f23521a.setChecked(false);
                this.f23522b.putBoolean("GyroAimbotKnock", this.f23521a.isChecked()).apply();
                ESP.SettingValue(23, false);
            } else {
                this.f23521a.setChecked(true);
                this.f23522b.putBoolean("GyroAimbotKnock", this.f23521a.isChecked()).apply();
                ESP.SettingValue(23, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$m5 */
    class C3306m5 implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23527a;

        C3306m5(CheckBox checkBox) {
            this.f23527a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23527a.getText()), this.f23527a.isChecked());
            ESP.SettingValue(4, this.f23527a.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$n */
    class C3307n implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23529a;

        C3307n(CheckBox checkBox) {
            this.f23529a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23529a.getText()), this.f23529a.isChecked());
            ESP.SettingValue(8, this.f23529a.isChecked());
            ESP.SettingValue(6, this.f23529a.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$n1 */
    class ViewOnClickListenerC3309n1 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Switch f23533a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23534b;

        ViewOnClickListenerC3309n1(Switch r5, SharedPreferences.Editor editor) {
            this.f23533a = r5;
            this.f23534b = editor;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23533a.isChecked()) {
                this.f23533a.setChecked(false);
                this.f23534b.putBoolean("IgnoreBots", this.f23533a.isChecked()).apply();
                ESP.SettingValue(28, false);
            } else {
                this.f23533a.setChecked(true);
                this.f23534b.putBoolean("IgnoreBots", this.f23533a.isChecked()).apply();
                ESP.SettingValue(28, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$n3 */
    class ViewOnClickListenerC3311n3 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Switch f23539a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23540b;

        ViewOnClickListenerC3311n3(Switch r5, SharedPreferences.Editor editor) {
            this.f23539a = r5;
            this.f23540b = editor;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23539a.isChecked()) {
                this.f23539a.setChecked(false);
                this.f23540b.putBoolean("GyroIgnoreBots", this.f23539a.isChecked()).apply();
                ESP.SettingValue(28, false);
            } else {
                this.f23539a.setChecked(true);
                this.f23540b.putBoolean("GyroIgnoreBots", this.f23539a.isChecked()).apply();
                ESP.SettingValue(28, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$n5 */
    class C3313n5 implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23545a;

        C3313n5(CheckBox checkBox) {
            this.f23545a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23545a.getText()), this.f23545a.isChecked());
            ESP.SettingValue(10, this.f23545a.isChecked());
            ESPView.f24021S0 = ESP.this.m25787R((String) this.f23545a.getText());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$o */
    class C3314o implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23547a;

        C3314o(CheckBox checkBox) {
            this.f23547a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23547a.getText()), this.f23547a.isChecked());
            ESP.SettingValue(7, this.f23547a.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$o1 */
    class ViewOnClickListenerC3316o1 implements View.OnClickListener {

        /* JADX INFO: renamed from: A */
        final /* synthetic */ TextView f23551A;

        /* JADX INFO: renamed from: B */
        final /* synthetic */ TextView f23552B;

        /* JADX INFO: renamed from: C */
        final /* synthetic */ TextView f23553C;

        /* JADX INFO: renamed from: D */
        final /* synthetic */ TextView f23554D;

        /* JADX INFO: renamed from: E */
        final /* synthetic */ TextView f23555E;

        /* JADX INFO: renamed from: F */
        final /* synthetic */ TextView f23556F;

        /* JADX INFO: renamed from: G */
        final /* synthetic */ TextView f23557G;

        /* JADX INFO: renamed from: H */
        final /* synthetic */ TextView f23558H;

        /* JADX INFO: renamed from: I */
        final /* synthetic */ LinearLayout f23559I;

        /* JADX INFO: renamed from: J */
        final /* synthetic */ TextView f23560J;

        /* JADX INFO: renamed from: a */
        final /* synthetic */ LinearLayout f23562a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ LinearLayout f23563b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ LinearLayout f23564c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ LinearLayout f23565d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ LinearLayout f23566e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ LinearLayout f23567f;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ LinearLayout f23568m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ LinearLayout f23569n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ LinearLayout f23570o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ LinearLayout f23571p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ LinearLayout f23572q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ LinearLayout f23573r;

        /* JADX INFO: renamed from: s */
        final /* synthetic */ LinearLayout f23574s;

        /* JADX INFO: renamed from: t */
        final /* synthetic */ LinearLayout f23575t;

        /* JADX INFO: renamed from: u */
        final /* synthetic */ TextView f23576u;

        /* JADX INFO: renamed from: v */
        final /* synthetic */ TextView f23577v;

        /* JADX INFO: renamed from: w */
        final /* synthetic */ TextView f23578w;

        /* JADX INFO: renamed from: x */
        final /* synthetic */ TextView f23579x;

        /* JADX INFO: renamed from: y */
        final /* synthetic */ TextView f23580y;

        /* JADX INFO: renamed from: z */
        final /* synthetic */ TextView f23581z;

        ViewOnClickListenerC3316o1(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, LinearLayout linearLayout7, LinearLayout linearLayout8, LinearLayout linearLayout9, LinearLayout linearLayout10, LinearLayout linearLayout11, LinearLayout linearLayout12, LinearLayout linearLayout13, LinearLayout linearLayout14, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, LinearLayout linearLayout15, TextView textView15) {
            this.f23562a = linearLayout;
            this.f23563b = linearLayout2;
            this.f23564c = linearLayout3;
            this.f23565d = linearLayout4;
            this.f23566e = linearLayout5;
            this.f23567f = linearLayout6;
            this.f23568m = linearLayout7;
            this.f23569n = linearLayout8;
            this.f23570o = linearLayout9;
            this.f23571p = linearLayout10;
            this.f23572q = linearLayout11;
            this.f23573r = linearLayout12;
            this.f23574s = linearLayout13;
            this.f23575t = linearLayout14;
            this.f23576u = textView;
            this.f23577v = textView2;
            this.f23578w = textView3;
            this.f23579x = textView4;
            this.f23580y = textView5;
            this.f23581z = textView6;
            this.f23551A = textView7;
            this.f23552B = textView8;
            this.f23553C = textView9;
            this.f23554D = textView10;
            this.f23555E = textView11;
            this.f23556F = textView12;
            this.f23557G = textView13;
            this.f23558H = textView14;
            this.f23559I = linearLayout15;
            this.f23560J = textView15;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ESP esp = ESP.this;
            esp.f23022I = 8;
            esp.m25726F0(this.f23562a, this.f23563b, this.f23564c, this.f23565d, this.f23566e, this.f23567f, this.f23568m, this.f23569n, this.f23570o, this.f23571p, this.f23572q, this.f23573r, this.f23574s, this.f23575t, this.f23576u, this.f23577v, this.f23578w, this.f23579x, this.f23580y, this.f23581z, this.f23551A, this.f23552B, this.f23553C, this.f23554D, this.f23555E, this.f23556F, this.f23557G, this.f23558H, this.f23559I, this.f23560J);
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$o3 */
    class ViewOnClickListenerC3318o3 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23585a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23586b;

        ViewOnClickListenerC3318o3(CheckBox checkBox, SharedPreferences.Editor editor) {
            this.f23585a = checkBox;
            this.f23586b = editor;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23585a.isChecked()) {
                this.f23585a.setChecked(false);
                this.f23586b.putBoolean("aimlockshotgun", this.f23585a.isChecked()).apply();
                ESP.SettingValue(75, false);
            } else {
                this.f23585a.setChecked(true);
                this.f23586b.putBoolean("aimlockshotgun", this.f23585a.isChecked()).apply();
                ESP.SettingValue(75, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$o5 */
    class C3320o5 implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23591a;

        C3320o5(CheckBox checkBox) {
            this.f23591a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23591a.getText()), this.f23591a.isChecked());
            ESP.SettingValue(59, this.f23591a.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$p */
    class C3321p implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23593a;

        C3321p(CheckBox checkBox) {
            this.f23593a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23593a.getText()), this.f23593a.isChecked());
            ESP.SettingValue(47, this.f23593a.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$p1 */
    class ViewOnClickListenerC3323p1 implements View.OnClickListener {

        /* JADX INFO: renamed from: A */
        final /* synthetic */ TextView f23597A;

        /* JADX INFO: renamed from: B */
        final /* synthetic */ TextView f23598B;

        /* JADX INFO: renamed from: C */
        final /* synthetic */ TextView f23599C;

        /* JADX INFO: renamed from: D */
        final /* synthetic */ TextView f23600D;

        /* JADX INFO: renamed from: E */
        final /* synthetic */ TextView f23601E;

        /* JADX INFO: renamed from: F */
        final /* synthetic */ TextView f23602F;

        /* JADX INFO: renamed from: G */
        final /* synthetic */ TextView f23603G;

        /* JADX INFO: renamed from: H */
        final /* synthetic */ TextView f23604H;

        /* JADX INFO: renamed from: I */
        final /* synthetic */ LinearLayout f23605I;

        /* JADX INFO: renamed from: J */
        final /* synthetic */ TextView f23606J;

        /* JADX INFO: renamed from: a */
        final /* synthetic */ LinearLayout f23608a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ LinearLayout f23609b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ LinearLayout f23610c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ LinearLayout f23611d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ LinearLayout f23612e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ LinearLayout f23613f;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ LinearLayout f23614m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ LinearLayout f23615n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ LinearLayout f23616o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ LinearLayout f23617p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ LinearLayout f23618q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ LinearLayout f23619r;

        /* JADX INFO: renamed from: s */
        final /* synthetic */ LinearLayout f23620s;

        /* JADX INFO: renamed from: t */
        final /* synthetic */ LinearLayout f23621t;

        /* JADX INFO: renamed from: u */
        final /* synthetic */ TextView f23622u;

        /* JADX INFO: renamed from: v */
        final /* synthetic */ TextView f23623v;

        /* JADX INFO: renamed from: w */
        final /* synthetic */ TextView f23624w;

        /* JADX INFO: renamed from: x */
        final /* synthetic */ TextView f23625x;

        /* JADX INFO: renamed from: y */
        final /* synthetic */ TextView f23626y;

        /* JADX INFO: renamed from: z */
        final /* synthetic */ TextView f23627z;

        ViewOnClickListenerC3323p1(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, LinearLayout linearLayout7, LinearLayout linearLayout8, LinearLayout linearLayout9, LinearLayout linearLayout10, LinearLayout linearLayout11, LinearLayout linearLayout12, LinearLayout linearLayout13, LinearLayout linearLayout14, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, LinearLayout linearLayout15, TextView textView15) {
            this.f23608a = linearLayout;
            this.f23609b = linearLayout2;
            this.f23610c = linearLayout3;
            this.f23611d = linearLayout4;
            this.f23612e = linearLayout5;
            this.f23613f = linearLayout6;
            this.f23614m = linearLayout7;
            this.f23615n = linearLayout8;
            this.f23616o = linearLayout9;
            this.f23617p = linearLayout10;
            this.f23618q = linearLayout11;
            this.f23619r = linearLayout12;
            this.f23620s = linearLayout13;
            this.f23621t = linearLayout14;
            this.f23622u = textView;
            this.f23623v = textView2;
            this.f23624w = textView3;
            this.f23625x = textView4;
            this.f23626y = textView5;
            this.f23627z = textView6;
            this.f23597A = textView7;
            this.f23598B = textView8;
            this.f23599C = textView9;
            this.f23600D = textView10;
            this.f23601E = textView11;
            this.f23602F = textView12;
            this.f23603G = textView13;
            this.f23604H = textView14;
            this.f23605I = linearLayout15;
            this.f23606J = textView15;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ESP esp = ESP.this;
            esp.f23022I = 9;
            esp.m25726F0(this.f23608a, this.f23609b, this.f23610c, this.f23611d, this.f23612e, this.f23613f, this.f23614m, this.f23615n, this.f23616o, this.f23617p, this.f23618q, this.f23619r, this.f23620s, this.f23621t, this.f23622u, this.f23623v, this.f23624w, this.f23625x, this.f23626y, this.f23627z, this.f23597A, this.f23598B, this.f23599C, this.f23600D, this.f23601E, this.f23602F, this.f23603G, this.f23604H, this.f23605I, this.f23606J);
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$p2 */
    class RunnableC3324p2 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SeekBar f23628a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ TextView f23629b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ TextView f23630c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ SeekBar f23631d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ TextView f23632e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ TextView f23633f;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ SharedPreferences f23634m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ SharedPreferences.Editor f23635n;

        /* JADX INFO: renamed from: com.ninjakernel.view.ESP$p2$a */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String string;
                String string2;
                if (ESP.f23011i0 == 0 && ESP.f23012j0.isEmpty()) {
                    string = ESP.this.getResources().getString(R.string.recoilcompensation) + " (" + ESP.this.getResources().getString(R.string.no_gun) + ")";
                    RunnableC3324p2.this.f23628a.setProgress(0);
                    RunnableC3324p2.this.f23629b.setText("0");
                } else if (ESP.f23012j0.isEmpty()) {
                    string = ESP.this.getResources().getString(R.string.recoilcompensation);
                } else {
                    string = ESP.this.getResources().getString(R.string.recoilcompensation) + " (" + ESP.f23012j0 + ")";
                }
                RunnableC3324p2.this.f23630c.setText(string);
                if (ESP.f23011i0 == 0 && ESP.f23012j0.isEmpty()) {
                    string2 = ESP.this.getResources().getString(R.string.pronerecoilcompensation) + " (" + ESP.this.getResources().getString(R.string.no_gun) + ")";
                    RunnableC3324p2.this.f23631d.setProgress(0);
                    RunnableC3324p2.this.f23632e.setText("0");
                } else if (ESP.f23012j0.isEmpty()) {
                    string2 = ESP.this.getResources().getString(R.string.pronerecoilcompensation);
                } else {
                    string2 = ESP.this.getResources().getString(R.string.pronerecoilcompensation) + " (" + ESP.f23012j0 + ")";
                }
                RunnableC3324p2.this.f23633f.setText(string2);
                if (ESP.f23011i0 != 0) {
                    String str = "RC" + ESP.f23011i0;
                    int i6 = 85;
                    if (RunnableC3324p2.this.f23634m.contains(str)) {
                        i6 = RunnableC3324p2.this.f23634m.getInt(str, 85);
                    } else {
                        RunnableC3324p2.this.f23635n.putInt(str, 85).apply();
                    }
                    ESP.AimbotConfig(12, RunnableC3324p2.this.f23634m.getInt(str, i6));
                    RunnableC3324p2 runnableC3324p2 = RunnableC3324p2.this;
                    runnableC3324p2.f23628a.setProgress(runnableC3324p2.f23634m.getInt(str, i6));
                    RunnableC3324p2 runnableC3324p3 = RunnableC3324p2.this;
                    runnableC3324p3.f23629b.setText(String.valueOf(runnableC3324p3.f23634m.getInt(str, i6)));
                    String str2 = "LRC" + ESP.f23011i0;
                    int i7 = 95;
                    if (RunnableC3324p2.this.f23634m.contains(str2)) {
                        i7 = RunnableC3324p2.this.f23634m.getInt(str2, 95);
                    } else {
                        RunnableC3324p2.this.f23635n.putInt(str2, 95).apply();
                    }
                    ESP.AimbotConfig(18, RunnableC3324p2.this.f23634m.getInt(str2, i7));
                    RunnableC3324p2 runnableC3324p4 = RunnableC3324p2.this;
                    runnableC3324p4.f23631d.setProgress(runnableC3324p4.f23634m.getInt(str2, i7));
                    RunnableC3324p2 runnableC3324p5 = RunnableC3324p2.this;
                    runnableC3324p5.f23632e.setText(String.valueOf(runnableC3324p5.f23634m.getInt(str2, i7)));
                }
            }
        }

        RunnableC3324p2(SeekBar seekBar, TextView textView, TextView textView2, SeekBar seekBar2, TextView textView3, TextView textView4, SharedPreferences sharedPreferences, SharedPreferences.Editor editor) {
            this.f23628a = seekBar;
            this.f23629b = textView;
            this.f23630c = textView2;
            this.f23631d = seekBar2;
            this.f23632e = textView3;
            this.f23633f = textView4;
            this.f23634m = sharedPreferences;
            this.f23635n = editor;
        }

        @Override // java.lang.Runnable
        public void run() {
            while (ESP.this.f23032S) {
                try {
                    new Handler(Looper.getMainLooper()).post(new a());
                    Thread.sleep(200L);
                } catch (Exception unused) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$p3 */
    class ViewOnClickListenerC3325p3 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Switch f23638a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23639b;

        ViewOnClickListenerC3325p3(Switch r5, SharedPreferences.Editor editor) {
            this.f23638a = r5;
            this.f23639b = editor;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23638a.isChecked()) {
                this.f23638a.setChecked(false);
                this.f23639b.putBoolean("GyroIgnoreHidden", this.f23638a.isChecked()).apply();
                ESP.SettingValue(69, false);
            } else {
                this.f23638a.setChecked(true);
                this.f23639b.putBoolean("GyroIgnoreHidden", this.f23638a.isChecked()).apply();
                ESP.SettingValue(69, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$p4 */
    class RunnableC3326p4 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23641a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences f23642b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ SharedPreferences.Editor f23643c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ SeekBar f23644d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ TextView f23645e;

        /* JADX INFO: renamed from: com.ninjakernel.view.ESP$p4$a */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC3326p4.this.f23641a.setText(ESP.this.getResources().getString(R.string.bullet_hit_rate) + " (" + ESP.f23010h0 + ")");
                StringBuilder sb = new StringBuilder();
                sb.append(ESP.f23010h0);
                sb.append("_HitRate");
                String string = sb.toString();
                int i6 = 50;
                if (RunnableC3326p4.this.f23642b.contains(string)) {
                    i6 = RunnableC3326p4.this.f23642b.getInt(string, 50);
                } else {
                    RunnableC3326p4.this.f23643c.putInt(string, 50).apply();
                }
                ESP.AimbotConfig(43, RunnableC3326p4.this.f23642b.getInt(string, i6));
                RunnableC3326p4 runnableC3326p4 = RunnableC3326p4.this;
                runnableC3326p4.f23644d.setProgress(runnableC3326p4.f23642b.getInt(string, i6));
                RunnableC3326p4.this.f23645e.setText(String.valueOf(RunnableC3326p4.this.f23642b.getInt(string, i6)) + "%");
            }
        }

        RunnableC3326p4(TextView textView, SharedPreferences sharedPreferences, SharedPreferences.Editor editor, SeekBar seekBar, TextView textView2) {
            this.f23641a = textView;
            this.f23642b = sharedPreferences;
            this.f23643c = editor;
            this.f23644d = seekBar;
            this.f23645e = textView2;
        }

        @Override // java.lang.Runnable
        public void run() {
            while (ESP.this.f23032S) {
                try {
                    new Handler(Looper.getMainLooper()).post(new a());
                    Thread.sleep(200L);
                } catch (Exception unused) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$p5 */
    class C3327p5 implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23648a;

        C3327p5(CheckBox checkBox) {
            this.f23648a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23648a.getText()), this.f23648a.isChecked());
            ESP.SettingValue(79, this.f23648a.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$q */
    class C3328q implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23650a;

        C3328q(CheckBox checkBox) {
            this.f23650a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23650a.getText()), this.f23650a.isChecked());
            ESP.SettingValue(53, this.f23650a.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$q1 */
    class ViewOnClickListenerC3330q1 implements View.OnClickListener {

        /* JADX INFO: renamed from: A */
        final /* synthetic */ TextView f23654A;

        /* JADX INFO: renamed from: B */
        final /* synthetic */ TextView f23655B;

        /* JADX INFO: renamed from: C */
        final /* synthetic */ TextView f23656C;

        /* JADX INFO: renamed from: D */
        final /* synthetic */ TextView f23657D;

        /* JADX INFO: renamed from: E */
        final /* synthetic */ TextView f23658E;

        /* JADX INFO: renamed from: F */
        final /* synthetic */ TextView f23659F;

        /* JADX INFO: renamed from: G */
        final /* synthetic */ TextView f23660G;

        /* JADX INFO: renamed from: H */
        final /* synthetic */ TextView f23661H;

        /* JADX INFO: renamed from: I */
        final /* synthetic */ LinearLayout f23662I;

        /* JADX INFO: renamed from: J */
        final /* synthetic */ TextView f23663J;

        /* JADX INFO: renamed from: a */
        final /* synthetic */ LinearLayout f23665a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ LinearLayout f23666b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ LinearLayout f23667c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ LinearLayout f23668d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ LinearLayout f23669e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ LinearLayout f23670f;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ LinearLayout f23671m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ LinearLayout f23672n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ LinearLayout f23673o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ LinearLayout f23674p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ LinearLayout f23675q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ LinearLayout f23676r;

        /* JADX INFO: renamed from: s */
        final /* synthetic */ LinearLayout f23677s;

        /* JADX INFO: renamed from: t */
        final /* synthetic */ LinearLayout f23678t;

        /* JADX INFO: renamed from: u */
        final /* synthetic */ TextView f23679u;

        /* JADX INFO: renamed from: v */
        final /* synthetic */ TextView f23680v;

        /* JADX INFO: renamed from: w */
        final /* synthetic */ TextView f23681w;

        /* JADX INFO: renamed from: x */
        final /* synthetic */ TextView f23682x;

        /* JADX INFO: renamed from: y */
        final /* synthetic */ TextView f23683y;

        /* JADX INFO: renamed from: z */
        final /* synthetic */ TextView f23684z;

        ViewOnClickListenerC3330q1(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, LinearLayout linearLayout7, LinearLayout linearLayout8, LinearLayout linearLayout9, LinearLayout linearLayout10, LinearLayout linearLayout11, LinearLayout linearLayout12, LinearLayout linearLayout13, LinearLayout linearLayout14, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, LinearLayout linearLayout15, TextView textView15) {
            this.f23665a = linearLayout;
            this.f23666b = linearLayout2;
            this.f23667c = linearLayout3;
            this.f23668d = linearLayout4;
            this.f23669e = linearLayout5;
            this.f23670f = linearLayout6;
            this.f23671m = linearLayout7;
            this.f23672n = linearLayout8;
            this.f23673o = linearLayout9;
            this.f23674p = linearLayout10;
            this.f23675q = linearLayout11;
            this.f23676r = linearLayout12;
            this.f23677s = linearLayout13;
            this.f23678t = linearLayout14;
            this.f23679u = textView;
            this.f23680v = textView2;
            this.f23681w = textView3;
            this.f23682x = textView4;
            this.f23683y = textView5;
            this.f23684z = textView6;
            this.f23654A = textView7;
            this.f23655B = textView8;
            this.f23656C = textView9;
            this.f23657D = textView10;
            this.f23658E = textView11;
            this.f23659F = textView12;
            this.f23660G = textView13;
            this.f23661H = textView14;
            this.f23662I = linearLayout15;
            this.f23663J = textView15;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ESP esp = ESP.this;
            esp.f23022I = 10;
            esp.m25726F0(this.f23665a, this.f23666b, this.f23667c, this.f23668d, this.f23669e, this.f23670f, this.f23671m, this.f23672n, this.f23673o, this.f23674p, this.f23675q, this.f23676r, this.f23677s, this.f23678t, this.f23679u, this.f23680v, this.f23681w, this.f23682x, this.f23683y, this.f23684z, this.f23654A, this.f23655B, this.f23656C, this.f23657D, this.f23658E, this.f23659F, this.f23660G, this.f23661H, this.f23662I, this.f23663J);
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$q3 */
    class ViewOnClickListenerC3332q3 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Switch f23688a;

        ViewOnClickListenerC3332q3(Switch r5) {
            this.f23688a = r5;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23688a.isChecked()) {
                this.f23688a.setChecked(false);
                ESP.this.m25736e1("GyroIgnoreSmoke", this.f23688a.isChecked());
                ESP.SettingValue(64, false);
            } else {
                this.f23688a.setChecked(true);
                ESP.this.m25736e1("GyroIgnoreSmoke", this.f23688a.isChecked());
                ESP.SettingValue(64, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$r */
    class C3335r implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23696a;

        C3335r(CheckBox checkBox) {
            this.f23696a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23696a.getText()), this.f23696a.isChecked());
            ESP.SettingValue(62, this.f23696a.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$r0 */
    class C3336r0 implements RadioGroup.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SharedPreferences.Editor f23698a;

        C3336r0(SharedPreferences.Editor editor) {
            this.f23698a = editor;
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i6) {
            ESP.this.AimBy(Integer.parseInt(((RadioButton) ESP.f22997U.findViewById(radioGroup.getCheckedRadioButtonId())).getTag().toString()));
            this.f23698a.putInt("aimbot_aimby", Integer.parseInt(ESP.f22997U.findViewById(radioGroup.getCheckedRadioButtonId()).getTag().toString())).apply();
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$r1 */
    class ViewOnClickListenerC3337r1 implements View.OnClickListener {

        /* JADX INFO: renamed from: A */
        final /* synthetic */ TextView f23700A;

        /* JADX INFO: renamed from: B */
        final /* synthetic */ TextView f23701B;

        /* JADX INFO: renamed from: C */
        final /* synthetic */ TextView f23702C;

        /* JADX INFO: renamed from: D */
        final /* synthetic */ TextView f23703D;

        /* JADX INFO: renamed from: E */
        final /* synthetic */ TextView f23704E;

        /* JADX INFO: renamed from: F */
        final /* synthetic */ TextView f23705F;

        /* JADX INFO: renamed from: G */
        final /* synthetic */ TextView f23706G;

        /* JADX INFO: renamed from: H */
        final /* synthetic */ TextView f23707H;

        /* JADX INFO: renamed from: I */
        final /* synthetic */ LinearLayout f23708I;

        /* JADX INFO: renamed from: J */
        final /* synthetic */ TextView f23709J;

        /* JADX INFO: renamed from: a */
        final /* synthetic */ LinearLayout f23711a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ LinearLayout f23712b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ LinearLayout f23713c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ LinearLayout f23714d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ LinearLayout f23715e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ LinearLayout f23716f;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ LinearLayout f23717m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ LinearLayout f23718n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ LinearLayout f23719o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ LinearLayout f23720p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ LinearLayout f23721q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ LinearLayout f23722r;

        /* JADX INFO: renamed from: s */
        final /* synthetic */ LinearLayout f23723s;

        /* JADX INFO: renamed from: t */
        final /* synthetic */ LinearLayout f23724t;

        /* JADX INFO: renamed from: u */
        final /* synthetic */ TextView f23725u;

        /* JADX INFO: renamed from: v */
        final /* synthetic */ TextView f23726v;

        /* JADX INFO: renamed from: w */
        final /* synthetic */ TextView f23727w;

        /* JADX INFO: renamed from: x */
        final /* synthetic */ TextView f23728x;

        /* JADX INFO: renamed from: y */
        final /* synthetic */ TextView f23729y;

        /* JADX INFO: renamed from: z */
        final /* synthetic */ TextView f23730z;

        ViewOnClickListenerC3337r1(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, LinearLayout linearLayout7, LinearLayout linearLayout8, LinearLayout linearLayout9, LinearLayout linearLayout10, LinearLayout linearLayout11, LinearLayout linearLayout12, LinearLayout linearLayout13, LinearLayout linearLayout14, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, LinearLayout linearLayout15, TextView textView15) {
            this.f23711a = linearLayout;
            this.f23712b = linearLayout2;
            this.f23713c = linearLayout3;
            this.f23714d = linearLayout4;
            this.f23715e = linearLayout5;
            this.f23716f = linearLayout6;
            this.f23717m = linearLayout7;
            this.f23718n = linearLayout8;
            this.f23719o = linearLayout9;
            this.f23720p = linearLayout10;
            this.f23721q = linearLayout11;
            this.f23722r = linearLayout12;
            this.f23723s = linearLayout13;
            this.f23724t = linearLayout14;
            this.f23725u = textView;
            this.f23726v = textView2;
            this.f23727w = textView3;
            this.f23728x = textView4;
            this.f23729y = textView5;
            this.f23730z = textView6;
            this.f23700A = textView7;
            this.f23701B = textView8;
            this.f23702C = textView9;
            this.f23703D = textView10;
            this.f23704E = textView11;
            this.f23705F = textView12;
            this.f23706G = textView13;
            this.f23707H = textView14;
            this.f23708I = linearLayout15;
            this.f23709J = textView15;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ESP esp = ESP.this;
            esp.f23022I = 11;
            esp.m25726F0(this.f23711a, this.f23712b, this.f23713c, this.f23714d, this.f23715e, this.f23716f, this.f23717m, this.f23718n, this.f23719o, this.f23720p, this.f23721q, this.f23722r, this.f23723s, this.f23724t, this.f23725u, this.f23726v, this.f23727w, this.f23728x, this.f23729y, this.f23730z, this.f23700A, this.f23701B, this.f23702C, this.f23703D, this.f23704E, this.f23705F, this.f23706G, this.f23707H, this.f23708I, this.f23709J);
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$r3 */
    class ViewOnClickListenerC3339r3 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23734a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23735b;

        ViewOnClickListenerC3339r3(CheckBox checkBox, SharedPreferences.Editor editor) {
            this.f23734a = checkBox;
            this.f23735b = editor;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23734a.isChecked()) {
                this.f23734a.setChecked(false);
                this.f23735b.putBoolean("gyro_invert_touch", false).apply();
            } else {
                this.f23734a.setChecked(true);
                this.f23735b.putBoolean("gyro_invert_touch", true).apply();
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$r5 */
    class C3341r5 extends GestureDetector.SimpleOnGestureListener {
        C3341r5() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$s */
    class C3342s implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23741a;

        C3342s(CheckBox checkBox) {
            this.f23741a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23741a.getText()), this.f23741a.isChecked());
            ESP.SettingValue(60, this.f23741a.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$s1 */
    class ViewOnClickListenerC3344s1 implements View.OnClickListener {

        /* JADX INFO: renamed from: A */
        final /* synthetic */ TextView f23745A;

        /* JADX INFO: renamed from: B */
        final /* synthetic */ TextView f23746B;

        /* JADX INFO: renamed from: C */
        final /* synthetic */ TextView f23747C;

        /* JADX INFO: renamed from: D */
        final /* synthetic */ TextView f23748D;

        /* JADX INFO: renamed from: E */
        final /* synthetic */ TextView f23749E;

        /* JADX INFO: renamed from: F */
        final /* synthetic */ TextView f23750F;

        /* JADX INFO: renamed from: G */
        final /* synthetic */ TextView f23751G;

        /* JADX INFO: renamed from: H */
        final /* synthetic */ TextView f23752H;

        /* JADX INFO: renamed from: I */
        final /* synthetic */ LinearLayout f23753I;

        /* JADX INFO: renamed from: J */
        final /* synthetic */ TextView f23754J;

        /* JADX INFO: renamed from: a */
        final /* synthetic */ LinearLayout f23756a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ LinearLayout f23757b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ LinearLayout f23758c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ LinearLayout f23759d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ LinearLayout f23760e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ LinearLayout f23761f;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ LinearLayout f23762m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ LinearLayout f23763n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ LinearLayout f23764o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ LinearLayout f23765p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ LinearLayout f23766q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ LinearLayout f23767r;

        /* JADX INFO: renamed from: s */
        final /* synthetic */ LinearLayout f23768s;

        /* JADX INFO: renamed from: t */
        final /* synthetic */ LinearLayout f23769t;

        /* JADX INFO: renamed from: u */
        final /* synthetic */ TextView f23770u;

        /* JADX INFO: renamed from: v */
        final /* synthetic */ TextView f23771v;

        /* JADX INFO: renamed from: w */
        final /* synthetic */ TextView f23772w;

        /* JADX INFO: renamed from: x */
        final /* synthetic */ TextView f23773x;

        /* JADX INFO: renamed from: y */
        final /* synthetic */ TextView f23774y;

        /* JADX INFO: renamed from: z */
        final /* synthetic */ TextView f23775z;

        ViewOnClickListenerC3344s1(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, LinearLayout linearLayout7, LinearLayout linearLayout8, LinearLayout linearLayout9, LinearLayout linearLayout10, LinearLayout linearLayout11, LinearLayout linearLayout12, LinearLayout linearLayout13, LinearLayout linearLayout14, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, LinearLayout linearLayout15, TextView textView15) {
            this.f23756a = linearLayout;
            this.f23757b = linearLayout2;
            this.f23758c = linearLayout3;
            this.f23759d = linearLayout4;
            this.f23760e = linearLayout5;
            this.f23761f = linearLayout6;
            this.f23762m = linearLayout7;
            this.f23763n = linearLayout8;
            this.f23764o = linearLayout9;
            this.f23765p = linearLayout10;
            this.f23766q = linearLayout11;
            this.f23767r = linearLayout12;
            this.f23768s = linearLayout13;
            this.f23769t = linearLayout14;
            this.f23770u = textView;
            this.f23771v = textView2;
            this.f23772w = textView3;
            this.f23773x = textView4;
            this.f23774y = textView5;
            this.f23775z = textView6;
            this.f23745A = textView7;
            this.f23746B = textView8;
            this.f23747C = textView9;
            this.f23748D = textView10;
            this.f23749E = textView11;
            this.f23750F = textView12;
            this.f23751G = textView13;
            this.f23752H = textView14;
            this.f23753I = linearLayout15;
            this.f23754J = textView15;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ESP esp = ESP.this;
            esp.f23022I = 12;
            esp.m25726F0(this.f23756a, this.f23757b, this.f23758c, this.f23759d, this.f23760e, this.f23761f, this.f23762m, this.f23763n, this.f23764o, this.f23765p, this.f23766q, this.f23767r, this.f23768s, this.f23769t, this.f23770u, this.f23771v, this.f23772w, this.f23773x, this.f23774y, this.f23775z, this.f23745A, this.f23746B, this.f23747C, this.f23748D, this.f23749E, this.f23750F, this.f23751G, this.f23752H, this.f23753I, this.f23754J);
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$s2 */
    class ViewOnClickListenerC3345s2 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Switch f23776a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23777b;

        ViewOnClickListenerC3345s2(Switch r5, SharedPreferences.Editor editor) {
            this.f23776a = r5;
            this.f23777b = editor;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23776a.isChecked()) {
                this.f23776a.setChecked(false);
                this.f23777b.putBoolean("aimbot", this.f23776a.isChecked()).apply();
                ESP.SettingValue(27, false);
                ESP.SettingValue(50, false);
                ESP.this.f23042p.setChecked(false);
                ESP.this.f23042p.startAnimation(AnimationUtils.loadAnimation(ESP.this.getApplicationContext(), R.anim.animone));
                ESP.f23000X.setVisibility(8);
                ESP.this.f23042p.setVisibility(8);
                return;
            }
            this.f23776a.setChecked(true);
            this.f23777b.putBoolean("aimbot", this.f23776a.isChecked()).apply();
            ESP.this.f23042p.setChecked(false);
            ESP.this.f23042p.startAnimation(AnimationUtils.loadAnimation(ESP.this.getApplicationContext(), R.anim.animone));
            ESP.f23000X.setAlpha(0.0f);
            ESP.f23000X.setVisibility(0);
            ESP.this.f23042p.setVisibility(0);
            if (ESP.this.m25789S("hide_esp")) {
                ESP.this.m25763z0(ESP.f23000X);
            } else {
                ESP.f23000X.setAlpha(ESP.this.m25806b0() / 10.0f);
            }
            ESP.SettingValue(50, true);
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$s4 */
    class ViewOnTouchListenerC3347s4 implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        private int f23782a;

        /* JADX INFO: renamed from: b */
        private int f23783b;

        /* JADX INFO: renamed from: c */
        private float f23784c;

        /* JADX INFO: renamed from: d */
        private float f23785d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ GestureDetector f23786e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ Animation f23787f;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ Animation f23788m;

        /* JADX INFO: renamed from: com.ninjakernel.view.ESP$s4$a */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ESP.f22997U.findViewById(R.id.floatLogo2).setVisibility(8);
                ESP.f22997U.findViewById(R.id.floatLogo3).setVisibility(8);
                ESP.f22997U.findViewById(R.id.floatLogo).setVisibility(0);
            }
        }

        ViewOnTouchListenerC3347s4(GestureDetector gestureDetector, Animation animation, Animation animation2) {
            this.f23786e = gestureDetector;
            this.f23787f = animation;
            this.f23788m = animation2;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (this.f23786e.onTouchEvent(motionEvent)) {
                ESP.this.f23025L.setVisibility(0);
                ESP.this.f23024K.setVisibility(8);
                ESP.f22997U.findViewById(R.id.floatLogo2).setVisibility(8);
                ESP.f22997U.findViewById(R.id.floatLogo).setVisibility(0);
                return true;
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                ESP esp = ESP.this;
                ESP.f22997U.getContext();
                ((Vibrator) esp.getSystemService("vibrator")).vibrate(150L);
                WindowManager.LayoutParams layoutParams = ESP.this.f23037e;
                this.f23782a = layoutParams.x;
                this.f23783b = layoutParams.y;
                this.f23784c = motionEvent.getRawX();
                this.f23785d = motionEvent.getRawY();
                return true;
            }
            if (action == 1) {
                ESP.f22997U.findViewById(R.id.floatLogo).setVisibility(8);
                ESP.f22997U.findViewById(R.id.floatLogo2).setVisibility(8);
                ESP.f22997U.findViewById(R.id.floatLogo3).setVisibility(0);
                ESP.f22997U.findViewById(R.id.floatLogo3).startAnimation(this.f23787f);
                ESP.f22997U.findViewById(R.id.floatLogo).startAnimation(this.f23788m);
                new Handler().postDelayed(new a(), 2500L);
                return true;
            }
            if (action != 2) {
                return false;
            }
            ESP.f22997U.findViewById(R.id.floatLogo).setVisibility(8);
            ESP.f22997U.findViewById(R.id.floatLogo2).setVisibility(0);
            ESP.f22997U.findViewById(R.id.floatLogo3).setVisibility(8);
            ESP.this.f23037e.x = this.f23782a + ((int) (motionEvent.getRawX() - this.f23784c));
            ESP.this.f23037e.y = this.f23783b + ((int) (motionEvent.getRawY() - this.f23785d));
            ESP.f23004b0.putInt("float_x", ESP.this.f23037e.x).apply();
            ESP.f23004b0.putInt("float_y", ESP.this.f23037e.y).apply();
            ESP.this.f23050x.updateViewLayout(ESP.f22997U, ESP.this.f23037e);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$t */
    class C3348t implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23791a;

        C3348t(CheckBox checkBox) {
            this.f23791a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23791a.getText()), this.f23791a.isChecked());
            ESP.SettingValue(61, this.f23791a.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$t1 */
    class ViewOnClickListenerC3350t1 implements View.OnClickListener {

        /* JADX INFO: renamed from: A */
        final /* synthetic */ TextView f23795A;

        /* JADX INFO: renamed from: B */
        final /* synthetic */ TextView f23796B;

        /* JADX INFO: renamed from: C */
        final /* synthetic */ TextView f23797C;

        /* JADX INFO: renamed from: D */
        final /* synthetic */ TextView f23798D;

        /* JADX INFO: renamed from: E */
        final /* synthetic */ TextView f23799E;

        /* JADX INFO: renamed from: F */
        final /* synthetic */ TextView f23800F;

        /* JADX INFO: renamed from: G */
        final /* synthetic */ TextView f23801G;

        /* JADX INFO: renamed from: H */
        final /* synthetic */ TextView f23802H;

        /* JADX INFO: renamed from: I */
        final /* synthetic */ LinearLayout f23803I;

        /* JADX INFO: renamed from: J */
        final /* synthetic */ TextView f23804J;

        /* JADX INFO: renamed from: a */
        final /* synthetic */ LinearLayout f23806a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ LinearLayout f23807b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ LinearLayout f23808c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ LinearLayout f23809d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ LinearLayout f23810e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ LinearLayout f23811f;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ LinearLayout f23812m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ LinearLayout f23813n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ LinearLayout f23814o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ LinearLayout f23815p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ LinearLayout f23816q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ LinearLayout f23817r;

        /* JADX INFO: renamed from: s */
        final /* synthetic */ LinearLayout f23818s;

        /* JADX INFO: renamed from: t */
        final /* synthetic */ LinearLayout f23819t;

        /* JADX INFO: renamed from: u */
        final /* synthetic */ TextView f23820u;

        /* JADX INFO: renamed from: v */
        final /* synthetic */ TextView f23821v;

        /* JADX INFO: renamed from: w */
        final /* synthetic */ TextView f23822w;

        /* JADX INFO: renamed from: x */
        final /* synthetic */ TextView f23823x;

        /* JADX INFO: renamed from: y */
        final /* synthetic */ TextView f23824y;

        /* JADX INFO: renamed from: z */
        final /* synthetic */ TextView f23825z;

        ViewOnClickListenerC3350t1(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, LinearLayout linearLayout7, LinearLayout linearLayout8, LinearLayout linearLayout9, LinearLayout linearLayout10, LinearLayout linearLayout11, LinearLayout linearLayout12, LinearLayout linearLayout13, LinearLayout linearLayout14, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, LinearLayout linearLayout15, TextView textView15) {
            this.f23806a = linearLayout;
            this.f23807b = linearLayout2;
            this.f23808c = linearLayout3;
            this.f23809d = linearLayout4;
            this.f23810e = linearLayout5;
            this.f23811f = linearLayout6;
            this.f23812m = linearLayout7;
            this.f23813n = linearLayout8;
            this.f23814o = linearLayout9;
            this.f23815p = linearLayout10;
            this.f23816q = linearLayout11;
            this.f23817r = linearLayout12;
            this.f23818s = linearLayout13;
            this.f23819t = linearLayout14;
            this.f23820u = textView;
            this.f23821v = textView2;
            this.f23822w = textView3;
            this.f23823x = textView4;
            this.f23824y = textView5;
            this.f23825z = textView6;
            this.f23795A = textView7;
            this.f23796B = textView8;
            this.f23797C = textView9;
            this.f23798D = textView10;
            this.f23799E = textView11;
            this.f23800F = textView12;
            this.f23801G = textView13;
            this.f23802H = textView14;
            this.f23803I = linearLayout15;
            this.f23804J = textView15;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ESP esp = ESP.this;
            esp.f23022I = 13;
            esp.m25726F0(this.f23806a, this.f23807b, this.f23808c, this.f23809d, this.f23810e, this.f23811f, this.f23812m, this.f23813n, this.f23814o, this.f23815p, this.f23816q, this.f23817r, this.f23818s, this.f23819t, this.f23820u, this.f23821v, this.f23822w, this.f23823x, this.f23824y, this.f23825z, this.f23795A, this.f23796B, this.f23797C, this.f23798D, this.f23799E, this.f23800F, this.f23801G, this.f23802H, this.f23803I, this.f23804J);
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$t4 */
    class ViewOnTouchListenerC3353t4 implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        private int f23832a;

        /* JADX INFO: renamed from: b */
        private int f23833b;

        /* JADX INFO: renamed from: c */
        private float f23834c;

        /* JADX INFO: renamed from: d */
        private float f23835d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ WindowManager.LayoutParams f23836e;

        ViewOnTouchListenerC3353t4(WindowManager.LayoutParams layoutParams) {
            this.f23836e = layoutParams;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            View view2;
            int action = motionEvent.getAction();
            if (action == 0) {
                WindowManager.LayoutParams layoutParams = this.f23836e;
                this.f23832a = layoutParams.x;
                this.f23833b = layoutParams.y;
                this.f23834c = motionEvent.getRawX();
                this.f23835d = motionEvent.getRawY();
                return true;
            }
            if (action != 1) {
                if (action != 2) {
                    return false;
                }
                this.f23836e.x = this.f23832a + ((int) (motionEvent.getRawX() - this.f23834c));
                this.f23836e.y = this.f23833b + ((int) (motionEvent.getRawY() - this.f23835d));
                ESP.this.f23050x.updateViewLayout(ESP.f22997U, this.f23836e);
                return true;
            }
            int rawX = (int) (motionEvent.getRawX() - this.f23834c);
            int rawY = (int) (motionEvent.getRawY() - this.f23835d);
            if (rawX < 10 && rawY < 10 && ((view2 = ESP.f22997U) == null || view2.findViewById(R.id.layoutCollapsed).getVisibility() == 0)) {
                ESP.this.f23024K.setVisibility(8);
                ESP.this.f23025L.setVisibility(0);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$u */
    class C3354u implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23838a;

        C3354u(CheckBox checkBox) {
            this.f23838a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23838a.getText()), this.f23838a.isChecked());
            ESP.SettingValue(56, this.f23838a.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$u1 */
    class ViewOnClickListenerC3356u1 implements View.OnClickListener {

        /* JADX INFO: renamed from: A */
        final /* synthetic */ TextView f23842A;

        /* JADX INFO: renamed from: B */
        final /* synthetic */ TextView f23843B;

        /* JADX INFO: renamed from: C */
        final /* synthetic */ TextView f23844C;

        /* JADX INFO: renamed from: D */
        final /* synthetic */ TextView f23845D;

        /* JADX INFO: renamed from: E */
        final /* synthetic */ TextView f23846E;

        /* JADX INFO: renamed from: F */
        final /* synthetic */ TextView f23847F;

        /* JADX INFO: renamed from: G */
        final /* synthetic */ TextView f23848G;

        /* JADX INFO: renamed from: H */
        final /* synthetic */ TextView f23849H;

        /* JADX INFO: renamed from: I */
        final /* synthetic */ LinearLayout f23850I;

        /* JADX INFO: renamed from: J */
        final /* synthetic */ TextView f23851J;

        /* JADX INFO: renamed from: a */
        final /* synthetic */ LinearLayout f23853a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ LinearLayout f23854b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ LinearLayout f23855c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ LinearLayout f23856d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ LinearLayout f23857e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ LinearLayout f23858f;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ LinearLayout f23859m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ LinearLayout f23860n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ LinearLayout f23861o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ LinearLayout f23862p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ LinearLayout f23863q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ LinearLayout f23864r;

        /* JADX INFO: renamed from: s */
        final /* synthetic */ LinearLayout f23865s;

        /* JADX INFO: renamed from: t */
        final /* synthetic */ LinearLayout f23866t;

        /* JADX INFO: renamed from: u */
        final /* synthetic */ TextView f23867u;

        /* JADX INFO: renamed from: v */
        final /* synthetic */ TextView f23868v;

        /* JADX INFO: renamed from: w */
        final /* synthetic */ TextView f23869w;

        /* JADX INFO: renamed from: x */
        final /* synthetic */ TextView f23870x;

        /* JADX INFO: renamed from: y */
        final /* synthetic */ TextView f23871y;

        /* JADX INFO: renamed from: z */
        final /* synthetic */ TextView f23872z;

        ViewOnClickListenerC3356u1(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, LinearLayout linearLayout7, LinearLayout linearLayout8, LinearLayout linearLayout9, LinearLayout linearLayout10, LinearLayout linearLayout11, LinearLayout linearLayout12, LinearLayout linearLayout13, LinearLayout linearLayout14, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, LinearLayout linearLayout15, TextView textView15) {
            this.f23853a = linearLayout;
            this.f23854b = linearLayout2;
            this.f23855c = linearLayout3;
            this.f23856d = linearLayout4;
            this.f23857e = linearLayout5;
            this.f23858f = linearLayout6;
            this.f23859m = linearLayout7;
            this.f23860n = linearLayout8;
            this.f23861o = linearLayout9;
            this.f23862p = linearLayout10;
            this.f23863q = linearLayout11;
            this.f23864r = linearLayout12;
            this.f23865s = linearLayout13;
            this.f23866t = linearLayout14;
            this.f23867u = textView;
            this.f23868v = textView2;
            this.f23869w = textView3;
            this.f23870x = textView4;
            this.f23871y = textView5;
            this.f23872z = textView6;
            this.f23842A = textView7;
            this.f23843B = textView8;
            this.f23844C = textView9;
            this.f23845D = textView10;
            this.f23846E = textView11;
            this.f23847F = textView12;
            this.f23848G = textView13;
            this.f23849H = textView14;
            this.f23850I = linearLayout15;
            this.f23851J = textView15;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ESP esp = ESP.this;
            esp.f23022I = 14;
            esp.m25726F0(this.f23853a, this.f23854b, this.f23855c, this.f23856d, this.f23857e, this.f23858f, this.f23859m, this.f23860n, this.f23861o, this.f23862p, this.f23863q, this.f23864r, this.f23865s, this.f23866t, this.f23867u, this.f23868v, this.f23869w, this.f23870x, this.f23871y, this.f23872z, this.f23842A, this.f23843B, this.f23844C, this.f23845D, this.f23846E, this.f23847F, this.f23848G, this.f23849H, this.f23850I, this.f23851J);
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$u2 */
    class ViewOnClickListenerC3357u2 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23873a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ RelativeLayout f23874b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ SharedPreferences.Editor f23875c;

        ViewOnClickListenerC3357u2(CheckBox checkBox, RelativeLayout relativeLayout, SharedPreferences.Editor editor) {
            this.f23873a = checkBox;
            this.f23874b = relativeLayout;
            this.f23875c = editor;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23873a.isChecked()) {
                this.f23873a.setChecked(false);
                ESP.SettingValue(49, false);
                this.f23874b.setVisibility(8);
                this.f23875c.putBoolean("gaming_triggers", false).apply();
                return;
            }
            this.f23873a.setChecked(true);
            ESP.SettingValue(49, true);
            this.f23874b.setVisibility(0);
            this.f23875c.putBoolean("gaming_triggers", true).apply();
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$u4 */
    class ViewOnTouchListenerC3359u4 implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        private int f23880a;

        /* JADX INFO: renamed from: b */
        private int f23881b;

        /* JADX INFO: renamed from: c */
        private float f23882c;

        /* JADX INFO: renamed from: d */
        private float f23883d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ GestureDetector f23884e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ Animation f23885f;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ Animation f23886m;

        ViewOnTouchListenerC3359u4(GestureDetector gestureDetector, Animation animation, Animation animation2) {
            this.f23884e = gestureDetector;
            this.f23885f = animation;
            this.f23886m = animation2;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (!this.f23884e.onTouchEvent(motionEvent)) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    WindowManager.LayoutParams layoutParams = ESP.this.f23038f;
                    this.f23880a = layoutParams.x;
                    this.f23881b = layoutParams.y;
                    this.f23882c = motionEvent.getRawX();
                    this.f23883d = motionEvent.getRawY();
                    return true;
                }
                if (action == 2) {
                    ESP.this.f23038f.x = this.f23880a + ((int) (motionEvent.getRawX() - this.f23882c));
                    ESP.this.f23038f.y = this.f23881b + ((int) (motionEvent.getRawY() - this.f23883d));
                    ESP.f23004b0.putInt("bt_x", ESP.this.f23038f.x).apply();
                    ESP.f23004b0.putInt("bt_y", ESP.this.f23038f.y).apply();
                    ESP.this.f23051y.updateViewLayout(ESP.f22998V, ESP.this.f23038f);
                    return true;
                }
            } else if (this.f23884e.onTouchEvent(motionEvent)) {
                if (ESP.this.f23041o.isChecked()) {
                    ESP.SettingValue(24, false);
                    ESP.this.f23041o.setChecked(false);
                    ESP.this.f23041o.startAnimation(this.f23886m);
                } else {
                    ESP.this.f23041o.startAnimation(this.f23885f);
                    ESP.SettingValue(24, true);
                    ESP.this.f23041o.setChecked(true);
                }
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$v */
    class C3360v implements RadioGroup.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SharedPreferences.Editor f23888a;

        C3360v(SharedPreferences.Editor editor) {
            this.f23888a = editor;
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i6) {
            ESP.this.AimWhen(Integer.parseInt(((RadioButton) ESP.f22997U.findViewById(radioGroup.getCheckedRadioButtonId())).getTag().toString()));
            this.f23888a.putInt("aimbot_when", Integer.parseInt(ESP.f22997U.findViewById(radioGroup.getCheckedRadioButtonId()).getTag().toString())).apply();
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$v1 */
    class ViewOnClickListenerC3362v1 implements View.OnClickListener {

        /* JADX INFO: renamed from: A */
        final /* synthetic */ TextView f23892A;

        /* JADX INFO: renamed from: B */
        final /* synthetic */ TextView f23893B;

        /* JADX INFO: renamed from: C */
        final /* synthetic */ TextView f23894C;

        /* JADX INFO: renamed from: D */
        final /* synthetic */ TextView f23895D;

        /* JADX INFO: renamed from: E */
        final /* synthetic */ TextView f23896E;

        /* JADX INFO: renamed from: F */
        final /* synthetic */ TextView f23897F;

        /* JADX INFO: renamed from: G */
        final /* synthetic */ TextView f23898G;

        /* JADX INFO: renamed from: H */
        final /* synthetic */ TextView f23899H;

        /* JADX INFO: renamed from: I */
        final /* synthetic */ LinearLayout f23900I;

        /* JADX INFO: renamed from: J */
        final /* synthetic */ TextView f23901J;

        /* JADX INFO: renamed from: a */
        final /* synthetic */ LinearLayout f23903a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ LinearLayout f23904b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ LinearLayout f23905c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ LinearLayout f23906d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ LinearLayout f23907e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ LinearLayout f23908f;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ LinearLayout f23909m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ LinearLayout f23910n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ LinearLayout f23911o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ LinearLayout f23912p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ LinearLayout f23913q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ LinearLayout f23914r;

        /* JADX INFO: renamed from: s */
        final /* synthetic */ LinearLayout f23915s;

        /* JADX INFO: renamed from: t */
        final /* synthetic */ LinearLayout f23916t;

        /* JADX INFO: renamed from: u */
        final /* synthetic */ TextView f23917u;

        /* JADX INFO: renamed from: v */
        final /* synthetic */ TextView f23918v;

        /* JADX INFO: renamed from: w */
        final /* synthetic */ TextView f23919w;

        /* JADX INFO: renamed from: x */
        final /* synthetic */ TextView f23920x;

        /* JADX INFO: renamed from: y */
        final /* synthetic */ TextView f23921y;

        /* JADX INFO: renamed from: z */
        final /* synthetic */ TextView f23922z;

        ViewOnClickListenerC3362v1(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, LinearLayout linearLayout7, LinearLayout linearLayout8, LinearLayout linearLayout9, LinearLayout linearLayout10, LinearLayout linearLayout11, LinearLayout linearLayout12, LinearLayout linearLayout13, LinearLayout linearLayout14, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, LinearLayout linearLayout15, TextView textView15) {
            this.f23903a = linearLayout;
            this.f23904b = linearLayout2;
            this.f23905c = linearLayout3;
            this.f23906d = linearLayout4;
            this.f23907e = linearLayout5;
            this.f23908f = linearLayout6;
            this.f23909m = linearLayout7;
            this.f23910n = linearLayout8;
            this.f23911o = linearLayout9;
            this.f23912p = linearLayout10;
            this.f23913q = linearLayout11;
            this.f23914r = linearLayout12;
            this.f23915s = linearLayout13;
            this.f23916t = linearLayout14;
            this.f23917u = textView;
            this.f23918v = textView2;
            this.f23919w = textView3;
            this.f23920x = textView4;
            this.f23921y = textView5;
            this.f23922z = textView6;
            this.f23892A = textView7;
            this.f23893B = textView8;
            this.f23894C = textView9;
            this.f23895D = textView10;
            this.f23896E = textView11;
            this.f23897F = textView12;
            this.f23898G = textView13;
            this.f23899H = textView14;
            this.f23900I = linearLayout15;
            this.f23901J = textView15;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ESP esp = ESP.this;
            esp.f23022I = 15;
            esp.m25726F0(this.f23903a, this.f23904b, this.f23905c, this.f23906d, this.f23907e, this.f23908f, this.f23909m, this.f23910n, this.f23911o, this.f23912p, this.f23913q, this.f23914r, this.f23915s, this.f23916t, this.f23917u, this.f23918v, this.f23919w, this.f23920x, this.f23921y, this.f23922z, this.f23892A, this.f23893B, this.f23894C, this.f23895D, this.f23896E, this.f23897F, this.f23898G, this.f23899H, this.f23900I, this.f23901J);
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$v2 */
    class ViewOnClickListenerC3363v2 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23923a;

        ViewOnClickListenerC3363v2(CheckBox checkBox) {
            this.f23923a = checkBox;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23923a.isChecked()) {
                return;
            }
            this.f23923a.setChecked(true);
            ESP.this.m25742j1();
            ESP.this.m25743k1();
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$v4 */
    class C3365v4 implements SegmentedButtonGroup.InterfaceC0940c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SharedPreferences.Editor f23928a;

        C3365v4(SharedPreferences.Editor editor) {
            this.f23928a = editor;
        }

        @Override // com.alimaddi.segmentedbutton.SegmentedButtonGroup.InterfaceC0940c
        /* JADX INFO: renamed from: a */
        public void mo6685a(int i6) {
            this.f23928a.putInt("aimbot_settings", i6).apply();
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$w */
    class C3366w implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23930a;

        C3366w(CheckBox checkBox) {
            this.f23930a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23930a.getText()), this.f23930a.isChecked());
            ESP.SettingValue(57, this.f23930a.isChecked());
            ESPView.f24023U0 = compoundButton.isChecked();
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$w1 */
    class C3368w1 implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23934a;

        C3368w1(CheckBox checkBox) {
            this.f23934a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(this.f23934a.getText().toString(), z5);
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$w2 */
    class ViewOnClickListenerC3369w2 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23936a;

        ViewOnClickListenerC3369w2(CheckBox checkBox) {
            this.f23936a = checkBox;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23936a.isChecked()) {
                this.f23936a.setChecked(false);
                ESP.this.f23052z.removeView(ESP.f22999W);
            } else {
                this.f23936a.setChecked(true);
                ESP.this.m25769H();
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$w4 */
    class ViewOnTouchListenerC3371w4 implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        private int f23941a;

        /* JADX INFO: renamed from: b */
        private int f23942b;

        /* JADX INFO: renamed from: c */
        private float f23943c;

        /* JADX INFO: renamed from: d */
        private float f23944d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ GestureDetector f23945e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ Animation f23946f;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ Animation f23947m;

        ViewOnTouchListenerC3371w4(GestureDetector gestureDetector, Animation animation, Animation animation2) {
            this.f23945e = gestureDetector;
            this.f23946f = animation;
            this.f23947m = animation2;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (!this.f23945e.onTouchEvent(motionEvent)) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    WindowManager.LayoutParams layoutParams = ESP.this.f23039m;
                    this.f23941a = layoutParams.x;
                    this.f23942b = layoutParams.y;
                    this.f23943c = motionEvent.getRawX();
                    this.f23944d = motionEvent.getRawY();
                    return true;
                }
                if (action == 2) {
                    ESP.this.f23039m.x = this.f23941a + ((int) (motionEvent.getRawX() - this.f23943c));
                    ESP.this.f23039m.y = this.f23942b + ((int) (motionEvent.getRawY() - this.f23944d));
                    ESP.f23004b0.putInt("aimbot_x", ESP.this.f23039m.x).apply();
                    ESP.f23004b0.putInt("aimbot_y", ESP.this.f23039m.y).apply();
                    ESP.this.f23014A.updateViewLayout(ESP.f23000X, ESP.this.f23039m);
                    return true;
                }
            } else if (this.f23945e.onTouchEvent(motionEvent)) {
                if (ESP.this.f23042p.isChecked()) {
                    ESP.SettingValue(27, false);
                    ESP.this.f23042p.setChecked(false);
                    ESP.this.f23042p.startAnimation(this.f23947m);
                } else {
                    ESP.this.f23042p.startAnimation(this.f23946f);
                    ESP.SettingValue(27, true);
                    ESP.this.f23042p.setChecked(true);
                }
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$x */
    class C3372x implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23949a;

        C3372x(CheckBox checkBox) {
            this.f23949a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23949a.getText()), this.f23949a.isChecked());
            ESP.SettingValue(29, this.f23949a.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$x0 */
    class C3373x0 implements RadioGroup.OnCheckedChangeListener {
        C3373x0() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i6) {
            RadioButton radioButton = (RadioButton) ESP.f22997U.findViewById(i6);
            ESPView.ChangeItemStyle(Integer.parseInt(radioButton.getTag().toString()));
            ESP.this.m25788R0(Integer.parseInt(radioButton.getTag().toString()));
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$x1 */
    class ViewOnClickListenerC3374x1 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ LinearLayout f23952a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f23953b;

        ViewOnClickListenerC3374x1(LinearLayout linearLayout, boolean z5) {
            this.f23952a = linearLayout;
            this.f23953b = z5;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            for (int i6 = 0; i6 < this.f23952a.getChildCount(); i6++) {
                ViewGroup viewGroup = (ViewGroup) this.f23952a.getChildAt(i6);
                for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
                    View childAt = viewGroup.getChildAt(i7);
                    if (childAt instanceof CheckBox) {
                        ((CheckBox) childAt).setChecked(this.f23953b);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$x2 */
    class ViewOnClickListenerC3375x2 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23955a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ LinearLayout f23956b;

        ViewOnClickListenerC3375x2(CheckBox checkBox, LinearLayout linearLayout) {
            this.f23955a = checkBox;
            this.f23956b = linearLayout;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23955a.isChecked()) {
                this.f23955a.setChecked(false);
                ESP.this.f23015B.removeView(ESP.f23001Y);
                this.f23956b.setVisibility(8);
            } else {
                this.f23955a.setChecked(true);
                ESP.this.m25771I();
                this.f23956b.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$x4 */
    class ViewOnClickListenerC3377x4 implements View.OnClickListener {
        ViewOnClickListenerC3377x4() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ESP.this.f23024K.setVisibility(0);
            ESP.this.f23025L.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$y */
    class C3378y implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23962a;

        C3378y(CheckBox checkBox) {
            this.f23962a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23962a.getText()), this.f23962a.isChecked());
            ESP.SettingValue(30, this.f23962a.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$y0 */
    class C3379y0 implements RadioGroup.OnCheckedChangeListener {
        C3379y0() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i6) {
            RadioButton radioButton = (RadioButton) ESP.f22997U.findViewById(i6);
            ESPView.ChangeVehicleStyle(Integer.parseInt(radioButton.getTag().toString()));
            ESP.this.m25813f1(Integer.parseInt(radioButton.getTag().toString()));
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$y1 */
    class ViewOnClickListenerC3380y1 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Switch f23965a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23966b;

        ViewOnClickListenerC3380y1(Switch r5, SharedPreferences.Editor editor) {
            this.f23965a = r5;
            this.f23966b = editor;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23965a.isChecked()) {
                this.f23965a.setChecked(false);
                this.f23966b.putBoolean("IgnoreHidden", this.f23965a.isChecked()).apply();
                ESP.SettingValue(69, false);
            } else {
                this.f23965a.setChecked(true);
                this.f23966b.putBoolean("IgnoreHidden", this.f23965a.isChecked()).apply();
                ESP.SettingValue(69, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$y2 */
    class RunnableC3381y2 implements Runnable {
        RunnableC3381y2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (ESP.this.f23032S) {
                try {
                    ESP.this.m25729X("gyro_invert_touch", "savedSettings");
                    Thread.sleep(500L);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$y4 */
    class ViewOnLongClickListenerC3383y4 implements View.OnLongClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f23972a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f23973b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ RadioButton f23974c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ RadioButton f23975d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ RadioButton f23976e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ RadioButton f23977f;

        ViewOnLongClickListenerC3383y4(String str, int i6, RadioButton radioButton, RadioButton radioButton2, RadioButton radioButton3, RadioButton radioButton4) {
            this.f23972a = str;
            this.f23973b = i6;
            this.f23974c = radioButton;
            this.f23975d = radioButton2;
            this.f23976e = radioButton3;
            this.f23977f = radioButton4;
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m25849b(ViewOnLongClickListenerC3383y4 viewOnLongClickListenerC3383y4, LinearLayout linearLayout, View view) {
            viewOnLongClickListenerC3383y4.getClass();
            linearLayout.setVisibility(8);
            ESP.this.f23025L.setVisibility(0);
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m25850c(ViewOnLongClickListenerC3383y4 viewOnLongClickListenerC3383y4, String str, ColorPickerView colorPickerView, LinearLayout linearLayout, RadioButton radioButton, RadioButton radioButton2, RadioButton radioButton3, RadioButton radioButton4, View view) {
            viewOnLongClickListenerC3383y4.getClass();
            ESP.f23004b0.putInt(str, colorPickerView.getColor()).apply();
            linearLayout.setVisibility(8);
            new ColorStateList(new int[][]{new int[]{-16842912}, new int[]{android.R.attr.state_checked}}, new int[]{colorPickerView.getColor(), colorPickerView.getColor()});
            radioButton.setTextColor(colorPickerView.getColor());
            radioButton2.setTextColor(colorPickerView.getColor());
            radioButton3.setTextColor(colorPickerView.getColor());
            radioButton4.setTextColor(colorPickerView.getColor());
            ESP.this.f23025L.setVisibility(0);
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            final LinearLayout linearLayout = (LinearLayout) ESP.f22997U.findViewById(R.id.colorpicker);
            final ColorPickerView colorPickerView = (ColorPickerView) linearLayout.findViewById(R.id.cpv_color_picker_view);
            ColorPanelView colorPanelView = (ColorPanelView) linearLayout.findViewById(R.id.cpv_color_panel_old);
            final ColorPanelView colorPanelView2 = (ColorPanelView) linearLayout.findViewById(R.id.cpv_color_panel_new);
            Button button = (Button) linearLayout.findViewById(R.id.okButton);
            Button button2 = (Button) linearLayout.findViewById(R.id.cancelButton);
            ESP.this.f23025L.setVisibility(8);
            linearLayout.setVisibility(0);
            colorPickerView.m25496n(ESP.f23003a0.getInt(this.f23972a, this.f23973b), true);
            colorPanelView.setColor(ESP.f23003a0.getInt(this.f23972a, this.f23973b));
            colorPanelView2.setColor(ESP.f23003a0.getInt(this.f23972a, this.f23973b));
            colorPickerView.setOnColorChangedListener(new ColorPickerView.InterfaceC3145c() { // from class: com.ninjakernel.view.o
                @Override // com.jaredrummler.android.colorpicker.ColorPickerView.InterfaceC3145c
                /* JADX INFO: renamed from: f */
                public final void mo25497f(int i6) {
                    colorPanelView2.setColor(colorPickerView.getColor());
                }
            });
            final String str = this.f23972a;
            final RadioButton radioButton = this.f23974c;
            final RadioButton radioButton2 = this.f23975d;
            final RadioButton radioButton3 = this.f23976e;
            final RadioButton radioButton4 = this.f23977f;
            button.setOnClickListener(new View.OnClickListener() { // from class: com.ninjakernel.view.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ESP.ViewOnLongClickListenerC3383y4.m25850c(this.f24175a, str, colorPickerView, linearLayout, radioButton, radioButton2, radioButton3, radioButton4, view2);
                }
            });
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.ninjakernel.view.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ESP.ViewOnLongClickListenerC3383y4.m25849b(this.f24183a, linearLayout, view2);
                }
            });
            return true;
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$z */
    class C3384z implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23979a;

        C3384z(CheckBox checkBox) {
            this.f23979a = checkBox;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            ESP.this.m25734d1(String.valueOf(this.f23979a.getText()), this.f23979a.isChecked());
            ESP.SettingValue(31, this.f23979a.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$z0 */
    class C3385z0 implements RadioGroup.OnCheckedChangeListener {
        C3385z0() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i6) {
            RadioButton radioButton = (RadioButton) ESP.f22997U.findViewById(i6);
            ESPView.ChangeWeaponStyle(Integer.parseInt(radioButton.getTag().toString()));
            ESP.this.m25819i1(Integer.parseInt(radioButton.getTag().toString()));
            ESP.AimbotConfig(16, ESP.this.m25831t0());
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$z1 */
    class ViewOnTouchListenerC3386z1 implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        private float f23982a;

        /* JADX INFO: renamed from: b */
        private float f23983b;

        /* JADX INFO: renamed from: c */
        private int f23984c;

        /* JADX INFO: renamed from: d */
        private int f23985d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ GestureDetector f23986e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ int f23987f;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ String f23988m;

        ViewOnTouchListenerC3386z1(GestureDetector gestureDetector, int i6, String str) {
            this.f23986e = gestureDetector;
            this.f23987f = i6;
            this.f23988m = str;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (this.f23986e.onTouchEvent(motionEvent)) {
                ESP.this.f23018E[this.f23987f].setVisibility(8);
                ESP.this.f23017D[this.f23987f].setVisibility(0);
                ESPView.ChangeFightMode(true);
                ESP.SettingValue(45, true);
                return true;
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                WindowManager.LayoutParams layoutParams = ESP.this.f23040n[this.f23987f];
                this.f23984c = layoutParams.x;
                this.f23985d = layoutParams.y;
                this.f23982a = motionEvent.getRawX();
                this.f23983b = motionEvent.getRawY();
                return true;
            }
            if (action != 2) {
                return false;
            }
            ESP.this.f23040n[this.f23987f].x = this.f23984c + ((int) (motionEvent.getRawX() - this.f23982a));
            ESP.this.f23040n[this.f23987f].y = this.f23985d + ((int) (motionEvent.getRawY() - this.f23983b));
            ESP.f23004b0.putInt(this.f23988m + "_x", ESP.this.f23040n[this.f23987f].x).apply();
            ESP.f23004b0.putInt(this.f23988m + "_y", ESP.this.f23040n[this.f23987f].y).apply();
            ESP esp = ESP.this;
            WindowManager[] windowManagerArr = esp.f23020G;
            int i6 = this.f23987f;
            windowManagerArr[i6].updateViewLayout(esp.f23019F[i6], esp.f23040n[i6]);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$z2 */
    class ViewOnClickListenerC3387z2 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Switch f23990a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23991b;

        ViewOnClickListenerC3387z2(Switch r5, SharedPreferences.Editor editor) {
            this.f23990a = r5;
            this.f23991b = editor;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23990a.isChecked()) {
                this.f23990a.setChecked(false);
                this.f23991b.putBoolean("gyro_aimbot_switch", this.f23990a.isChecked()).apply();
                ESP.SettingValue(27, false);
                ESP.SettingValue(50, false);
                ESP.this.f23042p.setChecked(false);
                ESP.this.f23042p.startAnimation(AnimationUtils.loadAnimation(ESP.this.getApplicationContext(), R.anim.animone));
                ESP.f23000X.setVisibility(8);
                ESP.this.f23042p.setVisibility(8);
                return;
            }
            this.f23990a.setChecked(true);
            this.f23991b.putBoolean("gyro_aimbot_switch", this.f23990a.isChecked()).apply();
            ESP.this.f23042p.setChecked(false);
            ESP.this.f23042p.startAnimation(AnimationUtils.loadAnimation(ESP.this.getApplicationContext(), R.anim.animone));
            ESP.f23000X.setAlpha(0.0f);
            ESP.f23000X.setVisibility(0);
            ESP.this.f23042p.setVisibility(0);
            if (ESP.this.m25789S("hide_esp")) {
                ESP.this.m25763z0(ESP.f23000X);
            } else {
                ESP.f23000X.setAlpha(ESP.this.m25806b0() / 10.0f);
            }
            ESP.SettingValue(50, true);
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$z3 */
    class ViewOnClickListenerC3388z3 implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CheckBox f23993a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23994b;

        ViewOnClickListenerC3388z3(CheckBox checkBox, SharedPreferences.Editor editor) {
            this.f23993a = checkBox;
            this.f23994b = editor;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f23993a.isChecked()) {
                this.f23993a.setChecked(false);
                this.f23994b.putBoolean("isaimbotFOV", this.f23993a.isChecked()).apply();
                ESP.SettingValue(35, false);
            } else {
                this.f23993a.setChecked(true);
                this.f23994b.putBoolean("isaimbotFOV", this.f23993a.isChecked()).apply();
                ESP.SettingValue(35, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$z4 */
    class ViewOnLongClickListenerC3389z4 implements View.OnLongClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f23996a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f23997b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ RadioButton f23998c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ RadioButton f23999d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ RadioButton f24000e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ RadioButton f24001f;

        ViewOnLongClickListenerC3389z4(String str, int i6, RadioButton radioButton, RadioButton radioButton2, RadioButton radioButton3, RadioButton radioButton4) {
            this.f23996a = str;
            this.f23997b = i6;
            this.f23998c = radioButton;
            this.f23999d = radioButton2;
            this.f24000e = radioButton3;
            this.f24001f = radioButton4;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m25851a(ViewOnLongClickListenerC3389z4 viewOnLongClickListenerC3389z4, LinearLayout linearLayout, View view) {
            viewOnLongClickListenerC3389z4.getClass();
            linearLayout.setVisibility(8);
            ESP.this.f23025L.setVisibility(0);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m25852b(ViewOnLongClickListenerC3389z4 viewOnLongClickListenerC3389z4, String str, ColorPickerView colorPickerView, LinearLayout linearLayout, RadioButton radioButton, RadioButton radioButton2, RadioButton radioButton3, RadioButton radioButton4, View view) {
            viewOnLongClickListenerC3389z4.getClass();
            ESP.f23004b0.putInt(str, colorPickerView.getColor()).apply();
            linearLayout.setVisibility(8);
            new ColorStateList(new int[][]{new int[]{-16842912}, new int[]{android.R.attr.state_checked}}, new int[]{colorPickerView.getColor(), colorPickerView.getColor()});
            radioButton.setTextColor(colorPickerView.getColor());
            radioButton2.setTextColor(colorPickerView.getColor());
            radioButton3.setTextColor(colorPickerView.getColor());
            radioButton4.setTextColor(colorPickerView.getColor());
            ESP.this.f23025L.setVisibility(0);
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            final LinearLayout linearLayout = (LinearLayout) ESP.f22997U.findViewById(R.id.colorpicker);
            final ColorPickerView colorPickerView = (ColorPickerView) linearLayout.findViewById(R.id.cpv_color_picker_view);
            ColorPanelView colorPanelView = (ColorPanelView) linearLayout.findViewById(R.id.cpv_color_panel_old);
            final ColorPanelView colorPanelView2 = (ColorPanelView) linearLayout.findViewById(R.id.cpv_color_panel_new);
            Button button = (Button) linearLayout.findViewById(R.id.okButton);
            Button button2 = (Button) linearLayout.findViewById(R.id.cancelButton);
            ESP.this.f23025L.setVisibility(8);
            linearLayout.setVisibility(0);
            colorPickerView.m25496n(ESP.f23003a0.getInt(this.f23996a, this.f23997b), true);
            colorPanelView.setColor(ESP.f23003a0.getInt(this.f23996a, this.f23997b));
            colorPanelView2.setColor(ESP.f23003a0.getInt(this.f23996a, this.f23997b));
            colorPickerView.setOnColorChangedListener(new ColorPickerView.InterfaceC3145c() { // from class: com.ninjakernel.view.r
                @Override // com.jaredrummler.android.colorpicker.ColorPickerView.InterfaceC3145c
                /* JADX INFO: renamed from: f */
                public final void mo25497f(int i6) {
                    colorPanelView2.setColor(colorPickerView.getColor());
                }
            });
            final String str = this.f23996a;
            final RadioButton radioButton = this.f23998c;
            final RadioButton radioButton2 = this.f23999d;
            final RadioButton radioButton3 = this.f24000e;
            final RadioButton radioButton4 = this.f24001f;
            button.setOnClickListener(new View.OnClickListener() { // from class: com.ninjakernel.view.s
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ESP.ViewOnLongClickListenerC3389z4.m25852b(this.f24187a, str, colorPickerView, linearLayout, radioButton, radioButton2, radioButton3, radioButton4, view2);
                }
            });
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.ninjakernel.view.t
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ESP.ViewOnLongClickListenerC3389z4.m25851a(this.f24195a, linearLayout, view2);
                }
            });
            return true;
        }
    }

    static {
        try {
            System.loadLibrary("native-lib");
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: A0 */
    private void m25719A0(View view) {
        if (Build.VERSION.SDK_INT >= 31) {
            m25759x0(view, 10);
        } else {
            view.setAlpha(m25814g0() / 10.0f);
        }
    }

    public static native void AimbotConfig(int i6, int i7);

    /* JADX INFO: renamed from: B */
    private void m25720B(Button button, LinearLayout linearLayout, boolean z5) {
        button.setOnClickListener(new ViewOnClickListenerC3374x1(linearLayout, z5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX INFO: renamed from: B0 */
    private void m25721B0() {
        boolean z5;
        ?? r5;
        Thread thread = new Thread(new RunnableC3268h2());
        this.f23028O = thread;
        thread.start();
        Switch r6 = (Switch) f22997U.findViewById(R.id.aimbot);
        RelativeLayout relativeLayout = (RelativeLayout) f22997U.findViewById(R.id.aimbotstyle);
        CheckBox checkBox = (CheckBox) f22997U.findViewById(R.id.loackpositionaimbottoggle);
        RelativeLayout relativeLayout2 = (RelativeLayout) f22997U.findViewById(R.id.aimbotKnockedstyle);
        Switch r7 = (Switch) f22997U.findViewById(R.id.aimbotKnocked);
        RelativeLayout relativeLayout3 = (RelativeLayout) f22997U.findViewById(R.id.aimbot_IgnoreBots);
        Switch r8 = (Switch) f22997U.findViewById(R.id.aimbotIgnoreBots);
        RelativeLayout relativeLayout4 = (RelativeLayout) f22997U.findViewById(R.id.aimbot_IgnoreHidden);
        Switch r9 = (Switch) f22997U.findViewById(R.id.aimbotIgnoreHidden);
        Switch r10 = (Switch) f22997U.findViewById(R.id.aimbotaimpriority);
        RelativeLayout relativeLayout5 = (RelativeLayout) f22997U.findViewById(R.id.aimbot_ignoresmoke);
        Switch r12 = (Switch) f22997U.findViewById(R.id.aimbotignoresmoke);
        RelativeLayout relativeLayout6 = (RelativeLayout) f22997U.findViewById(R.id.aimbotoncricle);
        CheckBox checkBox2 = (CheckBox) f22997U.findViewById(R.id.aimbotisCrosshair);
        TextView textView = (TextView) f22997U.findViewById(R.id.aimbotScopeCroshairsizetext);
        SeekBar seekBar = (SeekBar) f22997U.findViewById(R.id.aimbotScopeCroshairsize);
        TextView textView2 = (TextView) f22997U.findViewById(R.id.aimbotWithoutScopeCroshairsizetext);
        SeekBar seekBar2 = (SeekBar) f22997U.findViewById(R.id.aimbotWithoutScopeCroshairsize);
        TextView textView3 = (TextView) f22997U.findViewById(R.id.tv_recoilcompensation);
        TextView textView4 = (TextView) f22997U.findViewById(R.id.tvaimbotRecoilcompensation);
        SeekBar seekBar3 = (SeekBar) f22997U.findViewById(R.id.aimbotRecoilcompensation);
        TextView textView5 = (TextView) f22997U.findViewById(R.id.tv_pronerecoilcompensation);
        TextView textView6 = (TextView) f22997U.findViewById(R.id.tvaimbotProneRecoilcompensation);
        SeekBar seekBar4 = (SeekBar) f22997U.findViewById(R.id.aimbotProneRecoilcompensation);
        TextView textView7 = (TextView) f22997U.findViewById(R.id.tvaimbotAimsmoothningwithoutscope);
        SeekBar seekBar5 = (SeekBar) f22997U.findViewById(R.id.aimbotAimsmoothningwithoutscope);
        TextView textView8 = (TextView) f22997U.findViewById(R.id.tvaimbotAimsmoothningwithscope);
        SeekBar seekBar6 = (SeekBar) f22997U.findViewById(R.id.aimbotAimsmoothningwithscope);
        TextView textView9 = (TextView) f22997U.findViewById(R.id.tvaimbotAimprediction);
        SeekBar seekBar7 = (SeekBar) f22997U.findViewById(R.id.aimbotAimprediction);
        TextView textView10 = (TextView) f22997U.findViewById(R.id.tvaimbotAimpredictionvehicle);
        SeekBar seekBar8 = (SeekBar) f22997U.findViewById(R.id.aimbotAimpredictionvehicle);
        TextView textView11 = (TextView) f22997U.findViewById(R.id.tvaimbotwithscope);
        SeekBar seekBar9 = (SeekBar) f22997U.findViewById(R.id.aimbotwithscope);
        TextView textView12 = (TextView) f22997U.findViewById(R.id.tvaimbotwithoutscope);
        SeekBar seekBar10 = (SeekBar) f22997U.findViewById(R.id.aimbotwithoutscope);
        RadioGroup radioGroup = (RadioGroup) f22997U.findViewById(R.id.aimbot_when);
        RadioButton radioButton = (RadioButton) f22997U.findViewById(R.id.firing);
        RadioButton radioButton2 = (RadioButton) f22997U.findViewById(R.id.aiming);
        RadioButton radioButton3 = (RadioButton) f22997U.findViewById(R.id.dowble);
        RadioGroup radioGroup2 = (RadioGroup) f22997U.findViewById(R.id.aimbot_mode);
        RadioButton radioButton4 = (RadioButton) f22997U.findViewById(R.id.head);
        RadioButton radioButton5 = (RadioButton) f22997U.findViewById(R.id.chest);
        RadioButton radioButton6 = (RadioButton) f22997U.findViewById(R.id.waist);
        RadioButton radioButton7 = (RadioButton) f22997U.findViewById(R.id.autotarget);
        RadioButton radioButton8 = (RadioButton) f22997U.findViewById(R.id.crosshairtarget);
        RadioGroup radioGroup3 = (RadioGroup) f22997U.findViewById(R.id.aimbot_aimby);
        RadioButton radioButton9 = (RadioButton) f22997U.findViewById(R.id.crosshair);
        RadioButton radioButton10 = (RadioButton) f22997U.findViewById(R.id.distance);
        SegmentedButtonGroup segmentedButtonGroup = (SegmentedButtonGroup) f22997U.findViewById(R.id.aimbotsettingstabbar);
        CheckBox checkBox3 = (CheckBox) f22997U.findViewById(R.id.aimbottargetline);
        RelativeLayout relativeLayout7 = (RelativeLayout) f22997U.findViewById(R.id.layout_aimbottargetline);
        RelativeLayout relativeLayout8 = (RelativeLayout) f22997U.findViewById(R.id.layoutshotgunaimbot);
        CheckBox checkBox4 = (CheckBox) f22997U.findViewById(R.id.shotgunaimbot);
        TextView textView13 = (TextView) f22997U.findViewById(R.id.tvaimbotAimsmoothningshotgun);
        SeekBar seekBar11 = (SeekBar) f22997U.findViewById(R.id.aimbotAimsmoothningshotgun);
        TextView textView14 = (TextView) f22997U.findViewById(R.id.tvaimbottouchareasizeshotgun);
        SeekBar seekBar12 = (SeekBar) f22997U.findViewById(R.id.aimbottouchareasizeshotgun);
        RelativeLayout relativeLayout9 = (RelativeLayout) f22997U.findViewById(R.id.layout_shotguntoucharea);
        CheckBox checkBox5 = (CheckBox) f22997U.findViewById(R.id.isshotguntoucharea);
        LinearLayout linearLayout = (LinearLayout) f22997U.findViewById(R.id.layout_shotguntouchareasize);
        RelativeLayout relativeLayout10 = (RelativeLayout) f22997U.findViewById(R.id.layoutaimlockshotgun);
        CheckBox checkBox6 = (CheckBox) f22997U.findViewById(R.id.aimlockshotgun);
        TextView textView15 = (TextView) f22997U.findViewById(R.id.tvaimbotfovrangeshotgun);
        SeekBar seekBar13 = (SeekBar) f22997U.findViewById(R.id.aimbotFOVrangeshotgun);
        TextView textView16 = (TextView) f22997U.findViewById(R.id.tvaimbotAimmaxdistancelockShotgun);
        SeekBar seekBar14 = (SeekBar) f22997U.findViewById(R.id.aimbotAimmaxdistancelockShotgun);
        RelativeLayout relativeLayout11 = (RelativeLayout) f22997U.findViewById(R.id.layout_toucharea);
        CheckBox checkBox7 = (CheckBox) f22997U.findViewById(R.id.istoucharea);
        RelativeLayout relativeLayout12 = (RelativeLayout) f22997U.findViewById(R.id.layout_inverttouch);
        CheckBox checkBox8 = (CheckBox) f22997U.findViewById(R.id.isinverttouch);
        RelativeLayout relativeLayout13 = (RelativeLayout) f22997U.findViewById(R.id.layout_gamingtriggers);
        CheckBox checkBox9 = (CheckBox) f22997U.findViewById(R.id.isgamingtriggers);
        RelativeLayout relativeLayout14 = (RelativeLayout) f22997U.findViewById(R.id.layout_gamingtriggersset);
        CheckBox checkBox10 = (CheckBox) f22997U.findViewById(R.id.isgamingtriggersset);
        if (!Startup.f22992f) {
            relativeLayout4.setVisibility(8);
        }
        r6.getThumbDrawable().setTintList(this.f23023J);
        r6.getTrackDrawable().setTintList(this.f23023J);
        r6.setButtonTintList(this.f23023J);
        r7.getThumbDrawable().setTintList(this.f23023J);
        r7.getTrackDrawable().setTintList(this.f23023J);
        r7.setButtonTintList(this.f23023J);
        r8.getThumbDrawable().setTintList(this.f23023J);
        r8.getTrackDrawable().setTintList(this.f23023J);
        r8.setButtonTintList(this.f23023J);
        r10.getThumbDrawable().setTintList(this.f23023J);
        r10.getTrackDrawable().setTintList(this.f23023J);
        r10.setButtonTintList(this.f23023J);
        r12.getThumbDrawable().setTintList(this.f23023J);
        r12.getTrackDrawable().setTintList(this.f23023J);
        r12.setButtonTintList(this.f23023J);
        r9.getThumbDrawable().setTintList(this.f23023J);
        r9.getTrackDrawable().setTintList(this.f23023J);
        r9.setButtonTintList(this.f23023J);
        checkBox7.setButtonTintList(this.f23023J);
        checkBox8.setButtonTintList(this.f23023J);
        radioButton.setButtonTintList(this.f23023J);
        radioButton2.setButtonTintList(this.f23023J);
        radioButton3.setButtonTintList(this.f23023J);
        radioButton4.setButtonTintList(this.f23023J);
        radioButton5.setButtonTintList(this.f23023J);
        radioButton6.setButtonTintList(this.f23023J);
        radioButton7.setButtonTintList(this.f23023J);
        radioButton8.setButtonTintList(this.f23023J);
        radioButton9.setButtonTintList(this.f23023J);
        radioButton10.setButtonTintList(this.f23023J);
        checkBox3.setButtonTintList(this.f23023J);
        checkBox5.setButtonTintList(this.f23023J);
        checkBox9.setButtonTintList(this.f23023J);
        checkBox10.setButtonTintList(this.f23023J);
        checkBox2.setButtonTintList(this.f23023J);
        checkBox.setButtonTintList(this.f23023J);
        checkBox4.setButtonTintList(this.f23023J);
        checkBox6.setButtonTintList(this.f23023J);
        SharedPreferences sharedPreferences = getSharedPreferences("savedSettings", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        r6.setChecked(sharedPreferences.getBoolean("aimbot", false));
        if (sharedPreferences.getBoolean("aimbot", false)) {
            f23000X.setAlpha(0.0f);
            f23000X.setVisibility(0);
            this.f23042p.setVisibility(0);
            if (m25789S("hide_esp")) {
                m25763z0(f23000X);
            } else {
                f23000X.setAlpha(m25806b0() / 10.0f);
            }
            SettingValue(50, true);
            z5 = false;
        } else {
            f23000X.setVisibility(8);
            this.f23042p.setVisibility(8);
            z5 = false;
            SettingValue(50, false);
        }
        SettingValue(27, z5);
        relativeLayout.setOnClickListener(new ViewOnClickListenerC3345s2(r6, editorEdit));
        checkBox4.setChecked(sharedPreferences.getBoolean("shotgunaimbot", z5));
        SettingValue(54, sharedPreferences.getBoolean("shotgunaimbot", z5));
        relativeLayout8.setOnClickListener(new ViewOnClickListenerC3241d3(checkBox4, editorEdit));
        checkBox6.setChecked(sharedPreferences.getBoolean("aimlockshotgun", z5));
        SettingValue(75, sharedPreferences.getBoolean("aimlockshotgun", z5));
        relativeLayout10.setOnClickListener(new ViewOnClickListenerC3318o3(checkBox6, editorEdit));
        checkBox2.setChecked(sharedPreferences.getBoolean("isaimbotFOV", true));
        SettingValue(35, sharedPreferences.getBoolean("isaimbotFOV", true));
        relativeLayout6.setOnClickListener(new ViewOnClickListenerC3388z3(checkBox2, editorEdit));
        checkBox3.setChecked(sharedPreferences.getBoolean("isaimbottargetline", false));
        SettingValue(58, sharedPreferences.getBoolean("isaimbottargetline", false));
        relativeLayout7.setOnClickListener(new ViewOnClickListenerC3291k4(checkBox3, editorEdit));
        segmentedButtonGroup.m6684o(sharedPreferences.getInt("aimbot_settings", 1), false);
        segmentedButtonGroup.setOnPositionChangedListener(new C3365v4(editorEdit));
        seekBar.setProgress(sharedPreferences.getInt("AimbotScopeCrossSize", 150));
        RangeWithScope(sharedPreferences.getInt("AimbotScopeCrossSize", 150));
        textView.setText(String.valueOf(sharedPreferences.getInt("AimbotScopeCrossSize", 150)));
        seekBar.setOnSeekBarChangeListener(new C3257f5(textView, editorEdit));
        seekBar2.setProgress(sharedPreferences.getInt("AimbotWithoutScopeCrossSize", 150));
        RangeWithoutScope(sharedPreferences.getInt("AimbotWithoutScopeCrossSize", 150));
        textView2.setText(String.valueOf(sharedPreferences.getInt("AimbotWithoutScopeCrossSize", 150)));
        seekBar2.setOnSeekBarChangeListener(new C3334q5(textView2, editorEdit));
        AimbotConfig(45, sharedPreferences.getInt("AimbotShotgunCrossSize", 200));
        seekBar13.setProgress(sharedPreferences.getInt("AimbotShotgunCrossSize", 200));
        textView15.setText(String.valueOf(sharedPreferences.getInt("AimbotShotgunCrossSize", 200)));
        seekBar13.setOnSeekBarChangeListener(new C3286k(textView15, editorEdit));
        if (sharedPreferences.getInt("aimbot_when", 2) == 2) {
            r5 = 1;
            radioButton.setChecked(true);
        } else {
            r5 = 1;
            r5 = 1;
            if (sharedPreferences.getInt("aimbot_when", 2) == 1) {
                radioButton2.setChecked(true);
            } else {
                radioButton3.setChecked(true);
            }
        }
        AimWhen(sharedPreferences.getInt("aimbot_when", 2));
        radioGroup.setOnCheckedChangeListener(new C3360v(editorEdit));
        if (sharedPreferences.getInt("target", 2) == r5) {
            radioButton4.setChecked(r5);
        } else if (sharedPreferences.getInt("target", 2) == 2) {
            radioButton5.setChecked(r5);
        } else if (sharedPreferences.getInt("target", 2) == 3) {
            radioButton6.setChecked(r5);
        } else if (sharedPreferences.getInt("target", 2) == 5) {
            radioButton7.setChecked(r5);
        }
        Target(sharedPreferences.getInt("target", 2));
        radioGroup2.setOnCheckedChangeListener(new C3259g0(editorEdit));
        if (sharedPreferences.getInt("aimbot_aimby", r5) == r5) {
            radioButton9.setChecked(r5);
        } else {
            radioButton10.setChecked(r5);
        }
        AimBy(sharedPreferences.getInt("aimbot_aimby", r5));
        radioGroup3.setOnCheckedChangeListener(new C3336r0(editorEdit));
        r7.setChecked(sharedPreferences.getBoolean("AimbotKnock", r5));
        SettingValue(23, sharedPreferences.getBoolean("AimbotKnock", r5));
        relativeLayout2.setOnClickListener(new ViewOnClickListenerC3232c1(r7, editorEdit));
        r8.setChecked(sharedPreferences.getBoolean("IgnoreBots", r5));
        SettingValue(28, sharedPreferences.getBoolean("IgnoreBots", r5));
        relativeLayout3.setOnClickListener(new ViewOnClickListenerC3309n1(r8, editorEdit));
        r9.setChecked(sharedPreferences.getBoolean("IgnoreHidden", r5));
        SettingValue(69, sharedPreferences.getBoolean("IgnoreHidden", r5));
        relativeLayout4.setOnClickListener(new ViewOnClickListenerC3380y1(r9, editorEdit));
        Boolean bool = Boolean.TRUE;
        r12.setChecked(m25793U("IgnoreSmoke", bool));
        SettingValue(64, m25793U("IgnoreSmoke", bool));
        relativeLayout5.setOnClickListener(new ViewOnClickListenerC3247e2(r12));
        checkBox8.setChecked(sharedPreferences.getBoolean("invert_touch", false));
        relativeLayout12.setOnClickListener(new ViewOnClickListenerC3254f2(checkBox8, editorEdit));
        AimbotConfig(26, sharedPreferences.getInt("swipe_speed_without_scope", 50));
        seekBar5.setProgress(sharedPreferences.getInt("swipe_speed_without_scope", 50));
        textView7.setText(String.valueOf(sharedPreferences.getInt("swipe_speed_without_scope", 50)));
        seekBar5.setOnSeekBarChangeListener(new C3261g2(textView7, editorEdit));
        AimbotConfig(27, sharedPreferences.getInt("swipe_speed_with_scope", 50));
        seekBar6.setProgress(sharedPreferences.getInt("swipe_speed_with_scope", 50));
        textView8.setText(String.valueOf(sharedPreferences.getInt("swipe_speed_with_scope", 50)));
        seekBar6.setOnSeekBarChangeListener(new C3275i2(textView8, editorEdit));
        AimbotConfig(28, sharedPreferences.getInt("swipe_speed_shotgun", 60));
        seekBar11.setProgress(sharedPreferences.getInt("swipe_speed_shotgun", 60));
        textView13.setText(String.valueOf(sharedPreferences.getInt("swipe_speed_shotgun", 60)));
        seekBar11.setOnSeekBarChangeListener(new C3282j2(textView13, editorEdit));
        AimbotConfig(31, sharedPreferences.getInt("size_shotgun", 85));
        seekBar12.setProgress(sharedPreferences.getInt("size_shotgun", 85));
        textView14.setText(String.valueOf(sharedPreferences.getInt("size_shotgun", 85)));
        seekBar12.setOnSeekBarChangeListener(new C3289k2(textView14, editorEdit));
        AimbotConfig(17, sharedPreferences.getInt("_prediction", 33));
        seekBar7.setProgress(sharedPreferences.getInt("_prediction", 33));
        textView9.setText(String.valueOf(sharedPreferences.getInt("_prediction", 33)));
        seekBar7.setOnSeekBarChangeListener(new C3296l2(textView9, editorEdit));
        AimbotConfig(37, sharedPreferences.getInt("_prediction_vehicle", 30));
        seekBar8.setProgress(sharedPreferences.getInt("_prediction_vehicle", 30));
        textView10.setText(String.valueOf(sharedPreferences.getInt("_prediction_vehicle", 30)));
        seekBar8.setOnSeekBarChangeListener(new C3303m2(textView10, editorEdit));
        AimbotConfig(12, sharedPreferences.getInt("aimbot_recoil_compensation", 85));
        seekBar3.setProgress(sharedPreferences.getInt("aimbot_recoil_compensation", 85));
        textView4.setText(String.valueOf(sharedPreferences.getInt("aimbot_recoil_compensation", 85)));
        seekBar3.setOnSeekBarChangeListener(new C3310n2(textView4, editorEdit));
        AimbotConfig(18, sharedPreferences.getInt("aimbot_prone_recoil_compensation", 95));
        seekBar4.setProgress(sharedPreferences.getInt("aimbot_prone_recoil_compensation", 95));
        textView6.setText(String.valueOf(sharedPreferences.getInt("aimbot_prone_recoil_compensation", 95)));
        seekBar4.setOnSeekBarChangeListener(new C3317o2(textView6, editorEdit));
        Thread thread2 = new Thread(new RunnableC3324p2(seekBar3, textView4, textView3, seekBar4, textView6, textView5, sharedPreferences, editorEdit));
        this.f23029P = thread2;
        thread2.start();
        AimbotConfig(14, sharedPreferences.getInt("aimdistance_scope", 150));
        seekBar9.setProgress(sharedPreferences.getInt("aimdistance_scope", 150));
        textView11.setText(String.valueOf(sharedPreferences.getInt("aimdistance_scope", 150)) + "m");
        seekBar9.setOnSeekBarChangeListener(new C3331q2(textView11, editorEdit));
        AimbotConfig(15, sharedPreferences.getInt("aimbot_aimdistance_withoutscope", 70));
        seekBar10.setProgress(sharedPreferences.getInt("aimbot_aimdistance_withoutscope", 70));
        textView12.setText(String.valueOf(sharedPreferences.getInt("aimbot_aimdistance_withoutscope", 70)) + "m");
        seekBar10.setOnSeekBarChangeListener(new C3338r2(textView12, editorEdit));
        AimbotConfig(44, sharedPreferences.getInt("aimdistancelockShotgun", 25));
        seekBar14.setProgress(sharedPreferences.getInt("aimdistancelockShotgun", 25));
        textView16.setText(String.valueOf(sharedPreferences.getInt("aimdistancelockShotgun", 25)) + "m");
        seekBar14.setOnSeekBarChangeListener(new C3351t2(textView16, editorEdit));
        checkBox9.setChecked(sharedPreferences.getBoolean("gaming_triggers", false));
        SettingValue(49, sharedPreferences.getBoolean("gaming_triggers", false));
        relativeLayout14.setVisibility(sharedPreferences.getBoolean("gaming_triggers", false) ? 0 : 8);
        relativeLayout13.setOnClickListener(new ViewOnClickListenerC3357u2(checkBox9, relativeLayout14, editorEdit));
        relativeLayout14.setOnClickListener(new ViewOnClickListenerC3363v2(checkBox10));
        relativeLayout11.setOnClickListener(new ViewOnClickListenerC3369w2(checkBox7));
        relativeLayout9.setOnClickListener(new ViewOnClickListenerC3375x2(checkBox5, linearLayout));
        AimbotConfig(9, (f23003a0.getInt("width", m25804a0()) / 2) + sharedPreferences.getInt("touch_x", 250));
        AimbotConfig(10, (f23003a0.getInt("height", m25832u0()) / 2) + sharedPreferences.getInt("touch_y", -250));
        AimbotConfig(29, (f23003a0.getInt("width", m25804a0()) / 2) + sharedPreferences.getInt("touch_x_shotgun", 250));
        AimbotConfig(30, (f23003a0.getInt("height", m25832u0()) / 2) + sharedPreferences.getInt("touch_y_shotgun", 250));
        AimbotConfig(19, (f23003a0.getInt("width", m25804a0()) / 2) + sharedPreferences.getInt("trigger1_x", -500));
        AimbotConfig(20, (f23003a0.getInt("height", m25832u0()) / 2) + sharedPreferences.getInt("trigger1_y", -250));
        AimbotConfig(21, (f23003a0.getInt("width", m25804a0()) / 2) + sharedPreferences.getInt("trigger2_x", 500));
        AimbotConfig(22, (f23003a0.getInt("height", m25832u0()) / 2) + sharedPreferences.getInt("trigger2_y", -250));
    }

    /* JADX INFO: renamed from: C0 */
    private void m25722C0() {
        Switch r5 = (Switch) f22997U.findViewById(R.id.bullet_track);
        RelativeLayout relativeLayout = (RelativeLayout) f22997U.findViewById(R.id.btstyle);
        RelativeLayout relativeLayout2 = (RelativeLayout) f22997U.findViewById(R.id.btKnockedstyle);
        Switch r6 = (Switch) f22997U.findViewById(R.id.btKnocked);
        RelativeLayout relativeLayout3 = (RelativeLayout) f22997U.findViewById(R.id.bt_IgnoreBots);
        Switch r7 = (Switch) f22997U.findViewById(R.id.btIgnoreBots);
        RelativeLayout relativeLayout4 = (RelativeLayout) f22997U.findViewById(R.id.bt_IgnoreHidden);
        Switch r8 = (Switch) f22997U.findViewById(R.id.btIgnoreHidden);
        RelativeLayout relativeLayout5 = (RelativeLayout) f22997U.findViewById(R.id.bt_ignoresmoke);
        Switch r10 = (Switch) f22997U.findViewById(R.id.btignoresmoke);
        RelativeLayout relativeLayout6 = (RelativeLayout) f22997U.findViewById(R.id.btoncricle);
        CheckBox checkBox = (CheckBox) f22997U.findViewById(R.id.btisCrosshair);
        TextView textView = (TextView) f22997U.findViewById(R.id.tvbtwithscope);
        SeekBar seekBar = (SeekBar) f22997U.findViewById(R.id.btwithscope);
        TextView textView2 = (TextView) f22997U.findViewById(R.id.tvbtwithoutscope);
        SeekBar seekBar2 = (SeekBar) f22997U.findViewById(R.id.btwithoutscope);
        TextView textView3 = (TextView) f22997U.findViewById(R.id.tvbtbullethitrate);
        TextView textView4 = (TextView) f22997U.findViewById(R.id.tv_btbullethitrate);
        SeekBar seekBar3 = (SeekBar) f22997U.findViewById(R.id.btbullethitrate);
        TextView textView5 = (TextView) f22997U.findViewById(R.id.tvAimprediction);
        SeekBar seekBar4 = (SeekBar) f22997U.findViewById(R.id.Aimprediction);
        TextView textView6 = (TextView) f22997U.findViewById(R.id.tvAimpredictionvehicle);
        SeekBar seekBar5 = (SeekBar) f22997U.findViewById(R.id.Aimpredictionvehicle);
        RadioGroup radioGroup = (RadioGroup) f22997U.findViewById(R.id.bt_mode);
        RadioButton radioButton = (RadioButton) f22997U.findViewById(R.id.bt_head);
        RadioButton radioButton2 = (RadioButton) f22997U.findViewById(R.id.bt_chest);
        RadioButton radioButton3 = (RadioButton) f22997U.findViewById(R.id.bt_waist);
        RadioButton radioButton4 = (RadioButton) f22997U.findViewById(R.id.bt_autotarget);
        RadioButton radioButton5 = (RadioButton) f22997U.findViewById(R.id.bt_crosshairtarget);
        if (!Startup.f22992f) {
            relativeLayout4.setVisibility(8);
        }
        r5.getThumbDrawable().setTintList(this.f23023J);
        r5.getTrackDrawable().setTintList(this.f23023J);
        r5.setButtonTintList(this.f23023J);
        r6.getThumbDrawable().setTintList(this.f23023J);
        r6.getTrackDrawable().setTintList(this.f23023J);
        r6.setButtonTintList(this.f23023J);
        r7.getThumbDrawable().setTintList(this.f23023J);
        r7.getTrackDrawable().setTintList(this.f23023J);
        r7.setButtonTintList(this.f23023J);
        r10.getThumbDrawable().setTintList(this.f23023J);
        r10.getTrackDrawable().setTintList(this.f23023J);
        r10.setButtonTintList(this.f23023J);
        r8.getThumbDrawable().setTintList(this.f23023J);
        r8.getTrackDrawable().setTintList(this.f23023J);
        r8.setButtonTintList(this.f23023J);
        checkBox.setButtonTintList(this.f23023J);
        radioButton.setButtonTintList(this.f23023J);
        radioButton2.setButtonTintList(this.f23023J);
        radioButton3.setButtonTintList(this.f23023J);
        radioButton4.setButtonTintList(this.f23023J);
        radioButton5.setButtonTintList(this.f23023J);
        SharedPreferences sharedPreferences = getSharedPreferences("savedSettings", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        r5.setChecked(sharedPreferences.getBoolean("BT", false));
        if (sharedPreferences.getBoolean("BT", false)) {
            f22998V.setAlpha(0.0f);
            f22998V.setVisibility(0);
            this.f23041o.setVisibility(0);
            if (m25789S("hide_esp")) {
                m25763z0(f22998V);
            } else {
                f22998V.setAlpha(m25806b0() / 10.0f);
            }
        } else {
            f22998V.setVisibility(8);
            this.f23041o.setVisibility(8);
        }
        SettingValue(24, false);
        relativeLayout.setOnClickListener(new ViewOnClickListenerC3249e4(r5, editorEdit));
        checkBox.setChecked(sharedPreferences.getBoolean("isbtFOV", true));
        SettingValue(74, sharedPreferences.getBoolean("isbtFOV", true));
        relativeLayout6.setOnClickListener(new ViewOnClickListenerC3256f4(checkBox, editorEdit));
        r6.setChecked(sharedPreferences.getBoolean("BTKnock", true));
        SettingValue(25, sharedPreferences.getBoolean("BTKnock", true));
        relativeLayout2.setOnClickListener(new ViewOnClickListenerC3263g4(r6, editorEdit));
        r7.setChecked(sharedPreferences.getBoolean("BTBots", true));
        SettingValue(37, sharedPreferences.getBoolean("BTBots", true));
        relativeLayout3.setOnClickListener(new ViewOnClickListenerC3270h4(r7, editorEdit));
        r8.setChecked(sharedPreferences.getBoolean("BTIgnoreHidden", true));
        SettingValue(73, sharedPreferences.getBoolean("BTIgnoreHidden", true));
        relativeLayout4.setOnClickListener(new ViewOnClickListenerC3277i4(r8, editorEdit));
        Boolean bool = Boolean.FALSE;
        r10.setChecked(m25793U("BTIgnoreSmoke", bool));
        SettingValue(72, m25793U("BTIgnoreSmoke", bool));
        relativeLayout5.setOnClickListener(new ViewOnClickListenerC3284j4(r10));
        if (sharedPreferences.getInt("bt_target", 5) == 1) {
            radioButton.setChecked(true);
        } else if (sharedPreferences.getInt("bt_target", 5) == 2) {
            radioButton2.setChecked(true);
        } else if (sharedPreferences.getInt("bt_target", 5) == 3) {
            radioButton3.setChecked(true);
        } else if (sharedPreferences.getInt("bt_target", 5) == 5) {
            radioButton4.setChecked(true);
        }
        BTTarget(sharedPreferences.getInt("bt_target", 5));
        radioGroup.setOnCheckedChangeListener(new C3298l4(editorEdit));
        AimbotConfig(41, sharedPreferences.getInt("bt_aimdistance_scope", 110));
        seekBar.setProgress(sharedPreferences.getInt("bt_aimdistance_scope", 110));
        textView.setText(String.valueOf(sharedPreferences.getInt("bt_aimdistance_scope", 110)) + "m");
        seekBar.setOnSeekBarChangeListener(new C3305m4(textView, editorEdit));
        AimbotConfig(42, sharedPreferences.getInt("bt_aimdistance_withoutscope_", 30));
        seekBar2.setProgress(sharedPreferences.getInt("bt_aimdistance_withoutscope_", 30));
        textView2.setText(String.valueOf(sharedPreferences.getInt("bt_aimdistance_withoutscope_", 30)) + "m");
        seekBar2.setOnSeekBarChangeListener(new C3312n4(textView2, editorEdit));
        AimbotConfig(43, sharedPreferences.getInt("bt_bullethitrate_", 40));
        seekBar3.setProgress(sharedPreferences.getInt("bt_bullethitrate_", 40));
        textView3.setText(String.valueOf(sharedPreferences.getInt("bt_bullethitrate_", 40)) + "%");
        seekBar3.setOnSeekBarChangeListener(new C3319o4(textView3, editorEdit));
        Thread thread = new Thread(new RunnableC3326p4(textView4, sharedPreferences, editorEdit, seekBar3, textView3));
        this.f23031R = thread;
        thread.start();
        AimbotConfig(46, sharedPreferences.getInt("bt_enemyprediction", 25));
        seekBar4.setProgress(sharedPreferences.getInt("bt_enemyprediction", 25));
        textView5.setText(String.valueOf(sharedPreferences.getInt("bt_enemyprediction", 25)));
        seekBar4.setOnSeekBarChangeListener(new C3333q4(textView5, editorEdit));
        AimbotConfig(47, sharedPreferences.getInt("bt_vehicleprediction", 25));
        seekBar5.setProgress(sharedPreferences.getInt("bt_vehicleprediction", 25));
        textView6.setText(String.valueOf(sharedPreferences.getInt("bt_vehicleprediction", 25)));
        seekBar5.setOnSeekBarChangeListener(new C3340r4(textView6, editorEdit));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX INFO: renamed from: D0 */
    private void m25723D0() {
        boolean z5;
        ?? r5;
        Thread thread = new Thread(new RunnableC3381y2());
        this.f23027N = thread;
        thread.start();
        Switch r6 = (Switch) f22997U.findViewById(R.id.aimbot);
        RelativeLayout relativeLayout = (RelativeLayout) f22997U.findViewById(R.id.aimbotstyle);
        CheckBox checkBox = (CheckBox) f22997U.findViewById(R.id.loackpositionaimbottoggle);
        RelativeLayout relativeLayout2 = (RelativeLayout) f22997U.findViewById(R.id.aimbotKnockedstyle);
        Switch r7 = (Switch) f22997U.findViewById(R.id.aimbotKnocked);
        RelativeLayout relativeLayout3 = (RelativeLayout) f22997U.findViewById(R.id.aimbot_IgnoreBots);
        Switch r8 = (Switch) f22997U.findViewById(R.id.aimbotIgnoreBots);
        RelativeLayout relativeLayout4 = (RelativeLayout) f22997U.findViewById(R.id.aimbot_IgnoreHidden);
        Switch r9 = (Switch) f22997U.findViewById(R.id.aimbotIgnoreHidden);
        Switch r10 = (Switch) f22997U.findViewById(R.id.aimbotaimpriority);
        RelativeLayout relativeLayout5 = (RelativeLayout) f22997U.findViewById(R.id.aimbot_ignoresmoke);
        Switch r12 = (Switch) f22997U.findViewById(R.id.aimbotignoresmoke);
        RelativeLayout relativeLayout6 = (RelativeLayout) f22997U.findViewById(R.id.aimbotoncricle);
        CheckBox checkBox2 = (CheckBox) f22997U.findViewById(R.id.aimbotisCrosshair);
        TextView textView = (TextView) f22997U.findViewById(R.id.aimbotScopeCroshairsizetext);
        SeekBar seekBar = (SeekBar) f22997U.findViewById(R.id.aimbotScopeCroshairsize);
        TextView textView2 = (TextView) f22997U.findViewById(R.id.aimbotWithoutScopeCroshairsizetext);
        SeekBar seekBar2 = (SeekBar) f22997U.findViewById(R.id.aimbotWithoutScopeCroshairsize);
        TextView textView3 = (TextView) f22997U.findViewById(R.id.tv_recoilcompensation);
        TextView textView4 = (TextView) f22997U.findViewById(R.id.tvaimbotRecoilcompensation);
        SeekBar seekBar3 = (SeekBar) f22997U.findViewById(R.id.aimbotRecoilcompensation);
        TextView textView5 = (TextView) f22997U.findViewById(R.id.tv_pronerecoilcompensation);
        TextView textView6 = (TextView) f22997U.findViewById(R.id.tvaimbotProneRecoilcompensation);
        SeekBar seekBar4 = (SeekBar) f22997U.findViewById(R.id.aimbotProneRecoilcompensation);
        TextView textView7 = (TextView) f22997U.findViewById(R.id.tvaimbotAimsmoothningwithoutscope);
        SeekBar seekBar5 = (SeekBar) f22997U.findViewById(R.id.aimbotAimsmoothningwithoutscope);
        TextView textView8 = (TextView) f22997U.findViewById(R.id.tvaimbotAimsmoothningwithscope);
        SeekBar seekBar6 = (SeekBar) f22997U.findViewById(R.id.aimbotAimsmoothningwithscope);
        TextView textView9 = (TextView) f22997U.findViewById(R.id.tvaimbotAimprediction);
        SeekBar seekBar7 = (SeekBar) f22997U.findViewById(R.id.aimbotAimprediction);
        TextView textView10 = (TextView) f22997U.findViewById(R.id.tvaimbotAimpredictionvehicle);
        SeekBar seekBar8 = (SeekBar) f22997U.findViewById(R.id.aimbotAimpredictionvehicle);
        TextView textView11 = (TextView) f22997U.findViewById(R.id.tvaimbotwithscope);
        SeekBar seekBar9 = (SeekBar) f22997U.findViewById(R.id.aimbotwithscope);
        TextView textView12 = (TextView) f22997U.findViewById(R.id.tvaimbotwithoutscope);
        SeekBar seekBar10 = (SeekBar) f22997U.findViewById(R.id.aimbotwithoutscope);
        RadioGroup radioGroup = (RadioGroup) f22997U.findViewById(R.id.aimbot_when);
        RadioButton radioButton = (RadioButton) f22997U.findViewById(R.id.firing);
        RadioButton radioButton2 = (RadioButton) f22997U.findViewById(R.id.aiming);
        RadioButton radioButton3 = (RadioButton) f22997U.findViewById(R.id.dowble);
        RadioGroup radioGroup2 = (RadioGroup) f22997U.findViewById(R.id.aimbot_mode);
        RadioButton radioButton4 = (RadioButton) f22997U.findViewById(R.id.head);
        RadioButton radioButton5 = (RadioButton) f22997U.findViewById(R.id.chest);
        RadioButton radioButton6 = (RadioButton) f22997U.findViewById(R.id.waist);
        RadioButton radioButton7 = (RadioButton) f22997U.findViewById(R.id.autotarget);
        RadioButton radioButton8 = (RadioButton) f22997U.findViewById(R.id.crosshairtarget);
        RadioGroup radioGroup3 = (RadioGroup) f22997U.findViewById(R.id.aimbot_aimby);
        RadioButton radioButton9 = (RadioButton) f22997U.findViewById(R.id.crosshair);
        RadioButton radioButton10 = (RadioButton) f22997U.findViewById(R.id.distance);
        CheckBox checkBox3 = (CheckBox) f22997U.findViewById(R.id.aimbottargetline);
        RelativeLayout relativeLayout7 = (RelativeLayout) f22997U.findViewById(R.id.layout_aimbottargetline);
        RelativeLayout relativeLayout8 = (RelativeLayout) f22997U.findViewById(R.id.layout_inverttouch);
        CheckBox checkBox4 = (CheckBox) f22997U.findViewById(R.id.isinverttouch);
        TextView textView13 = (TextView) f22997U.findViewById(R.id.txt_invert_touch);
        SegmentedButtonGroup segmentedButtonGroup = (SegmentedButtonGroup) f22997U.findViewById(R.id.aimbotsettingstabbar);
        RelativeLayout relativeLayout9 = (RelativeLayout) f22997U.findViewById(R.id.layoutshotgunaimbot);
        CheckBox checkBox5 = (CheckBox) f22997U.findViewById(R.id.shotgunaimbot);
        TextView textView14 = (TextView) f22997U.findViewById(R.id.tvaimbotAimsmoothningshotgun);
        SeekBar seekBar11 = (SeekBar) f22997U.findViewById(R.id.aimbotAimsmoothningshotgun);
        RelativeLayout relativeLayout10 = (RelativeLayout) f22997U.findViewById(R.id.layout_toucharea);
        RelativeLayout relativeLayout11 = (RelativeLayout) f22997U.findViewById(R.id.layout_shotguntoucharea);
        RelativeLayout relativeLayout12 = (RelativeLayout) f22997U.findViewById(R.id.layout_gamingtriggers);
        RelativeLayout relativeLayout13 = (RelativeLayout) f22997U.findViewById(R.id.layoutaimlockshotgun);
        CheckBox checkBox6 = (CheckBox) f22997U.findViewById(R.id.aimlockshotgun);
        TextView textView15 = (TextView) f22997U.findViewById(R.id.tvaimbotfovrangeshotgun);
        SeekBar seekBar12 = (SeekBar) f22997U.findViewById(R.id.aimbotFOVrangeshotgun);
        TextView textView16 = (TextView) f22997U.findViewById(R.id.tvaimbotAimmaxdistancelockShotgun);
        SeekBar seekBar13 = (SeekBar) f22997U.findViewById(R.id.aimbotAimmaxdistancelockShotgun);
        if (!Startup.f22992f) {
            relativeLayout4.setVisibility(8);
        }
        relativeLayout10.setVisibility(8);
        relativeLayout11.setVisibility(8);
        relativeLayout12.setVisibility(8);
        textView13.setText(getString(R.string.invertgyroinfo));
        r6.getThumbDrawable().setTintList(this.f23023J);
        r6.getTrackDrawable().setTintList(this.f23023J);
        r6.setButtonTintList(this.f23023J);
        r7.getThumbDrawable().setTintList(this.f23023J);
        r7.getTrackDrawable().setTintList(this.f23023J);
        r7.setButtonTintList(this.f23023J);
        r8.getThumbDrawable().setTintList(this.f23023J);
        r8.getTrackDrawable().setTintList(this.f23023J);
        r8.setButtonTintList(this.f23023J);
        r10.getThumbDrawable().setTintList(this.f23023J);
        r10.getTrackDrawable().setTintList(this.f23023J);
        r10.setButtonTintList(this.f23023J);
        r12.getThumbDrawable().setTintList(this.f23023J);
        r12.getTrackDrawable().setTintList(this.f23023J);
        r12.setButtonTintList(this.f23023J);
        r9.getThumbDrawable().setTintList(this.f23023J);
        r9.getTrackDrawable().setTintList(this.f23023J);
        r9.setButtonTintList(this.f23023J);
        checkBox4.setButtonTintList(this.f23023J);
        checkBox5.setButtonTintList(this.f23023J);
        radioButton.setButtonTintList(this.f23023J);
        radioButton2.setButtonTintList(this.f23023J);
        radioButton3.setButtonTintList(this.f23023J);
        radioButton4.setButtonTintList(this.f23023J);
        radioButton5.setButtonTintList(this.f23023J);
        radioButton6.setButtonTintList(this.f23023J);
        radioButton7.setButtonTintList(this.f23023J);
        radioButton8.setButtonTintList(this.f23023J);
        radioButton9.setButtonTintList(this.f23023J);
        radioButton10.setButtonTintList(this.f23023J);
        checkBox2.setButtonTintList(this.f23023J);
        checkBox.setButtonTintList(this.f23023J);
        checkBox6.setButtonTintList(this.f23023J);
        SharedPreferences sharedPreferences = getSharedPreferences("savedSettings", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        r6.setChecked(sharedPreferences.getBoolean("gyro_aimbot_switch", false));
        if (sharedPreferences.getBoolean("gyro_aimbot_switch", false)) {
            f23000X.setAlpha(0.0f);
            f23000X.setVisibility(0);
            this.f23042p.setVisibility(0);
            if (m25789S("hide_esp")) {
                m25763z0(f23000X);
            } else {
                f23000X.setAlpha(m25806b0() / 10.0f);
            }
            SettingValue(50, true);
            z5 = false;
        } else {
            f23000X.setVisibility(8);
            this.f23042p.setVisibility(8);
            z5 = false;
            SettingValue(50, false);
        }
        SettingValue(27, z5);
        relativeLayout.setOnClickListener(new ViewOnClickListenerC3387z2(r6, editorEdit));
        checkBox5.setChecked(sharedPreferences.getBoolean("gyroshotgunaimbot", z5));
        SettingValue(54, sharedPreferences.getBoolean("gyroshotgunaimbot", z5));
        relativeLayout9.setOnClickListener(new ViewOnClickListenerC3220a3(checkBox5, editorEdit));
        checkBox6.setChecked(sharedPreferences.getBoolean("gyroaimlockshotgun", z5));
        SettingValue(75, sharedPreferences.getBoolean("gyroaimlockshotgun", z5));
        relativeLayout13.setOnClickListener(new ViewOnClickListenerC3227b3(checkBox6, editorEdit));
        checkBox2.setChecked(sharedPreferences.getBoolean("gyro_isaimbotFOV", true));
        SettingValue(35, sharedPreferences.getBoolean("gyro_isaimbotFOV", true));
        relativeLayout6.setOnClickListener(new ViewOnClickListenerC3234c3(checkBox2, editorEdit));
        checkBox3.setChecked(sharedPreferences.getBoolean("gyro_isaimbottargetline", false));
        SettingValue(58, sharedPreferences.getBoolean("gyro_isaimbottargetline", false));
        relativeLayout7.setOnClickListener(new ViewOnClickListenerC3248e3(checkBox3, editorEdit));
        segmentedButtonGroup.m6684o(sharedPreferences.getInt("savedSettings", 1), false);
        segmentedButtonGroup.setOnPositionChangedListener(new C3255f3(editorEdit));
        seekBar.setProgress(sharedPreferences.getInt("GyroAimbotScopeCrossSize", 150));
        RangeWithScope(sharedPreferences.getInt("GyroAimbotScopeCrossSize", 150));
        textView.setText(String.valueOf(sharedPreferences.getInt("GyroAimbotScopeCrossSize", 150)));
        seekBar.setOnSeekBarChangeListener(new C3262g3(textView, editorEdit));
        seekBar2.setProgress(sharedPreferences.getInt("GyroAimbotWithoutScopeCrossSize", 150));
        RangeWithoutScope(sharedPreferences.getInt("GyroAimbotWithoutScopeCrossSize", 150));
        textView2.setText(String.valueOf(sharedPreferences.getInt("GyroAimbotWithoutScopeCrossSize", 150)));
        seekBar2.setOnSeekBarChangeListener(new C3269h3(textView2, editorEdit));
        AimbotConfig(45, sharedPreferences.getInt("GyroAimbotShotgunCrossSize", 200));
        seekBar12.setProgress(sharedPreferences.getInt("GyroAimbotShotgunCrossSize", 200));
        textView15.setText(String.valueOf(sharedPreferences.getInt("GyroAimbotShotgunCrossSize", 200)));
        seekBar12.setOnSeekBarChangeListener(new C3276i3(textView15, editorEdit));
        if (sharedPreferences.getInt("gyro_aimbot_when", 2) == 2) {
            r5 = 1;
            radioButton.setChecked(true);
        } else {
            r5 = 1;
            r5 = 1;
            if (sharedPreferences.getInt("gyro_aimbot_when", 2) == 1) {
                radioButton2.setChecked(true);
            } else {
                radioButton3.setChecked(true);
            }
        }
        AimWhen(sharedPreferences.getInt("gyro_aimbot_when", 2));
        radioGroup.setOnCheckedChangeListener(new C3283j3(editorEdit));
        if (sharedPreferences.getInt("gyro_target", 2) == r5) {
            radioButton4.setChecked(r5);
        } else if (sharedPreferences.getInt("gyro_target", 2) == 2) {
            radioButton5.setChecked(r5);
        } else if (sharedPreferences.getInt("gyro_target", 2) == 3) {
            radioButton6.setChecked(r5);
        } else if (sharedPreferences.getInt("gyro_target", 2) == 5) {
            radioButton7.setChecked(r5);
        }
        Target(sharedPreferences.getInt("gyro_target", 2));
        radioGroup2.setOnCheckedChangeListener(new C3290k3(editorEdit));
        if (sharedPreferences.getInt("gyro_aimbot_aimby", r5) == r5) {
            radioButton9.setChecked(r5);
        } else {
            radioButton10.setChecked(r5);
        }
        AimBy(sharedPreferences.getInt("gyro_aimbot_aimby", r5));
        radioGroup3.setOnCheckedChangeListener(new C3297l3(editorEdit));
        r7.setChecked(sharedPreferences.getBoolean("GyroAimbotKnock", r5));
        SettingValue(23, sharedPreferences.getBoolean("GyroAimbotKnock", r5));
        relativeLayout2.setOnClickListener(new ViewOnClickListenerC3304m3(r7, editorEdit));
        r8.setChecked(sharedPreferences.getBoolean("GyroIgnoreBots", r5));
        SettingValue(28, sharedPreferences.getBoolean("GyroIgnoreBots", r5));
        relativeLayout3.setOnClickListener(new ViewOnClickListenerC3311n3(r8, editorEdit));
        r9.setChecked(sharedPreferences.getBoolean("GyroIgnoreHidden", r5));
        SettingValue(69, sharedPreferences.getBoolean("GyroIgnoreHidden", r5));
        relativeLayout4.setOnClickListener(new ViewOnClickListenerC3325p3(r9, editorEdit));
        Boolean bool = Boolean.TRUE;
        r12.setChecked(m25793U("GyroIgnoreSmoke", bool));
        SettingValue(64, m25793U("GyroIgnoreSmoke", bool));
        relativeLayout5.setOnClickListener(new ViewOnClickListenerC3332q3(r12));
        checkBox4.setChecked(sharedPreferences.getBoolean("gyro_invert_touch", false));
        relativeLayout8.setOnClickListener(new ViewOnClickListenerC3339r3(checkBox4, editorEdit));
        AimbotConfig(26, sharedPreferences.getInt("gyro_swipe_speed_without_scope", 50));
        seekBar5.setProgress(sharedPreferences.getInt("gyro_swipe_speed_without_scope", 50));
        textView7.setText(String.valueOf(sharedPreferences.getInt("gyro_swipe_speed_without_scope", 50)));
        seekBar5.setOnSeekBarChangeListener(new C3346s3(textView7, editorEdit));
        AimbotConfig(27, sharedPreferences.getInt("gyro_swipe_speed_with_scope", 50));
        seekBar6.setProgress(sharedPreferences.getInt("gyro_swipe_speed_with_scope", 50));
        textView8.setText(String.valueOf(sharedPreferences.getInt("gyro_swipe_speed_with_scope", 50)));
        seekBar6.setOnSeekBarChangeListener(new C3352t3(textView8, editorEdit));
        AimbotConfig(28, sharedPreferences.getInt("gyro_swipe_speed_shotgun", 50));
        seekBar11.setProgress(sharedPreferences.getInt("gyro_swipe_speed_shotgun", 50));
        textView14.setText(String.valueOf(sharedPreferences.getInt("gyro_swipe_speed_shotgun", 50)));
        seekBar11.setOnSeekBarChangeListener(new C3358u3(textView14, editorEdit));
        AimbotConfig(17, sharedPreferences.getInt("gyro_prediction", 33));
        seekBar7.setProgress(sharedPreferences.getInt("gyro_prediction", 33));
        textView9.setText(String.valueOf(sharedPreferences.getInt("gyro_prediction", 33)));
        seekBar7.setOnSeekBarChangeListener(new C3364v3(textView9, editorEdit));
        AimbotConfig(37, sharedPreferences.getInt("gyro_prediction_vehicle", 30));
        seekBar8.setProgress(sharedPreferences.getInt("gyro_prediction_vehicle", 30));
        textView10.setText(String.valueOf(sharedPreferences.getInt("gyro_prediction_vehicle", 30)));
        seekBar8.setOnSeekBarChangeListener(new C3370w3(textView10, editorEdit));
        AimbotConfig(12, sharedPreferences.getInt("gyro_aimbot_recoil_compensation", 85));
        seekBar3.setProgress(sharedPreferences.getInt("gyro_aimbot_recoil_compensation", 85));
        textView4.setText(String.valueOf(sharedPreferences.getInt("gyro_aimbot_recoil_compensation", 85)));
        seekBar3.setOnSeekBarChangeListener(new C3376x3(textView4, editorEdit));
        AimbotConfig(18, sharedPreferences.getInt("gyro_aimbot_prone_recoil_compensation", 95));
        seekBar4.setProgress(sharedPreferences.getInt("gyro_aimbot_prone_recoil_compensation", 95));
        textView6.setText(String.valueOf(sharedPreferences.getInt("gyro_aimbot_prone_recoil_compensation", 95)));
        seekBar4.setOnSeekBarChangeListener(new C3382y3(textView6, editorEdit));
        Thread thread2 = new Thread(new RunnableC3221a4(seekBar3, textView4, textView3, seekBar4, textView6, textView5, sharedPreferences, editorEdit));
        this.f23030Q = thread2;
        thread2.start();
        AimbotConfig(14, sharedPreferences.getInt("gyro_aimdistance_scope", 150));
        seekBar9.setProgress(sharedPreferences.getInt("gyro_aimdistance_scope", 150));
        textView11.setText(String.valueOf(sharedPreferences.getInt("gyro_aimdistance_scope", 150)) + "m");
        seekBar9.setOnSeekBarChangeListener(new C3228b4(textView11, editorEdit));
        AimbotConfig(15, sharedPreferences.getInt("gyro_aimbot_aimdistance_withoutscope", 70));
        seekBar10.setProgress(sharedPreferences.getInt("gyro_aimbot_aimdistance_withoutscope", 70));
        textView12.setText(String.valueOf(sharedPreferences.getInt("gyro_aimbot_aimdistance_withoutscope", 70)) + "m");
        seekBar10.setOnSeekBarChangeListener(new C3235c4(textView12, editorEdit));
        AimbotConfig(44, sharedPreferences.getInt("aimdistancelockShotgun", 25));
        seekBar13.setProgress(sharedPreferences.getInt("aimdistancelockShotgun", 25));
        textView16.setText(String.valueOf(sharedPreferences.getInt("aimdistancelockShotgun", 25)) + "m");
        seekBar13.setOnSeekBarChangeListener(new C3242d4(textView16, editorEdit));
    }

    /* JADX INFO: renamed from: E0 */
    private void m25724E0() {
        for (int i6 : f23013k0) {
            CheckBox checkBox = (CheckBox) f22997U.findViewById(i6);
            checkBox.setChecked(f23003a0.getBoolean(checkBox.getText().toString(), false));
            checkBox.setButtonTintList(this.f23023J);
        }
    }

    /* JADX INFO: renamed from: F */
    private WindowManager.LayoutParams m25725F(int i6, int i7) {
        int i8 = Build.VERSION.SDK_INT;
        this.f23016C = 2038;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(m25778M(25), m25778M(25), this.f23016C, 8, -3);
        int i9 = layoutParams.flags;
        layoutParams.flags = i9 | 256;
        if (i8 >= 28) {
            layoutParams.layoutInDisplayCutoutMode = 1;
        } else {
            layoutParams.flags = i9 | 768;
        }
        layoutParams.x = i6;
        layoutParams.y = i7;
        return layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F0 */
    public void m25726F0(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, LinearLayout linearLayout7, LinearLayout linearLayout8, LinearLayout linearLayout9, LinearLayout linearLayout10, LinearLayout linearLayout11, LinearLayout linearLayout12, LinearLayout linearLayout13, LinearLayout linearLayout14, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, LinearLayout linearLayout15, TextView textView15) {
        textView15.setBackgroundColor(Color.parseColor("#33FFFFFF"));
        textView.setBackgroundColor(Color.parseColor("#00000000"));
        textView2.setBackgroundColor(Color.parseColor("#00000000"));
        textView3.setBackgroundColor(Color.parseColor("#00000000"));
        textView4.setBackgroundColor(Color.parseColor("#00000000"));
        textView5.setBackgroundColor(Color.parseColor("#00000000"));
        textView6.setBackgroundColor(Color.parseColor("#00000000"));
        textView7.setBackgroundColor(Color.parseColor("#00000000"));
        textView8.setBackgroundColor(Color.parseColor("#00000000"));
        textView9.setBackgroundColor(Color.parseColor("#00000000"));
        textView10.setBackgroundColor(Color.parseColor("#00000000"));
        textView11.setBackgroundColor(Color.parseColor("#00000000"));
        textView12.setBackgroundColor(Color.parseColor("#00000000"));
        textView13.setBackgroundColor(Color.parseColor("#00000000"));
        textView14.setBackgroundColor(Color.parseColor("#00000000"));
        textView15.setTextColor(Color.parseColor("#FFFFFF"));
        textView.setTextColor(Color.parseColor("#C0C0C0"));
        textView2.setTextColor(Color.parseColor("#C0C0C0"));
        textView3.setTextColor(Color.parseColor("#C0C0C0"));
        textView4.setTextColor(Color.parseColor("#C0C0C0"));
        textView5.setTextColor(Color.parseColor("#C0C0C0"));
        textView6.setTextColor(Color.parseColor("#C0C0C0"));
        textView7.setTextColor(Color.parseColor("#C0C0C0"));
        textView8.setTextColor(Color.parseColor("#C0C0C0"));
        textView9.setTextColor(Color.parseColor("#C0C0C0"));
        textView10.setTextColor(Color.parseColor("#C0C0C0"));
        textView11.setTextColor(Color.parseColor("#C0C0C0"));
        textView12.setTextColor(Color.parseColor("#C0C0C0"));
        textView13.setTextColor(Color.parseColor("#C0C0C0"));
        textView14.setTextColor(Color.parseColor("#C0C0C0"));
        linearLayout15.setVisibility(0);
        linearLayout.setVisibility(8);
        linearLayout2.setVisibility(8);
        linearLayout3.setVisibility(8);
        linearLayout4.setVisibility(8);
        linearLayout6.setVisibility(8);
        linearLayout7.setVisibility(8);
        linearLayout8.setVisibility(8);
        linearLayout9.setVisibility(8);
        linearLayout10.setVisibility(8);
        linearLayout11.setVisibility(8);
        linearLayout12.setVisibility(8);
        linearLayout13.setVisibility(8);
        linearLayout14.setVisibility(8);
        linearLayout5.setVisibility(8);
    }

    /* JADX INFO: renamed from: I0 */
    private void m25727I0() {
        for (int i6 : f23013k0) {
            CheckBox checkBox = (CheckBox) f22997U.findViewById(i6);
            checkBox.setOnCheckedChangeListener(new C3368w1(checkBox));
        }
    }

    /* JADX INFO: renamed from: N0 */
    private void m25728N0(View view, WindowManager.LayoutParams layoutParams, int i6) {
        view.setOnTouchListener(new ViewOnTouchListenerC3240d2(layoutParams, view, i6));
    }

    public static native void SettingValue(int i6, boolean z5);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public void m25729X(String str, String str2) {
        Display defaultDisplay = null;
        if (Build.VERSION.SDK_INT >= 30) {
            DisplayManager displayManager = (DisplayManager) getSystemService("display");
            if (displayManager != null) {
                defaultDisplay = displayManager.getDisplay(0);
            }
        } else {
            WindowManager windowManager = (WindowManager) getSystemService("window");
            if (windowManager != null) {
                defaultDisplay = windowManager.getDefaultDisplay();
            }
        }
        if (defaultDisplay == null) {
            SettingValue(36, false);
            return;
        }
        int rotation = defaultDisplay.getRotation();
        if (rotation == 1) {
            if (getSharedPreferences(str2, 0).getBoolean(str, false)) {
                SettingValue(36, false);
                return;
            } else {
                SettingValue(36, true);
                return;
            }
        }
        if (rotation == 3) {
            if (getSharedPreferences(str2, 0).getBoolean(str, false)) {
                SettingValue(36, true);
            } else {
                SettingValue(36, false);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m25731b(final ESP esp, final View view, final int i6) {
        esp.getClass();
        if (MainActivity.Hide(view, Startup.f22994n)) {
            view.animate().alpha(esp.m25814g0() / 10.0f).setDuration(125L).start();
        } else {
            view.postDelayed(new Runnable() { // from class: com.ninjakernel.view.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.f24150a.m25755v0(view, i6 - 1);
                }
            }, 200L);
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m25732c(final ESP esp, final View view, final int i6) {
        esp.getClass();
        if (MainActivity.Hide(view, Startup.f22994n)) {
            view.animate().alpha(esp.m25806b0() / 10.0f).setDuration(125L).start();
        } else {
            view.postDelayed(new Runnable() { // from class: com.ninjakernel.view.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.f24154a.m25755v0(view, i6 - 1);
                }
            }, 200L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d1 */
    public void m25734d1(String str, boolean z5) {
        SharedPreferences.Editor editorEdit = f23002Z.getSharedPreferences("savedSettings", 0).edit();
        editorEdit.putBoolean(str, z5);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m25735e(final ESP esp, final View view, final int i6) {
        esp.getClass();
        if (MainActivity.Hide(view, Startup.f22994n)) {
            view.animate().alpha(1.0f).setDuration(125L).start();
        } else {
            view.postDelayed(new Runnable() { // from class: com.ninjakernel.view.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f24111a.m25755v0(view, i6 - 1);
                }
            }, 200L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e1 */
    public void m25736e1(String str, boolean z5) {
        SharedPreferences.Editor editorEdit = f23002Z.getSharedPreferences("savedSettings", 0).edit();
        editorEdit.putBoolean(str, z5);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m25738g(ESP esp, CheckBox checkBox, View view) {
        esp.getClass();
        checkBox.setChecked(false);
        f22997U.setAlpha(0.0f);
        f22997U.setVisibility(0);
        if (esp.m25789S("hide_esp")) {
            esp.m25719A0(f22997U);
        } else {
            f22997U.setAlpha(esp.m25814g0() / 10.0f);
        }
        View view2 = esp.f23046t;
        if (view2 != null) {
            esp.f23043q.removeView(view2);
            esp.f23046t = null;
        }
        View view3 = esp.f23044r;
        if (view3 != null) {
            esp.f23043q.removeView(view3);
            esp.f23044r = null;
        }
        View view4 = esp.f23045s;
        if (view4 != null) {
            esp.f23043q.removeView(view4);
            esp.f23045s = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j1 */
    public void m25742j1() {
        f22997U.setVisibility(8);
        this.f23043q = (WindowManager) getSystemService("window");
        this.f23046t = LayoutInflater.from(this).inflate(R.layout.triggersave, (ViewGroup) null);
        int i6 = Build.VERSION.SDK_INT;
        this.f23016C = 2038;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, this.f23016C, 8, -3);
        this.f23049w = layoutParams;
        int i7 = layoutParams.flags;
        layoutParams.flags = i7 | 256;
        if (i6 >= 28) {
            layoutParams.layoutInDisplayCutoutMode = 1;
        } else {
            layoutParams.flags = i7 | 768;
        }
        if (m25789S("hide_esp")) {
            AbstractC3421n0.m25883f(this.f23049w);
        }
        this.f23046t.setAlpha(0.0f);
        this.f23043q.addView(this.f23046t, this.f23049w);
        if (m25789S("hide_esp")) {
            m25761y0(this.f23046t);
        } else {
            this.f23046t.setAlpha(1.0f);
        }
        Button button = (Button) this.f23046t.findViewById(R.id.savesetting);
        final CheckBox checkBox = (CheckBox) f22997U.findViewById(R.id.isgamingtriggersset);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.ninjakernel.view.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ESP.m25738g(this.f24119a, checkBox, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k1 */
    public void m25743k1() {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.triggerbutton, (ViewGroup) null);
        this.f23044r = viewInflate;
        ((ImageView) viewInflate.findViewById(R.id.trigger_button)).setImageResource(R.drawable.vector_trigger1);
        this.f23047u = m25725F(f23005c0.getInt("trigger1_x", -500), f23005c0.getInt("trigger1_y", -250));
        if (m25789S("hide_esp")) {
            AbstractC3421n0.m25883f(this.f23047u);
        }
        this.f23044r.setAlpha(0.0f);
        this.f23043q.addView(this.f23044r, this.f23047u);
        if (m25789S("hide_esp")) {
            m25761y0(this.f23044r);
        } else {
            this.f23044r.setAlpha(1.0f);
        }
        m25728N0(this.f23044r, this.f23047u, 1);
        View viewInflate2 = LayoutInflater.from(this).inflate(R.layout.triggerbutton, (ViewGroup) null);
        this.f23045s = viewInflate2;
        ((ImageView) viewInflate2.findViewById(R.id.trigger_button)).setImageResource(R.drawable.vector_trigger2);
        this.f23048v = m25725F(f23005c0.getInt("trigger2_x", 500), f23005c0.getInt("trigger2_y", -250));
        if (m25789S("hide_esp")) {
            AbstractC3421n0.m25883f(this.f23048v);
        }
        this.f23045s.setAlpha(0.0f);
        this.f23043q.addView(this.f23045s, this.f23048v);
        if (m25789S("hide_esp")) {
            m25761y0(this.f23045s);
        } else {
            this.f23045s.setAlpha(1.0f);
        }
        m25728N0(this.f23045s, this.f23048v, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0 */
    public void m25755v0(final View view, final int i6) {
        try {
            if (i6 <= 0) {
                view.post(new Runnable() { // from class: com.ninjakernel.view.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        view.setAlpha(1.0f);
                    }
                });
            } else {
                view.post(new Runnable() { // from class: com.ninjakernel.view.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        ESP.m25735e(this.f24126a, view, i6);
                    }
                });
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: w0 */
    private void m25757w0(final View view, final int i6) {
        try {
            if (i6 <= 0) {
                view.post(new Runnable() { // from class: com.ninjakernel.view.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        view.setAlpha(this.f24135a.m25806b0() / 10.0f);
                    }
                });
            } else {
                view.post(new Runnable() { // from class: com.ninjakernel.view.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        ESP.m25732c(this.f24139a, view, i6);
                    }
                });
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: x0 */
    private void m25759x0(final View view, final int i6) {
        try {
            if (i6 <= 0) {
                view.post(new Runnable() { // from class: com.ninjakernel.view.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        view.setAlpha(this.f24142a.m25814g0() / 10.0f);
                    }
                });
            } else {
                view.post(new Runnable() { // from class: com.ninjakernel.view.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        ESP.m25731b(this.f24144a, view, i6);
                    }
                });
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: y0 */
    private void m25761y0(View view) {
        if (Build.VERSION.SDK_INT >= 31) {
            m25755v0(view, 10);
        } else {
            view.setAlpha(1.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0 */
    public void m25763z0(View view) {
        if (Build.VERSION.SDK_INT >= 31) {
            m25757w0(view, 10);
        } else {
            view.setAlpha(m25806b0() / 10.0f);
        }
    }

    public native void AimBy(int i6);

    public native void AimWhen(int i6);

    public native void BTAimBy(int i6);

    public native void BTAimWhen(int i6);

    public native void BTRange(int i6);

    public native void BTTarget(int i6);

    public native void BotCoverColor(int i6, int i7, int i8, int i9);

    public native void BotVisibleColor(int i6, int i7, int i8, int i9);

    public native void BoxStyle(int i6);

    /* JADX INFO: renamed from: C */
    public void m25764C(String str, int i6, CheckBox checkBox) {
        new ColorStateList(new int[][]{new int[]{-16842912}, new int[]{android.R.attr.state_checked}}, new int[]{f23003a0.getInt(str, i6), f23003a0.getInt(str, i6)});
        checkBox.setTextColor(f23003a0.getInt(str, i6));
        if (str.equals("knocked_health_color") && Color.red(i6) == 30 && Color.green(i6) == 30 && Color.blue(i6) == 30) {
            new ColorStateList(new int[][]{new int[]{-16842912}, new int[]{android.R.attr.state_checked}}, new int[]{f23003a0.getInt(str, -16777216), f23003a0.getInt(str, -16777216)});
            checkBox.setTextColor(f23003a0.getInt(str, -16777216));
        }
        checkBox.setOnLongClickListener(new ViewOnLongClickListenerC3236c5(str, i6, checkBox));
    }

    /* JADX INFO: renamed from: D */
    public void m25765D(String str, int i6, ImageView imageView, RelativeLayout relativeLayout) {
        SharedPreferences sharedPreferences = getSharedPreferences("savedSettings", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        int i7 = sharedPreferences.getInt(str, i6);
        if (str.equals("enemy_visible_skeleton_color")) {
            EnemyVisibleColor(Color.alpha(i7), Color.red(i7), Color.green(i7), Color.blue(i7));
        } else if (str.equals("enemy_cover_skeleton_color")) {
            EnemyCoverColor(Color.alpha(i7), Color.red(i7), Color.green(i7), Color.blue(i7));
        } else if (str.equals("bot_visible_skeleton_color")) {
            BotVisibleColor(Color.alpha(i7), Color.red(i7), Color.green(i7), Color.blue(i7));
        } else if (str.equals("bot_cover_skeleton_color")) {
            BotCoverColor(Color.alpha(i7), Color.red(i7), Color.green(i7), Color.blue(i7));
        }
        imageView.setColorFilter(sharedPreferences.getInt(str, i6));
        relativeLayout.setOnClickListener(new ViewOnClickListenerC3243d5(sharedPreferences, str, i6, editorEdit, imageView));
    }

    /* JADX INFO: renamed from: E */
    public void m25766E(String str, int i6, RadioButton radioButton, RadioButton radioButton2, RadioButton radioButton3, RadioButton radioButton4) {
        new ColorStateList(new int[][]{new int[]{-16842912}, new int[]{android.R.attr.state_checked}}, new int[]{f23003a0.getInt(str, i6), f23003a0.getInt(str, i6)});
        radioButton.setTextColor(f23003a0.getInt(str, i6));
        radioButton2.setTextColor(f23003a0.getInt(str, i6));
        radioButton3.setTextColor(f23003a0.getInt(str, i6));
        radioButton4.setTextColor(f23003a0.getInt(str, i6));
        radioButton.setOnLongClickListener(new ViewOnLongClickListenerC3383y4(str, i6, radioButton, radioButton2, radioButton3, radioButton4));
        radioButton2.setOnLongClickListener(new ViewOnLongClickListenerC3389z4(str, i6, radioButton, radioButton2, radioButton3, radioButton4));
        radioButton3.setOnLongClickListener(new ViewOnLongClickListenerC3222a5(str, i6, radioButton, radioButton2, radioButton3, radioButton4));
        radioButton4.setOnLongClickListener(new ViewOnLongClickListenerC3229b5(str, i6, radioButton, radioButton2, radioButton3, radioButton4));
    }

    public native void EnemyCoverColor(int i6, int i7, int i8, int i9);

    public native void EnemyVisibleColor(int i6, int i7, int i8, int i9);

    public native void EngineString(int i6, String str);

    /* JADX INFO: renamed from: G */
    void m25767G() {
        f22998V = LayoutInflater.from(this).inflate(R.layout.floatingbullettrack, (ViewGroup) null);
        this.f23016C = 2038;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, this.f23016C, 8, 1);
        this.f23038f = layoutParams;
        layoutParams.x = f23003a0.getInt("bt_x", 200);
        this.f23038f.y = f23003a0.getInt("bt_y", 50);
        this.f23051y = (WindowManager) getSystemService("window");
        if (m25789S("hide_esp")) {
            AbstractC3421n0.m25883f(this.f23038f);
        }
        f22998V.setAlpha(0.0f);
        this.f23051y.addView(f22998V, this.f23038f);
        if (m25789S("hide_esp")) {
            m25763z0(f22998V);
        } else {
            f22998V.setAlpha(m25806b0() / 10.0f);
        }
        GestureDetector gestureDetector = new GestureDetector(this, new C3341r5());
        this.f23041o = (ToggleButton) f22998V.findViewById(R.id.AIMSHOWBT);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.animone);
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.animtwo);
        this.f23041o.startAnimation(animationLoadAnimation2);
        this.f23041o.startAnimation(animationLoadAnimation);
        f22998V.findViewById(R.id.AIMSHOWBT).setOnTouchListener(new ViewOnTouchListenerC3359u4(gestureDetector, animationLoadAnimation2, animationLoadAnimation));
    }

    /* JADX INFO: renamed from: G0 */
    void m25768G0() {
        ((ImageView) f22997U.findViewById(R.id.clos)).setOnClickListener(new ViewOnClickListenerC3377x4());
    }

    /* JADX INFO: renamed from: H */
    void m25769H() {
        f22999W = LayoutInflater.from(this).inflate(R.layout.cameracontrol, (ViewGroup) null);
        int i6 = Build.VERSION.SDK_INT;
        this.f23016C = 2038;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, this.f23016C, 8, -3);
        int i7 = layoutParams.flags;
        layoutParams.flags = i7 | 256;
        if (i6 >= 28) {
            layoutParams.layoutInDisplayCutoutMode = 1;
        } else {
            layoutParams.flags = i7 | 768;
        }
        int[] iArr = {f23005c0.getInt("touch_y", -250)};
        layoutParams.x = new int[]{f23005c0.getInt("touch_x", 250)}[0];
        layoutParams.y = iArr[0];
        this.f23052z = (WindowManager) getSystemService("window");
        if (m25789S("hide_esp")) {
            AbstractC3421n0.m25883f(layoutParams);
        }
        f22999W.setAlpha(0.0f);
        this.f23052z.addView(f22999W, layoutParams);
        if (m25789S("hide_esp")) {
            m25761y0(f22999W);
        } else {
            f22999W.setAlpha(1.0f);
        }
        f22999W.findViewById(R.id.camreacontrollayout).setOnTouchListener(new ViewOnTouchListenerC3226b2(new GestureDetector(this, new C3341r5()), layoutParams));
    }

    /* JADX INFO: renamed from: H0 */
    void m25770H0() {
        this.f23024K = f22997U.findViewById(R.id.layoutCollapsed);
        this.f23025L = f22997U.findViewById(R.id.expanded_container);
        this.f23016C = 2038;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, this.f23016C, 8, -3);
        layoutParams.x = f23003a0.getInt("float_x", 0);
        layoutParams.y = f23003a0.getInt("float_y", 50);
        this.f23050x = (WindowManager) getSystemService("window");
        if (m25789S("hide_esp")) {
            AbstractC3421n0.m25883f(layoutParams);
        }
        f22997U.setAlpha(0.0f);
        this.f23050x.addView(f22997U, layoutParams);
        if (m25789S("hide_esp")) {
            m25719A0(f22997U);
        } else {
            f22997U.setAlpha(m25814g0() / 10.0f);
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(f22997U.getContext(), R.anim.animation);
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(f22997U.getContext(), R.anim.animation2);
        GestureDetector gestureDetector = new GestureDetector(this, new C3341r5());
        this.f23037e = layoutParams;
        f22997U.findViewById(R.id.layoutCollapsed).setOnTouchListener(new ViewOnTouchListenerC3347s4(gestureDetector, animationLoadAnimation2, animationLoadAnimation));
        f22997U.findViewById(R.id.root_container).setOnTouchListener(new ViewOnTouchListenerC3353t4(layoutParams));
    }

    /* JADX INFO: renamed from: I */
    void m25771I() {
        f23001Y = LayoutInflater.from(this).inflate(R.layout.cameracontrolshotgun, (ViewGroup) null);
        int i6 = Build.VERSION.SDK_INT;
        this.f23016C = 2038;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, this.f23016C, 8, -3);
        int i7 = layoutParams.flags;
        layoutParams.flags = i7 | 256;
        if (i6 >= 28) {
            layoutParams.layoutInDisplayCutoutMode = 1;
        } else {
            layoutParams.flags = i7 | 768;
        }
        int[] iArr = {f23005c0.getInt("touch_y_shotgun", 250)};
        layoutParams.x = new int[]{f23005c0.getInt("touch_x_shotgun", 250)}[0];
        layoutParams.y = iArr[0];
        this.f23015B = (WindowManager) getSystemService("window");
        RelativeLayout relativeLayout = (RelativeLayout) f23001Y.findViewById(R.id.camreacontrollayout);
        int i8 = f23005c0.getInt("size_shotgun", 85) * 2;
        int i9 = f23005c0.getInt("size_shotgun", 85) * 2;
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        layoutParams2.width = i8;
        layoutParams2.height = i9;
        relativeLayout.setLayoutParams(layoutParams2);
        if (m25789S("hide_esp")) {
            AbstractC3421n0.m25883f(layoutParams);
        }
        f23001Y.setAlpha(0.0f);
        this.f23015B.addView(f23001Y, layoutParams);
        if (m25789S("hide_esp")) {
            m25761y0(f23001Y);
        } else {
            f23001Y.setAlpha(1.0f);
        }
        f23001Y.findViewById(R.id.camreacontrollayout).setOnTouchListener(new ViewOnTouchListenerC3233c2(new GestureDetector(this, new C3341r5()), layoutParams));
    }

    /* JADX INFO: renamed from: J */
    void m25772J() {
        f23000X = LayoutInflater.from(this).inflate(R.layout.floatlogaimbot, (ViewGroup) null);
        this.f23016C = 2038;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, this.f23016C, 8, 1);
        this.f23039m = layoutParams;
        layoutParams.x = f23003a0.getInt("aimbot_x", 100);
        this.f23039m.y = f23003a0.getInt("aimbot_y", 50);
        this.f23014A = (WindowManager) getSystemService("window");
        if (m25789S("hide_esp")) {
            AbstractC3421n0.m25883f(this.f23039m);
        }
        f23000X.setAlpha(0.0f);
        this.f23014A.addView(f23000X, this.f23039m);
        if (m25789S("hide_esp")) {
            m25763z0(f23000X);
        } else {
            f23000X.setAlpha(m25806b0() / 10.0f);
        }
        GestureDetector gestureDetector = new GestureDetector(this, new C3341r5());
        this.f23042p = (ToggleButton) f23000X.findViewById(R.id.AIMSHOW);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.animone);
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.animtwo);
        this.f23042p.startAnimation(animationLoadAnimation2);
        this.f23042p.startAnimation(animationLoadAnimation);
        f23000X.findViewById(R.id.AIMSHOW).setOnTouchListener(new ViewOnTouchListenerC3371w4(gestureDetector, animationLoadAnimation2, animationLoadAnimation));
    }

    /* JADX INFO: renamed from: J0 */
    void m25773J0(int i6) {
        SharedPreferences.Editor editorEdit = f23002Z.getSharedPreferences("savedSettings", 0).edit();
        editorEdit.putInt("audioalertdistance", i6);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: K */
    public void m25774K(int i6, int i7) {
        TextView textView = (TextView) f22997U.findViewById(i6);
        textView.setTextColor(f23003a0.getInt(((Object) textView.getText()) + "_color", i7));
    }

    /* JADX INFO: renamed from: K0 */
    void m25775K0(int i6) {
        SharedPreferences.Editor editorEdit = f23002Z.getSharedPreferences("savedSettings", 0).edit();
        editorEdit.putInt("boxsize", i6);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: L */
    public void m25776L() {
        m25774K(R.id.perk_voucher, -16711681);
        m25774K(R.id.substitution_jutsu, -16711681);
        m25774K(R.id.makeout_paradise, -16711681);
        m25774K(R.id.ichiraku_ramen, -16711681);
        m25774K(R.id.shuriken, -16711681);
        m25774K(R.id.earth_style_mud_wall, -16711681);
        m25774K(R.id.fire_style_great_fireball_jutsu, -16711681);
        m25774K(R.id.supplycrate1, Color.argb(255, 255, 192, 203));
        m25774K(R.id.supplycrate2, Color.argb(255, 255, 192, 203));
        m25774K(R.id.supplycrate3, Color.argb(255, 255, 192, 203));
        m25774K(R.id.supplycrate4, Color.argb(255, 255, 192, 203));
        m25774K(R.id.supplycrate5, Color.argb(255, 255, 192, 203));
        m25774K(R.id.weaponcrate1, Color.argb(255, 255, 192, 203));
        m25774K(R.id.weaponcrate2, Color.argb(255, 255, 192, 203));
        m25774K(R.id.weaponcrate3, Color.argb(255, 255, 192, 203));
        m25774K(R.id.weaponcrate4, Color.argb(255, 255, 192, 203));
        m25774K(R.id.weaponcrate5, Color.argb(255, 255, 192, 203));
        m25774K(R.id.medicalcrate1, Color.argb(255, 255, 192, 203));
        m25774K(R.id.medicalcrate2, Color.argb(255, 255, 192, 203));
        m25774K(R.id.medicalcrate3, Color.argb(255, 255, 192, 203));
        m25774K(R.id.medicalcrate4, Color.argb(255, 255, 192, 203));
        m25774K(R.id.medicalcrate5, Color.argb(255, 255, 192, 203));
        m25774K(R.id.filecrate1, Color.argb(255, 255, 192, 203));
        m25774K(R.id.filecrate2, Color.argb(255, 255, 192, 203));
        m25774K(R.id.filecrate3, Color.argb(255, 255, 192, 203));
        m25774K(R.id.filecrate4, Color.argb(255, 255, 192, 203));
        m25774K(R.id.filecrate5, Color.argb(255, 255, 192, 203));
        m25774K(R.id.eggcrate1, Color.argb(255, 255, 192, 203));
        m25774K(R.id.eggcrate2, Color.argb(255, 255, 192, 203));
        m25774K(R.id.eggcrate3, Color.argb(255, 255, 192, 203));
        m25774K(R.id.eggcrate4, Color.argb(255, 255, 192, 203));
        m25774K(R.id.eggcrate5, Color.argb(255, 255, 192, 203));
        m25774K(R.id.flaregun, Color.argb(255, 230, 40, 40));
        m25774K(R.id.ghillie_suit, Color.argb(255, 0, 255, 0));
        m25774K(R.id.crate, Color.argb(255, 0, 255, 0));
        m25774K(R.id.airdrop, Color.argb(255, 0, 255, 0));
        m25774K(R.id.dropplane, Color.argb(255, 255, 192, 203));
        m25774K(R.id.shop_token, Color.argb(255, 255, 255, 255));
        m25774K(R.id.emergency_pickup, Color.argb(255, 255, 192, 203));
        m25774K(R.id.mortar, Color.argb(255, 230, 40, 40));
        m25774K(R.id.welding_gun, Color.argb(255, 255, 192, 203));
        m25774K(R.id.self_aed, Color.argb(255, 240, 75, 75));
        m25774K(R.id.stun_gun, Color.argb(255, 255, 192, 203));
        m25774K(R.id.spare_tire, Color.argb(255, 255, 192, 203));
        m25774K(R.id.M79_smoke_grenade_launcher, Color.argb(255, 255, 192, 203));
        m25774K(R.id.signal_jammer_backpack, Color.argb(255, 255, 192, 203));
        m25774K(R.id.emergency_cover_flare, Color.argb(255, 255, 192, 203));
        m25774K(R.id.panzer_faust, Color.argb(255, 230, 40, 40));
        m25774K(R.id.dot, Color.argb(255, 0, 162, 255));
        m25774K(R.id.canted, Color.argb(255, 0, 162, 255));
        m25774K(R.id.hollo, Color.argb(255, 0, 162, 255));
        m25774K(R.id.x2, Color.argb(255, 0, 162, 255));
        m25774K(R.id.x3, Color.argb(255, 0, 162, 255));
        m25774K(R.id.x4, Color.argb(255, 0, 162, 255));
        m25774K(R.id.x6, Color.argb(255, 0, 162, 255));
        m25774K(R.id.x8, Color.argb(255, 0, 162, 255));
        m25774K(R.id.am556, Color.argb(255, 144, 238, 0));
        m25774K(R.id.am762, Color.argb(255, 255, 215, 0));
        m25774K(R.id.am9, Color.argb(255, 255, 150, 0));
        m25774K(R.id.am300, Color.argb(255, 220, 220, 220));
        m25774K(R.id.am45, Color.argb(255, 153, 255, 255));
        m25774K(R.id.amG12, Color.argb(255, 255, 102, 102));
        m25774K(R.id.arrow, Color.argb(255, 255, 255, 255));
        m25774K(R.id.am50, Color.argb(255, 220, 220, 220));
        m25774K(R.id.ff7, Color.argb(255, 178, 102, 255));
        m25774K(R.id.flare, Color.argb(255, 230, 40, 40));
        m25774K(R.id.smoke_ammo, Color.argb(255, 255, 255, 255));
        m25774K(R.id.electric_dart, Color.argb(255, 255, 192, 203));
        m25774K(R.id.mortar_ammo, Color.argb(255, 220, 220, 220));
        m25774K(R.id.scar, Color.argb(255, 144, 238, 0));
        m25774K(R.id.m4, Color.argb(255, 230, 40, 40));
        m25774K(R.id.m16, Color.argb(255, 144, 238, 0));
        m25774K(R.id.qbz, Color.argb(255, 144, 238, 0));
        m25774K(R.id.aug, Color.argb(255, 144, 238, 0));
        m25774K(R.id.m249, Color.argb(255, 144, 238, 0));
        m25774K(R.id.famas, Color.argb(255, 144, 238, 0));
        m25774K(R.id.g36, Color.argb(255, 144, 238, 0));
        m25774K(R.id.asm, Color.argb(255, 144, 238, 0));
        m25774K(R.id.akm, Color.argb(255, 255, 215, 0));
        m25774K(R.id.m762, Color.argb(255, 255, 215, 0));
        m25774K(R.id.dp28, Color.argb(255, 255, 215, 0));
        m25774K(R.id.mg3, Color.argb(255, 255, 215, 0));
        m25774K(R.id.groza, Color.argb(255, 255, 215, 0));
        m25774K(R.id.ace32, Color.argb(255, 255, 215, 0));
        m25774K(R.id.honeybadger, Color.argb(255, 255, 215, 0));
        m25774K(R.id.mp5k, Color.argb(255, 255, 150, 0));
        m25774K(R.id.uzi, Color.argb(255, 255, 150, 0));
        m25774K(R.id.pp19, Color.argb(255, 255, 150, 0));
        m25774K(R.id.vector, Color.argb(255, 255, 150, 0));
        m25774K(R.id.js9, Color.argb(255, 255, 150, 0));
        m25774K(R.id.p90, Color.argb(255, 230, 40, 40));
        m25774K(R.id.tomm, Color.argb(255, 153, 255, 255));
        m25774K(R.id.ump, Color.argb(255, 153, 255, 255));
        m25774K(R.id.awm, Color.argb(255, 178, 61, 255));
        m25774K(R.id.m24, Color.argb(255, 178, 61, 255));
        m25774K(R.id.kar98, Color.argb(255, 178, 61, 255));
        m25774K(R.id.mosin, Color.argb(255, 178, 61, 255));
        m25774K(R.id.mk47, Color.argb(255, 255, 204, 153));
        m25774K(R.id.mk14, Color.argb(255, 255, 204, 153));
        m25774K(R.id.slr, Color.argb(255, 255, 204, 153));
        m25774K(R.id.sks, Color.argb(255, 255, 204, 153));
        m25774K(R.id.mini14, Color.argb(255, 255, 204, 153));
        m25774K(R.id.qbu, Color.argb(255, 255, 204, 153));
        m25774K(R.id.mk12, Color.argb(255, 255, 204, 153));
        m25774K(R.id.amr, Color.argb(255, 178, 61, 255));
        m25774K(R.id.vss, Color.argb(255, 255, 150, 0));
        m25774K(R.id.win94, Color.argb(255, 153, 255, 255));
        m25774K(R.id.dsr, Color.argb(255, 178, 61, 255));
        m25774K(R.id.m1, Color.argb(255, 255, 204, 153));
        m25774K(R.id.dp12, Color.argb(255, 230, 40, 40));
        m25774K(R.id.s12k, Color.argb(255, 230, 40, 40));
        m25774K(R.id.ns2000, Color.argb(255, 230, 40, 40));
        m25774K(R.id.s686, Color.argb(255, 255, 102, 102));
        m25774K(R.id.s1897, Color.argb(255, 255, 102, 102));
        m25774K(R.id.m1014, Color.argb(255, 255, 102, 102));
        m25774K(R.id.crossbo, Color.argb(255, 255, 255, 255));
        m25774K(R.id.tactical_crossbow, Color.argb(255, 255, 255, 255));
        m25774K(R.id.explosive_bow, Color.argb(255, 255, 255, 255));
        m25774K(R.id.skorpion, Color.argb(255, 255, 192, 203));
        m25774K(R.id.p18c, Color.argb(255, 255, 192, 203));
        m25774K(R.id.r45, Color.argb(255, 255, 192, 203));
        m25774K(R.id.p1911, Color.argb(255, 255, 192, 203));
        m25774K(R.id.sawedoff, Color.argb(255, 255, 192, 203));
        m25774K(R.id.r1895, Color.argb(255, 255, 192, 203));
        m25774K(R.id.p92, Color.argb(255, 255, 192, 203));
        m25774K(R.id.deagle, Color.argb(255, 255, 192, 203));
        m25774K(R.id.dual_mp7, Color.argb(255, 255, 192, 203));
        m25774K(R.id.pan, Color.argb(255, 255, 192, 203));
        m25774K(R.id.crowbar, Color.argb(255, 255, 192, 203));
        m25774K(R.id.machete, Color.argb(255, 255, 192, 203));
        m25774K(R.id.sickle, Color.argb(255, 255, 192, 203));
        m25774K(R.id.dagger, Color.argb(255, 255, 192, 203));
        m25774K(R.id.pickaxe, Color.argb(255, 255, 192, 203));
        m25774K(R.id.armorv2, Color.argb(255, 255, 110, 200));
        m25774K(R.id.armorv3, Color.argb(255, 255, 110, 200));
        m25774K(R.id.helmetv2, Color.argb(255, 255, 110, 200));
        m25774K(R.id.helmetv3, Color.argb(255, 255, 110, 200));
        m25774K(R.id.bagv2, Color.argb(255, 255, 110, 200));
        m25774K(R.id.bagv3, Color.argb(255, 255, 110, 200));
        m25774K(R.id.bandag, Color.argb(255, 144, 200, 155));
        m25774K(R.id.firstaid, Color.argb(255, 144, 200, 155));
        m25774K(R.id.drink, Color.argb(255, 144, 200, 155));
        m25774K(R.id.pills, Color.argb(255, 144, 200, 155));
        m25774K(R.id.injection, Color.argb(255, 144, 200, 155));
        m25774K(R.id.medkit, Color.argb(255, 144, 200, 155));
        m25774K(R.id.battle_ready_kit, Color.argb(255, 144, 200, 155));
        m25774K(R.id.portable_med_pack, Color.argb(255, 144, 200, 155));
        m25774K(R.id.grenade, Color.argb(255, 255, 255, 153));
        m25774K(R.id.molotov, Color.argb(255, 255, 255, 153));
        m25774K(R.id.smoke, Color.argb(255, 255, 255, 153));
        m25774K(R.id.stun, Color.argb(255, 255, 192, 203));
        m25774K(R.id.apple, Color.argb(255, 255, 192, 203));
        m25774K(R.id.spike_trap, Color.argb(255, 255, 192, 203));
        m25774K(R.id.sticky_bomb, Color.argb(255, 255, 255, 153));
        m25774K(R.id.ex_qd_ar, Color.argb(255, 230, 40, 40));
        m25774K(R.id.ex_ar, Color.argb(255, 255, 192, 203));
        m25774K(R.id.qd_ar, Color.argb(255, 255, 192, 203));
        m25774K(R.id.ex_qd_snp, Color.argb(255, 255, 192, 203));
        m25774K(R.id.ex_snp, Color.argb(255, 255, 192, 203));
        m25774K(R.id.qd_snp, Color.argb(255, 255, 192, 203));
        m25774K(R.id.ex_qd_smg, Color.argb(255, 255, 192, 203));
        m25774K(R.id.ex_smg, Color.argb(255, 255, 192, 203));
        m25774K(R.id.qd_smg, Color.argb(255, 255, 192, 203));
        m25774K(R.id.comp_ar, Color.argb(255, 255, 192, 203));
        m25774K(R.id.sup_ar, Color.argb(255, 255, 192, 203));
        m25774K(R.id.fh_ar, Color.argb(255, 255, 192, 203));
        m25774K(R.id.comp_snp, Color.argb(255, 255, 192, 203));
        m25774K(R.id.sup_snp, Color.argb(255, 255, 192, 203));
        m25774K(R.id.fh_snp, Color.argb(255, 255, 192, 203));
        m25774K(R.id.comp_smg, Color.argb(255, 255, 192, 203));
        m25774K(R.id.sup_smg, Color.argb(255, 255, 192, 203));
        m25774K(R.id.fh_smg, Color.argb(255, 255, 192, 203));
        m25774K(R.id.half_grip, Color.argb(255, 255, 192, 203));
        m25774K(R.id.vertical_grip, Color.argb(255, 255, 192, 203));
        m25774K(R.id.thumb_grip, Color.argb(255, 255, 192, 203));
        m25774K(R.id.laser_sight, Color.argb(255, 255, 192, 203));
        m25774K(R.id.angled_grip, Color.argb(255, 255, 192, 203));
        m25774K(R.id.light_grip, Color.argb(255, 255, 192, 203));
        m25774K(R.id.duckbill, Color.argb(255, 255, 192, 203));
        m25774K(R.id.tactical_stock, Color.argb(255, 255, 192, 203));
        m25774K(R.id.bullet_loop, Color.argb(255, 255, 192, 203));
        m25774K(R.id.cheekpad, Color.argb(255, 255, 192, 203));
        m25774K(R.id.choke, Color.argb(255, 255, 192, 203));
        m25774K(R.id.gas_can, Color.argb(255, 255, 192, 203));
        m25774K(R.id.quiver_crossbow, Color.argb(255, 255, 192, 203));
        m25774K(R.id.stockmicro_uzi, Color.argb(255, 255, 192, 203));
        m25774K(R.id.mini_drum_mag_ar, Color.argb(255, 255, 192, 203));
        m25774K(R.id.muzzle_brake, Color.argb(255, 255, 192, 203));
        m25774K(R.id.ergonomic_grip, Color.argb(255, 255, 192, 203));
        m25774K(R.id.gun_shield, Color.argb(255, 255, 192, 203));
        m25774K(R.id.full_auto_mod, Color.argb(255, 255, 192, 203));
        m25774K(R.id.tactical_gunpowder_tool, Color.argb(255, 255, 192, 203));
        m25774K(R.id.heavy_stock, Color.argb(255, 255, 192, 203));
    }

    /* JADX INFO: renamed from: L0 */
    void m25777L0(int i6) {
        SharedPreferences.Editor editorEdit = f23002Z.getSharedPreferences("savedSettings", 0).edit();
        editorEdit.putInt("BoxStyle", i6);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: M */
    public int m25778M(int i6) {
        return (int) (i6 * getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: renamed from: M0 */
    void m25779M0(int i6) {
        SharedPreferences.Editor editorEdit = f23002Z.getSharedPreferences("savedSettings", 0).edit();
        editorEdit.putInt("CountStyle", i6);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: N */
    public void m25780N(int i6, View view, View view2, String str) {
        this.f23017D[i6] = view;
        this.f23018E[i6] = view2;
        this.f23021H[i6] = new WindowManager.LayoutParams(-2, -2, 2038, 8, -3);
        WindowManager windowManager = (WindowManager) getSystemService("window");
        this.f23020G[i6] = windowManager;
        this.f23021H[i6].x = f23003a0.getInt(str + "_x", 400);
        this.f23021H[i6].y = f23003a0.getInt(str + "_y", 50);
        if (m25789S("hide_esp")) {
            AbstractC3421n0.m25883f(this.f23021H[i6]);
        }
        this.f23019F[i6].setAlpha(0.0f);
        windowManager.addView(this.f23019F[i6], this.f23021H[i6]);
        if (m25789S("hide_esp")) {
            m25763z0(this.f23019F[i6]);
        } else {
            this.f23019F[i6].setAlpha(m25806b0() / 10.0f);
        }
        GestureDetector gestureDetector = new GestureDetector(this, new C3341r5());
        this.f23018E[i6].setVisibility(8);
        this.f23017D[i6].setVisibility(8);
        this.f23040n[i6] = this.f23021H[i6];
        this.f23018E[i6].setOnTouchListener(new ViewOnTouchListenerC3386z1(gestureDetector, i6, str));
        this.f23017D[i6].setOnTouchListener(new ViewOnTouchListenerC3219a2(gestureDetector, i6, str));
    }

    /* JADX INFO: renamed from: O */
    int m25781O() {
        return f23002Z.getSharedPreferences("savedSettings", 0).getInt("audioalertdistance", 100);
    }

    /* JADX INFO: renamed from: O0 */
    void m25782O0(int i6) {
        SharedPreferences.Editor editorEdit = f23002Z.getSharedPreferences("savedSettings", 0).edit();
        editorEdit.putInt("DrawingStyle", i6);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: P */
    int m25783P() {
        return f23002Z.getSharedPreferences("savedSettings", 0).getInt("boxsize", 5);
    }

    /* JADX INFO: renamed from: P0 */
    void m25784P0(int i6) {
        SharedPreferences.Editor editorEdit = f23002Z.getSharedPreferences("savedSettings", 0).edit();
        editorEdit.putInt("fps", i6);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: Q */
    int m25785Q() {
        return f23002Z.getSharedPreferences("savedSettings", 0).getInt("BoxStyle", 0);
    }

    /* JADX INFO: renamed from: Q0 */
    void m25786Q0(float f6) {
        SharedPreferences.Editor editorEdit = f23002Z.getSharedPreferences("savedSettings", 0).edit();
        editorEdit.putFloat("iconstransparency", f6);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: R */
    boolean m25787R(String str) {
        return f23002Z.getSharedPreferences("savedSettings", 0).getBoolean(str, false);
    }

    /* JADX INFO: renamed from: R0 */
    void m25788R0(int i6) {
        SharedPreferences.Editor editorEdit = f23002Z.getSharedPreferences("savedSettings", 0).edit();
        editorEdit.putInt("ItemStyle", i6);
        editorEdit.apply();
    }

    public native void RangeWithScope(int i6);

    public native void RangeWithoutScope(int i6);

    /* JADX INFO: renamed from: S */
    boolean m25789S(String str) {
        return f23002Z.getSharedPreferences("stats", 0).getBoolean(str, false);
    }

    /* JADX INFO: renamed from: S0 */
    void m25790S0(int i6) {
        SharedPreferences.Editor editorEdit = f23002Z.getSharedPreferences("savedSettings", 0).edit();
        editorEdit.putInt("itemsdistance", i6);
        editorEdit.apply();
    }

    public native void ScopeView(int i6);

    /* JADX INFO: renamed from: T */
    boolean m25791T(String str, Boolean bool) {
        return f23002Z.getSharedPreferences("savedSettings", 0).getBoolean(str, bool.booleanValue());
    }

    /* JADX INFO: renamed from: T0 */
    void m25792T0(int i6) {
        SharedPreferences.Editor editorEdit = f23002Z.getSharedPreferences("savedSettings", 0).edit();
        editorEdit.putInt("itemssize", i6);
        editorEdit.apply();
    }

    public native void Target(int i6);

    /* JADX INFO: renamed from: U */
    boolean m25793U(String str, Boolean bool) {
        return f23002Z.getSharedPreferences("savedSettings", 0).getBoolean(str, bool.booleanValue());
    }

    /* JADX INFO: renamed from: U0 */
    void m25794U0(int i6) {
        SharedPreferences.Editor editorEdit = f23002Z.getSharedPreferences("savedSettings", 0).edit();
        editorEdit.putInt("linesize", i6);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: V */
    boolean m25795V(String str) {
        return f23002Z.getSharedPreferences("savedSettings", 0).getBoolean(str, true);
    }

    /* JADX INFO: renamed from: V0 */
    void m25796V0(float f6) {
        SharedPreferences.Editor editorEdit = f23002Z.getSharedPreferences("savedSettings", 0).edit();
        editorEdit.putFloat("menutransparency", f6);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: W */
    int m25797W() {
        return f23002Z.getSharedPreferences("savedSettings", 0).getInt("CountStyle", 1);
    }

    /* JADX INFO: renamed from: W0 */
    void m25798W0(int i6) {
        SharedPreferences.Editor editorEdit = f23002Z.getSharedPreferences("savedSettings", 0).edit();
        editorEdit.putInt("playerdistance", i6);
        editorEdit.apply();
    }

    public native void WideView(int i6);

    /* JADX INFO: renamed from: X0 */
    void m25799X0(int i6) {
        SharedPreferences.Editor editorEdit = f23002Z.getSharedPreferences("savedSettings", 0).edit();
        editorEdit.putInt("position", i6);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: Y */
    int m25800Y() {
        return f23002Z.getSharedPreferences("savedSettings", 0).getInt("DrawingStyle", 1);
    }

    /* JADX INFO: renamed from: Y0 */
    void m25801Y0(int i6) {
        SharedPreferences.Editor editorEdit = f23002Z.getSharedPreferences("savedSettings", 0).edit();
        editorEdit.putInt("scaling", i6);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: Z */
    int m25802Z() {
        return f23002Z.getSharedPreferences("savedSettings", 0).getInt("fps", 60);
    }

    /* JADX INFO: renamed from: Z0 */
    void m25803Z0(int i6) {
        SharedPreferences.Editor editorEdit = f23002Z.getSharedPreferences("savedSettings", 0).edit();
        editorEdit.putInt("skeletondistance", i6);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: a0 */
    public int m25804a0() {
        WindowManager windowManager = (WindowManager) getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        int identifier = getApplicationContext().getResources().getIdentifier("config_showNavigationBar", "bool", "android");
        int i6 = 0;
        if (identifier > 0 && getApplicationContext().getResources().getBoolean(identifier)) {
            DisplayMetrics displayMetrics2 = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics2);
            int i7 = displayMetrics2.heightPixels;
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics2);
            int i8 = displayMetrics2.heightPixels;
            if (i8 > i7) {
                i6 = i8 - i7;
            }
        }
        return displayMetrics.heightPixels + i6;
    }

    /* JADX INFO: renamed from: a1 */
    void m25805a1(int i6) {
        SharedPreferences.Editor editorEdit = f23002Z.getSharedPreferences("savedSettings", 0).edit();
        editorEdit.putInt("skeletonsize", i6);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: b0 */
    float m25806b0() {
        return f23002Z.getSharedPreferences("savedSettings", 0).getFloat("iconstransparency", 10.0f);
    }

    /* JADX INFO: renamed from: b1 */
    void m25807b1(int i6) {
        SharedPreferences.Editor editorEdit = f23002Z.getSharedPreferences("savedSettings", 0).edit();
        editorEdit.putInt("triangleposition", i6);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: c0 */
    int m25808c0() {
        return f23002Z.getSharedPreferences("savedSettings", 0).getInt("ItemStyle", 3);
    }

    /* JADX INFO: renamed from: c1 */
    void m25809c1(int i6) {
        SharedPreferences.Editor editorEdit = f23002Z.getSharedPreferences("savedSettings", 0).edit();
        editorEdit.putInt("trianglescale", i6);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: d0 */
    int m25810d0() {
        return f23002Z.getSharedPreferences("savedSettings", 0).getInt("itemsdistance", 100);
    }

    /* JADX INFO: renamed from: e0 */
    int m25811e0() {
        return f23002Z.getSharedPreferences("savedSettings", 0).getInt("itemssize", 50);
    }

    /* JADX INFO: renamed from: f0 */
    int m25812f0() {
        return f23002Z.getSharedPreferences("savedSettings", 0).getInt("linesize", 5);
    }

    /* JADX INFO: renamed from: f1 */
    void m25813f1(int i6) {
        SharedPreferences.Editor editorEdit = f23002Z.getSharedPreferences("savedSettings", 0).edit();
        editorEdit.putInt("VehicleStyle", i6);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: g0 */
    float m25814g0() {
        return f23002Z.getSharedPreferences("savedSettings", 0).getFloat("menutransparency", 10.0f);
    }

    /* JADX INFO: renamed from: g1 */
    void m25815g1(int i6) {
        SharedPreferences.Editor editorEdit = f23002Z.getSharedPreferences("savedSettings", 0).edit();
        editorEdit.putInt("vehiclesdistance", i6);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: h0 */
    int m25816h0() {
        return f23002Z.getSharedPreferences("savedSettings", 0).getInt("playerdistance", 600);
    }

    /* JADX INFO: renamed from: h1 */
    void m25817h1(int i6) {
        SharedPreferences.Editor editorEdit = f23002Z.getSharedPreferences("savedSettings", 0).edit();
        editorEdit.putInt("vehiclessize", i6);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: i0 */
    public int m25818i0() {
        WindowManager windowManager = (WindowManager) getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    /* JADX INFO: renamed from: i1 */
    void m25819i1(int i6) {
        SharedPreferences.Editor editorEdit = f23002Z.getSharedPreferences("savedSettings", 0).edit();
        editorEdit.putInt("WeaponStyle", i6);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: j0 */
    int m25820j0() {
        return f23002Z.getSharedPreferences("savedSettings", 0).getInt("position", 0);
    }

    /* JADX INFO: renamed from: k */
    void m25821k() {
        CheckBox checkBox;
        CheckBox checkBox2;
        ESP esp = this;
        RadioButton radioButton = (RadioButton) f22997U.findViewById(R.id.fps30);
        RadioButton radioButton2 = (RadioButton) f22997U.findViewById(R.id.fps45);
        RadioButton radioButton3 = (RadioButton) f22997U.findViewById(R.id.fps60);
        RadioButton radioButton4 = (RadioButton) f22997U.findViewById(R.id.fps90);
        RadioButton radioButton5 = (RadioButton) f22997U.findViewById(R.id.fps120);
        RadioButton radioButton6 = (RadioButton) f22997U.findViewById(R.id.fps144);
        RadioButton radioButton7 = (RadioButton) f22997U.findViewById(R.id.fps165);
        int iM25802Z = esp.m25802Z();
        ESPView.ChangeFps(iM25802Z);
        if (iM25802Z == 30) {
            radioButton.setChecked(true);
            ESPView.ChangeFps(30);
        } else if (iM25802Z == 45) {
            radioButton2.setChecked(true);
            ESPView.ChangeFps(45);
        } else if (iM25802Z == 60) {
            radioButton3.setChecked(true);
            ESPView.ChangeFps(60);
        } else if (iM25802Z == 90) {
            radioButton4.setChecked(true);
            ESPView.ChangeFps(90);
        } else if (iM25802Z == 120) {
            radioButton5.setChecked(true);
            ESPView.ChangeFps(120);
        } else if (iM25802Z == 144) {
            radioButton6.setChecked(true);
            ESPView.ChangeFps(144);
        } else if (iM25802Z == 165) {
            radioButton7.setChecked(true);
            ESPView.ChangeFps(165);
        } else {
            radioButton3.setChecked(true);
            ESPView.ChangeFps(60);
        }
        RadioGroup radioGroup = (RadioGroup) f22997U.findViewById(R.id.fpsgrup);
        radioGroup.setOnCheckedChangeListener(esp.new C3250e5(radioGroup));
        RadioButton radioButton8 = (RadioButton) f22997U.findViewById(R.id.isoofbox);
        RadioButton radioButton9 = (RadioButton) f22997U.findViewById(R.id.islegacymode);
        RadioButton radioButton10 = (RadioButton) f22997U.findViewById(R.id.isprecisemode);
        RadioButton radioButton11 = (RadioButton) f22997U.findViewById(R.id.isstylishmode);
        RadioButton radioButton12 = (RadioButton) f22997U.findViewById(R.id.D3mode);
        int iM25785Q = esp.m25785Q();
        if (iM25785Q == 0) {
            radioButton8.setChecked(true);
            esp.BoxStyle(0);
        } else if (iM25785Q == 1) {
            radioButton9.setChecked(true);
            esp.BoxStyle(1);
        } else if (iM25785Q == 2) {
            radioButton10.setChecked(true);
            esp.BoxStyle(2);
        } else if (iM25785Q == 3) {
            radioButton11.setChecked(true);
            esp.BoxStyle(3);
        }
        RadioGroup radioGroup2 = (RadioGroup) f22997U.findViewById(R.id.boxsetting);
        radioGroup2.setOnCheckedChangeListener(esp.new C3264g5(radioGroup2));
        RadioButton radioButton13 = (RadioButton) f22997U.findViewById(R.id.precise_ui);
        RadioButton radioButton14 = (RadioButton) f22997U.findViewById(R.id.normal_ui);
        RadioButton radioButton15 = (RadioButton) f22997U.findViewById(R.id.team_ui);
        int iM25800Y = esp.m25800Y();
        Startup.f22993m = iM25800Y;
        AimbotConfig(39, iM25800Y);
        if (iM25800Y == 0) {
            radioButton13.setChecked(true);
        } else if (iM25800Y == 1) {
            radioButton14.setChecked(true);
        } else {
            radioButton15.setChecked(true);
        }
        RadioGroup radioGroup3 = (RadioGroup) f22997U.findViewById(R.id.drawing_style);
        radioGroup3.setOnCheckedChangeListener(esp.new C3271h5(radioGroup3));
        CheckBox checkBox3 = (CheckBox) f22997U.findViewById(R.id.ishealt);
        CheckBox checkBox4 = (CheckBox) f22997U.findViewById(R.id.isweapon);
        CheckBox checkBox5 = (CheckBox) f22997U.findViewById(R.id.isweaponammo);
        CheckBox checkBox6 = (CheckBox) f22997U.findViewById(R.id.isradarline);
        CheckBox checkBox7 = (CheckBox) f22997U.findViewById(R.id.isgrenadealert);
        CheckBox checkBox8 = (CheckBox) f22997U.findViewById(R.id.isenemyflag);
        CheckBox checkBox9 = (CheckBox) f22997U.findViewById(R.id.isname);
        CheckBox checkBox10 = (CheckBox) f22997U.findViewById(R.id.isdistance);
        CheckBox checkBox11 = (CheckBox) f22997U.findViewById(R.id.isskeletons);
        CheckBox checkBox12 = (CheckBox) f22997U.findViewById(R.id.ishead);
        CheckBox checkBox13 = (CheckBox) f22997U.findViewById(R.id.isedgewarning);
        CheckBox checkBox14 = (CheckBox) f22997U.findViewById(R.id.isvehiclehealth);
        CheckBox checkBox15 = (CheckBox) f22997U.findViewById(R.id.mortarwarning);
        CheckBox checkBox16 = (CheckBox) f22997U.findViewById(R.id.isvehiclefuel);
        CheckBox checkBox17 = (CheckBox) f22997U.findViewById(R.id.iscrateitems);
        CheckBox checkBox18 = (CheckBox) f22997U.findViewById(R.id.iscrosshair);
        CheckBox checkBox19 = (CheckBox) f22997U.findViewById(R.id.isredzonewarning);
        CheckBox checkBox20 = (CheckBox) f22997U.findViewById(R.id.isairdropitems);
        CheckBox checkBox21 = (CheckBox) f22997U.findViewById(R.id.isUID);
        CheckBox checkBox22 = (CheckBox) f22997U.findViewById(R.id.isknockedhealth);
        CheckBox checkBox23 = (CheckBox) f22997U.findViewById(R.id.istrianglewarning);
        CheckBox checkBox24 = (CheckBox) f22997U.findViewById(R.id.istriangledistance);
        CheckBox checkBox25 = (CheckBox) f22997U.findViewById(R.id.ishidebots);
        CheckBox checkBox26 = (CheckBox) f22997U.findViewById(R.id.audioalert);
        CheckBox checkBox27 = (CheckBox) f22997U.findViewById(R.id.radarmap);
        CheckBox checkBox28 = (CheckBox) f22997U.findViewById(R.id.iszonecenter);
        CheckBox checkBox29 = (CheckBox) f22997U.findViewById(R.id.isgameinfo);
        CheckBox checkBox30 = (CheckBox) f22997U.findViewById(R.id.iscount);
        CheckBox checkBox31 = (CheckBox) f22997U.findViewById(R.id.isfpsdisplay);
        CheckBox checkBox32 = (CheckBox) f22997U.findViewById(R.id.aimwarning);
        CheckBox checkBox33 = (CheckBox) f22997U.findViewById(R.id.flicker_fix);
        RadioButton radioButton16 = (RadioButton) f22997U.findViewById(R.id.isoofbox);
        RadioButton radioButton17 = (RadioButton) f22997U.findViewById(R.id.islegacymode);
        RadioButton radioButton18 = (RadioButton) f22997U.findViewById(R.id.isprecisemode);
        RadioButton radioButton19 = (RadioButton) f22997U.findViewById(R.id.isstylishmode);
        CheckBox checkBox34 = (CheckBox) f22997U.findViewById(R.id.flag_warning);
        CheckBox checkBox35 = (CheckBox) f22997U.findViewById(R.id.molotov_warning);
        CheckBox checkBox36 = (CheckBox) f22997U.findViewById(R.id.smoke_warning);
        CheckBox checkBox37 = (CheckBox) f22997U.findViewById(R.id.stun_warning);
        CheckBox checkBox38 = (CheckBox) f22997U.findViewById(R.id.sticky_warning);
        LinearLayout linearLayout = (LinearLayout) f22997U.findViewById(R.id.layout_visibility_color);
        if (Startup.f22992f) {
            RelativeLayout relativeLayout = (RelativeLayout) f22997U.findViewById(R.id.layout_enemy_visible_color);
            RelativeLayout relativeLayout2 = (RelativeLayout) f22997U.findViewById(R.id.layout_enemy_cover_color);
            RelativeLayout relativeLayout3 = (RelativeLayout) f22997U.findViewById(R.id.layout_bot_visible_color);
            RelativeLayout relativeLayout4 = (RelativeLayout) f22997U.findViewById(R.id.layout_bot_cover_color);
            ImageView imageView = (ImageView) f22997U.findViewById(R.id.enemy_visible_color);
            ImageView imageView2 = (ImageView) f22997U.findViewById(R.id.enemy_cover_color);
            ImageView imageView3 = (ImageView) f22997U.findViewById(R.id.bot_visible_color);
            ImageView imageView4 = (ImageView) f22997U.findViewById(R.id.bot_cover_color);
            esp.m25765D("enemy_visible_skeleton_color", -65536, imageView, relativeLayout);
            esp.m25765D("enemy_cover_skeleton_color", -16711936, imageView2, relativeLayout2);
            esp.m25765D("bot_visible_skeleton_color", -256, imageView3, relativeLayout3);
            esp.m25765D("bot_cover_skeleton_color", -1, imageView4, relativeLayout4);
        }
        checkBox3.setButtonTintList(esp.f23023J);
        checkBox4.setButtonTintList(esp.f23023J);
        checkBox5.setButtonTintList(esp.f23023J);
        checkBox6.setButtonTintList(esp.f23023J);
        checkBox7.setButtonTintList(esp.f23023J);
        checkBox8.setButtonTintList(esp.f23023J);
        checkBox9.setButtonTintList(esp.f23023J);
        checkBox10.setButtonTintList(esp.f23023J);
        checkBox11.setButtonTintList(esp.f23023J);
        checkBox12.setButtonTintList(esp.f23023J);
        checkBox13.setButtonTintList(esp.f23023J);
        checkBox14.setButtonTintList(esp.f23023J);
        checkBox15.setButtonTintList(esp.f23023J);
        checkBox16.setButtonTintList(esp.f23023J);
        checkBox17.setButtonTintList(esp.f23023J);
        checkBox18.setButtonTintList(esp.f23023J);
        checkBox19.setButtonTintList(esp.f23023J);
        checkBox20.setButtonTintList(esp.f23023J);
        checkBox21.setButtonTintList(esp.f23023J);
        checkBox22.setButtonTintList(esp.f23023J);
        checkBox23.setButtonTintList(esp.f23023J);
        checkBox24.setButtonTintList(esp.f23023J);
        checkBox25.setButtonTintList(esp.f23023J);
        checkBox26.setButtonTintList(esp.f23023J);
        checkBox27.setButtonTintList(esp.f23023J);
        checkBox30.setButtonTintList(esp.f23023J);
        checkBox31.setButtonTintList(esp.f23023J);
        checkBox32.setButtonTintList(esp.f23023J);
        checkBox33.setButtonTintList(esp.f23023J);
        checkBox28.setButtonTintList(esp.f23023J);
        checkBox29.setButtonTintList(esp.f23023J);
        radioButton.setButtonTintList(esp.f23023J);
        radioButton2.setButtonTintList(esp.f23023J);
        radioButton3.setButtonTintList(esp.f23023J);
        radioButton4.setButtonTintList(esp.f23023J);
        radioButton5.setButtonTintList(esp.f23023J);
        radioButton6.setButtonTintList(esp.f23023J);
        radioButton7.setButtonTintList(esp.f23023J);
        radioButton8.setButtonTintList(esp.f23023J);
        radioButton9.setButtonTintList(esp.f23023J);
        radioButton10.setButtonTintList(esp.f23023J);
        radioButton11.setButtonTintList(esp.f23023J);
        radioButton12.setButtonTintList(esp.f23023J);
        radioButton13.setButtonTintList(esp.f23023J);
        radioButton14.setButtonTintList(esp.f23023J);
        radioButton15.setButtonTintList(esp.f23023J);
        checkBox34.setButtonTintList(esp.f23023J);
        checkBox35.setButtonTintList(esp.f23023J);
        checkBox36.setButtonTintList(esp.f23023J);
        checkBox37.setButtonTintList(esp.f23023J);
        checkBox38.setButtonTintList(esp.f23023J);
        esp.m25764C("fps_display_color", -65536, checkBox31);
        esp.m25764C("health_color", Color.argb(150, 0, 200, 70), checkBox3);
        esp.m25764C("knocked_health_color", Color.argb(150, 30, 30, 30), checkBox22);
        esp.m25764C("name_color", -1, checkBox9);
        esp.m25764C("distance_color", Color.argb(255, 255, 165, 0), checkBox10);
        esp.m25764C("weapon_color", Color.argb(255, 255, 165, 0), checkBox4);
        esp.m25764C("uid_color", -1, checkBox21);
        esp.m25764C("triangle_distance_color", -1, checkBox24);
        esp.m25764C("aim_warning_color", -1, checkBox32);
        esp.m25764C("vehicle_health_color", Color.argb(200, 255, 255, 255), checkBox14);
        esp.m25764C("vehicle_fuel_color", Color.argb(200, 0, 255, 0), checkBox16);
        esp.m25764C("crosshair_color", -16777216, checkBox18);
        if (Startup.f22992f) {
            checkBox = checkBox6;
            checkBox2 = checkBox11;
        } else {
            esp.m25764C("head_color", -65536, checkBox12);
            esp.m25764C("skeleton_color", -65536, checkBox11);
            esp.m25764C("line_color", -65536, checkBox6);
            esp.m25764C("edgemark_color", -65536, checkBox13);
            esp.m25764C("triangle_color", -65536, checkBox23);
            checkBox2 = checkBox11;
            checkBox = checkBox6;
            m25766E("box_color", -65536, radioButton16, radioButton17, radioButton18, radioButton19);
            esp = this;
            linearLayout.setVisibility(8);
        }
        checkBox21.setChecked(esp.m25787R((String) r15.getText()));
        SettingValue(42, esp.m25787R((String) checkBox21.getText()));
        checkBox21.setOnCheckedChangeListener(esp.new C3278i5(checkBox21));
        checkBox22.setChecked(esp.m25787R((String) checkBox22.getText()));
        SettingValue(43, esp.m25787R((String) checkBox22.getText()));
        checkBox22.setOnCheckedChangeListener(esp.new C3285j5(checkBox22));
        checkBox23.setChecked(esp.m25787R((String) checkBox23.getText()));
        SettingValue(44, esp.m25787R((String) checkBox23.getText()));
        checkBox23.setOnCheckedChangeListener(esp.new C3292k5(checkBox23));
        checkBox24.setChecked(esp.m25787R((String) r14.getText()));
        SettingValue(51, esp.m25787R((String) checkBox24.getText()));
        ESPView.f24020R0 = esp.m25787R((String) checkBox24.getText());
        checkBox24.setOnCheckedChangeListener(esp.new C3299l5(checkBox24));
        checkBox3.setChecked(esp.m25787R((String) checkBox3.getText()));
        SettingValue(4, esp.m25787R((String) checkBox3.getText()));
        checkBox3.setOnCheckedChangeListener(esp.new C3306m5(checkBox3));
        checkBox4.setChecked(esp.m25787R((String) checkBox4.getText()));
        SettingValue(10, esp.m25787R((String) checkBox4.getText()));
        ESPView.f24021S0 = esp.m25787R((String) checkBox4.getText());
        checkBox4.setOnCheckedChangeListener(esp.new C3313n5(checkBox4));
        checkBox32.setChecked(esp.m25787R((String) r12.getText()));
        SettingValue(59, esp.m25787R((String) checkBox32.getText()));
        checkBox32.setOnCheckedChangeListener(esp.new C3320o5(checkBox32));
        checkBox33.setChecked(esp.m25787R((String) checkBox33.getText()));
        SettingValue(79, esp.m25787R((String) checkBox33.getText()));
        checkBox33.setOnCheckedChangeListener(esp.new C3327p5(checkBox33));
        r3.setChecked(esp.m25787R((String) r3.getText()));
        ESPView.f24018P0 = esp.m25787R((String) r3.getText());
        checkBox14.setOnCheckedChangeListener(esp.new C3216a(r3));
        checkBox16.setChecked(esp.m25787R((String) r6.getText()));
        ESPView.f24019Q0 = esp.m25787R((String) checkBox16.getText());
        checkBox16.setOnCheckedChangeListener(esp.new C3223b(checkBox16));
        checkBox17.setChecked(esp.m25787R((String) checkBox17.getText()));
        SettingValue(40, esp.m25787R((String) checkBox17.getText()));
        checkBox17.setOnCheckedChangeListener(esp.new C3230c(checkBox17));
        checkBox18.setChecked(esp.m25787R((String) r2.getText()));
        SettingValue(46, esp.m25787R((String) checkBox18.getText()));
        checkBox18.setOnCheckedChangeListener(esp.new C3237d(checkBox18));
        checkBox19.setChecked(esp.m25787R((String) checkBox19.getText()));
        SettingValue(55, esp.m25787R((String) checkBox19.getText()));
        checkBox19.setOnCheckedChangeListener(esp.new C3244e(checkBox19));
        checkBox15.setChecked(esp.m25787R((String) checkBox15.getText()));
        SettingValue(65, esp.m25787R((String) checkBox15.getText()));
        checkBox15.setOnCheckedChangeListener(esp.new C3251f(checkBox15));
        checkBox20.setChecked(esp.m25787R((String) checkBox20.getText()));
        SettingValue(41, esp.m25787R((String) checkBox20.getText()));
        checkBox20.setOnCheckedChangeListener(esp.new C3258g(checkBox20));
        checkBox.setChecked(esp.m25787R((String) checkBox.getText()));
        SettingValue(2, esp.m25787R((String) checkBox.getText()));
        checkBox.setOnCheckedChangeListener(esp.new C3265h(checkBox));
        checkBox7.setChecked(esp.m25787R((String) checkBox7.getText()));
        SettingValue(9, esp.m25787R((String) checkBox7.getText()));
        checkBox7.setOnCheckedChangeListener(esp.new C3272i(checkBox7));
        checkBox8.setChecked(esp.m25787R((String) checkBox8.getText()));
        SettingValue(12, esp.m25787R((String) checkBox8.getText()));
        ESPView.f24022T0 = esp.m25787R((String) checkBox8.getText());
        checkBox8.setOnCheckedChangeListener(esp.new C3279j(checkBox8));
        checkBox9.setChecked(esp.m25787R((String) checkBox9.getText()));
        SettingValue(5, esp.m25787R((String) checkBox9.getText()));
        checkBox9.setOnCheckedChangeListener(esp.new C3293l(checkBox9));
        checkBox10.setChecked(esp.m25787R((String) checkBox10.getText()));
        SettingValue(3, esp.m25787R((String) checkBox10.getText()));
        checkBox10.setOnCheckedChangeListener(esp.new C3300m(checkBox10));
        checkBox2.setChecked(esp.m25787R((String) checkBox2.getText()));
        SettingValue(8, esp.m25787R((String) checkBox2.getText()));
        SettingValue(6, esp.m25787R((String) checkBox2.getText()));
        checkBox2.setOnCheckedChangeListener(esp.new C3307n(checkBox2));
        checkBox13.setChecked(esp.m25787R((String) checkBox13.getText()));
        SettingValue(7, esp.m25787R((String) checkBox13.getText()));
        checkBox13.setOnCheckedChangeListener(esp.new C3314o(checkBox13));
        checkBox25.setChecked(esp.m25787R((String) checkBox25.getText()));
        SettingValue(47, esp.m25787R((String) checkBox25.getText()));
        checkBox25.setOnCheckedChangeListener(esp.new C3321p(checkBox25));
        checkBox26.setChecked(esp.m25787R((String) checkBox26.getText()));
        SettingValue(53, esp.m25787R((String) checkBox26.getText()));
        checkBox26.setOnCheckedChangeListener(esp.new C3328q(checkBox26));
        checkBox27.setChecked(esp.m25787R((String) checkBox27.getText()));
        SettingValue(62, esp.m25787R((String) checkBox27.getText()));
        checkBox27.setOnCheckedChangeListener(esp.new C3335r(checkBox27));
        checkBox28.setChecked(esp.m25787R((String) checkBox28.getText()));
        SettingValue(60, esp.m25787R((String) checkBox28.getText()));
        checkBox28.setOnCheckedChangeListener(esp.new C3342s(checkBox28));
        checkBox29.setChecked(esp.m25787R((String) checkBox29.getText()));
        SettingValue(61, esp.m25787R((String) checkBox29.getText()));
        checkBox29.setOnCheckedChangeListener(esp.new C3348t(checkBox29));
        String str = (String) checkBox30.getText();
        Boolean bool = Boolean.TRUE;
        checkBox30.setChecked(esp.m25791T(str, bool));
        SettingValue(56, esp.m25791T((String) checkBox30.getText(), bool));
        checkBox30.setOnCheckedChangeListener(esp.new C3354u(checkBox30));
        checkBox31.setChecked(esp.m25791T((String) checkBox31.getText(), bool));
        SettingValue(57, esp.m25791T((String) checkBox31.getText(), bool));
        ESPView.f24023U0 = esp.m25791T((String) checkBox31.getText(), bool);
        checkBox31.setOnCheckedChangeListener(esp.new C3366w(checkBox31));
        checkBox34.setChecked(esp.m25795V((String) checkBox34.getText()));
        SettingValue(29, esp.m25795V((String) checkBox34.getText()));
        checkBox34.setOnCheckedChangeListener(esp.new C3372x(checkBox34));
        checkBox35.setChecked(esp.m25795V((String) checkBox35.getText()));
        SettingValue(30, esp.m25795V((String) checkBox35.getText()));
        checkBox35.setOnCheckedChangeListener(esp.new C3378y(checkBox35));
        checkBox36.setChecked(esp.m25787R((String) checkBox36.getText()));
        SettingValue(31, esp.m25787R((String) checkBox36.getText()));
        checkBox36.setOnCheckedChangeListener(esp.new C3384z(checkBox36));
        checkBox37.setChecked(esp.m25787R((String) checkBox37.getText()));
        SettingValue(32, esp.m25787R((String) checkBox37.getText()));
        checkBox37.setOnCheckedChangeListener(esp.new C3217a0(checkBox37));
        checkBox38.setChecked(esp.m25795V((String) checkBox38.getText()));
        SettingValue(52, esp.m25795V((String) checkBox38.getText()));
        checkBox38.setOnCheckedChangeListener(esp.new C3224b0(checkBox38));
        RelativeLayout relativeLayout5 = (RelativeLayout) f22997U.findViewById(R.id.fight_mode_layout);
        Switch r5 = (Switch) f22997U.findViewById(R.id.fight_mode);
        r5.getThumbDrawable().setTintList(esp.f23023J);
        r5.getTrackDrawable().setTintList(esp.f23023J);
        if (esp.m25787R("fight_mode")) {
            r5.setChecked(true);
            esp.f23019F[0].setAlpha(0.0f);
            esp.f23019F[0].setVisibility(0);
            esp.f23018E[0].setVisibility(0);
            if (esp.m25789S("hide_esp")) {
                esp.m25763z0(esp.f23019F[0]);
            } else {
                esp.f23019F[0].setAlpha(esp.m25806b0() / 10.0f);
            }
            esp.f23017D[0].setVisibility(8);
        } else {
            r5.setChecked(false);
            esp.f23019F[0].setVisibility(8);
            esp.f23018E[0].setVisibility(8);
            esp.f23017D[0].setVisibility(8);
        }
        relativeLayout5.setOnClickListener(esp.new ViewOnClickListenerC3231c0(r5));
        Switch r6 = (Switch) f22997U.findViewById(R.id.isitemstyle);
        Switch r7 = (Switch) f22997U.findViewById(R.id.showallitem);
        r6.getThumbDrawable().setTintList(esp.f23023J);
        r7.getThumbDrawable().setTintList(esp.f23023J);
        r7.getTrackDrawable().setTintList(esp.f23023J);
        SeekBar seekBar = (SeekBar) f22997U.findViewById(R.id.espscaling);
        TextView textView = (TextView) f22997U.findViewById(R.id.espscalingtext);
        try {
            textView.setText(String.valueOf(esp.m25822k0()));
            seekBar.setProgress(esp.m25822k0());
            ESPView.ChangeScale(esp.m25822k0() / 5);
            seekBar.setOnSeekBarChangeListener(esp.new C3238d0(seekBar, textView));
        } catch (Exception unused) {
        }
        SeekBar seekBar2 = (SeekBar) f22997U.findViewById(R.id.espsvertical);
        TextView textView2 = (TextView) f22997U.findViewById(R.id.espverticaltext);
        seekBar2.setProgress(esp.m25820j0());
        textView2.setText(String.valueOf(esp.m25820j0()));
        ESPView.ChangePosition(esp.m25820j0());
        seekBar2.setOnSeekBarChangeListener(esp.new C3245e0(seekBar2, textView2));
        SeekBar seekBar3 = (SeekBar) f22997U.findViewById(R.id.trianglescaling);
        TextView textView3 = (TextView) f22997U.findViewById(R.id.trianglescalingtext);
        seekBar3.setProgress(esp.m25827p0());
        textView3.setText(String.valueOf(esp.m25827p0()));
        AimbotConfig(24, esp.m25827p0());
        ESPView.f24005C0 = esp.m25827p0();
        seekBar3.setOnSeekBarChangeListener(esp.new C3252f0(textView3));
        SeekBar seekBar4 = (SeekBar) f22997U.findViewById(R.id.triangleposition);
        TextView textView4 = (TextView) f22997U.findViewById(R.id.trianglepositiontext);
        seekBar4.setProgress(esp.m25826o0());
        textView4.setText(String.valueOf(esp.m25826o0()));
        AimbotConfig(23, esp.m25826o0());
        seekBar4.setOnSeekBarChangeListener(esp.new C3266h0(textView4));
        SeekBar seekBar5 = (SeekBar) f22997U.findViewById(R.id.itemssize);
        TextView textView5 = (TextView) f22997U.findViewById(R.id.itemssizetext);
        seekBar5.setProgress(esp.m25811e0());
        textView5.setText(String.valueOf(esp.m25811e0()));
        seekBar5.setOnSeekBarChangeListener(esp.new C3273i0(textView5));
        SeekBar seekBar6 = (SeekBar) f22997U.findViewById(R.id.itemsdisplaydistance);
        TextView textView6 = (TextView) f22997U.findViewById(R.id.itemsdisplaydistancetext);
        seekBar6.setProgress(esp.m25810d0());
        textView6.setText(String.valueOf(esp.m25810d0()));
        AimbotConfig(32, esp.m25810d0());
        seekBar6.setOnSeekBarChangeListener(esp.new C3280j0(textView6));
        SeekBar seekBar7 = (SeekBar) f22997U.findViewById(R.id.vehiclessize);
        TextView textView7 = (TextView) f22997U.findViewById(R.id.vehiclessizetext);
        seekBar7.setProgress(esp.m25830s0());
        textView7.setText(String.valueOf(esp.m25830s0()));
        ESPView.f24009G0 = esp.m25830s0();
        seekBar7.setOnSeekBarChangeListener(esp.new C3287k0(textView7));
        SeekBar seekBar8 = (SeekBar) f22997U.findViewById(R.id.vehiclesdisplaydistance);
        TextView textView8 = (TextView) f22997U.findViewById(R.id.vehiclesdisplaydistancetext);
        seekBar8.setProgress(esp.m25829r0());
        textView8.setText(String.valueOf(esp.m25829r0()));
        AimbotConfig(33, esp.m25829r0());
        seekBar8.setOnSeekBarChangeListener(esp.new C3294l0(textView8));
        SeekBar seekBar9 = (SeekBar) f22997U.findViewById(R.id.skeletonsize);
        TextView textView9 = (TextView) f22997U.findViewById(R.id.skeletonsizetext);
        seekBar9.setProgress(esp.m25824m0());
        textView9.setText(String.valueOf(esp.m25824m0()));
        ESPView.f24010H0 = esp.m25824m0();
        seekBar9.setOnSeekBarChangeListener(esp.new C3301m0(textView9));
        SeekBar seekBar10 = (SeekBar) f22997U.findViewById(R.id.skeletondisplaydistance);
        TextView textView10 = (TextView) f22997U.findViewById(R.id.skeletondisplaydistancetext);
        seekBar10.setProgress(esp.m25823l0());
        textView10.setText(String.valueOf(esp.m25823l0()) + "m");
        AimbotConfig(34, esp.m25823l0());
        seekBar10.setOnSeekBarChangeListener(esp.new C3308n0(textView10));
        SeekBar seekBar11 = (SeekBar) f22997U.findViewById(R.id.playerdisplaydistance);
        TextView textView11 = (TextView) f22997U.findViewById(R.id.playerdisplaydistancetext);
        seekBar11.setProgress(esp.m25816h0());
        textView11.setText(String.valueOf(esp.m25816h0()) + "m");
        AimbotConfig(38, esp.m25816h0());
        seekBar11.setOnSeekBarChangeListener(esp.new C3315o0(textView11));
        SeekBar seekBar12 = (SeekBar) f22997U.findViewById(R.id.linesize);
        TextView textView12 = (TextView) f22997U.findViewById(R.id.linesizetext);
        seekBar12.setProgress(esp.m25812f0());
        textView12.setText(String.valueOf(esp.m25812f0()));
        ESPView.f24011I0 = esp.m25812f0();
        seekBar12.setOnSeekBarChangeListener(esp.new C3322p0(textView12));
        SeekBar seekBar13 = (SeekBar) f22997U.findViewById(R.id.boxsize);
        TextView textView13 = (TextView) f22997U.findViewById(R.id.boxsizetext);
        seekBar13.setProgress(esp.m25783P());
        textView13.setText(String.valueOf(esp.m25783P()));
        ESPView.f24012J0 = esp.m25783P();
        seekBar13.setOnSeekBarChangeListener(esp.new C3329q0(textView13));
        SeekBar seekBar14 = (SeekBar) f22997U.findViewById(R.id.radarx);
        TextView textView14 = (TextView) f22997U.findViewById(R.id.radarxtext);
        SeekBar seekBar15 = (SeekBar) f22997U.findViewById(R.id.radary);
        TextView textView15 = (TextView) f22997U.findViewById(R.id.radarytext);
        SharedPreferences sharedPreferences = f23003a0;
        AimbotConfig(35, sharedPreferences.getInt("Radar_X", sharedPreferences.getInt("width", esp.m25818i0()) - 300) - 75);
        SharedPreferences sharedPreferences2 = f23003a0;
        AimbotConfig(36, sharedPreferences2.getInt("Radar_Y", sharedPreferences2.getInt("height", esp.m25818i0()) - 300) - 75);
        seekBar14.setMax(f23003a0.getInt("width", esp.m25818i0()) - 300);
        seekBar15.setMax(f23003a0.getInt("height", esp.m25818i0()) - 300);
        SharedPreferences sharedPreferences3 = f23003a0;
        seekBar14.setProgress(sharedPreferences3.getInt("Radar_X", sharedPreferences3.getInt("width", esp.m25818i0()) - 300));
        SharedPreferences sharedPreferences4 = f23003a0;
        textView14.setText(String.valueOf(sharedPreferences4.getInt("Radar_X", sharedPreferences4.getInt("width", esp.m25818i0()) - 300)));
        SharedPreferences sharedPreferences5 = f23003a0;
        seekBar15.setProgress(sharedPreferences5.getInt("Radar_Y", sharedPreferences5.getInt("height", esp.m25818i0()) - 300));
        SharedPreferences sharedPreferences6 = f23003a0;
        textView15.setText(String.valueOf(sharedPreferences6.getInt("Radar_Y", sharedPreferences6.getInt("height", esp.m25818i0()) - 300)));
        seekBar14.setOnSeekBarChangeListener(esp.new C3343s0(textView14));
        seekBar15.setOnSeekBarChangeListener(esp.new C3349t0(textView15));
        SeekBar seekBar16 = (SeekBar) f22997U.findViewById(R.id.voicealertdistance);
        TextView textView16 = (TextView) f22997U.findViewById(R.id.voicealertdistancetext);
        seekBar16.setProgress(esp.m25781O());
        textView16.setText(String.valueOf(esp.m25781O()) + "m");
        AimbotConfig(25, esp.m25781O());
        seekBar16.setOnSeekBarChangeListener(esp.new C3355u0(textView16));
        SeekBar seekBar17 = (SeekBar) f22997U.findViewById(R.id.menutransparency);
        TextView textView17 = (TextView) f22997U.findViewById(R.id.menutransparencytext);
        seekBar17.setProgress((int) esp.m25814g0());
        textView17.setText(String.valueOf((int) esp.m25814g0()));
        f22997U.setAlpha(esp.m25814g0() / 10.0f);
        seekBar17.setOnSeekBarChangeListener(esp.new C3361v0(textView17));
        SeekBar seekBar18 = (SeekBar) f22997U.findViewById(R.id.icontransparency);
        TextView textView18 = (TextView) f22997U.findViewById(R.id.icontransparencytext);
        seekBar18.setProgress((int) esp.m25806b0());
        textView18.setText(String.valueOf((int) esp.m25806b0()));
        f23000X.setAlpha(esp.m25806b0() / 10.0f);
        esp.f23019F[0].setAlpha(esp.m25806b0() / 10.0f);
        seekBar18.setOnSeekBarChangeListener(esp.new C3367w0(textView18));
        RadioButton radioButton20 = (RadioButton) f22997U.findViewById(R.id.item_dual);
        RadioButton radioButton21 = (RadioButton) f22997U.findViewById(R.id.item_material);
        RadioButton radioButton22 = (RadioButton) f22997U.findViewById(R.id.item_name);
        int iM25808c0 = esp.m25808c0();
        if (iM25808c0 == 1) {
            radioButton20.setChecked(true);
            ESPView.ChangeItemStyle(1);
        } else if (iM25808c0 == 2) {
            radioButton21.setChecked(true);
            ESPView.ChangeItemStyle(2);
        } else {
            radioButton22.setChecked(true);
            ESPView.ChangeItemStyle(3);
        }
        ((RadioGroup) f22997U.findViewById(R.id.item_style_group)).setOnCheckedChangeListener(esp.new C3373x0());
        RadioButton radioButton23 = (RadioButton) f22997U.findViewById(R.id.vehicle_dual);
        RadioButton radioButton24 = (RadioButton) f22997U.findViewById(R.id.vehicle_material);
        RadioButton radioButton25 = (RadioButton) f22997U.findViewById(R.id.vehicle_name);
        int iM25828q0 = esp.m25828q0();
        if (iM25828q0 == 1) {
            radioButton23.setChecked(true);
            ESPView.ChangeVehicleStyle(1);
        } else if (iM25828q0 == 2) {
            radioButton24.setChecked(true);
            ESPView.ChangeVehicleStyle(2);
        } else {
            radioButton25.setChecked(true);
            ESPView.ChangeVehicleStyle(3);
        }
        ((RadioGroup) f22997U.findViewById(R.id.vehicle_style_group)).setOnCheckedChangeListener(esp.new C3379y0());
        RadioButton radioButton26 = (RadioButton) f22997U.findViewById(R.id.weapon_material);
        RadioButton radioButton27 = (RadioButton) f22997U.findViewById(R.id.weapon_name);
        int iM25831t0 = esp.m25831t0();
        AimbotConfig(16, iM25831t0);
        if (iM25831t0 == 1) {
            radioButton26.setChecked(true);
            ESPView.ChangeWeaponStyle(1);
        } else if (iM25831t0 == 2) {
            radioButton27.setChecked(true);
            ESPView.ChangeWeaponStyle(2);
        }
        ((RadioGroup) f22997U.findViewById(R.id.weapon_style_group)).setOnCheckedChangeListener(esp.new C3385z0());
        RadioButton radioButton28 = (RadioButton) f22997U.findViewById(R.id.count_standard);
        RadioButton radioButton29 = (RadioButton) f22997U.findViewById(R.id.count_professional);
        int iM25797W = esp.m25797W();
        AimbotConfig(40, iM25797W);
        if (iM25797W == 1) {
            radioButton28.setChecked(true);
        } else if (iM25797W == 2) {
            radioButton29.setChecked(true);
        }
        ((RadioGroup) f22997U.findViewById(R.id.enemy_count_style_group)).setOnCheckedChangeListener(esp.new C3218a1());
        radioButton20.setButtonTintList(esp.f23023J);
        radioButton21.setButtonTintList(esp.f23023J);
        radioButton22.setButtonTintList(esp.f23023J);
        radioButton23.setButtonTintList(esp.f23023J);
        radioButton24.setButtonTintList(esp.f23023J);
        radioButton25.setButtonTintList(esp.f23023J);
        radioButton26.setButtonTintList(esp.f23023J);
        radioButton27.setButtonTintList(esp.f23023J);
        radioButton28.setButtonTintList(esp.f23023J);
        radioButton29.setButtonTintList(esp.f23023J);
        CheckBox checkBox39 = (CheckBox) f22997U.findViewById(R.id.ishideIcons);
        RelativeLayout relativeLayout6 = (RelativeLayout) f22997U.findViewById(R.id.ishideIcons2);
        checkBox39.setButtonTintList(esp.f23023J);
        relativeLayout6.setOnClickListener(esp.new ViewOnClickListenerC3225b1(checkBox39));
        esp.m25724E0();
        esp.m25727I0();
        LinearLayout linearLayout2 = (LinearLayout) f22997U.findViewById(R.id.items_menu);
        if (esp.m25787R("showallitem")) {
            r7.setChecked(true);
        } else {
            r7.setChecked(false);
        }
        r7.setOnCheckedChangeListener(esp.new C3239d1(linearLayout2));
        TextView textView19 = (TextView) f22997U.findViewById(R.id.info);
        ImageView imageView5 = (ImageView) f22997U.findViewById(R.id.mod);
        LinearLayout linearLayout3 = (LinearLayout) f22997U.findViewById(R.id.editlinear);
        LinearLayout linearLayout4 = (LinearLayout) f22997U.findViewById(R.id.playermenu);
        LinearLayout linearLayout5 = (LinearLayout) f22997U.findViewById(R.id.menuitem);
        LinearLayout linearLayout6 = (LinearLayout) f22997U.findViewById(R.id.aimbotmenu);
        LinearLayout linearLayout7 = (LinearLayout) f22997U.findViewById(R.id.bulletmenu);
        LinearLayout linearLayout8 = (LinearLayout) f22997U.findViewById(R.id.othermenu);
        TextView textView20 = (TextView) f22997U.findViewById(R.id.vehicle);
        TextView textView21 = (TextView) f22997U.findViewById(R.id.event);
        TextView textView22 = (TextView) f22997U.findViewById(R.id.special);
        TextView textView23 = (TextView) f22997U.findViewById(R.id.metro);
        TextView textView24 = (TextView) f22997U.findViewById(R.id.scopes);
        TextView textView25 = (TextView) f22997U.findViewById(R.id.ammo);
        TextView textView26 = (TextView) f22997U.findViewById(R.id.auto_guns);
        TextView textView27 = (TextView) f22997U.findViewById(R.id.snipers);
        TextView textView28 = (TextView) f22997U.findViewById(R.id.shot_guns);
        TextView textView29 = (TextView) f22997U.findViewById(R.id.pistols);
        TextView textView30 = (TextView) f22997U.findViewById(R.id.melee);
        TextView textView31 = (TextView) f22997U.findViewById(R.id.armor);
        TextView textView32 = (TextView) f22997U.findViewById(R.id.health);
        TextView textView33 = (TextView) f22997U.findViewById(R.id.throwables);
        TextView textView34 = (TextView) f22997U.findViewById(R.id.attachments);
        LinearLayout linearLayout9 = (LinearLayout) f22997U.findViewById(R.id.vehiclemenu);
        LinearLayout linearLayout10 = (LinearLayout) f22997U.findViewById(R.id.specialmenu);
        LinearLayout linearLayout11 = (LinearLayout) f22997U.findViewById(R.id.metromenu);
        LinearLayout linearLayout12 = (LinearLayout) f22997U.findViewById(R.id.eventmenu);
        LinearLayout linearLayout13 = (LinearLayout) f22997U.findViewById(R.id.scopemenu);
        LinearLayout linearLayout14 = (LinearLayout) f22997U.findViewById(R.id.ammomenu);
        LinearLayout linearLayout15 = (LinearLayout) f22997U.findViewById(R.id.auto_guns_menu);
        LinearLayout linearLayout16 = (LinearLayout) f22997U.findViewById(R.id.snipers_menu);
        LinearLayout linearLayout17 = (LinearLayout) f22997U.findViewById(R.id.shot_guns_menu);
        LinearLayout linearLayout18 = (LinearLayout) f22997U.findViewById(R.id.pistols_menu);
        LinearLayout linearLayout19 = (LinearLayout) f22997U.findViewById(R.id.melee_menu);
        LinearLayout linearLayout20 = (LinearLayout) f22997U.findViewById(R.id.armorsmenu);
        LinearLayout linearLayout21 = (LinearLayout) f22997U.findViewById(R.id.healthmenu);
        LinearLayout linearLayout22 = (LinearLayout) f22997U.findViewById(R.id.throwable_menu);
        LinearLayout linearLayout23 = (LinearLayout) f22997U.findViewById(R.id.attachments_menu);
        textView19.setText(esp.getString(R.string.player));
        linearLayout4.setVisibility(0);
        linearLayout5.setVisibility(8);
        linearLayout6.setVisibility(8);
        linearLayout7.setVisibility(8);
        linearLayout3.setVisibility(8);
        linearLayout8.setVisibility(8);
        esp.f23036d.setOnTabBarSelectedIndexListener(esp.new C3246e1(linearLayout4, linearLayout5, linearLayout6, linearLayout7, linearLayout8, linearLayout3, textView19));
        LinearLayout linearLayout24 = (LinearLayout) f22997U.findViewById(R.id.colorpicker);
        ColorPickerView colorPickerView = (ColorPickerView) linearLayout24.findViewById(R.id.cpv_color_picker_view);
        ColorPanelView colorPanelView = (ColorPanelView) linearLayout24.findViewById(R.id.cpv_color_panel_old);
        ColorPanelView colorPanelView2 = (ColorPanelView) linearLayout24.findViewById(R.id.cpv_color_panel_new);
        Button button = (Button) linearLayout24.findViewById(R.id.okButton);
        Button button2 = (Button) linearLayout24.findViewById(R.id.cancelButton);
        SharedPreferences sharedPreferences7 = esp.getSharedPreferences("savedSettings", 0);
        imageView5.setOnClickListener(esp.new ViewOnClickListenerC3253f1(linearLayout24, colorPickerView, sharedPreferences7, colorPanelView, colorPanelView2, button, sharedPreferences7.edit(), button2));
        m25726F0(linearLayout12, linearLayout10, linearLayout11, linearLayout13, linearLayout14, linearLayout15, linearLayout16, linearLayout17, linearLayout18, linearLayout19, linearLayout20, linearLayout21, linearLayout22, linearLayout23, textView21, textView22, textView23, textView24, textView25, textView26, textView27, textView28, textView29, textView30, textView31, textView32, textView33, textView34, linearLayout9, textView20);
        textView20.setOnClickListener(new ViewOnClickListenerC3260g1(linearLayout12, linearLayout10, linearLayout11, linearLayout13, linearLayout14, linearLayout15, linearLayout16, linearLayout17, linearLayout18, linearLayout19, linearLayout20, linearLayout21, linearLayout22, linearLayout23, textView21, textView22, textView23, textView24, textView25, textView26, textView27, textView28, textView29, textView30, textView31, textView32, textView33, textView34, linearLayout9, textView20));
        textView21.setOnClickListener(new ViewOnClickListenerC3267h1(linearLayout9, linearLayout10, linearLayout11, linearLayout13, linearLayout14, linearLayout15, linearLayout16, linearLayout17, linearLayout18, linearLayout19, linearLayout20, linearLayout21, linearLayout22, linearLayout23, textView20, textView22, textView23, textView24, textView25, textView26, textView27, textView28, textView29, textView30, textView31, textView32, textView33, textView34, linearLayout12, textView21));
        textView22.setOnClickListener(new ViewOnClickListenerC3274i1(linearLayout9, linearLayout12, linearLayout11, linearLayout13, linearLayout14, linearLayout15, linearLayout16, linearLayout17, linearLayout18, linearLayout19, linearLayout20, linearLayout21, linearLayout22, linearLayout23, textView20, textView21, textView23, textView24, textView25, textView26, textView27, textView28, textView29, textView30, textView31, textView32, textView33, textView34, linearLayout10, textView22));
        textView23.setOnClickListener(new ViewOnClickListenerC3281j1(linearLayout9, linearLayout12, linearLayout10, linearLayout13, linearLayout14, linearLayout15, linearLayout16, linearLayout17, linearLayout18, linearLayout19, linearLayout20, linearLayout21, linearLayout22, linearLayout23, textView20, textView21, textView22, textView24, textView25, textView26, textView27, textView28, textView29, textView30, textView31, textView32, textView33, textView34, linearLayout11, textView23));
        textView24.setOnClickListener(new ViewOnClickListenerC3288k1(linearLayout9, linearLayout12, linearLayout10, linearLayout11, linearLayout14, linearLayout15, linearLayout16, linearLayout17, linearLayout18, linearLayout19, linearLayout20, linearLayout21, linearLayout22, linearLayout23, textView20, textView21, textView22, textView23, textView25, textView26, textView27, textView28, textView29, textView30, textView31, textView32, textView33, textView34, linearLayout13, textView24));
        textView25.setOnClickListener(new ViewOnClickListenerC3295l1(linearLayout9, linearLayout12, linearLayout10, linearLayout11, linearLayout13, linearLayout15, linearLayout16, linearLayout17, linearLayout18, linearLayout19, linearLayout20, linearLayout21, linearLayout22, linearLayout23, textView20, textView21, textView22, textView23, textView24, textView26, textView27, textView28, textView29, textView30, textView31, textView32, textView33, textView34, linearLayout14, textView25));
        textView26.setOnClickListener(new ViewOnClickListenerC3302m1(linearLayout9, linearLayout12, linearLayout10, linearLayout11, linearLayout13, linearLayout14, linearLayout16, linearLayout17, linearLayout18, linearLayout19, linearLayout20, linearLayout21, linearLayout22, linearLayout23, textView20, textView21, textView22, textView23, textView24, textView25, textView27, textView28, textView29, textView30, textView31, textView32, textView33, textView34, linearLayout15, textView26));
        textView27.setOnClickListener(new ViewOnClickListenerC3316o1(linearLayout9, linearLayout12, linearLayout10, linearLayout11, linearLayout13, linearLayout14, linearLayout15, linearLayout17, linearLayout18, linearLayout19, linearLayout20, linearLayout21, linearLayout22, linearLayout23, textView20, textView21, textView22, textView23, textView24, textView25, textView26, textView28, textView29, textView30, textView31, textView32, textView33, textView34, linearLayout16, textView27));
        textView28.setOnClickListener(new ViewOnClickListenerC3323p1(linearLayout9, linearLayout12, linearLayout10, linearLayout11, linearLayout13, linearLayout14, linearLayout15, linearLayout16, linearLayout18, linearLayout19, linearLayout20, linearLayout21, linearLayout22, linearLayout23, textView20, textView21, textView22, textView23, textView24, textView25, textView26, textView27, textView29, textView30, textView31, textView32, textView33, textView34, linearLayout17, textView28));
        textView29.setOnClickListener(new ViewOnClickListenerC3330q1(linearLayout9, linearLayout12, linearLayout10, linearLayout11, linearLayout13, linearLayout14, linearLayout15, linearLayout16, linearLayout17, linearLayout19, linearLayout20, linearLayout21, linearLayout22, linearLayout23, textView20, textView21, textView22, textView23, textView24, textView25, textView26, textView27, textView28, textView30, textView31, textView32, textView33, textView34, linearLayout18, textView29));
        textView30.setOnClickListener(new ViewOnClickListenerC3337r1(linearLayout9, linearLayout12, linearLayout10, linearLayout11, linearLayout13, linearLayout14, linearLayout15, linearLayout16, linearLayout17, linearLayout18, linearLayout20, linearLayout21, linearLayout22, linearLayout23, textView20, textView21, textView22, textView23, textView24, textView25, textView26, textView27, textView28, textView29, textView31, textView32, textView33, textView34, linearLayout19, textView30));
        textView31.setOnClickListener(new ViewOnClickListenerC3344s1(linearLayout9, linearLayout12, linearLayout10, linearLayout11, linearLayout13, linearLayout14, linearLayout15, linearLayout16, linearLayout17, linearLayout18, linearLayout19, linearLayout21, linearLayout22, linearLayout23, textView20, textView21, textView22, textView23, textView24, textView25, textView26, textView27, textView28, textView29, textView30, textView32, textView33, textView34, linearLayout20, textView31));
        textView32.setOnClickListener(new ViewOnClickListenerC3350t1(linearLayout9, linearLayout12, linearLayout10, linearLayout11, linearLayout13, linearLayout14, linearLayout15, linearLayout16, linearLayout17, linearLayout18, linearLayout19, linearLayout20, linearLayout22, linearLayout23, textView20, textView21, textView22, textView23, textView24, textView25, textView26, textView27, textView28, textView29, textView30, textView31, textView33, textView34, linearLayout21, textView32));
        textView33.setOnClickListener(new ViewOnClickListenerC3356u1(linearLayout9, linearLayout12, linearLayout10, linearLayout11, linearLayout13, linearLayout14, linearLayout15, linearLayout16, linearLayout17, linearLayout18, linearLayout19, linearLayout20, linearLayout21, linearLayout23, textView20, textView21, textView22, textView23, textView24, textView25, textView26, textView27, textView28, textView29, textView30, textView31, textView32, textView34, linearLayout22, textView33));
        textView34.setOnClickListener(new ViewOnClickListenerC3362v1(linearLayout9, linearLayout12, linearLayout10, linearLayout11, linearLayout13, linearLayout14, linearLayout15, linearLayout16, linearLayout17, linearLayout18, linearLayout19, linearLayout20, linearLayout21, linearLayout22, textView20, textView21, textView22, textView23, textView24, textView25, textView26, textView27, textView28, textView29, textView30, textView31, textView32, textView33, linearLayout23, textView34));
        Button button3 = (Button) f22997U.findViewById(R.id.vehicle_all);
        Button button4 = (Button) f22997U.findViewById(R.id.event_all);
        Button button5 = (Button) f22997U.findViewById(R.id.special_all);
        Button button6 = (Button) f22997U.findViewById(R.id.metro_all);
        Button button7 = (Button) f22997U.findViewById(R.id.scope_all);
        Button button8 = (Button) f22997U.findViewById(R.id.ammo_all);
        Button button9 = (Button) f22997U.findViewById(R.id.auto_guns_all);
        Button button10 = (Button) f22997U.findViewById(R.id.snipers_all);
        Button button11 = (Button) f22997U.findViewById(R.id.shot_guns_all);
        Button button12 = (Button) f22997U.findViewById(R.id.pistols_all);
        Button button13 = (Button) f22997U.findViewById(R.id.melee_all);
        Button button14 = (Button) f22997U.findViewById(R.id.armors_all);
        Button button15 = (Button) f22997U.findViewById(R.id.health_all);
        Button button16 = (Button) f22997U.findViewById(R.id.throwable_all);
        Button button17 = (Button) f22997U.findViewById(R.id.attachments_all);
        Button button18 = (Button) f22997U.findViewById(R.id.vehicle_none);
        Button button19 = (Button) f22997U.findViewById(R.id.event_none);
        Button button20 = (Button) f22997U.findViewById(R.id.special_none);
        Button button21 = (Button) f22997U.findViewById(R.id.metro_none);
        Button button22 = (Button) f22997U.findViewById(R.id.scope_none);
        Button button23 = (Button) f22997U.findViewById(R.id.ammo_none);
        Button button24 = (Button) f22997U.findViewById(R.id.auto_guns_none);
        Button button25 = (Button) f22997U.findViewById(R.id.snipers_none);
        Button button26 = (Button) f22997U.findViewById(R.id.shot_guns_none);
        Button button27 = (Button) f22997U.findViewById(R.id.pistols_none);
        Button button28 = (Button) f22997U.findViewById(R.id.melee_none);
        Button button29 = (Button) f22997U.findViewById(R.id.armors_none);
        Button button30 = (Button) f22997U.findViewById(R.id.health_none);
        Button button31 = (Button) f22997U.findViewById(R.id.throwable_none);
        Button button32 = (Button) f22997U.findViewById(R.id.attachments_none);
        linearLayout9.getChildCount();
        linearLayout12.getChildCount();
        linearLayout10.getChildCount();
        linearLayout11.getChildCount();
        linearLayout13.getChildCount();
        linearLayout14.getChildCount();
        linearLayout15.getChildCount();
        linearLayout16.getChildCount();
        linearLayout17.getChildCount();
        linearLayout18.getChildCount();
        linearLayout19.getChildCount();
        linearLayout20.getChildCount();
        linearLayout21.getChildCount();
        linearLayout22.getChildCount();
        linearLayout23.getChildCount();
        m25720B(button3, linearLayout9, true);
        m25720B(button4, linearLayout12, true);
        m25720B(button5, linearLayout10, true);
        m25720B(button6, linearLayout11, true);
        m25720B(button7, linearLayout13, true);
        m25720B(button8, linearLayout14, true);
        m25720B(button9, linearLayout15, true);
        m25720B(button10, linearLayout16, true);
        m25720B(button11, linearLayout17, true);
        m25720B(button12, linearLayout18, true);
        m25720B(button13, linearLayout19, true);
        m25720B(button14, linearLayout20, true);
        m25720B(button15, linearLayout21, true);
        m25720B(button16, linearLayout22, true);
        m25720B(button17, linearLayout23, true);
        m25720B(button18, linearLayout9, false);
        m25720B(button19, linearLayout12, false);
        m25720B(button20, linearLayout10, false);
        m25720B(button21, linearLayout11, false);
        m25720B(button22, linearLayout13, false);
        m25720B(button23, linearLayout14, false);
        m25720B(button24, linearLayout15, false);
        m25720B(button25, linearLayout16, false);
        m25720B(button26, linearLayout17, false);
        m25720B(button27, linearLayout18, false);
        m25720B(button28, linearLayout19, false);
        m25720B(button29, linearLayout20, false);
        m25720B(button30, linearLayout21, false);
        m25720B(button31, linearLayout22, false);
        m25720B(button32, linearLayout23, false);
    }

    /* JADX INFO: renamed from: k0 */
    int m25822k0() {
        return f23002Z.getSharedPreferences("savedSettings", 0).getInt("scaling", 20);
    }

    /* JADX INFO: renamed from: l0 */
    int m25823l0() {
        return f23002Z.getSharedPreferences("savedSettings", 0).getInt("skeletondistance", 600);
    }

    /* JADX INFO: renamed from: m0 */
    int m25824m0() {
        return f23002Z.getSharedPreferences("savedSettings", 0).getInt("skeletonsize", 10);
    }

    /* JADX INFO: renamed from: n0 */
    public int m25825n0() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* JADX INFO: renamed from: o0 */
    int m25826o0() {
        return f23002Z.getSharedPreferences("savedSettings", 0).getInt("triangleposition", 80);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        String string = getSharedPreferences("stats", 0).getString("language_select", Locale.getDefault().getDisplayLanguage());
        if (string.contains("العربية")) {
            AbstractC3911f.m28099d(this, "ar");
            return;
        }
        if (string.contains("中文")) {
            AbstractC3911f.m28099d(this, "zh");
            return;
        }
        if (string.contains("русский")) {
            AbstractC3911f.m28099d(this, "ru");
        } else if (string.contains("Türkçe")) {
            AbstractC3911f.m28099d(this, "tr");
        } else {
            AbstractC3911f.m28099d(this, "en");
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        f23002Z = this;
        String string = getSharedPreferences("stats", 0).getString("language_select", Locale.getDefault().getDisplayLanguage());
        if (string.contains("العربية")) {
            AbstractC3911f.m28099d(this, "ar");
        } else if (string.contains("中文")) {
            AbstractC3911f.m28099d(this, "zh");
        } else if (string.contains("русский")) {
            AbstractC3911f.m28099d(this, "ru");
        } else if (string.contains("Türkçe")) {
            AbstractC3911f.m28099d(this, "tr");
        } else {
            AbstractC3911f.m28099d(this, "en");
        }
        f22997U = LayoutInflater.from(this).inflate(R.layout.esp_layout, (ViewGroup) null);
        SharedPreferences sharedPreferences = getSharedPreferences("savedSettings", 0);
        f23003a0 = sharedPreferences;
        f23004b0 = sharedPreferences.edit();
        SharedPreferences sharedPreferences2 = getSharedPreferences("savedSettings", 0);
        f23005c0 = sharedPreferences2;
        f23006d0 = sharedPreferences2.edit();
        SharedPreferences sharedPreferences3 = getSharedPreferences("savedSettings", 0);
        f23007e0 = sharedPreferences3;
        f23008f0 = sharedPreferences3.edit();
        boolean z5 = getSharedPreferences("stats", 0).getBoolean("gyro_aimbot", false);
        this.f23026M = z5;
        SettingValue(66, z5);
        SettingValue(70, Startup.f22992f);
        f23010h0 = getString(R.string.ar_guns);
        try {
            Matcher matcher = Pattern.compile("(\\d+)x(\\d+)").matcher(!AbstractC4173b.m29356a("wm size | grep 'Override size'").mo29366b().mo29368b().isEmpty() ? ((String) AbstractC4173b.m29356a("wm size | grep 'Override size'").mo29366b().mo29368b().get(0)).trim() : ((String) AbstractC4173b.m29356a("wm size").mo29366b().mo29368b().get(0)).trim());
            if (matcher.find()) {
                int i6 = Integer.parseInt(matcher.group(1));
                int i7 = Integer.parseInt(matcher.group(2));
                if (i7 > i6) {
                    f23004b0.putInt("height", i6).apply();
                    f23004b0.putInt("width", i7).apply();
                } else {
                    f23004b0.putInt("height", i7).apply();
                    f23004b0.putInt("width", i6).apply();
                }
            }
        } catch (Exception unused) {
        }
        this.f23017D = new View[1];
        this.f23018E = new View[1];
        this.f23019F = new View[]{LayoutInflater.from(this).inflate(R.layout.fight_mode, (ViewGroup) null)};
        this.f23020G = new WindowManager[1];
        this.f23021H = new WindowManager.LayoutParams[1];
        this.f23040n = new WindowManager.LayoutParams[1];
        SettingValue(45, false);
        SettingValue(27, false);
        SettingValue(24, false);
        ESPView.ChangeFightMode(false);
        m25780N(0, this.f23019F[0].findViewById(R.id.relativeLayoutParentfighton), this.f23019F[0].findViewById(R.id.relativeLayoutParentfightoff), "fight_mode");
        m25770H0();
        m25772J();
        if (Startup.f22987a && Startup.f22988b == 2) {
            m25767G();
        }
        m25768G0();
        LinearLayout linearLayout = (LinearLayout) f22997U.findViewById(R.id.items_menu);
        m25776L();
        ViewGroup viewGroup = (ViewGroup) linearLayout.getChildAt(0);
        int childCount = viewGroup.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            if (viewGroup.getChildAt(i8) instanceof LinearLayout) {
                ViewGroup viewGroup2 = (ViewGroup) viewGroup.getChildAt(i8);
                int childCount2 = viewGroup2.getChildCount();
                for (int i9 = 0; i9 < childCount2; i9++) {
                    CheckBox checkBox = (CheckBox) viewGroup2.getChildAt(i9);
                    checkBox.setTextColor(f23003a0.getInt(((Object) checkBox.getText()) + "_color", -1));
                }
            }
        }
        this.f23036d = (NavigationTabBar) f22997U.findViewById(R.id.esp_tabbar);
        ArrayList arrayList = new ArrayList();
        f22997U.getResources().getStringArray(R.array.vertical_ntb);
        arrayList.add(new NavigationTabBar.C1018m.b(AbstractC3484a.m26048b(f22997U.getContext(), R.drawable.vector_vision), Color.parseColor("#2D3E50")).m6989g("Player").m6988f());
        arrayList.add(new NavigationTabBar.C1018m.b(AbstractC3484a.m26048b(f22997U.getContext(), R.drawable.vector_items), Color.parseColor("#2D3E50")).m6989g("Items").m6988f());
        arrayList.add(new NavigationTabBar.C1018m.b(AbstractC3484a.m26048b(f22997U.getContext(), R.drawable.vector_aim), Color.parseColor("#2D3E50")).m6989g("Aimbot").m6988f());
        if (Startup.f22987a && Startup.f22988b == 2) {
            arrayList.add(new NavigationTabBar.C1018m.b(AbstractC3484a.m26048b(f22997U.getContext(), R.drawable.vector_bt), Color.parseColor("#2D3E50")).m6989g("BT").m6988f());
        }
        arrayList.add(new NavigationTabBar.C1018m.b(AbstractC3484a.m26048b(f22997U.getContext(), R.drawable.vector_gear), Color.parseColor("#2D3E50")).m6989g("Settings").m6988f());
        if (!arrayList.isEmpty()) {
            this.f23036d.setModels(arrayList);
            this.f23036d.setModelIndex(0);
        }
        this.f23023J = new ColorStateList(new int[][]{new int[]{-16842912}, new int[]{android.R.attr.state_checked}}, new int[]{Color.parseColor("#C0C0C0"), getColor(R.color.main_theme)});
        m25821k();
        if (this.f23026M) {
            m25723D0();
        } else {
            m25721B0();
        }
        if (Startup.f22987a && Startup.f22988b == 2) {
            m25722C0();
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        WindowManager windowManager;
        try {
            View view = f23000X;
            if (view != null) {
                this.f23014A.removeView(view);
            }
            View view2 = f22998V;
            if (view2 != null) {
                this.f23051y.removeView(view2);
            }
            View view3 = f22997U;
            if (view3 != null) {
                this.f23050x.removeView(view3);
            }
            View view4 = this.f23019F[0];
            if (view4 != null && (windowManager = this.f23020G[0]) != null) {
                windowManager.removeView(view4);
            }
            View view5 = f22999W;
            if (view5 != null) {
                this.f23052z.removeView(view5);
            }
            View view6 = f23001Y;
            if (view6 != null) {
                this.f23015B.removeView(view6);
            }
            this.f23032S = false;
            Thread thread = this.f23027N;
            if (thread != null && thread.isAlive()) {
                this.f23027N.interrupt();
            }
            Thread thread2 = this.f23028O;
            if (thread2 != null && thread2.isAlive()) {
                this.f23028O.interrupt();
            }
            Thread thread3 = this.f23029P;
            if (thread3 != null && thread3.isAlive()) {
                this.f23029P.interrupt();
            }
            Thread thread4 = this.f23030Q;
            if (thread4 != null && thread4.isAlive()) {
                this.f23030Q.interrupt();
            }
            Thread thread5 = this.f23031R;
            if (thread5 != null && thread5.isAlive()) {
                this.f23031R.interrupt();
            }
        } catch (Exception unused) {
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i6, int i7) {
        return super.onStartCommand(intent, i6, i7);
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        WindowManager windowManager;
        try {
            View view = f23000X;
            if (view != null) {
                this.f23014A.removeView(view);
            }
            View view2 = f22998V;
            if (view2 != null) {
                this.f23051y.removeView(view2);
            }
            View view3 = f22997U;
            if (view3 != null) {
                this.f23050x.removeView(view3);
            }
            View view4 = this.f23019F[0];
            if (view4 != null && (windowManager = this.f23020G[0]) != null) {
                windowManager.removeView(view4);
            }
            View view5 = f22999W;
            if (view5 != null) {
                this.f23052z.removeView(view5);
            }
            View view6 = f23001Y;
            if (view6 != null) {
                this.f23015B.removeView(view6);
            }
            this.f23032S = false;
            Thread thread = this.f23027N;
            if (thread != null && thread.isAlive()) {
                this.f23027N.interrupt();
            }
            Thread thread2 = this.f23028O;
            if (thread2 != null && thread2.isAlive()) {
                this.f23028O.interrupt();
            }
            Thread thread3 = this.f23029P;
            if (thread3 != null && thread3.isAlive()) {
                this.f23029P.interrupt();
            }
            Thread thread4 = this.f23030Q;
            if (thread4 != null && thread4.isAlive()) {
                this.f23030Q.interrupt();
            }
            Thread thread5 = this.f23031R;
            if (thread5 != null && thread5.isAlive()) {
                this.f23031R.interrupt();
            }
        } catch (Exception unused) {
        }
        super.onTaskRemoved(intent);
    }

    /* JADX INFO: renamed from: p0 */
    int m25827p0() {
        return f23002Z.getSharedPreferences("savedSettings", 0).getInt("trianglescale", 12);
    }

    /* JADX INFO: renamed from: q0 */
    int m25828q0() {
        return f23002Z.getSharedPreferences("savedSettings", 0).getInt("VehicleStyle", 1);
    }

    /* JADX INFO: renamed from: r0 */
    int m25829r0() {
        return f23002Z.getSharedPreferences("savedSettings", 0).getInt("vehiclesdistance", 800);
    }

    /* JADX INFO: renamed from: s0 */
    int m25830s0() {
        return f23002Z.getSharedPreferences("savedSettings", 0).getInt("vehiclessize", 50);
    }

    /* JADX INFO: renamed from: t0 */
    int m25831t0() {
        return f23002Z.getSharedPreferences("savedSettings", 0).getInt("WeaponStyle", 1);
    }

    /* JADX INFO: renamed from: u0 */
    public int m25832u0() {
        WindowManager windowManager = (WindowManager) getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        int identifier = getApplicationContext().getResources().getIdentifier("config_showNavigationBar", "bool", "android");
        int i6 = 0;
        if (identifier > 0 && getApplicationContext().getResources().getBoolean(identifier)) {
            DisplayMetrics displayMetrics2 = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics2);
            int i7 = displayMetrics2.widthPixels;
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics2);
            int i8 = displayMetrics2.widthPixels;
            if (i8 > i7) {
                i6 = i8 - i7;
            }
        }
        return displayMetrics.widthPixels + i6 + m25825n0();
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$b4 */
    class C3228b4 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23102a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23103b;

        C3228b4(TextView textView, SharedPreferences.Editor editor) {
            this.f23102a = textView;
            this.f23103b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(14, seekBar.getProgress());
            this.f23102a.setText(String.valueOf(seekBar.getProgress()) + "m");
            this.f23103b.putInt("gyro_aimdistance_scope", seekBar.getProgress()).apply();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$c4 */
    class C3235c4 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23129a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23130b;

        C3235c4(TextView textView, SharedPreferences.Editor editor) {
            this.f23129a = textView;
            this.f23130b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(15, seekBar.getProgress());
            this.f23129a.setText(String.valueOf(seekBar.getProgress()) + "m");
            this.f23130b.putInt("gyro_aimbot_aimdistance_withoutscope", seekBar.getProgress()).apply();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$d0 */
    class C3238d0 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SeekBar f23138a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ TextView f23139b;

        /* JADX INFO: renamed from: com.ninjakernel.view.ESP$d0$a */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ESPView.scaleimages(ESP.this.m25822k0() / 5, ESP.this.m25811e0() / 2, ESP.this.m25830s0() / 2, ESP.this.getApplicationContext());
            }
        }

        C3238d0(SeekBar seekBar, TextView textView) {
            this.f23138a = seekBar;
            this.f23139b = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            int progress = this.f23138a.getProgress();
            ESP.this.m25801Y0(progress);
            ESPView.ChangeScale(progress / 5);
            this.f23139b.setText(String.valueOf(progress));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            new Thread(new a()).start();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$d4 */
    class C3242d4 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23155a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23156b;

        C3242d4(TextView textView, SharedPreferences.Editor editor) {
            this.f23155a = textView;
            this.f23156b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(44, seekBar.getProgress());
            this.f23155a.setText(String.valueOf(seekBar.getProgress()) + "m");
            this.f23156b.putInt("aimdistancelockShotgun", seekBar.getProgress()).apply();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$e0 */
    class C3245e0 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SeekBar f23166a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ TextView f23167b;

        C3245e0(SeekBar seekBar, TextView textView) {
            this.f23166a = seekBar;
            this.f23167b = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            int progress = this.f23166a.getProgress();
            ESP.this.m25799X0(progress);
            ESPView.ChangePosition(progress);
            this.f23167b.setText(String.valueOf(progress));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$f0 */
    class C3252f0 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23189a;

        C3252f0(TextView textView) {
            this.f23189a = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.this.m25809c1(i6);
            ESPView.f24005C0 = i6;
            ESP.AimbotConfig(24, i6);
            this.f23189a.setText(String.valueOf(i6));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$f5 */
    class C3257f5 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23208a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23209b;

        C3257f5(TextView textView, SharedPreferences.Editor editor) {
            this.f23208a = textView;
            this.f23209b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            this.f23208a.setText(String.valueOf(i6));
            this.f23209b.putInt("AimbotScopeCrossSize", i6).apply();
            ESP.this.RangeWithScope(i6);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$g2 */
    class C3261g2 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23246a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23247b;

        C3261g2(TextView textView, SharedPreferences.Editor editor) {
            this.f23246a = textView;
            this.f23247b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(26, seekBar.getProgress());
            this.f23246a.setText(String.valueOf(seekBar.getProgress()));
            this.f23247b.putInt("swipe_speed_without_scope", seekBar.getProgress()).apply();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$g3 */
    class C3262g3 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23249a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23250b;

        C3262g3(TextView textView, SharedPreferences.Editor editor) {
            this.f23249a = textView;
            this.f23250b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            this.f23249a.setText(String.valueOf(i6));
            this.f23250b.putInt("GyroAimbotScopeCrossSize", i6).apply();
            ESP.this.RangeWithScope(i6);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$h0 */
    class C3266h0 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23259a;

        C3266h0(TextView textView) {
            this.f23259a = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.this.m25807b1(i6);
            ESP.AimbotConfig(23, i6);
            this.f23259a.setText(String.valueOf(i6));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$h3 */
    class C3269h3 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23293a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23294b;

        C3269h3(TextView textView, SharedPreferences.Editor editor) {
            this.f23293a = textView;
            this.f23294b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            this.f23293a.setText(String.valueOf(i6));
            this.f23294b.putInt("GyroAimbotWithoutScopeCrossSize", i6).apply();
            ESP.this.RangeWithoutScope(i6);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$i0 */
    class C3273i0 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23303a;

        /* JADX INFO: renamed from: com.ninjakernel.view.ESP$i0$a */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ESPView.scaleimages(ESP.this.m25822k0() / 5, ESP.this.m25811e0() / 2, ESP.this.m25830s0() / 2, ESP.this.getApplicationContext());
            }
        }

        C3273i0(TextView textView) {
            this.f23303a = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.this.m25792T0(i6);
            this.f23303a.setText(String.valueOf(i6));
            ESPView.ChangeItemScale(ESP.this.m25811e0());
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            new Thread(new a()).start();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$i2 */
    class C3275i2 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23337a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23338b;

        C3275i2(TextView textView, SharedPreferences.Editor editor) {
            this.f23337a = textView;
            this.f23338b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(27, seekBar.getProgress());
            this.f23337a.setText(String.valueOf(seekBar.getProgress()));
            this.f23338b.putInt("swipe_speed_with_scope", seekBar.getProgress()).apply();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$i3 */
    class C3276i3 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23340a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23341b;

        C3276i3(TextView textView, SharedPreferences.Editor editor) {
            this.f23340a = textView;
            this.f23341b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(45, seekBar.getProgress());
            this.f23340a.setText(String.valueOf(seekBar.getProgress()));
            this.f23341b.putInt("GyroAimbotShotgunCrossSize", seekBar.getProgress()).apply();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$j0 */
    class C3280j0 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23350a;

        C3280j0(TextView textView) {
            this.f23350a = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.this.m25790S0(i6);
            this.f23350a.setText(String.valueOf(i6));
            ESP.AimbotConfig(32, ESP.this.m25810d0());
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$j2 */
    class C3282j2 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23383a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23384b;

        C3282j2(TextView textView, SharedPreferences.Editor editor) {
            this.f23383a = textView;
            this.f23384b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(28, seekBar.getProgress());
            this.f23383a.setText(String.valueOf(seekBar.getProgress()));
            this.f23384b.putInt("swipe_speed_shotgun", seekBar.getProgress()).apply();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$k */
    class C3286k implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23392a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23393b;

        C3286k(TextView textView, SharedPreferences.Editor editor) {
            this.f23392a = textView;
            this.f23393b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(45, seekBar.getProgress());
            this.f23392a.setText(String.valueOf(seekBar.getProgress()));
            this.f23393b.putInt("AimbotShotgunCrossSize", seekBar.getProgress()).apply();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$k0 */
    class C3287k0 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23395a;

        /* JADX INFO: renamed from: com.ninjakernel.view.ESP$k0$a */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ESPView.scaleimages(ESP.this.m25822k0() / 5, ESP.this.m25811e0() / 2, ESP.this.m25830s0() / 2, ESP.this.getApplicationContext());
            }
        }

        C3287k0(TextView textView) {
            this.f23395a = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.this.m25817h1(i6);
            this.f23395a.setText(String.valueOf(i6));
            ESPView.f24009G0 = ESP.this.m25830s0();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            new Thread(new a()).start();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$k2 */
    class C3289k2 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23429a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23430b;

        C3289k2(TextView textView, SharedPreferences.Editor editor) {
            this.f23429a = textView;
            this.f23430b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(31, seekBar.getProgress());
            this.f23429a.setText(String.valueOf(seekBar.getProgress()));
            this.f23430b.putInt("size_shotgun", seekBar.getProgress()).apply();
            RelativeLayout relativeLayout = (RelativeLayout) ESP.f23001Y.findViewById(R.id.camreacontrollayout);
            int progress = seekBar.getProgress() * 2;
            int progress2 = seekBar.getProgress() * 2;
            ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
            layoutParams.width = progress;
            layoutParams.height = progress2;
            relativeLayout.setLayoutParams(layoutParams);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$l0 */
    class C3294l0 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23441a;

        C3294l0(TextView textView) {
            this.f23441a = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.this.m25815g1(i6);
            this.f23441a.setText(String.valueOf(i6));
            ESP.AimbotConfig(33, ESP.this.m25829r0());
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$l2 */
    class C3296l2 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23474a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23475b;

        C3296l2(TextView textView, SharedPreferences.Editor editor) {
            this.f23474a = textView;
            this.f23475b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(17, seekBar.getProgress());
            this.f23474a.setText(String.valueOf(seekBar.getProgress()));
            this.f23475b.putInt("_prediction", seekBar.getProgress()).apply();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$m0 */
    class C3301m0 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23485a;

        C3301m0(TextView textView) {
            this.f23485a = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.this.m25805a1(i6);
            this.f23485a.setText(String.valueOf(i6));
            ESPView.f24010H0 = ESP.this.m25824m0();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$m2 */
    class C3303m2 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23518a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23519b;

        C3303m2(TextView textView, SharedPreferences.Editor editor) {
            this.f23518a = textView;
            this.f23519b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(37, seekBar.getProgress());
            this.f23518a.setText(String.valueOf(seekBar.getProgress()));
            this.f23519b.putInt("_prediction_vehicle", seekBar.getProgress()).apply();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$m4 */
    class C3305m4 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23524a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23525b;

        C3305m4(TextView textView, SharedPreferences.Editor editor) {
            this.f23524a = textView;
            this.f23525b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(41, seekBar.getProgress());
            this.f23524a.setText(String.valueOf(seekBar.getProgress()) + "m");
            this.f23525b.putInt("bt_aimdistance_scope", seekBar.getProgress()).apply();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$n0 */
    class C3308n0 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23531a;

        C3308n0(TextView textView) {
            this.f23531a = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.this.m25803Z0(i6);
            this.f23531a.setText(String.valueOf(i6) + "m");
            ESP.AimbotConfig(34, ESP.this.m25823l0());
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$n2 */
    class C3310n2 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23536a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23537b;

        C3310n2(TextView textView, SharedPreferences.Editor editor) {
            this.f23536a = textView;
            this.f23537b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(12, seekBar.getProgress());
            this.f23536a.setText(String.valueOf(seekBar.getProgress()));
            this.f23537b.putInt("aimbot_recoil_compensation", seekBar.getProgress()).apply();
            if (ESP.f23011i0 != 0) {
                this.f23537b.putInt("RC" + ESP.f23011i0, seekBar.getProgress()).apply();
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$n4 */
    class C3312n4 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23542a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23543b;

        C3312n4(TextView textView, SharedPreferences.Editor editor) {
            this.f23542a = textView;
            this.f23543b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(42, seekBar.getProgress());
            this.f23542a.setText(String.valueOf(seekBar.getProgress()) + "m");
            this.f23543b.putInt("bt_aimdistance_withoutscope_", seekBar.getProgress()).apply();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$o0 */
    class C3315o0 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23549a;

        C3315o0(TextView textView) {
            this.f23549a = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.this.m25798W0(i6);
            this.f23549a.setText(String.valueOf(i6) + "m");
            ESP.AimbotConfig(38, ESP.this.m25816h0());
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$o2 */
    class C3317o2 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23582a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23583b;

        C3317o2(TextView textView, SharedPreferences.Editor editor) {
            this.f23582a = textView;
            this.f23583b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(18, seekBar.getProgress());
            this.f23582a.setText(String.valueOf(seekBar.getProgress()));
            this.f23583b.putInt("aimbot_prone_recoil_compensation", seekBar.getProgress()).apply();
            if (ESP.f23011i0 != 0) {
                this.f23583b.putInt("LRC" + ESP.f23011i0, seekBar.getProgress()).apply();
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$o4 */
    class C3319o4 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23588a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23589b;

        C3319o4(TextView textView, SharedPreferences.Editor editor) {
            this.f23588a = textView;
            this.f23589b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(43, seekBar.getProgress());
            this.f23588a.setText(String.valueOf(seekBar.getProgress()) + "%");
            this.f23589b.putInt("bt_bullethitrate_", seekBar.getProgress()).apply();
            this.f23589b.putInt(ESP.f23010h0 + "_HitRate", seekBar.getProgress()).apply();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$p0 */
    class C3322p0 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23595a;

        C3322p0(TextView textView) {
            this.f23595a = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.this.m25794U0(i6);
            this.f23595a.setText(String.valueOf(i6));
            ESPView.f24011I0 = ESP.this.m25812f0();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$q0 */
    class C3329q0 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23652a;

        C3329q0(TextView textView) {
            this.f23652a = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.this.m25775K0(i6);
            this.f23652a.setText(String.valueOf(i6));
            ESPView.f24012J0 = ESP.this.m25783P();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$q2 */
    class C3331q2 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23685a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23686b;

        C3331q2(TextView textView, SharedPreferences.Editor editor) {
            this.f23685a = textView;
            this.f23686b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(14, seekBar.getProgress());
            this.f23685a.setText(String.valueOf(seekBar.getProgress()) + "m");
            this.f23686b.putInt("aimdistance_scope", seekBar.getProgress()).apply();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$q4 */
    class C3333q4 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23690a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23691b;

        C3333q4(TextView textView, SharedPreferences.Editor editor) {
            this.f23690a = textView;
            this.f23691b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(46, seekBar.getProgress());
            this.f23690a.setText(String.valueOf(seekBar.getProgress()));
            this.f23691b.putInt("bt_enemyprediction", seekBar.getProgress()).apply();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$q5 */
    class C3334q5 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23693a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23694b;

        C3334q5(TextView textView, SharedPreferences.Editor editor) {
            this.f23693a = textView;
            this.f23694b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            this.f23693a.setText(String.valueOf(i6));
            this.f23694b.putInt("AimbotWithoutScopeCrossSize", i6).apply();
            ESP.this.RangeWithoutScope(i6);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$r2 */
    class C3338r2 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23731a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23732b;

        C3338r2(TextView textView, SharedPreferences.Editor editor) {
            this.f23731a = textView;
            this.f23732b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(15, seekBar.getProgress());
            this.f23731a.setText(String.valueOf(seekBar.getProgress()) + "m");
            this.f23732b.putInt("aimbot_aimdistance_withoutscope", seekBar.getProgress()).apply();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$r4 */
    class C3340r4 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23737a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23738b;

        C3340r4(TextView textView, SharedPreferences.Editor editor) {
            this.f23737a = textView;
            this.f23738b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(47, seekBar.getProgress());
            this.f23737a.setText(String.valueOf(seekBar.getProgress()));
            this.f23738b.putInt("bt_vehicleprediction", seekBar.getProgress()).apply();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$s0 */
    class C3343s0 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23743a;

        C3343s0(TextView textView) {
            this.f23743a = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(35, seekBar.getProgress() - 75);
            ESP.f23004b0.putInt("Radar_X", seekBar.getProgress()).apply();
            TextView textView = this.f23743a;
            SharedPreferences sharedPreferences = ESP.f23003a0;
            textView.setText(String.valueOf(sharedPreferences.getInt("Radar_X", sharedPreferences.getInt("width", ESP.this.m25818i0()) - 300)));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$s3 */
    class C3346s3 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23779a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23780b;

        C3346s3(TextView textView, SharedPreferences.Editor editor) {
            this.f23779a = textView;
            this.f23780b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(26, seekBar.getProgress());
            this.f23779a.setText(String.valueOf(seekBar.getProgress()));
            this.f23780b.putInt("gyro_swipe_speed_without_scope", seekBar.getProgress()).apply();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$t0 */
    class C3349t0 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23793a;

        C3349t0(TextView textView) {
            this.f23793a = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(36, seekBar.getProgress() - 75);
            ESP.f23004b0.putInt("Radar_Y", seekBar.getProgress()).apply();
            TextView textView = this.f23793a;
            SharedPreferences sharedPreferences = ESP.f23003a0;
            textView.setText(String.valueOf(sharedPreferences.getInt("Radar_Y", sharedPreferences.getInt("height", ESP.this.m25818i0()) - 300)));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$t2 */
    class C3351t2 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23826a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23827b;

        C3351t2(TextView textView, SharedPreferences.Editor editor) {
            this.f23826a = textView;
            this.f23827b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(44, seekBar.getProgress());
            this.f23826a.setText(String.valueOf(seekBar.getProgress()) + "m");
            this.f23827b.putInt("aimdistancelockShotgun", seekBar.getProgress()).apply();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$t3 */
    class C3352t3 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23829a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23830b;

        C3352t3(TextView textView, SharedPreferences.Editor editor) {
            this.f23829a = textView;
            this.f23830b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(27, seekBar.getProgress());
            this.f23829a.setText(String.valueOf(seekBar.getProgress()));
            this.f23830b.putInt("gyro_swipe_speed_with_scope", seekBar.getProgress()).apply();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$u0 */
    class C3355u0 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23840a;

        C3355u0(TextView textView) {
            this.f23840a = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.this.m25773J0(i6);
            ESP.AimbotConfig(25, i6);
            this.f23840a.setText(String.valueOf(i6) + "m");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$u3 */
    class C3358u3 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23877a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23878b;

        C3358u3(TextView textView, SharedPreferences.Editor editor) {
            this.f23877a = textView;
            this.f23878b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(28, seekBar.getProgress());
            this.f23877a.setText(String.valueOf(seekBar.getProgress()));
            this.f23878b.putInt("gyro_swipe_speed_shotgun", seekBar.getProgress()).apply();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$v0 */
    class C3361v0 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23890a;

        C3361v0(TextView textView) {
            this.f23890a = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.this.m25796V0(i6);
            this.f23890a.setText(String.valueOf(i6));
            ESP.f22997U.setAlpha(seekBar.getProgress() / 10.0f);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$v3 */
    class C3364v3 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23925a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23926b;

        C3364v3(TextView textView, SharedPreferences.Editor editor) {
            this.f23925a = textView;
            this.f23926b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(17, seekBar.getProgress());
            this.f23925a.setText(String.valueOf(seekBar.getProgress()));
            this.f23926b.putInt("gyro_prediction", seekBar.getProgress()).apply();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$w0 */
    class C3367w0 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23932a;

        C3367w0(TextView textView) {
            this.f23932a = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.this.m25786Q0(i6);
            this.f23932a.setText(String.valueOf(i6));
            ESP.f23000X.setAlpha(seekBar.getProgress() / 10.0f);
            ESP.this.f23019F[0].setAlpha(seekBar.getProgress() / 10.0f);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$w3 */
    class C3370w3 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23938a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23939b;

        C3370w3(TextView textView, SharedPreferences.Editor editor) {
            this.f23938a = textView;
            this.f23939b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(37, seekBar.getProgress());
            this.f23938a.setText(String.valueOf(seekBar.getProgress()));
            this.f23939b.putInt("gyro_prediction_vehicle", seekBar.getProgress()).apply();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$x3 */
    class C3376x3 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23958a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23959b;

        C3376x3(TextView textView, SharedPreferences.Editor editor) {
            this.f23958a = textView;
            this.f23959b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(12, seekBar.getProgress());
            this.f23958a.setText(String.valueOf(seekBar.getProgress()));
            this.f23959b.putInt("gyro_aimbot_recoil_compensation", seekBar.getProgress()).apply();
            if (ESP.f23011i0 != 0) {
                this.f23959b.putInt("GRC" + ESP.f23011i0, seekBar.getProgress()).apply();
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$y3 */
    class C3382y3 implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f23969a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SharedPreferences.Editor f23970b;

        C3382y3(TextView textView, SharedPreferences.Editor editor) {
            this.f23969a = textView;
            this.f23970b = editor;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
            ESP.AimbotConfig(18, seekBar.getProgress());
            this.f23969a.setText(String.valueOf(seekBar.getProgress()));
            this.f23970b.putInt("gyro_aimbot_prone_recoil_compensation", seekBar.getProgress()).apply();
            if (ESP.f23011i0 != 0) {
                this.f23970b.putInt("GLRC" + ESP.f23011i0, seekBar.getProgress()).apply();
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.ninjakernel.view.ESP$e1 */
    class C3246e1 implements NavigationTabBar.InterfaceC1019n {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ LinearLayout f23169a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ LinearLayout f23170b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ LinearLayout f23171c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ LinearLayout f23172d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ LinearLayout f23173e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ LinearLayout f23174f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ TextView f23175g;

        C3246e1(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, TextView textView) {
            this.f23169a = linearLayout;
            this.f23170b = linearLayout2;
            this.f23171c = linearLayout3;
            this.f23172d = linearLayout4;
            this.f23173e = linearLayout5;
            this.f23174f = linearLayout6;
            this.f23175g = textView;
        }

        @Override // com.gigamole.navigationtabbar.ntb.NavigationTabBar.InterfaceC1019n
        /* JADX INFO: renamed from: b */
        public void mo6991b(NavigationTabBar.C1018m c1018m, int i6) {
            String strM6979s = c1018m.m6979s();
            if (strM6979s.equals("Player")) {
                this.f23169a.setVisibility(0);
                this.f23170b.setVisibility(8);
                this.f23171c.setVisibility(8);
                this.f23172d.setVisibility(8);
                this.f23173e.setVisibility(8);
                this.f23174f.setVisibility(8);
                this.f23175g.setText(ESP.this.getString(R.string.player));
                return;
            }
            if (strM6979s.equals("Items")) {
                this.f23169a.setVisibility(8);
                this.f23170b.setVisibility(0);
                this.f23171c.setVisibility(8);
                this.f23172d.setVisibility(8);
                this.f23173e.setVisibility(8);
                this.f23174f.setVisibility(0);
                this.f23175g.setText(ESP.this.getString(R.string.items));
                return;
            }
            if (strM6979s.equals("Aimbot")) {
                this.f23169a.setVisibility(8);
                this.f23170b.setVisibility(8);
                this.f23171c.setVisibility(0);
                this.f23172d.setVisibility(8);
                this.f23173e.setVisibility(8);
                this.f23174f.setVisibility(8);
                this.f23175g.setText(ESP.this.getString(R.string.aimbot));
                return;
            }
            if (strM6979s.equals("BT")) {
                this.f23169a.setVisibility(8);
                this.f23170b.setVisibility(8);
                this.f23171c.setVisibility(8);
                this.f23172d.setVisibility(0);
                this.f23173e.setVisibility(8);
                this.f23174f.setVisibility(8);
                this.f23175g.setText(ESP.this.getString(R.string.bullet_track));
                return;
            }
            if (strM6979s.equals("Settings")) {
                this.f23169a.setVisibility(8);
                this.f23170b.setVisibility(8);
                this.f23171c.setVisibility(8);
                this.f23172d.setVisibility(8);
                this.f23173e.setVisibility(0);
                this.f23174f.setVisibility(8);
                this.f23175g.setText(ESP.this.getString(R.string.settings));
            }
        }

        @Override // com.gigamole.navigationtabbar.ntb.NavigationTabBar.InterfaceC1019n
        /* JADX INFO: renamed from: a */
        public void mo6990a(NavigationTabBar.C1018m c1018m, int i6) {
        }
    }
}
