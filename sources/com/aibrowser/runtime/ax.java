package com.aibrowser.runtime;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ax implements Collection {
    public final /* synthetic */ cx k;

    public ax(cx cxVar) {
        this.k = cxVar;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.k.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.k.a(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.k.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new xw(this.k, (byte) 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        cx cxVar = this.k;
        int iA = cxVar.a(obj);
        if (iA < 0) {
            return false;
        }
        cxVar.f(iA);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        cx cxVar = this.k;
        int i = cxVar.m;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (collection.contains(cxVar.h(i2))) {
                cxVar.f(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        cx cxVar = this.k;
        int i = cxVar.m;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (!collection.contains(cxVar.h(i2))) {
                cxVar.f(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.k.m;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        cx cxVar = this.k;
        int i = cxVar.m;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = cxVar.h(i2);
        }
        if (objArr.length > i) {
            objArr[i] = null;
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        cx cxVar = this.k;
        int i = cxVar.m;
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = cxVar.h(i2);
        }
        return objArr;
    }
}
