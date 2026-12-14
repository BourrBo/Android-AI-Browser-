package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ni3 extends ft4 {
    public static final ni3 c = new ni3(yi3.a);

    @Override // com.aibrowser.runtime.h0
    public final int h(Object obj) {
        long[] jArr = (long[]) obj;
        jArr.getClass();
        return jArr.length;
    }

    @Override // com.aibrowser.runtime.gs0, com.aibrowser.runtime.h0
    public final void j(kx0 kx0Var, int i, Object obj) {
        mi3 mi3Var = (mi3) obj;
        mi3Var.getClass();
        long jX = kx0Var.x(this.b, i);
        mi3Var.b(mi3Var.d() + 1);
        long[] jArr = mi3Var.a;
        int i2 = mi3Var.b;
        mi3Var.b = i2 + 1;
        jArr[i2] = jX;
    }

    @Override // com.aibrowser.runtime.h0
    public final Object k(Object obj) {
        long[] jArr = (long[]) obj;
        jArr.getClass();
        mi3 mi3Var = new mi3();
        mi3Var.a = jArr;
        mi3Var.b = jArr.length;
        mi3Var.b(10);
        return mi3Var;
    }

    @Override // com.aibrowser.runtime.ft4
    public final Object n() {
        return new long[0];
    }

    @Override // com.aibrowser.runtime.ft4
    public final void o(he heVar, Object obj, int i) {
        long[] jArr = (long[]) obj;
        heVar.getClass();
        jArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            heVar.M(this.b, i2, jArr[i2]);
        }
    }
}
