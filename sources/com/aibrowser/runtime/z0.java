package com.aibrowser.runtime;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class z0 extends a1 implements RandomAccess {
    public final a1 k;
    public final int l;
    public final int m;

    public z0(a1 a1Var, int i, int i2) {
        this.k = a1Var;
        this.l = i;
        b91.p(i, i2, a1Var.a());
        this.m = i2 - i;
    }

    @Override // com.aibrowser.runtime.g0
    public final int a() {
        return this.m;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.m;
        if (i < 0 || i >= i2) {
            lw.f(ps4.g(i, i2, "index: ", ", size: "));
            return null;
        }
        return this.k.get(this.l + i);
    }

    @Override // com.aibrowser.runtime.a1, java.util.List
    public final List subList(int i, int i2) {
        b91.p(i, i2, this.m);
        int i3 = this.l;
        return new z0(this.k, i + i3, i3 + i2);
    }
}
