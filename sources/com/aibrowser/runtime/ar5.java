package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ar5 extends ft4 {
    public static final ar5 c = new ar5(br5.a);

    @Override // com.aibrowser.runtime.h0
    public final int h(Object obj) {
        short[] sArr = (short[]) obj;
        sArr.getClass();
        return sArr.length;
    }

    @Override // com.aibrowser.runtime.gs0, com.aibrowser.runtime.h0
    public final void j(kx0 kx0Var, int i, Object obj) {
        zq5 zq5Var = (zq5) obj;
        zq5Var.getClass();
        short sU = kx0Var.u(this.b, i);
        zq5Var.b(zq5Var.d() + 1);
        short[] sArr = zq5Var.a;
        int i2 = zq5Var.b;
        zq5Var.b = i2 + 1;
        sArr[i2] = sU;
    }

    @Override // com.aibrowser.runtime.h0
    public final Object k(Object obj) {
        short[] sArr = (short[]) obj;
        sArr.getClass();
        zq5 zq5Var = new zq5();
        zq5Var.a = sArr;
        zq5Var.b = sArr.length;
        zq5Var.b(10);
        return zq5Var;
    }

    @Override // com.aibrowser.runtime.ft4
    public final Object n() {
        return new short[0];
    }

    @Override // com.aibrowser.runtime.ft4
    public final void o(he heVar, Object obj, int i) {
        short[] sArr = (short[]) obj;
        heVar.getClass();
        sArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            short s = sArr[i2];
            heVar.E(this.b, i2);
            heVar.R(s);
        }
    }
}
