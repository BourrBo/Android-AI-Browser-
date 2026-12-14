package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class g54 extends l64 {
    public static final g54 c = new g54(0, 2, 1);

    @Override // com.aibrowser.runtime.l64
    public final void a(zr0 zr0Var, dw dwVar, eu5 eu5Var, v35 v35Var, m64 m64Var) {
        t92 t92Var = (t92) zr0Var.c(0);
        Object objC = zr0Var.c(1);
        if (objC instanceof ea2) {
            ea2 ea2Var = (ea2) objC;
            v35Var.e.b(ea2Var);
            v35Var.d.a(ea2Var);
        }
        if (eu5Var.n != 0) {
            ix0.a("Can only append a slot if not current inserting");
        }
        int i = eu5Var.i;
        int i2 = eu5Var.j;
        int iC = eu5Var.c(t92Var);
        int iF = eu5Var.f(eu5Var.b, eu5Var.q(iC + 1));
        eu5Var.i = iF;
        eu5Var.j = iF;
        eu5Var.w(1, iC);
        if (i >= iF) {
            i++;
            i2++;
        }
        eu5Var.c[iF] = objC;
        eu5Var.i = i;
        eu5Var.j = i2;
    }
}
