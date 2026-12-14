package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tw5 implements Iterator, az2 {
    public final bu5 k;
    public final int l;
    public final ew7 m;
    public final int n;
    public int o;

    public tw5(bu5 bu5Var, int i, ba2 ba2Var, ew7 ew7Var) {
        this.k = bu5Var;
        this.l = i;
        this.m = ew7Var;
        this.n = bu5Var.r;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        ix0.b("Unexpected group information structure");
        throw new lu0();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
