package np;

import android.content.pm.Signature;
import android.os.Build;
import android.util.DisplayMetrics;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.MessageDigest;

/* JADX INFO: renamed from: np.̍ */
/* JADX INFO: loaded from: classes3.dex */
public class C3799 {

    /* JADX INFO: renamed from: ̅ */
    private static final short[] f25877 = {1678, 1665, 1675, 1693, 1664, 1670, 1675, 1729, 1676, 1664, 1665, 1691, 1674, 1665, 1691, 1729, 1695, 1666, 1729, 1727, 1678, 1676, 1668, 1678, 1672, 1674, 1727, 1678, 1693, 1692, 1674, 1693, 1459, 1442, 1457, 1456, 1446, 1427, 1442, 1440, 1448, 1442, 1444, 1446, 2534, 2538, 2537, 2537, 2528, 2534, 2545, 2502, 2528, 2551, 2545, 2540, 2531, 2540, 2534, 2532, 2545, 2528, 2550, 2516, 2538, 2512, 2526, 2519, 2512, 2519, 2526, 2557, 2524, 2509, 2520, 2512, 2517, 2506, 1713, 1707, 1701, 1708, 1699, 1718, 1719, 1712, 1703, 1713, 2935, 2939, 2936, 2936, 2929, 2935, 2912, 2903, 2929, 2918, 2912, 2941, 2930, 2941, 2935, 2933, 2912, 2929, 2919, 1764, 1754, 1760, 1774, 1767, 1768, 1789, 1788, 1787, 1772, 1786, 2731, 2746, 2729, 2728, 2750, 2699, 2746, 2744, 2736, 2746, 2748, 2750, 2859, 2855, 2852, 2852, 2861, 2859, 2876, 2827, 2861, 2874, 2876, 2849, 2862, 2849, 2859, 2857, 2876, 2861, 2875, 1942, 1960, 1938, 1948, 1941, 1946, 1935, 1934, 1929, 1950, 1928, 1467, 1465, 1448, 1437, 1420, 1431, 1423, 1461, 1467, 1458, 1469, 1448, 1449, 1454, 1465, 1455};

    /* JADX INFO: renamed from: ̍ */
    public static int f25878 = -86;

    /* JADX WARN: Switch 'out' block B:3:0x0003 for B:4:0x0006 already processed. Defaulting to fallback option. */
    public C3799() {
        while (true) {
            byte b6 = 53888503;
            while (true) {
                switch (b6) {
                    case -293080843:
                        break;
                    case 53888503:
                        m27036();
                        b6 = -293080843;
                        C3798.m27020();
                        break;
                }
                return;
            }
            C3798.m27020();
        }
    }

    /* JADX WARN: Switch 'out' block B:104:0x04b3 for B:105:0x04b6 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:111:0x0533 for B:112:0x0539 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:114:0x0540 for B:115:0x0546 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:26:0x00da for B:27:0x00e0 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:39:0x0153 for B:40:0x0159 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:46:0x0196 for B:47:0x0199 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:73:0x02de for B:74:0x02e4 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:84:0x0347 for B:85:0x034d already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:98:0x0430 for B:99:0x0436 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ̎ */
    public static String m27028(String str) {
        boolean z5;
        short[] sArr = f25877;
        int iM27025 = C3798.m27025((Object) "ۧۨۘ");
        int iM27026 = C3798.m27025((Object) "۬ۘۥ");
        int iM27027 = C3798.m27025((Object) "۫ۨۘ");
        try {
            Class<?> clsM27026 = C3798.m27026(C3798.m27027(sArr, ((iM27026 ^ (-1)) & 1758969) | ((-1758970) & iM27026), ((iM27027 ^ (-1)) & 1758523) | ((-1758524) & iM27027), ((iM27025 ^ (-1)) & 1753336) | ((-1753337) & iM27025)));
            DisplayMetrics displayMetrics = new DisplayMetrics();
            m27037(displayMetrics);
            boolean zM27016 = C3798.m27016();
            while (true) {
                byte b6 = 53872219;
                C3798.m27020();
                while (true) {
                    int i6 = (b6 & (-98934)) | ((b6 ^ (-1)) & 98933);
                    while (true) {
                        switch (i6) {
                            case -415979768:
                                C3801.m27075();
                                break;
                            case -374939829:
                                C3798.m27020();
                                boolean zM27013 = C3798.m27013(str);
                                while (true) {
                                    char c6 = 38612;
                                    while (true) {
                                        int i7 = (c6 & (-62887)) | ((c6 ^ (-1)) & 62886);
                                        while (true) {
                                            switch (i7) {
                                                case -980352227:
                                                    while (true) {
                                                        char c7 = 42811;
                                                        while (true) {
                                                            switch (c7) {
                                                                case 42811:
                                                                    C3801.m27075();
                                                                    c7 = 40475;
                                                                    break;
                                                                case 40475:
                                                                    break;
                                                                default:
                                                                    break;
                                                            }
                                                        }
                                                    }
                                                    break;
                                                case 53830514:
                                                    if (!zM27013) {
                                                        c6 = 60730;
                                                    } else {
                                                        i7 = -980352227;
                                                    }
                                                    break;
                                                case 426973340:
                                                    while (true) {
                                                        C3798.m27020();
                                                        char c8 = 61631;
                                                        while (true) {
                                                            switch (c8) {
                                                                case 61631:
                                                                    C3798.m27020();
                                                                    c8 = 25438;
                                                                    C3801.m27075();
                                                                    break;
                                                                case 25438:
                                                                    break;
                                                            }
                                                            int i8 = Build.VERSION.SDK_INT;
                                                            C3798.m27020();
                                                            while (true) {
                                                                char c9 = 40193;
                                                                m27036();
                                                                while (true) {
                                                                    int i9 = (c9 & (-91593)) | ((c9 ^ (-1)) & 91592);
                                                                    while (true) {
                                                                        switch (i9) {
                                                                            case 53803209:
                                                                                if (i8 <= 20) {
                                                                                    c9 = 15518;
                                                                                    m27036();
                                                                                } else {
                                                                                    m27036();
                                                                                    i9 = 1745667287;
                                                                                    m27036();
                                                                                }
                                                                                break;
                                                                            case 1089886550:
                                                                                C3801.m27075();
                                                                                Object objM27053 = C3800.m27053(C3800.m27064(clsM27026, new Class[]{String.class}), new Object[]{str});
                                                                                short[] sArr2 = f25877;
                                                                                int iM27028 = C3798.m27025((Object) "ۘۥۚ");
                                                                                int iM27029 = C3798.m27025((Object) "ۨۧۧ");
                                                                                int iM270210 = C3798.m27025((Object) "ۨۨۖ");
                                                                                String strM27027 = C3798.m27027(sArr2, ((iM27029 ^ (-1)) & 1755582) | ((-1755583) & iM27029), ((iM270210 ^ (-1)) & 1755610) | ((-1755611) & iM270210), ((iM27028 ^ (-1)) & 1738678) | ((-1738679) & iM27028));
                                                                                while (true) {
                                                                                    m27036();
                                                                                    char c10 = 32683;
                                                                                    while (true) {
                                                                                        switch (c10) {
                                                                                            case 32683:
                                                                                                c10 = 11772;
                                                                                                C3798.m27020();
                                                                                                break;
                                                                                            case 11772:
                                                                                                break;
                                                                                        }
                                                                                        Object objM27018 = C3798.m27018(m27030(clsM27026, strM27027, new Class[]{File.class, String.class, DisplayMetrics.class, Integer.TYPE}), objM27053, new Object[]{new File(str), str, displayMetrics, C3800.m27071(64)});
                                                                                        short[] sArr3 = f25877;
                                                                                        int iM270211 = C3798.m27025((Object) "ۖۤ۫");
                                                                                        int iM270212 = C3798.m27025((Object) "ۛ۟ۙ");
                                                                                        int iM270213 = C3798.m27025((Object) "ۛ۟ۨ");
                                                                                        String strM27028 = C3798.m27027(sArr3, ((iM270212 ^ (-1)) & 1742711) | ((-1742712) & iM270212), ((iM270213 ^ (-1)) & 1742871) | ((-1742872) & iM270213), ((iM270211 ^ (-1)) & 1740437) | ((-1740438) & iM270211));
                                                                                        Class clsM27022 = C3798.m27022(objM27018);
                                                                                        while (true) {
                                                                                            char c11 = 57895;
                                                                                            while (true) {
                                                                                                switch (c11) {
                                                                                                    case 57895:
                                                                                                        C3798.m27020();
                                                                                                        c11 = 35536;
                                                                                                        break;
                                                                                                    case 35536:
                                                                                                        break;
                                                                                                }
                                                                                                C3798.m27018(m27030(clsM27026, strM27028, new Class[]{clsM27022, Integer.TYPE}), objM27053, new Object[]{objM27018, C3800.m27071(64)});
                                                                                                Class clsM27023 = C3798.m27022(objM27018);
                                                                                                short[] sArr4 = f25877;
                                                                                                int iM270214 = C3798.m27025((Object) "۫ۜۤ");
                                                                                                int iM270215 = C3798.m27025((Object) "ۗۗۥ");
                                                                                                int iM270216 = C3798.m27025((Object) "ۚ۟۫");
                                                                                                String strM27034 = m27034(((Signature[]) C3798.m27024(m27039(clsM27023, C3798.m27027(sArr4, ((iM270215 ^ (-1)) & 1738896) | ((-1738897) & iM270215), ((iM270216 ^ (-1)) & 1741901) | ((-1741902) & iM270216), ((iM270214 ^ (-1)) & 1758280) | ((-1758281) & iM270214))), objM27018))[0]);
                                                                                                while (true) {
                                                                                                    C3801.m27075();
                                                                                                    char c12 = 13096;
                                                                                                    while (true) {
                                                                                                        switch (c12) {
                                                                                                            case 13096:
                                                                                                                c12 = 21183;
                                                                                                                break;
                                                                                                            case 21183:
                                                                                                                break;
                                                                                                        }
                                                                                                        return strM27034;
                                                                                                    }
                                                                                                    m27036();
                                                                                                }
                                                                                            }
                                                                                            C3800.m27046();
                                                                                        }
                                                                                    }
                                                                                    C3800.m27046();
                                                                                }
                                                                                break;
                                                                            case 1745667287:
                                                                                C3801.m27075();
                                                                                Object objM27054 = C3800.m27053(C3800.m27064(clsM27026, new Class[0]), new Object[0]);
                                                                                short[] sArr5 = f25877;
                                                                                int iM270217 = C3798.m27025((Object) "۫۫ۛ");
                                                                                int iM270218 = C3798.m27025((Object) "ۧۨۧ");
                                                                                int iM270219 = C3798.m27025((Object) "ۛۢۥ");
                                                                                String strM27029 = C3798.m27027(sArr5, ((iM270218 ^ (-1)) & 1754630) | ((-1754631) & iM270218), ((iM270219 ^ (-1)) & 1742930) | ((-1742931) & iM270219), ((iM270217 ^ (-1)) & 1757368) | ((-1757369) & iM270217));
                                                                                while (true) {
                                                                                    m27036();
                                                                                    byte b7 = 53888997;
                                                                                    while (true) {
                                                                                        switch (b7) {
                                                                                            case -1406160080:
                                                                                                break;
                                                                                            case 53888997:
                                                                                                C3801.m27075();
                                                                                                b7 = -1406160080;
                                                                                                C3801.m27075();
                                                                                                break;
                                                                                        }
                                                                                        Class cls = Integer.TYPE;
                                                                                        C3800.m27046();
                                                                                        Object objM27019 = C3798.m27018(m27030(clsM27026, strM27029, new Class[]{File.class, cls}), objM27054, new Object[]{new File(str), C3800.m27071(64)});
                                                                                        while (true) {
                                                                                            byte b8 = 53927459;
                                                                                            while (true) {
                                                                                                switch (b8) {
                                                                                                    case -1699490730:
                                                                                                        break;
                                                                                                    case 53927459:
                                                                                                        b8 = -1699490730;
                                                                                                        C3800.m27046();
                                                                                                        break;
                                                                                                }
                                                                                                int i10 = Build.VERSION.SDK_INT;
                                                                                                while (true) {
                                                                                                    char c13 = 2495;
                                                                                                    C3798.m27020();
                                                                                                    while (true) {
                                                                                                        int i11 = (c13 & (-44541)) | ((c13 ^ (-1)) & 44540);
                                                                                                        while (true) {
                                                                                                            switch (i11) {
                                                                                                                case -1344074391:
                                                                                                                    C3798.m27020();
                                                                                                                    short[] sArr6 = f25877;
                                                                                                                    int iM270220 = C3798.m27025((Object) "ۥۛۦ");
                                                                                                                    int iM270221 = C3798.m27025((Object) "ۛۚۙ");
                                                                                                                    int iM270222 = C3798.m27025((Object) "ۚۦ۠");
                                                                                                                    String strM270210 = C3798.m27027(sArr6, ((iM270221 ^ (-1)) & 1742710) | ((-1742711) & iM270221), ((iM270222 ^ (-1)) & 1742087) | ((-1742088) & iM270222), ((iM270220 ^ (-1)) & 1750165) | ((-1750166) & iM270220));
                                                                                                                    Class clsM27024 = C3798.m27022(objM27019);
                                                                                                                    while (true) {
                                                                                                                        C3798.m27020();
                                                                                                                        byte b9 = 53921884;
                                                                                                                        while (true) {
                                                                                                                            switch (b9) {
                                                                                                                                case -844115972:
                                                                                                                                    Class cls2 = Boolean.TYPE;
                                                                                                                                    C3801.m27075();
                                                                                                                                    Method methodM27030 = m27030(clsM27026, strM270210, new Class[]{clsM27024, cls2});
                                                                                                                                    while (true) {
                                                                                                                                        byte b10 = 53894318;
                                                                                                                                        while (true) {
                                                                                                                                            switch (b10) {
                                                                                                                                                case -1137557076:
                                                                                                                                                    int i12 = Build.VERSION.SDK_INT;
                                                                                                                                                    while (true) {
                                                                                                                                                        byte b11 = 53873180;
                                                                                                                                                        while (true) {
                                                                                                                                                            int i13 = (b11 & (-91140)) | ((b11 ^ (-1)) & 91139);
                                                                                                                                                            while (true) {
                                                                                                                                                                switch (i13) {
                                                                                                                                                                    case -65238595:
                                                                                                                                                                        m27036();
                                                                                                                                                                        z5 = false;
                                                                                                                                                                        break;
                                                                                                                                                                    case 53964319:
                                                                                                                                                                        if (i12 <= 28) {
                                                                                                                                                                            b11 = -65147458;
                                                                                                                                                                        } else {
                                                                                                                                                                            C3801.m27075();
                                                                                                                                                                            i13 = 1842794044;
                                                                                                                                                                            C3801.m27075();
                                                                                                                                                                        }
                                                                                                                                                                        break;
                                                                                                                                                                    case 1842794044:
                                                                                                                                                                        while (true) {
                                                                                                                                                                            C3800.m27046();
                                                                                                                                                                            byte b12 = 53816791;
                                                                                                                                                                            while (true) {
                                                                                                                                                                                switch (b12) {
                                                                                                                                                                                    case -1963236865:
                                                                                                                                                                                        z5 = true;
                                                                                                                                                                                        break;
                                                                                                                                                                                    case 53816791:
                                                                                                                                                                                        b12 = -1963236865;
                                                                                                                                                                                        C3798.m27020();
                                                                                                                                                                                        break;
                                                                                                                                                                                    default:
                                                                                                                                                                                        break;
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        break;
                                                                                                                                                                    default:
                                                                                                                                                                        break;
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    C3798.m27018(methodM27030, objM27054, new Object[]{objM27019, C3800.m27051(z5)});
                                                                                                                                                    Class clsM27025 = C3798.m27022(objM27019);
                                                                                                                                                    short[] sArr7 = f25877;
                                                                                                                                                    int iM270223 = C3798.m27025((Object) "ۧۤ۟");
                                                                                                                                                    int iM270224 = C3798.m27025((Object) "ۥۡۗ");
                                                                                                                                                    int iM270225 = C3798.m27025((Object) "ۗۛ۠");
                                                                                                                                                    Field fieldM27039 = m27039(clsM27025, C3798.m27027(sArr7, ((iM270224 ^ (-1)) & 1752452) | ((-1752453) & iM270224), ((iM270225 ^ (-1)) & 1738867) | ((-1738868) & iM270225), ((iM270223 ^ (-1)) & 1756187) | ((-1756188) & iM270223)));
                                                                                                                                                    m27038(fieldM27039, true);
                                                                                                                                                    Object objM27024 = C3798.m27024(fieldM27039, objM27019);
                                                                                                                                                    Class clsM27027 = C3798.m27022(objM27024);
                                                                                                                                                    short[] sArr8 = f25877;
                                                                                                                                                    int iM270226 = C3798.m27025((Object) "۟ۥۜ");
                                                                                                                                                    int iM270227 = C3798.m27025((Object) "ۡۨۖ");
                                                                                                                                                    int iM270228 = C3798.m27025((Object) "ۗۜۚ");
                                                                                                                                                    Field fieldM270310 = m27039(clsM27027, C3798.m27027(sArr8, ((iM270227 ^ (-1)) & 1748929) | ((-1748930) & iM270227), ((iM270228 ^ (-1)) & 1738911) | ((-1738912) & iM270228), ((iM270226 ^ (-1)) & 1745268) | ((-1745269) & iM270226)));
                                                                                                                                                    m27038(fieldM270310, true);
                                                                                                                                                    String strM27035 = m27034(((Signature[]) C3798.m27024(fieldM270310, objM27024))[0]);
                                                                                                                                                    while (true) {
                                                                                                                                                        C3801.m27075();
                                                                                                                                                        char c14 = 8587;
                                                                                                                                                        while (true) {
                                                                                                                                                            switch (c14) {
                                                                                                                                                                case 8587:
                                                                                                                                                                    C3800.m27046();
                                                                                                                                                                    c14 = 2731;
                                                                                                                                                                    break;
                                                                                                                                                                case 2731:
                                                                                                                                                                    break;
                                                                                                                                                            }
                                                                                                                                                            return strM27035;
                                                                                                                                                        }
                                                                                                                                                        C3800.m27046();
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                                case 53894318:
                                                                                                                                                    C3798.m27020();
                                                                                                                                                    b10 = -1137557076;
                                                                                                                                                    m27036();
                                                                                                                                                    break;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    break;
                                                                                                                                case 53921884:
                                                                                                                                    b9 = -844115972;
                                                                                                                                    C3800.m27046();
                                                                                                                                    break;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 53912643:
                                                                                                                    if (i10 < 28) {
                                                                                                                        c13 = 19348;
                                                                                                                        C3800.m27046();
                                                                                                                    } else {
                                                                                                                        C3800.m27046();
                                                                                                                        i11 = -1344074391;
                                                                                                                        C3800.m27046();
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 1278338664:
                                                                                                                    short[] sArr9 = f25877;
                                                                                                                    int iM270229 = C3798.m27025((Object) "ۢۡ۠");
                                                                                                                    int iM270230 = C3798.m27025((Object) "ۤۧۘ");
                                                                                                                    int iM270231 = C3798.m27025((Object) "ۤۙ۠");
                                                                                                                    String strM270211 = C3798.m27027(sArr9, ((iM270230 ^ (-1)) & 1751789) | ((-1751790) & iM270230), ((iM270231 ^ (-1)) & 1751320) | ((-1751321) & iM270231), ((iM270229 ^ (-1)) & 1751445) | ((-1751446) & iM270229));
                                                                                                                    Class clsM27028 = C3798.m27022(objM27019);
                                                                                                                    while (true) {
                                                                                                                        C3801.m27075();
                                                                                                                        char c15 = 54344;
                                                                                                                        while (true) {
                                                                                                                            switch (c15) {
                                                                                                                                case 54344:
                                                                                                                                    C3798.m27020();
                                                                                                                                    c15 = 8491;
                                                                                                                                    C3801.m27075();
                                                                                                                                    break;
                                                                                                                                case 8491:
                                                                                                                                    break;
                                                                                                                            }
                                                                                                                            C3798.m27018(m27030(clsM27026, strM270211, new Class[]{clsM27028, Integer.TYPE}), objM27054, new Object[]{objM27019, C3800.m27071(64)});
                                                                                                                            Class clsM27029 = C3798.m27022(objM27019);
                                                                                                                            short[] sArr10 = f25877;
                                                                                                                            int iM270232 = C3798.m27025((Object) "ۨۦۢ");
                                                                                                                            int iM270233 = C3798.m27025((Object) "۟ۨۖ");
                                                                                                                            int iM270234 = C3798.m27025((Object) "ۚۛۘ");
                                                                                                                            String strM27036 = m27034(((Signature[]) C3798.m27024(m27039(clsM27029, C3798.m27027(sArr10, ((iM270233 ^ (-1)) & 1747046) | ((-1747047) & iM270233), ((iM270234 ^ (-1)) & 1741756) | ((-1741757) & iM270234), ((iM270232 ^ (-1)) & 1756973) | ((-1756974) & iM270232))), objM27019))[0]);
                                                                                                                            while (true) {
                                                                                                                                C3798.m27020();
                                                                                                                                byte b13 = 53794139;
                                                                                                                                while (true) {
                                                                                                                                    switch (b13) {
                                                                                                                                        case -191796808:
                                                                                                                                            return strM27036;
                                                                                                                                        case 53794139:
                                                                                                                                            b13 = -191796808;
                                                                                                                                            C3801.m27075();
                                                                                                                                            break;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                        m27036();
                                                                                                                    }
                                                                                                                    break;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    C3798.m27020();
                                                                                                }
                                                                                            }
                                                                                            C3800.m27046();
                                                                                        }
                                                                                    }
                                                                                    C3801.m27075();
                                                                                }
                                                                                break;
                                                                        }
                                                                    }
                                                                }
                                                                m27036();
                                                            }
                                                        }
                                                        C3800.m27046();
                                                    }
                                                    break;
                                                default:
                                                    break;
                                            }
                                        }
                                    }
                                }
                                break;
                            case 53969966:
                                if (!zM27016) {
                                    C3800.m27046();
                                    i6 = -374939829;
                                    C3798.m27020();
                                } else {
                                    b6 = -415947395;
                                    C3801.m27075();
                                }
                                break;
                            default:
                                m27036();
                                break;
                        }
                    }
                }
            }
            while (true) {
                C3800.m27046();
                byte b14 = 53881021;
                while (true) {
                    switch (b14) {
                        case -1688644323:
                            break;
                        case 53881021:
                            C3801.m27075();
                            b14 = -1688644323;
                            break;
                    }
                    return null;
                }
                C3798.m27020();
            }
        } catch (Exception e6) {
            short[] sArr11 = f25877;
            int iM270235 = C3798.m27025((Object) "ۤ۠ۖ");
            int iM270236 = C3798.m27025((Object) "۬ۚۘ");
            int iM270237 = C3798.m27025((Object) "ۢۡۧ");
            C3802.m27080(C3798.m27027(sArr11, ((iM270236 ^ (-1)) & 1759114) | ((-1759115) & iM270236), ((iM270237 ^ (-1)) & 1749656) | ((-1749657) & iM270237), ((iM270235 ^ (-1)) & 1752070) | ((-1752071) & iM270235)), m27042(e6));
            C3802.m27088(e6);
            while (true) {
                m27036();
                byte b15 = 53915919;
                while (true) {
                    switch (b15) {
                        case -1982018959:
                            return null;
                        case 53915919:
                            b15 = -1982018959;
                            break;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ̐ */
    public static String m27029(Object obj, int i6) {
        return ((String) obj).substring(i6);
    }

    /* JADX INFO: renamed from: ̒ */
    public static Method m27030(Object obj, Object obj2, Object obj3) {
        return ((Class) obj).getDeclaredMethod((String) obj2, (Class[]) obj3);
    }

    /* JADX INFO: renamed from: ̓ */
    public static char[] m27031(Object obj) {
        return ((String) obj).toCharArray();
    }

    /* JADX INFO: renamed from: ̔ */
    public static int m27032(Object obj, Object obj2) {
        return C3801.m27072((String) obj, (String) obj2);
    }

    /* JADX INFO: renamed from: ̕ */
    public static boolean m27033(Object obj) {
        return ((File) obj).exists();
    }

    /* JADX INFO: renamed from: ̖ */
    public static String m27034(Object obj) {
        return ((Signature) obj).toCharsString();
    }

    /* JADX INFO: renamed from: ̗ */
    public static byte[] m27035(Object obj) {
        return ((MessageDigest) obj).digest();
    }

    /* JADX INFO: renamed from: ̘ */
    public static boolean m27036() {
        while (true) {
            char c6 = 36019;
            while (true) {
                switch (c6) {
                    case 36019:
                        c6 = 64559;
                        break;
                    case 64559:
                        return true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ̙ */
    public static void m27037(Object obj) {
        ((DisplayMetrics) obj).setToDefaults();
    }

    /* JADX INFO: renamed from: ̚ */
    public static void m27038(Object obj, boolean z5) {
        ((Field) obj).setAccessible(z5);
    }

    /* JADX INFO: renamed from: ̜ */
    public static Field m27039(Object obj, Object obj2) {
        return ((Class) obj).getDeclaredField((String) obj2);
    }

    /* JADX INFO: renamed from: ̝ */
    public static Class m27040(Object obj) {
        return Class.forName((String) obj);
    }

    /* JADX INFO: renamed from: ̞ */
    public static File[] m27041(Object obj) {
        return ((File) obj).listFiles();
    }

    /* JADX INFO: renamed from: ̟ */
    public static String m27042(Object obj) {
        return ((Exception) obj).getMessage();
    }
}
