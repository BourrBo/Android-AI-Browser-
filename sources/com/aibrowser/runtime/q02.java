package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class q02 {
    public final float a;
    public final float b;

    public q02(float f, wc1 wc1Var) {
        this.a = f;
        float fA = wc1Var.a();
        float f2 = r02.a;
        this.b = fA * 386.0878f * 160.0f * 0.84f;
    }

    public final p02 a(float f) {
        float[] fArr = rf.a;
        float f2 = this.a;
        float f3 = this.b;
        double dA = rf.a(f, f2 * f3);
        double d = r02.a;
        double d2 = d - 1.0d;
        return new p02(f, (float) (Math.exp((d / d2) * dA) * ((double) (f2 * f3))), (long) (Math.exp(dA / d2) * 1000.0d));
    }
}
