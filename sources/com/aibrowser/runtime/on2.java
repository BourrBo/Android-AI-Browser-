package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class on2 extends ft4 {
    public static final on2 c = new on2(co2.a);

    @Override // com.aibrowser.runtime.h0
    public final int h(Object obj) {
        int[] iArr = (int[]) obj;
        iArr.getClass();
        return iArr.length;
    }

    @Override // com.aibrowser.runtime.gs0, com.aibrowser.runtime.h0
    public final void j(kx0 kx0Var, int i, Object obj) {
        nn2 nn2Var = (nn2) obj;
        nn2Var.getClass();
        int iB = kx0Var.b(this.b, i);
        nn2Var.b(nn2Var.d() + 1);
        int[] iArr = nn2Var.a;
        int i2 = nn2Var.b;
        nn2Var.b = i2 + 1;
        iArr[i2] = iB;
    }

    @Override // com.aibrowser.runtime.h0
    public final Object k(Object obj) {
        int[] iArr = (int[]) obj;
        iArr.getClass();
        nn2 nn2Var = new nn2();
        nn2Var.a = iArr;
        nn2Var.b = iArr.length;
        nn2Var.b(10);
        return nn2Var;
    }

    @Override // com.aibrowser.runtime.ft4
    public final Object n() {
        return new int[0];
    }

    @Override // com.aibrowser.runtime.ft4
    public final void o(he heVar, Object obj, int i) {
        int[] iArr = (int[]) obj;
        heVar.getClass();
        iArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            heVar.K(i2, iArr[i2], this.b);
        }
    }
}
