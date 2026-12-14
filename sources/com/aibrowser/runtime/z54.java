package com.aibrowser.runtime;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class z54 extends l64 {
    public static final z54 c = new z54(0, 1, 1);

    @Override // com.aibrowser.runtime.l64
    public final void a(zr0 zr0Var, dw dwVar, eu5 eu5Var, v35 v35Var, m64 m64Var) {
        s05 s05Var = (s05) zr0Var.c(0);
        Set set = v35Var.a;
        if (set == null) {
            return;
        }
        ok4 ok4Var = new ok4(set);
        du3 du3Var = v35Var.i;
        if (du3Var == null) {
            long[] jArr = gd5.a;
            du3Var = new du3();
            v35Var.i = du3Var;
        }
        du3Var.n(s05Var, ok4Var);
        v35Var.e.b(new ea2(ok4Var, -1));
    }
}
