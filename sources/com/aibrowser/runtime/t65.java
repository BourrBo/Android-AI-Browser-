package com.aibrowser.runtime;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class t65 implements ListIterator, az2 {
    public final ListIterator k;
    public final /* synthetic */ u65 l;

    public t65(u65 u65Var, int i) {
        this.l = u65Var;
        this.k = u65Var.k.listIterator(is0.W0(i, u65Var));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.k.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.k.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return this.k.previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return (this.l.size() - 1) - this.k.previousIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return this.k.next();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return (this.l.size() - 1) - this.k.nextIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
