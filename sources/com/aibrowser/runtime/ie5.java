package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ie5 implements r84 {
    public final int k;
    public final List l;
    public Float m = null;
    public Float n = null;
    public vd5 o = null;
    public vd5 p = null;

    public ie5(int i, ArrayList arrayList) {
        this.k = i;
        this.l = arrayList;
    }

    public final int a() {
        return this.k;
    }

    public final void b(vd5 vd5Var) {
        this.o = vd5Var;
    }

    public final void c(vd5 vd5Var) {
        this.p = vd5Var;
    }

    @Override // com.aibrowser.runtime.r84
    public final boolean z() {
        return this.l.contains(this);
    }
}
