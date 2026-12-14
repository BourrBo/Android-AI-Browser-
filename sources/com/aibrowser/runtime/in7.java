package com.aibrowser.runtime;

import java.util.AbstractList;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class in7 extends lp7 implements ListIterator {
    public final /* synthetic */ byte l;
    public final /* synthetic */ AbstractList m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ in7(AbstractList abstractList, ListIterator listIterator, byte b) {
        super(listIterator);
        this.l = b;
        this.m = abstractList;
    }

    @Override // com.aibrowser.runtime.lp7
    public final Object a(Object obj) {
        byte b = this.l;
        AbstractList abstractList = this.m;
        switch (b) {
            case 0:
                return ((rs8) ((cc7) abstractList).m).d(obj);
            default:
                return ((rs8) ((dc7) abstractList).m).d(obj);
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ((ListIterator) this.k).hasPrevious();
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

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
