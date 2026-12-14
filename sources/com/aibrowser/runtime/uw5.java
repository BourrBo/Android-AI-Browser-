package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uw5 implements qx0, Iterable, az2 {
    public final bu5 k;
    public final int l;
    public final r35 m;

    public uw5(bu5 bu5Var, int i, ba2 ba2Var, r35 r35Var) {
        this.k = bu5Var;
        this.l = i;
        this.m = r35Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof uw5)) {
            return false;
        }
        uw5 uw5Var = (uw5) obj;
        return uw5Var.l == this.l && uw5Var.k == this.k && uw5Var.m.equals(this.m);
    }

    public final int hashCode() {
        return this.m.hashCode() + ((this.k.hashCode() + (this.l * 31)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new tw5(this.k, this.l, null, this.m);
    }
}
