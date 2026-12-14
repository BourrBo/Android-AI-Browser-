package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class w02 extends ft4 {
    public static final w02 c = new w02(y02.a);

    @Override // com.aibrowser.runtime.h0
    public final int h(Object obj) {
        float[] fArr = (float[]) obj;
        fArr.getClass();
        return fArr.length;
    }

    @Override // com.aibrowser.runtime.gs0, com.aibrowser.runtime.h0
    public final void j(kx0 kx0Var, int i, Object obj) {
        v02 v02Var = (v02) obj;
        v02Var.getClass();
        float fS = kx0Var.s(this.b, i);
        v02Var.b(v02Var.d() + 1);
        float[] fArr = v02Var.a;
        int i2 = v02Var.b;
        v02Var.b = i2 + 1;
        fArr[i2] = fS;
    }

    @Override // com.aibrowser.runtime.h0
    public final Object k(Object obj) {
        float[] fArr = (float[]) obj;
        fArr.getClass();
        v02 v02Var = new v02();
        v02Var.a = fArr;
        v02Var.b = fArr.length;
        v02Var.b(10);
        return v02Var;
    }

    @Override // com.aibrowser.runtime.ft4
    public final Object n() {
        return new float[0];
    }

    @Override // com.aibrowser.runtime.ft4
    public final void o(he heVar, Object obj, int i) {
        float[] fArr = (float[]) obj;
        heVar.getClass();
        fArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            float f = fArr[i2];
            heVar.E(this.b, i2);
            heVar.G(f);
        }
    }
}
