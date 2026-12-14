package com.aibrowser.runtime;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cf3 extends f1 implements RandomAccess, Serializable {
    public Object[] k;
    public final int l;
    public int m;
    public final cf3 n;
    public final df3 o;

    public cf3(Object[] objArr, int i, int i2, cf3 cf3Var, df3 df3Var) {
        objArr.getClass();
        this.k = objArr;
        this.l = i;
        this.m = i2;
        this.n = cf3Var;
        this.o = df3Var;
        ((AbstractList) this).modCount = ((AbstractList) df3Var).modCount;
    }

    @Override // com.aibrowser.runtime.f1
    public final int a() {
        g();
        return this.m;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        h();
        g();
        int i2 = this.m;
        if (i < 0 || i > i2) {
            lw.f(ps4.g(i, i2, "index: ", ", size: "));
        } else {
            f(this.l + i, obj);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        h();
        g();
        int i2 = this.m;
        if (i < 0 || i > i2) {
            lw.f(ps4.g(i, i2, "index: ", ", size: "));
            return false;
        }
        int size = collection.size();
        e(this.l + i, collection, size);
        return size > 0;
    }

    @Override // com.aibrowser.runtime.f1
    public final Object b(int i) {
        h();
        g();
        int i2 = this.m;
        if (i >= 0 && i < i2) {
            return i(this.l + i);
        }
        lw.f(ps4.g(i, i2, "index: ", ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        g();
        j(this.l, this.m);
    }

    public final void e(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        df3 df3Var = this.o;
        cf3 cf3Var = this.n;
        if (cf3Var != null) {
            cf3Var.e(i, collection, i2);
        } else {
            df3 df3Var2 = df3.n;
            df3Var.e(i, collection, i2);
        }
        this.k = df3Var.k;
        this.m += i2;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        g();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.k;
            int i = this.m;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (qp2.o(objArr[this.l + i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(int i, Object obj) {
        ((AbstractList) this).modCount++;
        df3 df3Var = this.o;
        cf3 cf3Var = this.n;
        if (cf3Var != null) {
            cf3Var.f(i, obj);
        } else {
            df3 df3Var2 = df3.n;
            df3Var.f(i, obj);
        }
        this.k = df3Var.k;
        this.m++;
    }

    public final void g() {
        if (((AbstractList) this.o).modCount == ((AbstractList) this).modCount) {
            return;
        }
        lw.c();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        g();
        int i2 = this.m;
        if (i >= 0 && i < i2) {
            return this.k[this.l + i];
        }
        lw.f(ps4.g(i, i2, "index: ", ", size: "));
        return null;
    }

    public final void h() {
        if (this.o.m) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        g();
        Object[] objArr = this.k;
        int i = this.m;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[this.l + i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final Object i(int i) {
        Object objI;
        ((AbstractList) this).modCount++;
        cf3 cf3Var = this.n;
        if (cf3Var != null) {
            objI = cf3Var.i(i);
        } else {
            df3 df3Var = df3.n;
            objI = this.o.i(i);
        }
        this.m--;
        return objI;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        g();
        for (int i = 0; i < this.m; i++) {
            if (qp2.o(this.k[this.l + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        g();
        return this.m == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        cf3 cf3Var = this.n;
        if (cf3Var != null) {
            cf3Var.j(i, i2);
        } else {
            df3 df3Var = df3.n;
            this.o.j(i, i2);
        }
        this.m -= i2;
    }

    public final int k(int i, int i2, Collection collection, boolean z) {
        int iK;
        cf3 cf3Var = this.n;
        if (cf3Var != null) {
            iK = cf3Var.k(i, i2, collection, z);
        } else {
            df3 df3Var = df3.n;
            iK = this.o.k(i, i2, collection, z);
        }
        if (iK > 0) {
            ((AbstractList) this).modCount++;
        }
        this.m -= iK;
        return iK;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        g();
        for (int i = this.m - 1; i >= 0; i--) {
            if (qp2.o(this.k[this.l + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        g();
        int i2 = this.m;
        if (i >= 0 && i <= i2) {
            return new ef2(this, i);
        }
        lw.f(ps4.g(i, i2, "index: ", ", size: "));
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        h();
        g();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            b(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        h();
        g();
        return k(this.l, this.m, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        h();
        g();
        return k(this.l, this.m, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        g();
        int i2 = this.m;
        if (i < 0 || i >= i2) {
            lw.f(ps4.g(i, i2, "index: ", ", size: "));
            return null;
        }
        Object[] objArr = this.k;
        int i3 = this.l;
        Object obj2 = objArr[i3 + i];
        objArr[i3 + i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        b91.p(i, i2, this.m);
        return new cf3(this.k, this.l + i, i2 - i, this, this.o);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        g();
        int length = objArr.length;
        int i = this.m;
        Object[] objArr2 = this.k;
        int i2 = this.l;
        if (length < i) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, i2, i + i2, objArr.getClass());
            objArrCopyOfRange.getClass();
            return objArrCopyOfRange;
        }
        ix.y0(objArr2, objArr, 0, i2, i + i2);
        int i3 = this.m;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        g();
        return up8.b(this.k, this.l, this.m, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        h();
        g();
        f(this.l + this.m, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        g();
        Object[] objArr = this.k;
        int i = this.m;
        int i2 = this.l;
        return ix.C0(objArr, i2, i + i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        h();
        g();
        int size = collection.size();
        e(this.l + this.m, collection, size);
        return size > 0;
    }
}
