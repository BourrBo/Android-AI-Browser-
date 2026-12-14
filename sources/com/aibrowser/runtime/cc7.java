package com.aibrowser.runtime;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cc7 extends AbstractList implements RandomAccess, Serializable {
    public final /* synthetic */ byte k = 1;
    public final List l;
    public final Object m;

    public cc7(List list, sb7 sb7Var) {
        list.getClass();
        this.l = list;
        this.m = sb7Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        byte b = this.k;
        Object obj = this.m;
        List list = this.l;
        switch (b) {
            case 0:
                return ((sb7) obj).c(list.get(i));
            default:
                return ((rs8) obj).d(list.get(i));
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        switch (this.k) {
            case 0:
                break;
        }
        return this.l.isEmpty();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        switch (this.k) {
            case 0:
                break;
        }
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        switch (this.k) {
            case 0:
                return new bc7(this, this.l.listIterator(i), (byte) 0);
            default:
                return new in7(this, this.l.listIterator(i), (byte) 0);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        byte b = this.k;
        Object obj = this.m;
        List list = this.l;
        switch (b) {
            case 0:
                return ((sb7) obj).c(list.remove(i));
            default:
                return ((rs8) obj).d(list.remove(i));
        }
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        switch (this.k) {
            case 0:
                this.l.subList(i, i2).clear();
                break;
            default:
                this.l.subList(i, i2).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        switch (this.k) {
            case 0:
                break;
        }
        return this.l.size();
    }

    public cc7(List list, rs8 rs8Var) {
        list.getClass();
        this.l = list;
        this.m = rs8Var;
    }
}
