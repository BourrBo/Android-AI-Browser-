package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class e60 extends ft4 {
    public static final e60 c = new e60(f60.a);

    @Override // com.aibrowser.runtime.h0
    public final int h(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        zArr.getClass();
        return zArr.length;
    }

    @Override // com.aibrowser.runtime.gs0, com.aibrowser.runtime.h0
    public final void j(kx0 kx0Var, int i, Object obj) {
        d60 d60Var = (d60) obj;
        d60Var.getClass();
        boolean zY = kx0Var.y(this.b, i);
        d60Var.b(d60Var.d() + 1);
        boolean[] zArr = d60Var.a;
        int i2 = d60Var.b;
        d60Var.b = i2 + 1;
        zArr[i2] = zY;
    }
}
