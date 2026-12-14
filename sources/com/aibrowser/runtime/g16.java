package com.aibrowser.runtime;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class g16 implements Collection, az2 {
    public final ut3 k = b74.a();

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        return this.k.a(obj);
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        this.k.b();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.k.c(obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.k.c(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.k.g == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new xt3(this.k).iterator();
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        return this.k.h(obj);
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.k.h(collection);
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        return this.k.j(collection);
    }

    @Override // java.util.Collection
    public final int size() {
        return this.k.g;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return rl3.Y(this);
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return rl3.Z(this, objArr);
    }
}
