package com.aibrowser.runtime;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rt3 implements List, cz2 {
    public final tt3 k;

    public rt3(tt3 tt3Var) {
        this.k = tt3Var;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        int i2;
        tt3 tt3Var = this.k;
        if (i < 0 || i > (i2 = tt3Var.b)) {
            StringBuilder sbP = ps4.p("Index ", i, " must be in 0..");
            sbP.append(tt3Var.b);
            yn7.g(sbP.toString());
            throw null;
        }
        int i3 = i2 + 1;
        Object[] objArr = tt3Var.a;
        if (objArr.length < i3) {
            tt3Var.n(i3, objArr);
        }
        Object[] objArr2 = tt3Var.a;
        int i4 = tt3Var.b;
        if (i != i4) {
            ix.y0(objArr2, objArr2, i + 1, i, i4);
        }
        objArr2[i] = obj;
        tt3Var.b++;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        tt3 tt3Var = this.k;
        if (i < 0 || i > tt3Var.b) {
            StringBuilder sbP = ps4.p("Index ", i, " must be in 0..");
            sbP.append(tt3Var.b);
            yn7.g(sbP.toString());
            throw null;
        }
        int i2 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size() + tt3Var.b;
        Object[] objArr = tt3Var.a;
        if (objArr.length < size) {
            tt3Var.n(size, objArr);
        }
        Object[] objArr2 = tt3Var.a;
        if (i != tt3Var.b) {
            ix.y0(objArr2, objArr2, collection.size() + i, i, tt3Var.b);
        }
        for (Object obj : collection) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                qp2.l0();
                throw null;
            }
            objArr2[i2 + i] = obj;
            i2 = i3;
        }
        tt3Var.b = collection.size() + tt3Var.b;
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.k.d();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.k.e(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.k.e(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        v14.a(i, this);
        return this.k.g(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.k.h(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.k.i();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new qt3(this, 0, (byte) 0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        tt3 tt3Var = this.k;
        Object[] objArr = tt3Var.a;
        int i = tt3Var.b;
        if (obj == null) {
            for (int i2 = i - 1; -1 < i2; i2--) {
                if (objArr[i2] == null) {
                    return i2;
                }
            }
        } else {
            for (int i3 = i - 1; -1 < i3; i3--) {
                if (obj.equals(objArr[i3])) {
                    return i3;
                }
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new qt3(this, 0, (byte) 0);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        v14.a(i, this);
        return this.k.l(i);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        tt3 tt3Var = this.k;
        int i = tt3Var.b;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            tt3Var.k(it.next());
        }
        return i != tt3Var.b;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        tt3 tt3Var = this.k;
        int i = tt3Var.b;
        Object[] objArr = tt3Var.a;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!collection.contains(objArr[i2])) {
                tt3Var.l(i2);
            }
        }
        return i != tt3Var.b;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        v14.a(i, this);
        return this.k.o(i, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.k.b;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        v14.b(i, i2, this);
        return new st3(this, i, i2, (byte) 0);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        return rl3.Z(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new qt3(this, i, (byte) 0);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return rl3.Y(this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.k.k(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.k.a(obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        collection.getClass();
        tt3 tt3Var = this.k;
        int i = tt3Var.b;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            tt3Var.a(it.next());
        }
        return i != tt3Var.b;
    }
}
