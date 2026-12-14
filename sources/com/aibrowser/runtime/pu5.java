package com.aibrowser.runtime;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pu5 implements Iterator {
    public boolean k;
    public final int l;
    public final /* synthetic */ qu5 m;

    public pu5(qu5 qu5Var) {
        this.m = qu5Var;
        this.l = ((AbstractList) qu5Var).modCount;
    }

    public final void a() {
        qu5 qu5Var = this.m;
        int i = ((AbstractList) qu5Var).modCount;
        int i2 = this.l;
        if (i == i2) {
            return;
        }
        throw new ConcurrentModificationException("ModCount: " + ((AbstractList) qu5Var).modCount + "; expected: " + i2);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.k;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.k) {
            zu3.r();
            return null;
        }
        this.k = true;
        a();
        return this.m.l;
    }

    @Override // java.util.Iterator
    public final void remove() {
        a();
        this.m.clear();
    }
}
