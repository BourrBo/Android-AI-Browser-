package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fz0 extends gz0 {
    public final a75 e;
    public final a75 f;
    public final float[] g;

    public fz0(a75 a75Var, a75 a75Var2) {
        float[] fArrM0;
        super(a75Var2, a75Var, a75Var2, null);
        this.e = a75Var;
        this.f = a75Var2;
        float[] fArr = (float[]) d45.m.l;
        xu6 xu6Var = a75Var.d;
        float[] fArr2 = a75Var.i;
        xu6 xu6Var2 = a75Var2.d;
        float[] fArr3 = a75Var2.j;
        if (pj6.V(xu6Var, xu6Var2)) {
            fArrM0 = pj6.m0(fArr3, fArr2);
        } else {
            float[] fArrA = xu6Var.a();
            float[] fArrA2 = xu6Var2.a();
            xu6 xu6Var3 = pj6.B;
            fArrM0 = pj6.m0(pj6.V(xu6Var2, xu6Var3) ? fArr3 : pj6.h0(pj6.m0(pj6.T(fArr, fArrA2, new float[]{0.964212f, 1.0f, 0.825188f}), a75Var2.i)), pj6.V(xu6Var, xu6Var3) ? fArr2 : pj6.m0(pj6.T(fArr, fArrA, new float[]{0.964212f, 1.0f, 0.825188f}), fArr2));
        }
        this.g = fArrM0;
    }

    @Override // com.aibrowser.runtime.gz0
    public final long a(long j) {
        float fG = ps0.g(j);
        float f = ps0.f(j);
        float fD = ps0.d(j);
        float fC = ps0.c(j);
        w65 w65Var = this.e.p;
        float fB = (float) w65Var.b(fG);
        float fB2 = (float) w65Var.b(f);
        float fB3 = (float) w65Var.b(fD);
        float[] fArr = this.g;
        float f2 = (fArr[6] * fB3) + (fArr[3] * fB2) + (fArr[0] * fB);
        float f3 = (fArr[7] * fB3) + (fArr[4] * fB2) + (fArr[1] * fB);
        float f4 = (fArr[8] * fB3) + (fArr[5] * fB2) + (fArr[2] * fB);
        a75 a75Var = this.f;
        w65 w65Var2 = a75Var.m;
        return rl3.b((float) w65Var2.b(f2), (float) w65Var2.b(f3), (float) w65Var2.b(f4), fC, a75Var);
    }
}
