package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public interface r92 extends e12 {
    static /* synthetic */ e12 I(r92 r92Var, u21 u21Var, int i, kd0 kd0Var, int i2) {
        if ((i2 & 1) != 0) {
            u21Var = iq1.k;
        }
        if ((i2 & 2) != 0) {
            i = -3;
        }
        if ((i2 & 4) != 0) {
            kd0Var = kd0.k;
        }
        return r92Var.U(u21Var, i, kd0Var);
    }

    e12 U(u21 u21Var, int i, kd0 kd0Var);
}
