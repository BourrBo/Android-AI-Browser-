package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class om5 {
    public final hm5 a;
    public final ft3 b;

    public om5(nm5 nm5Var, tn2 tn2Var) {
        this.a = nm5Var.d;
        List listI = nm5Var.i((4 & 1) != 0 ? !nm5Var.b : false, (4 & 2) == 0);
        this.b = new ft3(listI.size());
        int size = listI.size();
        for (int i = 0; i < size; i++) {
            nm5 nm5Var2 = (nm5) listI.get(i);
            if (tn2Var.a(nm5Var2.f)) {
                this.b.a(nm5Var2.f);
            }
        }
    }
}
