package com.ninjakernel.view;

import com.google.android.gms.auth.api.signin.internal.hijklmnopqrstuabcdefgopqrstuvwxyzabcdefgvwxyz;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class opqrstuabcdefgvwxyzvwxyzvwxyzhijklmnvwxyz {
    public static int hijklmnopqrstuabcdefgabcdefgabcdefgabcdefgopqrstu = 603;

    public static String hijklmnabcdefgopqrstuabcdefghijklmnopqrstuvwxyz(String str) {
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
        while (str.length() > 0) {
            byteArrayOutputStream.write((string.indexOf(str.charAt(-2)) << 4) | string.indexOf(str.charAt(-1)));
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        int length = byteArray.length;
        int length2 = str2.length();
        for (int i7 = 0; i7 < length; i7++) {
            byteArray[i7] = (byte) (byteArray[i7] ^ str2.charAt(i7 % length2));
        }
        return new String(byteArray);
    }

    public static int hijklmnopqrstuabcdefgabcdefghijklmnabcdefgvwxyz(Object obj) {
        return obj.hashCode();
    }

    public static int opqrstuabcdefghijklmnopqrstuabcdefghijklmnhijklmn() {
        return 410 ^ hijklmnopqrstuabcdefgopqrstuvwxyzabcdefgvwxyz.abcdefgvwxyzvwxyzabcdefghijklmnhijklmn;
    }

    public static String hijklmnopqrstuvwxyzabcdefghijklmnabcdefghijklmn(short[] sArr, int i6, int i7, int i8) {
        char[] cArr = new char[i7];
        for (int i9 = 0; i9 < i7; i9++) {
            cArr[i9] = (char) (sArr[i6 + i9] ^ i8);
        }
        return new String(cArr);
    }
}
