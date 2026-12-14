package com.aibrowser.runtime;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class um6 implements ListIterator {
    public ListIterator k;

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.k.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.k.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return (String) this.k.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.k.nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return (String) this.k.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.k.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
