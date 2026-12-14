package com.aibrowser.runtime;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class mu3 implements List, cz2 {
    public final nu3 k;

    public mu3(nu3 nu3Var) {
        this.k = nu3Var;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.k.b(obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        nu3 nu3Var = this.k;
        return nu3Var.e(nu3Var.m, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.k.g();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.k.h(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.k.h(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ou3.a(i, this);
        return this.k.k[i];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.k.i(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.k.m == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new qt3(this, 0, (byte) 1);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        nu3 nu3Var = this.k;
        Object[] objArr = nu3Var.k;
        for (int i = nu3Var.m - 1; i >= 0; i--) {
            if (qp2.o(obj, objArr[i])) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new qt3(this, 0, (byte) 1);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        ou3.a(i, this);
        return this.k.k(i);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        nu3 nu3Var = this.k;
        int i = nu3Var.m;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            nu3Var.j(it.next());
        }
        return i != nu3Var.m;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        nu3 nu3Var = this.k;
        int i = nu3Var.m;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!collection.contains(nu3Var.k[i2])) {
                nu3Var.k(i2);
            }
        }
        return i != nu3Var.m;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        ou3.a(i, this);
        Object[] objArr = this.k.k;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.k.m;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        ou3.b(i, i2, this);
        return new st3(this, i, i2, (byte) 1);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return rl3.Y(this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return rl3.Z(this, objArr);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        this.k.a(i, obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new qt3(this, i, (byte) 1);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return this.k.e(i, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.k.j(obj);
    }
}
