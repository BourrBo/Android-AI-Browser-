package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nl6 extends ft4 {
    public static final nl6 c = new nl6(ol6.a);

    @Override // com.aibrowser.runtime.h0
    public final int h(Object obj) {
        return ((ll6) obj).k.length;
    }

    @Override // com.aibrowser.runtime.gs0, com.aibrowser.runtime.h0
    public final void j(kx0 kx0Var, int i, Object obj) {
        ml6 ml6Var = (ml6) obj;
        ml6Var.getClass();
        int iH = kx0Var.E(this.b, i).h();
        ml6Var.b(ml6Var.d() + 1);
        int[] iArr = ml6Var.a;
        int i2 = ml6Var.b;
        ml6Var.b = i2 + 1;
        iArr[i2] = iH;
    }

    @Override // com.aibrowser.runtime.h0
    public final Object k(Object obj) {
        int[] iArr = ((ll6) obj).k;
        ml6 ml6Var = new ml6();
        ml6Var.a = iArr;
        ml6Var.b = iArr.length;
        ml6Var.b(10);
        return ml6Var;
    }

    @Override // com.aibrowser.runtime.ft4
    public final Object n() {
        return new ll6(new int[0]);
    }

    @Override // com.aibrowser.runtime.ft4
    public final void o(he heVar, Object obj, int i) {
        int[] iArr = ((ll6) obj).k;
        heVar.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            heVar.I(this.b, i2).J(iArr[i2]);
        }
    }
}
