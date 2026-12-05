package p145u3;

import androidx.exifinterface.media.opqrstuvwxyzhijklmnhijklmnopqrstuopqrstu;
import com.google.android.gms.signin.abcdefgopqrstuvwxyzhijklmnabcdefgopqrstuhijklmn;
import com.google.android.material.snackbar.Snackbar;
import java.io.ByteArrayOutputStream;
import p158w4.hijklmnhijklmnhijklmnabcdefghijklmnvwxyz;

/* JADX INFO: loaded from: classes4.dex */
public class hijklmnhijklmnhijklmnabcdefgabcdefg {
    public static int opqrstuabcdefgabcdefgopqrstuabcdefgvwxyz = -762;

    public static String hijklmnvwxyzopqrstuabcdefghijklmnvwxyzhijklmn() {
        if (hijklmnhijklmnhijklmnabcdefghijklmnvwxyz.opqrstuabcdefghijklmnabcdefghijklmnvwxyzhijklmn() <= 0) {
            return "ۡۦۢ";
        }
        return null;
    }

    public static Snackbar hijklmnvwxyzvwxyzhijklmnopqrstuhijklmnabcdefg(Object obj, int i6) {
        if (abcdefgopqrstuvwxyzhijklmnabcdefgopqrstuhijklmn.hijklmnvwxyzopqrstuvwxyzhijklmnabcdefgvwxyz() <= 0) {
            return ((Snackbar) obj).m13537q0(i6);
        }
        return null;
    }

    public static int opqrstuabcdefgopqrstuhijklmnopqrstuabcdefgabcdefg() {
        return (-664) ^ opqrstuvwxyzhijklmnhijklmnopqrstuopqrstu.opqrstuhijklmnopqrstuhijklmnhijklmnhijklmnvwxyz;
    }

    public static int opqrstuabcdefgopqrstuopqrstuhijklmnhijklmnhijklmn(Object obj) {
        return obj.hashCode();
    }

    public static String opqrstuhijklmnabcdefgvwxyzvwxyzhijklmn(String str) {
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

    public static String hijklmnabcdefgopqrstuvwxyzhijklmnhijklmn(short[] sArr, int i6, int i7, int i8) {
        char[] cArr = new char[i7];
        for (int i9 = 0; i9 < i7; i9++) {
            cArr[i9] = (char) (sArr[i6 + i9] ^ i8);
        }
        return new String(cArr);
    }
}
