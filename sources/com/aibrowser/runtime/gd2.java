package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gd2 implements Iterator, az2 {
    public final bu5 k;
    public final int l;
    public int m;
    public final int n;

    public gd2(bu5 bu5Var, int i, int i2) {
        this.k = bu5Var;
        this.l = i2;
        this.m = i;
        this.n = bu5Var.r;
        if (bu5Var.q) {
            du5.e();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.m < this.l;
    }

    @Override // java.util.Iterator
    public final Object next() {
        bu5 bu5Var = this.k;
        int i = bu5Var.r;
        int i2 = this.n;
        if (i != i2) {
            du5.e();
        }
        int i3 = this.m;
        this.m = bu5Var.k[(i3 * 5) + 3] + i3;
        return new cu5(bu5Var, i3, i2);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
