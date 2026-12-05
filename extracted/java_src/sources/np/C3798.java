package np;

import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: np.̅ */
/* JADX INFO: loaded from: classes3.dex */
public class C3798 {

    /* JADX INFO: renamed from: ̅ */
    private static final short[] f25875 = {1365, 1360, 1371, 1733, 1728, 1739, 1754, 1736, 1735, 1741, 1729, 1734, 1734, 1730, 2227, 2230, 2237, 2238, 2221, 2226, 1044, 1041, 1050, 1045, 1036, 1040, 1047, 1047, 1043, 2267, 2270, 2261, 2276, 2242, 2261, 1044, 1048, 1050, 1113, 1028, 1024, 1054, 1041, 1027, 1113, 1028, 1046, 1049, 1043, 1055, 1048, 1048, 1052, 1069, 1086, 1057, 3164, 3182, 3169, 3179, 3143, 3168, 3168, 3172, 761, 758, 739, 766, 737, 754, 767, 760, 760, 764, 697, 729, 758, 739, 766, 737, 754, 735, 760, 760, 764, 2037, 2041, 2043, 1976, 2036, 2019, 2033, 1976, 2032, 2019, 2037, 2045, 1976, 2032, 2019, 2037, 2045, 633, 2695, 2810, 2752, 2766, 2759, 2764, 2779, 2809, 2779, 2758};

    /* JADX INFO: renamed from: ̍ */
    public static int f25876 = 44;

    /* JADX WARN: Switch 'out' block B:3:0x0003 for B:4:0x0009 already processed. Defaulting to fallback option. */
    public C3798() {
        while (true) {
            C3800.m27046();
            byte b6 = 1741136;
            while (true) {
                switch (b6) {
                    case -1060895736:
                        break;
                    case 1741136:
                        C3801.m27075();
                        b6 = -1060895736;
                        C3800.m27046();
                        break;
                }
                return;
            }
            C3800.m27046();
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:55:0x0269. Please report as an issue. */
    /* JADX WARN: Switch 'out' block B:42:0x022a for B:43:0x0230 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:46:0x0241 for B:47:0x0247 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:50:0x0255 for B:51:0x0258 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:64:0x0289 for B:65:0x028c already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:7:0x0156 for B:8:0x0159 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ̎ */
    public static boolean m27013(String str) {
        File fileM27062 = C3800.m27062(new File(str));
        short[] sArr = f25875;
        int iM27025 = m27025((Object) "ۨۙۖ");
        int iM27026 = m27025((Object) "ۘ۟۠");
        int iM27027 = m27025((Object) "ۢۘۗ");
        File file = new File(fileM27062, m27027(sArr, ((iM27026 ^ (-1)) & 1739961) | ((-1739962) & iM27026), ((iM27027 ^ (-1)) & 1749346) | ((-1749347) & iM27027), ((iM27025 ^ (-1)) & 1756476) | ((-1756477) & iM27025)));
        ArrayList arrayList = new ArrayList();
        short[] sArr2 = f25875;
        int iM27028 = m27025((Object) "ۘ۟ۧ");
        int iM27029 = m27025((Object) "ۘۚ۟");
        int iM270210 = m27025((Object) "ۘۛۛ");
        arrayList.add(m27027(sArr2, ((iM27029 ^ (-1)) & 1739806) | ((-1739807) & iM27029), ((iM270210 ^ (-1)) & 1739827) | ((-1739828) & iM270210), ((iM27028 ^ (-1)) & 1739369) | ((-1739370) & iM27028)));
        short[] sArr3 = f25875;
        int iM270211 = m27025((Object) "ۚۥۛ");
        int iM270212 = m27025((Object) "ۤۛۥ");
        int iM270213 = m27025((Object) "ۢۗۦ");
        arrayList.add(m27027(sArr3, ((iM270212 ^ (-1)) & 1751360) | ((-1751361) & iM270212), ((iM270213 ^ (-1)) & 1749335) | ((-1749336) & iM270213), ((iM270211 ^ (-1)) & 1743919) | ((-1743920) & iM270211)));
        short[] sArr4 = f25875;
        int iM270214 = m27025((Object) "ۤ۫ۡ");
        int iM270215 = m27025((Object) "ۙ۬ۧ");
        int iM270216 = m27025((Object) "۬ۛۚ");
        arrayList.add(m27027(sArr4, ((iM270215 ^ (-1)) & 1741312) | ((-1741313) & iM270215), ((iM270216 ^ (-1)) & 1759042) | ((-1759043) & iM270216), ((iM270214 ^ (-1)) & 1752898) | ((-1752899) & iM270214)));
        short[] sArr5 = f25875;
        int iM270217 = m27025((Object) "ۢۨ۠");
        int iM270218 = m27025((Object) "ۥۜۖ");
        int iM270219 = m27025((Object) "ۛۗۛ");
        arrayList.add(m27027(sArr5, ((iM270218 ^ (-1)) & 1752322) | ((-1752323) & iM270218), ((iM270219 ^ (-1)) & 1742585) | ((-1742586) & iM270219), ((iM270217 ^ (-1)) & 1752045) | ((-1752046) & iM270217)));
        boolean zM27033 = C3799.m27033(file);
        while (true) {
            char c6 = 5141;
            C3801.m27075();
            while (true) {
                int i6 = (c6 & (-3025)) | ((c6 ^ (-1)) & 3024);
                while (true) {
                    switch (i6) {
                        case -92567236:
                            C3799.m27036();
                            while (true) {
                                char c7 = 52968;
                                while (true) {
                                    switch (c7) {
                                        case 52968:
                                            C3799.m27036();
                                            c7 = 12956;
                                            break;
                                        case 12956:
                                            break;
                                    }
                                    return false;
                                }
                                C3801.m27075();
                            }
                            break;
                        case 1712069:
                            if (!zM27033) {
                                m27020();
                                i6 = -92567236;
                                m27020();
                            } else {
                                c6 = 53419;
                                m27020();
                            }
                            break;
                        case 1142283131:
                            C3799.m27036();
                            File[] fileArrM27041 = C3799.m27041(file);
                            int length = fileArrM27041.length;
                            int i7 = 0;
                            while (true) {
                                byte b6 = 1736884;
                                C3801.m27075();
                                while (true) {
                                    int i8 = (b6 & (-99051)) | ((b6 ^ (-1)) & 99050);
                                    while (true) {
                                        switch (i8) {
                                            case -887222198:
                                                C3799.m27036();
                                                while (true) {
                                                    byte b7 = 53052554;
                                                    while (true) {
                                                        switch (b7) {
                                                            case -1291440043:
                                                                break;
                                                            case 53052554:
                                                                m27020();
                                                                b7 = -1291440043;
                                                                C3799.m27036();
                                                                break;
                                                        }
                                                        return false;
                                                    }
                                                    m27020();
                                                }
                                                break;
                                            case 1770078:
                                                if (i7 < length) {
                                                    C3801.m27075();
                                                    i8 = 1957077579;
                                                    C3801.m27075();
                                                }
                                                break;
                                            case 1957077579:
                                                File file2 = fileArrM27041[i7];
                                                boolean zM27023 = m27023(file2);
                                                while (true) {
                                                    char c8 = 32979;
                                                    m27020();
                                                    while (true) {
                                                        int i9 = (c8 & (-8616)) | ((c8 ^ (-1)) & 8615);
                                                        while (true) {
                                                            switch (i9) {
                                                                case 1745268:
                                                                    if (!zM27023) {
                                                                        c8 = 57249;
                                                                    } else {
                                                                        C3801.m27075();
                                                                        i9 = 1112646597;
                                                                        C3800.m27046();
                                                                    }
                                                                    break;
                                                                case 1112646597:
                                                                    C3799.m27036();
                                                                    File[] fileArrM27042 = C3799.m27041(file2);
                                                                    int length2 = fileArrM27042.length;
                                                                    int i10 = 0;
                                                                    while (true) {
                                                                        byte b8 = 1736946;
                                                                        C3799.m27036();
                                                                        while (true) {
                                                                            int i11 = (b8 & (-42576)) | ((b8 ^ (-1)) & 42575);
                                                                            while (true) {
                                                                                switch (i11) {
                                                                                    case -153403002:
                                                                                        break;
                                                                                    case 1713853:
                                                                                        if (i10 >= length2) {
                                                                                            b8 = -153360439;
                                                                                            C3799.m27036();
                                                                                        } else {
                                                                                            m27020();
                                                                                            i11 = 1693478597;
                                                                                        }
                                                                                        break;
                                                                                    case 1693478597:
                                                                                        C3800.m27046();
                                                                                        File file3 = fileArrM27042[i10];
                                                                                        Iterator it = arrayList.iterator();
                                                                                        while (true) {
                                                                                            boolean zHasNext = it.hasNext();
                                                                                            while (true) {
                                                                                                char c9 = 33041;
                                                                                                C3801.m27075();
                                                                                                while (true) {
                                                                                                    int i12 = (c9 & (-33730)) | ((c9 ^ (-1)) & 33729);
                                                                                                    while (true) {
                                                                                                        switch (i12) {
                                                                                                            case 1704656:
                                                                                                                if (!zHasNext) {
                                                                                                                    c9 = 13514;
                                                                                                                    C3800.m27046();
                                                                                                                } else {
                                                                                                                    C3799.m27036();
                                                                                                                    i12 = 849062282;
                                                                                                                    m27020();
                                                                                                                }
                                                                                                                break;
                                                                                                            case 849062282:
                                                                                                                break;
                                                                                                            case 2064430859:
                                                                                                                int i13 = 1 - (0 - i10);
                                                                                                                while (true) {
                                                                                                                    C3799.m27036();
                                                                                                                    byte b9 = 52981248;
                                                                                                                    while (true) {
                                                                                                                        switch (b9) {
                                                                                                                            case -704630881:
                                                                                                                                break;
                                                                                                                            case 52981248:
                                                                                                                                C3801.m27075();
                                                                                                                                b9 = -704630881;
                                                                                                                                C3799.m27036();
                                                                                                                                break;
                                                                                                                            default:
                                                                                                                                m27020();
                                                                                                                                break;
                                                                                                                        }
                                                                                                                        i10 = i13;
                                                                                                                        break;
                                                                                                                    }
                                                                                                                }
                                                                                                            default:
                                                                                                                m27020();
                                                                                                                break;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            C3801.m27075();
                                                                                            boolean zM27085 = C3802.m27085(m27021(file3), (String) it.next());
                                                                                            while (true) {
                                                                                                byte b10 = 1737008;
                                                                                                while (true) {
                                                                                                    int i14 = (b10 & (-49584)) | ((b10 ^ (-1)) & 49583);
                                                                                                    while (true) {
                                                                                                        switch (i14) {
                                                                                                            case -12828572:
                                                                                                                break;
                                                                                                            case 1720479:
                                                                                                                if (!zM27085) {
                                                                                                                    b10 = -12811829;
                                                                                                                    C3801.m27075();
                                                                                                                } else {
                                                                                                                    C3800.m27046();
                                                                                                                    i14 = 4541859;
                                                                                                                }
                                                                                                                break;
                                                                                                            case 4541859:
                                                                                                                C3800.m27046();
                                                                                                                int i15 = new int[1][2];
                                                                                                                while (true) {
                                                                                                                    char c10 = 4521;
                                                                                                                    C3799.m27036();
                                                                                                                    while (true) {
                                                                                                                        int i16 = (c10 & (-21263)) | ((c10 ^ (-1)) & 21262);
                                                                                                                        while (true) {
                                                                                                                            switch (i16) {
                                                                                                                                case -600803705:
                                                                                                                                    m27020();
                                                                                                                                    while (true) {
                                                                                                                                        m27020();
                                                                                                                                        byte b11 = 53065678;
                                                                                                                                        while (true) {
                                                                                                                                            switch (b11) {
                                                                                                                                                case -1796562358:
                                                                                                                                                    break;
                                                                                                                                                case 53065678:
                                                                                                                                                    m27020();
                                                                                                                                                    b11 = -1796562358;
                                                                                                                                                    C3799.m27036();
                                                                                                                                                    break;
                                                                                                                                            }
                                                                                                                                            return true;
                                                                                                                                        }
                                                                                                                                        m27020();
                                                                                                                                    }
                                                                                                                                    break;
                                                                                                                                case 1720999:
                                                                                                                                    if (i15 != 3) {
                                                                                                                                        c10 = 18824;
                                                                                                                                    } else {
                                                                                                                                        C3800.m27046();
                                                                                                                                        i16 = -600803705;
                                                                                                                                    }
                                                                                                                                    break;
                                                                                                                                case 830151302:
                                                                                                                                    while (true) {
                                                                                                                                        C3801.m27075();
                                                                                                                                        char c11 = 27588;
                                                                                                                                        while (true) {
                                                                                                                                            switch (c11) {
                                                                                                                                                case 27588:
                                                                                                                                                    C3801.m27075();
                                                                                                                                                    c11 = 54087;
                                                                                                                                                    break;
                                                                                                                                                case 54087:
                                                                                                                                                    break;
                                                                                                                                            }
                                                                                                                                            return true;
                                                                                                                                        }
                                                                                                                                        C3801.m27075();
                                                                                                                                    }
                                                                                                                                    break;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                    C3799.m27036();
                                                                                                                }
                                                                                                                break;
                                                                                                            default:
                                                                                                                C3800.m27046();
                                                                                                                break;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            C3799.m27036();
                                                                                            while (true) {
                                                                                                char c12 = 6917;
                                                                                                while (true) {
                                                                                                    switch (c12) {
                                                                                                        case 6917:
                                                                                                            c12 = 57862;
                                                                                                            break;
                                                                                                        case 57862:
                                                                                                            break;
                                                                                                        default:
                                                                                                            C3801.m27075();
                                                                                                            break;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    default:
                                                                                        C3799.m27036();
                                                                                        break;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    break;
                                                                case 1330642438:
                                                                    C3800.m27046();
                                                                    break;
                                                                default:
                                                                    C3801.m27075();
                                                                    break;
                                                            }
                                                        }
                                                    }
                                                }
                                                int i17 = i7 + 1;
                                                while (true) {
                                                    byte b12 = 52991332;
                                                    while (true) {
                                                        switch (b12) {
                                                            case -997991653:
                                                                i7 = i17;
                                                                break;
                                                            case 52991332:
                                                                b12 = -997991653;
                                                                break;
                                                            default:
                                                                break;
                                                        }
                                                    }
                                                }
                                                break;
                                            default:
                                                m27020();
                                                break;
                                        }
                                    }
                                    b6 = -887123296;
                                }
                            }
                            break;
                    }
                }
            }
            m27020();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x020f, code lost:
    
        continue;
     */
    /* JADX WARN: Switch 'out' block B:19:0x01ca for B:20:0x01d5 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:24:0x01e2 for B:25:0x01e8 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:28:0x01f9 for B:29:0x01fc already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:38:0x0273 for B:39:0x0279 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:51:0x02b7 for B:52:0x02ba already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:55:0x02cb for B:56:0x02ce already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:59:0x02db for B:60:0x02e1 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:9:0x019b for B:10:0x01a6 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ̐ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m27014() {
        /*
            Method dump skipped, instruction units count: 1042
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: np.C3798.m27014():boolean");
    }

    /* JADX WARN: Switch 'out' block B:7:0x0014 for B:8:0x001a already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ̒ */
    public static boolean m27015(String str) {
        try {
            m27026(str);
            while (true) {
                m27020();
                char c6 = 16127;
                while (true) {
                    switch (c6) {
                        case 16127:
                            C3800.m27046();
                            c6 = 29859;
                            break;
                        case 29859:
                            return true;
                    }
                }
            }
        } catch (Exception e6) {
            while (true) {
                m27020();
                byte b6 = 53879893;
                while (true) {
                    switch (b6) {
                        case -1653621387:
                            break;
                        case 53879893:
                            b6 = -1653621387;
                            m27020();
                            break;
                    }
                    return false;
                }
                C3801.m27075();
            }
        }
    }

    /* JADX INFO: renamed from: ̓ */
    public static boolean m27016() {
        return m27014();
    }

    /* JADX INFO: renamed from: ̔ */
    public static String m27017(String str) {
        char[] cArrM27031 = C3799.m27031(str);
        int i6 = 0;
        while (i6 < cArrM27031.length) {
            char c6 = cArrM27031[i6];
            cArrM27031[i6] = (char) ((c6 & (-27886)) | ((c6 ^ (-1)) & 27885));
            if (1 - (0 - i6) < cArrM27031.length) {
                i6 = (i6 - 25) + 1 + 25;
                char c7 = cArrM27031[i6];
                cArrM27031[i6] = (char) ((c7 & (i6 ^ (-1))) | ((c7 ^ (-1)) & i6));
            }
            i6 = ((i6 + 17) + 1) - 17;
        }
        return new String(cArrM27031);
    }

    /* JADX INFO: renamed from: ̕ */
    public static Object m27018(Object obj, Object obj2, Object obj3) {
        return ((Method) obj).invoke(obj2, (Object[]) obj3);
    }

    /* JADX INFO: renamed from: ̖ */
    public static int m27019(Object obj) {
        return ((String) obj).length();
    }

    /* JADX INFO: renamed from: ̗ */
    public static int m27020() {
        while (true) {
            byte b6 = 53780274;
            while (true) {
                switch (b6) {
                    case -2023838123:
                        return -62;
                    case 53780274:
                        b6 = -2023838123;
                        break;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ̘ */
    public static String m27021(Object obj) {
        return ((File) obj).getName();
    }

    /* JADX INFO: renamed from: ̙ */
    public static Class m27022(Object obj) {
        return obj.getClass();
    }

    /* JADX INFO: renamed from: ̚ */
    public static boolean m27023(Object obj) {
        return ((File) obj).isDirectory();
    }

    /* JADX INFO: renamed from: ̜ */
    public static Object m27024(Object obj, Object obj2) {
        return ((Field) obj).get(obj2);
    }

    /* JADX WARN: Switch 'out' block B:3:0x0004 for B:4:0x0007 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ̝ */
    public static int m27025(Object obj) {
        int iM27065 = C3800.m27065(obj);
        while (true) {
            char c6 = 55513;
            while (true) {
                switch (c6) {
                    case 55513:
                        C3801.m27075();
                        c6 = 6406;
                        C3800.m27046();
                        break;
                    case 6406:
                        break;
                }
                return iM27065;
            }
            C3801.m27075();
        }
    }

    /* JADX WARN: Switch 'out' block B:3:0x0004 for B:4:0x0007 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ̝ */
    public static Class<?> m27026(String str) throws ClassNotFoundException {
        Class<?> clsM27040 = C3799.m27040(str);
        while (true) {
            byte b6 = 53960994;
            while (true) {
                switch (b6) {
                    case -561709199:
                        break;
                    case 53960994:
                        b6 = -561709199;
                        break;
                }
                return clsM27040;
            }
            C3801.m27075();
        }
    }

    /* JADX INFO: renamed from: ̝ */
    public static String m27027(short[] sArr, int i6, int i7, int i8) {
        char[] cArr = new char[i7];
        int i9 = 0;
        while (true) {
            byte b6 = 53872095;
            while (true) {
                int i10 = (b6 & (-98371)) | ((b6 ^ (-1)) & 98370);
                while (true) {
                    switch (i10) {
                        case -1290160624:
                            String str = new String(cArr);
                            while (true) {
                                C3801.m27075();
                                char c6 = 26027;
                                while (true) {
                                    switch (c6) {
                                        case 53003:
                                            return str;
                                        case 26027:
                                            c6 = 53003;
                                            C3800.m27046();
                                            break;
                                    }
                                }
                            }
                            break;
                        case 53970333:
                            if (i9 < i7) {
                                i10 = 1577677201;
                                C3799.m27036();
                            }
                            break;
                        case 1577677201:
                            C3800.m27046();
                            short s5 = sArr[(i6 - 26) + i9 + 26];
                            cArr[i9] = (char) ((s5 & (i8 ^ (-1))) | ((s5 ^ (-1)) & i8));
                            i9 = 1 - (0 - i9);
                            while (true) {
                                byte b7 = 53876753;
                                while (true) {
                                    switch (b7) {
                                        case -1148471942:
                                            break;
                                        case 53876753:
                                            b7 = -1148471942;
                                            break;
                                        default:
                                            break;
                                    }
                                }
                            }
                            break;
                    }
                }
                b6 = -1290258862;
                C3800.m27046();
            }
        }
    }
}
