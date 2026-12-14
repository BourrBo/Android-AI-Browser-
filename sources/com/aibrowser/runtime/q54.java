package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q54 extends l64 {
    public static final q54 c = new q54(0, 1, 1);

    @Override // com.aibrowser.runtime.l64
    public final void a(zr0 zr0Var, dw dwVar, eu5 eu5Var, v35 v35Var, m64 m64Var) {
        nu3 nu3Var;
        s05 s05Var = (s05) zr0Var.c(0);
        du3 du3Var = v35Var.i;
        if (du3Var == null || ((ok4) du3Var.g(s05Var)) == null) {
            return;
        }
        ArrayList arrayList = v35Var.j;
        if (arrayList != null && (nu3Var = (nu3) arrayList.remove(arrayList.size() - 1)) != null) {
            v35Var.e = nu3Var;
        }
        du3Var.l(s05Var);
    }
}
