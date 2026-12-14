package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tj2 extends a1 {
    public final i1 k;
    public final int l;
    public final int m;

    public tj2(i1 i1Var, int i, int i2) {
        this.k = i1Var;
        this.l = i;
        vp2.f(i, i2, i1Var.a());
        this.m = i2 - i;
    }

    @Override // com.aibrowser.runtime.g0
    public final int a() {
        return this.m;
    }

    @Override // java.util.List
    public final Object get(int i) {
        vp2.c(i, this.m);
        return this.k.get(this.l + i);
    }

    @Override // com.aibrowser.runtime.a1, java.util.List
    public final List subList(int i, int i2) {
        vp2.f(i, i2, this.m);
        int i3 = this.l;
        return new tj2(this.k, i + i3, i3 + i2);
    }
}
