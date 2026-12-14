package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mr5 implements pi4 {
    public final aq4 a;
    public final String b;

    public mr5(aq4 aq4Var, String str) {
        this.a = aq4Var;
        this.b = str;
    }

    @Override // com.aibrowser.runtime.pi4
    public final Object a(s11 s11Var, CharSequence charSequence, int i) {
        charSequence.getClass();
        if (i >= charSequence.length()) {
            return Integer.valueOf(i);
        }
        final char cCharAt = charSequence.charAt(i);
        aq4 aq4Var = this.a;
        if (cCharAt == '-') {
            aq4Var.invoke(s11Var, Boolean.TRUE);
            return Integer.valueOf(i + 1);
        }
        if (cCharAt != '+') {
            return new li4(i, new z72() { // from class: com.aibrowser.runtime.lr5
                @Override // com.aibrowser.runtime.z72
                public final Object a() {
                    return "Expected " + this.k.b + " but got " + cCharAt;
                }
            });
        }
        aq4Var.invoke(s11Var, Boolean.FALSE);
        return Integer.valueOf(i + 1);
    }

    public final String toString() {
        return this.b;
    }
}
