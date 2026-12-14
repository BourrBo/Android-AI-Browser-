package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class f64 extends l64 {
    public static final f64 c = new f64(0, 1, 1);

    @Override // com.aibrowser.runtime.l64
    public final void a(zr0 zr0Var, dw dwVar, eu5 eu5Var, v35 v35Var, m64 m64Var) {
        s05 s05Var = (s05) zr0Var.c(0);
        du3 du3Var = v35Var.i;
        ok4 ok4Var = du3Var != null ? (ok4) du3Var.g(s05Var) : null;
        if (ok4Var != null) {
            ArrayList arrayList = v35Var.j;
            if (arrayList == null) {
                arrayList = new ArrayList();
                v35Var.j = arrayList;
            }
            arrayList.add(v35Var.e);
            v35Var.e = ok4Var.l;
        }
    }
}
