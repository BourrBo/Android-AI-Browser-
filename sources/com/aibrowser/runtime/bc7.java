package com.aibrowser.runtime;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bc7 implements ListIterator, Iterator {
    public final Iterator k;
    public final /* synthetic */ byte l;
    public final /* synthetic */ AbstractList m;

    public bc7(AbstractList abstractList, ListIterator listIterator, byte b) {
        this.l = b;
        this.m = abstractList;
        listIterator.getClass();
        this.k = listIterator;
    }

    public final Object a(Object obj) {
        byte b = this.l;
        AbstractList abstractList = this.m;
        switch (b) {
            case 0:
                return ((sb7) ((cc7) abstractList).m).c(obj);
            default:
                return ((sb7) ((dc7) abstractList).m).c(obj);
        }
    }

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
        return ((ListIterator) this.k).hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return a(this.k.next());
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ((ListIterator) this.k).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return a(((ListIterator) this.k).previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ((ListIterator) this.k).previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        this.k.remove();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
