package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ga8 {
    public static String a(String str) {
        str.getClass();
        String string = j06.K0(str).toString();
        if (string.length() == 0) {
            return "";
        }
        int length = string.length();
        if (8 > length || length >= 513) {
            lw.n("A custom user agent must contain between 8 and 512 characters.");
            return null;
        }
        for (int i = 0; i < string.length(); i++) {
            if (Character.isISOControl(string.charAt(i))) {
                lw.n("A custom user agent must not contain control characters.");
                return null;
            }
        }
        return string;
    }

    public static final g84 b(z92 z92Var) {
        Object objK = z92Var.K();
        if (objK == dx0.a) {
            objK = new o20((byte) 9);
            z92Var.g0(objK);
        }
        return h84.b(new g5((byte) 1), null, (k82) objK, z92Var, 0, 2);
    }
}
