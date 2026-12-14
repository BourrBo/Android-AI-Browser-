package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class sm1 {
    public static final oj0 a;
    public static final oj0 b;

    static {
        int i = 3;
        g11 g11Var = null;
        a = new oj0(i, g11Var, (byte) 1);
        b = new oj0(i, g11Var, (byte) 2);
    }

    public static final boolean a(c74 c74Var, float f) {
        if (c74Var == c74.l) {
            return f <= 30.0f;
        }
        return f > 30.0f && f <= 90.0f;
    }

    public static final long b(long j) {
        return za8.a(Float.isNaN(sq6.d(j)) ? 0.0f : sq6.d(j), Float.isNaN(sq6.e(j)) ? 0.0f : sq6.e(j));
    }

    public static final void c(jm1 jm1Var, dm1 dm1Var) {
        fo2.E(jm1Var, db2.z, new eb2(new rm1(dm1Var, (byte) 0), (byte) 0));
    }
}
