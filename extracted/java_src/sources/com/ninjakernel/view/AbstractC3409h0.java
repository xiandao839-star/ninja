package com.ninjakernel.view;

/* JADX INFO: renamed from: com.ninjakernel.view.h0 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3409h0 {
    /* JADX INFO: renamed from: a */
    public static String m25877a(String str) {
        if (str.equals("Gl")) {
            str = "GL";
        }
        if (str.equals("G1")) {
            str = "GL";
        }
        String str2 = str.equals("G2") ? "GL" : str;
        if (str2.equals("") || str2.length() != 2) {
            return str2;
        }
        return new String(Character.toChars(Character.codePointAt(str2, 0) - (-127397))) + new String(Character.toChars(Character.codePointAt(str2, 1) - (-127397)));
    }
}
