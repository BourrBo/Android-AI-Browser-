package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class gz0 {
    public final xs0 a;
    public final xs0 b;
    public final xs0 c;
    public final float[] d;

    /* JADX WARN: Illegal instructions before constructor call */
    public gz0(xs0 xs0Var, xs0 xs0Var2, int i) {
        xs0 xs0VarO = ds3.L(xs0Var.b, 12884901888L) ? pj6.O(xs0Var) : xs0Var;
        xs0 xs0VarO2 = ds3.L(xs0Var2.b, 12884901888L) ? pj6.O(xs0Var2) : xs0Var2;
        float[] fArrA = pj6.E;
        float[] fArr = null;
        if (i == 3) {
            boolean zL = ds3.L(xs0Var.b, 12884901888L);
            boolean zL2 = ds3.L(xs0Var2.b, 12884901888L);
            if ((!zL || !zL2) && (zL || zL2)) {
                xu6 xu6Var = ((a75) (zL ? xs0Var : xs0Var2)).d;
                float[] fArrA2 = zL ? xu6Var.a() : fArrA;
                fArrA = zL2 ? xu6Var.a() : fArrA;
                fArr = new float[]{fArrA2[0] / fArrA[0], fArrA2[1] / fArrA[1], fArrA2[2] / fArrA[2]};
            }
        }
        this(xs0Var2, xs0VarO, xs0VarO2, fArr);
    }

    public long a(long j) {
        float fG = ps0.g(j);
        float f = ps0.f(j);
        float fD = ps0.d(j);
        float fC = ps0.c(j);
        xs0 xs0Var = this.b;
        long jD = xs0Var.d(fG, f, fD);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jD >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jD & 4294967295L));
        float fE = xs0Var.e(fG, f, fD);
        float[] fArr = this.d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fE *= fArr[2];
        }
        float f2 = fIntBitsToFloat;
        float f3 = fIntBitsToFloat2;
        return this.c.f(f2, f3, fE, fC, this.a);
    }

    public gz0(xs0 xs0Var, xs0 xs0Var2, xs0 xs0Var3, float[] fArr) {
        this.a = xs0Var;
        this.b = xs0Var2;
        this.c = xs0Var3;
        this.d = fArr;
    }
}
