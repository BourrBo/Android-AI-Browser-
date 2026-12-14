package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cu5 implements qx0, Iterable, az2 {
    public final bu5 k;
    public final int l;
    public final int m;

    public cu5(bu5 bu5Var, int i, int i2) {
        this.k = bu5Var;
        this.l = i;
        this.m = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cu5)) {
            return false;
        }
        cu5 cu5Var = (cu5) obj;
        return cu5Var.l == this.l && cu5Var.m == this.m && cu5Var.k == this.k;
    }

    public final int hashCode() {
        return (this.k.hashCode() * 31) + this.l;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        bu5 bu5Var = this.k;
        if (bu5Var.r != this.m) {
            du5.e();
        }
        int i = this.l;
        bu5Var.g(i);
        return new gd2(bu5Var, i + 1, bu5Var.k[(i * 5) + 3] + i);
    }
}
