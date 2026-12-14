package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yl6 extends ft4 {
    public static final yl6 c = new yl6(zl6.a);

    @Override // com.aibrowser.runtime.h0
    public final int h(Object obj) {
        return ((wl6) obj).k.length;
    }

    @Override // com.aibrowser.runtime.gs0, com.aibrowser.runtime.h0
    public final void j(kx0 kx0Var, int i, Object obj) {
        xl6 xl6Var = (xl6) obj;
        xl6Var.getClass();
        short sB = kx0Var.E(this.b, i).B();
        xl6Var.b(xl6Var.d() + 1);
        short[] sArr = xl6Var.a;
        int i2 = xl6Var.b;
        xl6Var.b = i2 + 1;
        sArr[i2] = sB;
    }

    @Override // com.aibrowser.runtime.h0
    public final Object k(Object obj) {
        short[] sArr = ((wl6) obj).k;
        xl6 xl6Var = new xl6();
        xl6Var.a = sArr;
        xl6Var.b = sArr.length;
        xl6Var.b(10);
        return xl6Var;
    }

    @Override // com.aibrowser.runtime.ft4
    public final Object n() {
        return new wl6(new short[0]);
    }

    @Override // com.aibrowser.runtime.ft4
    public final void o(he heVar, Object obj, int i) {
        short[] sArr = ((wl6) obj).k;
        heVar.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            heVar.I(this.b, i2).R(sArr[i2]);
        }
    }
}
