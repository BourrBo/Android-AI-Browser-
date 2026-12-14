package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wj1 extends ft4 {
    public static final wj1 c = new wj1(ak1.a);

    @Override // com.aibrowser.runtime.h0
    public final int h(Object obj) {
        double[] dArr = (double[]) obj;
        dArr.getClass();
        return dArr.length;
    }

    @Override // com.aibrowser.runtime.gs0, com.aibrowser.runtime.h0
    public final void j(kx0 kx0Var, int i, Object obj) {
        vj1 vj1Var = (vj1) obj;
        vj1Var.getClass();
        double dE = kx0Var.e(this.b, i);
        vj1Var.b(vj1Var.d() + 1);
        double[] dArr = vj1Var.a;
        int i2 = vj1Var.b;
        vj1Var.b = i2 + 1;
        dArr[i2] = dE;
    }

    @Override // com.aibrowser.runtime.h0
    public final Object k(Object obj) {
        double[] dArr = (double[]) obj;
        dArr.getClass();
        vj1 vj1Var = new vj1();
        vj1Var.a = dArr;
        vj1Var.b = dArr.length;
        vj1Var.b(10);
        return vj1Var;
    }

    @Override // com.aibrowser.runtime.ft4
    public final Object n() {
        return new double[0];
    }

    @Override // com.aibrowser.runtime.ft4
    public final void o(he heVar, Object obj, int i) {
        double[] dArr = (double[]) obj;
        heVar.getClass();
        dArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            double d = dArr[i2];
            heVar.E(this.b, i2);
            heVar.D(d);
        }
    }
}
