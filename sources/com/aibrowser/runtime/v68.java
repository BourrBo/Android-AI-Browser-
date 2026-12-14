package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v68 {
    public static final lq3 a(lq3 lq3Var, ra6 ra6Var, d31 d31Var) {
        return qp2.n(lq3Var, new ow3(ra6Var, d31Var, (byte) 18));
    }

    public static final int b(k52 k52Var, int i) {
        boolean z = qp2.A(k52Var.k, k52.l.k) >= 0;
        boolean z2 = i == 1;
        if (z2 && z) {
            return 3;
        }
        if (z) {
            return 1;
        }
        return z2 ? 2 : 0;
    }
}
