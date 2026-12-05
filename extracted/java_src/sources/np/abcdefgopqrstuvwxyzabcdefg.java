package np;

import java.io.ByteArrayOutputStream;
import p143u1.vwxyzopqrstuvwxyzhijklmnhijklmnopqrstu;

/* JADX INFO: loaded from: classes4.dex */
public class abcdefgopqrstuvwxyzabcdefg {
    public static int hijklmnabcdefgopqrstuopqrstuhijklmnabcdefgopqrstu = -764;

    public static int abcdefghijklmnopqrstuopqrstuvwxyzvwxyzopqrstu(Object obj) {
        return obj.hashCode();
    }

    public static int hijklmnvwxyzabcdefghijklmnopqrstuabcdefghijklmn() {
        return (-763) ^ vwxyzopqrstuvwxyzhijklmnhijklmnopqrstu.hijklmnopqrstuabcdefgabcdefgopqrstuvwxyz;
    }

    public static String opqrstuhijklmnhijklmnopqrstuopqrstuhijklmnvwxyz(String str) {
        String string = "";
        int i6 = 0;
        String str2 = "";
        while (i6 < 15) {
            string = new StringBuffer().append(string).append(Integer.toHexString(i6)).toString();
            String string2 = new StringBuffer().append(str2).append(((int) (Math.random() * ((double) 10))) ^ i6).toString();
            i6++;
            str2 = string2;
        }
        while (string.length() > 0) {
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
        return new String(byteArray);
    }

    public static String abcdefghijklmnopqrstuopqrstuopqrstuabcdefgabcdefg(short[] sArr, int i6, int i7, int i8) {
        char[] cArr = new char[i7];
        for (int i9 = 0; i9 < i7; i9++) {
            cArr[i9] = (char) (sArr[i6 + i9] ^ i8);
        }
        return new String(cArr);
    }
}
