package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gg8 {
    public static final void b(hl1 hl1Var, al1 al1Var) {
        hl1Var.w(al1Var);
        hl1Var.P0(al1Var);
    }

    public static final void c(dh6 dh6Var, k82 k82Var) {
        if (k82Var.A(dh6Var) != ch6.k) {
            return;
        }
        fo2.H(dh6Var, k82Var);
    }

    public static final boolean d(fl1 fl1Var, long j) {
        if (!fl1Var.k.x) {
            return false;
        }
        am2 am2Var = t60.Q(fl1Var).P.c;
        if (!am2Var.l0.x) {
            return false;
        }
        long jR = am2Var.R(0L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jR >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jR & 4294967295L));
        long j2 = fl1Var.B;
        float f = ((int) (j2 >> 32)) + fIntBitsToFloat;
        float f2 = ((int) (j2 & 4294967295L)) + fIntBitsToFloat2;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        if (fIntBitsToFloat > fIntBitsToFloat3 || fIntBitsToFloat3 > f) {
            return false;
        }
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L));
        return fIntBitsToFloat2 <= fIntBitsToFloat4 && fIntBitsToFloat4 <= f2;
    }
}
