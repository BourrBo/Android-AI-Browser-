package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ym4 implements pi4 {
    public final String a;

    public ym4(String str) {
        str.getClass();
        this.a = str;
        if (str.length() <= 0) {
            lw.n("Empty string is not allowed");
            throw null;
        }
        if (ka8.a(str.charAt(0))) {
            lw.e(ps4.l("String '", str, "' starts with a digit"));
            throw null;
        }
        if (ka8.a(str.charAt(str.length() - 1))) {
            lw.e(ps4.l("String '", str, "' ends with a digit"));
            throw null;
        }
    }

    @Override // com.aibrowser.runtime.pi4
    public final Object a(s11 s11Var, CharSequence charSequence, int i) {
        charSequence.getClass();
        String str = this.a;
        if (str.length() + i > charSequence.length()) {
            return new li4(i, new p73(this, (byte) 13));
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (charSequence.charAt(i + i2) != str.charAt(i2)) {
                return new li4(i, new hh2(this, charSequence, i, i2));
            }
        }
        return Integer.valueOf(str.length() + i);
    }

    public final String toString() {
        return l8.j(new StringBuilder("'"), this.a, '\'');
    }
}
