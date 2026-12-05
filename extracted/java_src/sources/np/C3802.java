package np;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.security.MessageDigest;

/* JADX INFO: renamed from: np.̒ */
/* JADX INFO: loaded from: classes3.dex */
public class C3802 {

    /* JADX INFO: renamed from: ̅ */
    private static final short[] f25883 = {3301, 3308, 3229};

    /* JADX INFO: renamed from: ̍ */
    public static int f25884 = 6;

    public C3802() {
        while (true) {
            char c6 = 22960;
            while (true) {
                switch (c6) {
                    case 22960:
                        C3800.m27046();
                        c6 = 10634;
                        break;
                    case 10634:
                        return;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0038, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x0049. Please report as an issue. */
    /* JADX WARN: Switch 'out' block B:26:0x0084 for B:27:0x0087 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:31:0x009f for B:32:0x00a2 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:4:0x0008 for B:5:0x0013 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:9:0x0020 for B:10:0x0026 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ̎ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m27076(byte[] r8) {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: np.C3802.m27076(byte[]):java.lang.String");
    }

    /* JADX WARN: Switch 'out' block B:4:0x004c for B:5:0x004f already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:8:0x005d for B:9:0x0063 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ̐ */
    public static String m27077(String str) {
        try {
            short[] sArr = f25883;
            int iM27025 = C3798.m27025((Object) "ۚ۫ۥ");
            int iM27026 = C3798.m27025((Object) "۠ۘ۠");
            int iM27027 = C3798.m27025((Object) "ۗ۠ۗ");
            MessageDigest messageDigestM27055 = C3800.m27055(C3798.m27027(sArr, ((iM27026 ^ (-1)) & 1747432) | ((-1747433) & iM27026), ((iM27027 ^ (-1)) & 1739021) | ((-1739022) & iM27027), ((iM27025 ^ (-1)) & 1743132) | ((-1743133) & iM27025)));
            C3800.m27060(messageDigestM27055, C3800.m27050(str));
            String strM27049 = C3800.m27049(C3799.m27035(messageDigestM27055));
            while (true) {
                byte b6 = 53052122;
                while (true) {
                    switch (b6) {
                        case -761084683:
                            break;
                        case 53052122:
                            C3801.m27075();
                            b6 = -761084683;
                            break;
                    }
                    return strM27049;
                }
                C3798.m27020();
            }
        } catch (Exception e6) {
            while (true) {
                C3801.m27075();
                byte b7 = 52978131;
                while (true) {
                    switch (b7) {
                        case -1131199041:
                            break;
                        case 52978131:
                            b7 = -1131199041;
                            break;
                    }
                    return "";
                }
                C3800.m27046();
            }
        }
    }

    /* JADX INFO: renamed from: ̒ */
    public static boolean m27078(Object obj) {
        return C3798.m27015((String) obj);
    }

    /* JADX INFO: renamed from: ̓ */
    public static int m27079() {
        while (true) {
            byte b6 = 52997739;
            while (true) {
                switch (b6) {
                    case -1905378417:
                        return 18;
                    case 52997739:
                        b6 = -1905378417;
                        break;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ̔ */
    public static int m27080(Object obj, Object obj2) {
        return Log.e((String) obj, (String) obj2);
    }

    /* JADX INFO: renamed from: ̕ */
    public static String m27081(Object obj) {
        return ((File) obj).getAbsolutePath();
    }

    /* JADX INFO: renamed from: ̖ */
    public static StringBuilder m27082(Object obj, int i6) {
        return ((StringBuilder) obj).append(i6);
    }

    /* JADX INFO: renamed from: ̗ */
    public static boolean m27083(Object obj, Object obj2) {
        return C3801.m27074((String) obj, (String) obj2);
    }

    /* JADX INFO: renamed from: ̘ */
    public static String m27084(Object obj) {
        return ((Context) obj).getPackageName();
    }

    /* JADX INFO: renamed from: ̙ */
    public static boolean m27085(Object obj, Object obj2) {
        return ((String) obj).contains((CharSequence) obj2);
    }

    /* JADX INFO: renamed from: ̚ */
    public static StringBuilder m27086(Object obj, Object obj2) {
        return ((StringBuilder) obj).append((String) obj2);
    }

    /* JADX INFO: renamed from: ̜ */
    public static String m27087(int i6) {
        return Integer.toHexString(i6);
    }

    /* JADX INFO: renamed from: ̝ */
    public static void m27088(Object obj) {
        ((Exception) obj).printStackTrace();
    }
}
