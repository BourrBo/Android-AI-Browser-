package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class h54 extends l64 {
    public static final h54 c = new h54(0, 2, 1);

    @Override // com.aibrowser.runtime.l64
    public final void a(zr0 zr0Var, dw dwVar, eu5 eu5Var, v35 v35Var, m64 m64Var) {
        bo2 bo2Var = (bo2) zr0Var.c(1);
        int i = bo2Var != null ? bo2Var.a : 0;
        an0 an0Var = (an0) zr0Var.c(0);
        if (i > 0) {
            dwVar = new pf0(dwVar, i);
        }
        an0Var.n0(dwVar, eu5Var, v35Var, m64Var != null ? new d14((byte) 3, m64Var, eu5Var, false) : null);
    }
}
