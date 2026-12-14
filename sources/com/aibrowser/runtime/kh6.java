package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kh6 implements Iterator, az2 {
    public Object[] k = jh6.e.d;
    public int l;
    public int m;

    public final void a(Object[] objArr, int i, int i2) {
        this.k = objArr;
        this.l = i;
        this.m = i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.m < this.l;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
