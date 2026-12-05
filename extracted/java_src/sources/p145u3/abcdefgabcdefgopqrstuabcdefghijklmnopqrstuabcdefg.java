package p145u3;

import com.google.android.datatransport.runtime.retries.abcdefghijklmnabcdefgvwxyzopqrstuabcdefghijklmn;
import com.google.firebase.measurement_impl.opqrstuhijklmnvwxyzvwxyzhijklmnvwxyzabcdefg;
import com.mikhaellopez.circularimageview.abcdefgvwxyzabcdefghijklmnvwxyzopqrstuopqrstu;
import java.io.ByteArrayOutputStream;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes4.dex */
public class abcdefgabcdefgopqrstuabcdefghijklmnopqrstuabcdefg {
    public static int hijklmnabcdefgabcdefgabcdefgvwxyzopqrstuhijklmn = -472;

    public static int abcdefgabcdefgabcdefgabcdefgopqrstuvwxyzvwxyz(Object obj) {
        return obj.hashCode();
    }

    public static byte[] abcdefgabcdefgopqrstuhijklmnhijklmnabcdefg(Object obj, Object obj2) {
        if (opqrstuhijklmnvwxyzvwxyzhijklmnvwxyzabcdefg.abcdefgabcdefgabcdefgvwxyzhijklmnhijklmnopqrstu() < 0) {
            return ((Cipher) obj).doFinal((byte[]) obj2);
        }
        return null;
    }

    public static int abcdefghijklmnvwxyzopqrstuvwxyzopqrstuhijklmn() {
        return (-561) ^ abcdefgvwxyzabcdefghijklmnvwxyzopqrstuopqrstu.abcdefgopqrstuabcdefgabcdefgvwxyzabcdefghijklmn;
    }

    public static String abcdefgopqrstuopqrstuopqrstuhijklmnhijklmnvwxyz() {
        if (abcdefghijklmnabcdefgvwxyzopqrstuabcdefghijklmn.abcdefghijklmnvwxyzvwxyzhijklmnabcdefgvwxyz() > 0) {
            return "ۣۢۧ";
        }
        return null;
    }

    public static String opqrstuhijklmnopqrstuopqrstuopqrstuvwxyzvwxyz(String str) {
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
        for (int i8 = 0; i8 < length; i8++) {
            byteArray[i8] = (byte) (byteArray[i8] ^ str2.charAt(i8 % length2));
        }
        for (int length3 = 0; length3 < byteArray.length; length3 = "".length() + 1) {
        }
        return new String(byteArray);
    }

    public static String vwxyzabcdefgopqrstuvwxyzopqrstuhijklmn(short[] sArr, int i6, int i7, int i8) {
        char[] cArr = new char[i7];
        for (int i9 = 0; i9 < i7; i9++) {
            cArr[i9] = (char) (sArr[i6 + i9] ^ i8);
        }
        return new String(cArr);
    }
}
