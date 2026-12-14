package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class c64 extends l64 {
    public static final c64 c = new c64(0, 0, 3);

    @Override // com.aibrowser.runtime.l64
    public final void a(zr0 zr0Var, dw dwVar, eu5 eu5Var, v35 v35Var, m64 m64Var) {
        if (eu5Var.n != 0) {
            ix0.a("Cannot reset when inserting");
        }
        eu5Var.F();
        eu5Var.t = 0;
        eu5Var.u = eu5Var.n() - eu5Var.h;
        eu5Var.i = 0;
        eu5Var.j = 0;
        eu5Var.o = 0;
    }
}
