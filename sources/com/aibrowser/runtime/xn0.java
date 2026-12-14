package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xn0 extends ft4 {
    public static final xn0 c = new xn0(bo0.a);

    @Override // com.aibrowser.runtime.h0
    public final int h(Object obj) {
        char[] cArr = (char[]) obj;
        cArr.getClass();
        return cArr.length;
    }

    @Override // com.aibrowser.runtime.gs0, com.aibrowser.runtime.h0
    public final void j(kx0 kx0Var, int i, Object obj) {
        tn0 tn0Var = (tn0) obj;
        tn0Var.getClass();
        char cT = kx0Var.t(this.b, i);
        tn0Var.b(tn0Var.d() + 1);
        char[] cArr = tn0Var.a;
        int i2 = tn0Var.b;
        tn0Var.b = i2 + 1;
        cArr[i2] = cT;
    }

    @Override // com.aibrowser.runtime.h0
    public final Object k(Object obj) {
        char[] cArr = (char[]) obj;
        cArr.getClass();
        tn0 tn0Var = new tn0();
        tn0Var.a = cArr;
        tn0Var.b = cArr.length;
        tn0Var.b(10);
        return tn0Var;
    }

    @Override // com.aibrowser.runtime.ft4
    public final Object n() {
        return new char[0];
    }

    @Override // com.aibrowser.runtime.ft4
    public final void o(he heVar, Object obj, int i) {
        char[] cArr = (char[]) obj;
        heVar.getClass();
        cArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            char c2 = cArr[i2];
            heVar.E(this.b, i2);
            heVar.C(c2);
        }
    }
}
