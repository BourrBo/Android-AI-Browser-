package com.aibrowser.runtime;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y06 implements List, cz2 {
    public final cw5 k;
    public final int l;
    public int m;
    public int n;

    public y06(cw5 cw5Var, int i, int i2) {
        this.k = cw5Var;
        this.l = i;
        this.m = t60.C(cw5Var);
        this.n = i2 - i;
    }

    public final void a() {
        if (t60.C(this.k) == this.m) {
            return;
        }
        lw.c();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        a();
        int i = this.l + this.n;
        cw5 cw5Var = this.k;
        cw5Var.add(i, obj);
        this.n++;
        this.m = t60.C(cw5Var);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        a();
        int i2 = i + this.l;
        cw5 cw5Var = this.k;
        boolean zAddAll = cw5Var.addAll(i2, collection);
        if (zAddAll) {
            this.n = collection.size() + this.n;
            this.m = t60.C(cw5Var);
        }
        return zAddAll;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        if (this.n > 0) {
            a();
            int i = this.n;
            int i2 = this.l;
            cw5 cw5Var = this.k;
            cw5Var.c(i2, i + i2);
            this.n = 0;
            this.m = t60.C(cw5Var);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        a();
        t60.X(i, this.n);
        return this.k.get(this.l + i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        a();
        int i = this.n;
        int i2 = this.l;
        Iterator it = et2.R(i2, i + i2).iterator();
        while (((xn2) it).m) {
            int iNextInt = ((rn2) it).nextInt();
            if (qp2.o(obj, this.k.get(iNextInt))) {
                return iNextInt - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.n == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        a();
        int i = this.n;
        int i2 = this.l;
        for (int i3 = (i + i2) - 1; i3 >= i2; i3--) {
            if (qp2.o(obj, this.k.get(i3))) {
                return i3 - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        a();
        k15 k15Var = new k15();
        k15Var.k = i - 1;
        return new r65(k15Var, this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        a();
        int i2 = this.l + i;
        cw5 cw5Var = this.k;
        Object objRemove = cw5Var.remove(i2);
        this.n--;
        this.m = t60.C(cw5Var);
        return objRemove;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i;
        i1 i1Var;
        jv5 jv5VarH;
        boolean zL;
        a();
        cw5 cw5Var = this.k;
        int i2 = this.l;
        int i3 = this.n + i2;
        int size = cw5Var.size();
        do {
            synchronized (t60.J) {
                az5 az5Var = cw5Var.k;
                az5Var.getClass();
                az5 az5Var2 = (az5) sv5.f(az5Var);
                i = az5Var2.d;
                i1Var = az5Var2.c;
            }
            i1Var.getClass();
            mm4 mm4VarF = i1Var.f();
            mm4VarF.subList(i2, i3).retainAll(collection);
            i1 i1VarC = mm4VarF.c();
            if (qp2.o(i1VarC, i1Var)) {
                break;
            }
            az5 az5Var3 = cw5Var.k;
            az5Var3.getClass();
            synchronized (sv5.c) {
                jv5VarH = sv5.h();
                zL = t60.l((az5) sv5.w(az5Var3, cw5Var, jv5VarH), i, i1VarC, true);
            }
            sv5.l(jv5VarH, cw5Var);
        } while (!zL);
        int size2 = size - cw5Var.size();
        if (size2 > 0) {
            this.m = t60.C(this.k);
            this.n -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        t60.X(i, this.n);
        a();
        int i2 = i + this.l;
        cw5 cw5Var = this.k;
        Object obj2 = cw5Var.set(i2, obj);
        this.m = t60.C(cw5Var);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.n;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (i < 0 || i > i2 || i2 > this.n) {
            ur4.a("fromIndex or toIndex are out of bounds");
        }
        a();
        int i3 = this.l;
        return new y06(this.k, i + i3, i2 + i3);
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
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        a();
        int i2 = this.l + i;
        cw5 cw5Var = this.k;
        cw5Var.add(i2, obj);
        this.n++;
        this.m = t60.C(cw5Var);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.n, collection);
    }
}
