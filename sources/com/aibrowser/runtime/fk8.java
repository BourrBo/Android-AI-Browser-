package com.aibrowser.runtime;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fk8 extends fc7 implements ListIterator {
    public final int l;
    public int m;
    public final qn8 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk8(qn8 qn8Var, int i) {
        super((byte) 1);
        int size = qn8Var.size();
        if (i < 0 || i > size) {
            lw.f(pd8.e(i, "index", size));
            throw null;
        }
        this.l = size;
        this.m = i;
        this.n = qn8Var;
    }

    public final Object a(int i) {
        return this.n.get(i);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.m < this.l;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.m > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            zu3.r();
            return null;
        }
        int i = this.m;
        this.m = i + 1;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.m;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            zu3.r();
            return null;
        }
        int i = this.m - 1;
        this.m = i;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.m - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
