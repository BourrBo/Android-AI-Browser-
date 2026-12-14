package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class i54 extends l64 {
    public static final i54 c = new i54(0, 2, 1);

    @Override // com.aibrowser.runtime.l64
    public final void a(zr0 zr0Var, dw dwVar, eu5 eu5Var, v35 v35Var, m64 m64Var) {
        int i = ((bo2) zr0Var.c(0)).a;
        List list = (List) zr0Var.c(1);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            int i3 = i + i2;
            dwVar.j(i3, obj);
            dwVar.r(i3, obj);
        }
    }
}
