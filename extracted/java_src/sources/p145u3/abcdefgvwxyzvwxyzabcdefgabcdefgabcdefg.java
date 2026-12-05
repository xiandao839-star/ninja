package p145u3;

import android.app.Activity;
import android.app.Service;
import android.p008os.hijklmnopqrstuabcdefghijklmnopqrstuabcdefgvwxyz;
import com.github.javiersantos.piracychecker.callbacks.abcdefgopqrstuvwxyzopqrstuopqrstuhijklmnvwxyz;
import com.google.firebase.database.core.view.filter.hijklmnvwxyzhijklmnhijklmnvwxyzhijklmnabcdefg;
import java.io.ByteArrayOutputStream;
import p114p3.AbstractC3910e;

/* JADX INFO: loaded from: classes4.dex */
public class abcdefgvwxyzvwxyzabcdefgabcdefgabcdefg {
    public static int hijklmnvwxyzopqrstuhijklmnvwxyzvwxyzhijklmn = 771;

    public static void abcdefghijklmnopqrstuvwxyzhijklmnopqrstuhijklmn(Object obj, boolean z5) {
        if (abcdefgopqrstuvwxyzopqrstuopqrstuhijklmnvwxyz.opqrstuabcdefghijklmnvwxyzvwxyzabcdefgabcdefg() >= 0) {
            ((Service) obj).stopForeground(z5);
        }
    }

    public static void hijklmnopqrstuabcdefgopqrstuvwxyzabcdefgabcdefg(Object obj, Object obj2, long j6) {
        if (hijklmnopqrstuabcdefghijklmnopqrstuabcdefgvwxyz.opqrstuhijklmnvwxyzopqrstuopqrstuopqrstuabcdefg() < 0) {
            AbstractC3910e.m28093b((Activity) obj, (String) obj2, j6);
        }
    }

    public static String hijklmnopqrstuabcdefgvwxyzabcdefgvwxyzabcdefg(String str) {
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

    public static int hijklmnopqrstuvwxyzvwxyzhijklmnopqrstuhijklmn() {
        return (-399) ^ hijklmnvwxyzhijklmnhijklmnvwxyzhijklmnabcdefg.abcdefgabcdefgvwxyzvwxyzopqrstuopqrstu;
    }

    public static int opqrstuhijklmnabcdefgopqrstuabcdefgvwxyzvwxyz(Object obj) {
        return obj.hashCode();
    }

    public static String hijklmnhijklmnabcdefgvwxyzabcdefgopqrstu(short[] sArr, int i6, int i7, int i8) {
        char[] cArr = new char[i7];
        for (int i9 = 0; i9 < i7; i9++) {
            cArr[i9] = (char) (sArr[i6 + i9] ^ i8);
        }
        return new String(cArr);
    }
}
