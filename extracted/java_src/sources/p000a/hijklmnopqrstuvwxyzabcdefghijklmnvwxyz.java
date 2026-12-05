package p000a;

import android.content.ClipData;
import com.google.android.gms.auth.api.signin.internal.hijklmnopqrstuabcdefgopqrstuvwxyzabcdefgvwxyz;
import com.google.firebase.crashlytics.internal.persistence.abcdefgvwxyzopqrstuvwxyzhijklmnhijklmnhijklmn;
import com.mikhaellopez.circularimageview.hijklmnvwxyzhijklmnhijklmnhijklmnhijklmn;
import com.ninjakernel.cncarsgh.Activities.MainActivity;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class hijklmnopqrstuvwxyzabcdefghijklmnvwxyz {
    public static int abcdefgabcdefgopqrstuabcdefgvwxyzabcdefg = -674;

    public static boolean hijklmnhijklmnopqrstuabcdefghijklmnopqrstuabcdefg(Object obj) {
        if (hijklmnvwxyzhijklmnhijklmnhijklmnhijklmn.hijklmnvwxyzhijklmnabcdefgabcdefgvwxyzabcdefg() <= 0) {
            return MainActivity.ExecuteCmd((String) obj);
        }
        return false;
    }

    public static int hijklmnhijklmnopqrstuopqrstuabcdefgvwxyzhijklmn(Object obj) {
        return obj.hashCode();
    }

    public static String hijklmnopqrstuhijklmnabcdefgvwxyzvwxyzopqrstu(String str) {
        String string = "";
        int i6 = 0;
        String str2 = "";
        while (i6 < 15) {
            string = new StringBuffer().append(string).append(Integer.toHexString(i6)).toString();
            String string2 = new StringBuffer().append(str2).append(((int) (Math.random() * ((double) 10))) ^ i6).toString();
            i6++;
            str2 = string2;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(str.length() / 2);
        for (int i7 = 0; i7 < str.length(); i7 += 2) {
            byteArrayOutputStream.write((string.indexOf(str.charAt(i7)) << 4) | string.indexOf(str.charAt(i7 + 1)));
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        int length = byteArray.length;
        int length2 = str2.length();
        while (length > 0) {
            byteArray[-1] = (byte) (byteArray[-1] ^ str2.charAt((-1) % length2));
        }
        for (int length3 = 0; length3 < byteArray.length; length3 = "".length() + 1) {
        }
        return new String(byteArray);
    }

    public static int hijklmnopqrstuopqrstuabcdefgabcdefgabcdefg() {
        return (-507) ^ hijklmnopqrstuabcdefgopqrstuvwxyzabcdefgvwxyz.abcdefgvwxyzvwxyzabcdefghijklmnhijklmn;
    }

    public static ClipData.Item opqrstuabcdefgvwxyzopqrstuhijklmnabcdefghijklmn(Object obj, int i6) {
        if (abcdefgvwxyzopqrstuvwxyzhijklmnhijklmnhijklmn.hijklmnabcdefgvwxyzhijklmnhijklmnabcdefgopqrstu() < 0) {
            return ((ClipData) obj).getItemAt(i6);
        }
        return null;
    }

    public static String vwxyzhijklmnvwxyzopqrstuabcdefgopqrstu(short[] sArr, int i6, int i7, int i8) {
        char[] cArr = new char[i7];
        for (int i9 = 0; i9 < i7; i9++) {
            cArr[i9] = (char) (sArr[i6 + i9] ^ i8);
        }
        return new String(cArr);
    }
}
