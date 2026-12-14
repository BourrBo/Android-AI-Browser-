package com.aibrowser.runtime;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class fk7 extends AbstractCollection implements List {
    public final Object k;
    public Collection l;
    public final fk7 m;
    public final Collection n;
    public final /* synthetic */ nk7 o;
    public final /* synthetic */ nk7 p;

    public fk7(nk7 nk7Var, Object obj, List list, fk7 fk7Var) {
        this.p = nk7Var;
        this.o = nk7Var;
        this.k = obj;
        this.l = list;
        this.m = fk7Var;
        this.n = fk7Var == null ? null : fk7Var.l;
    }

    public final void a() {
        fk7 fk7Var = this.m;
        if (fk7Var != null) {
            fk7Var.a();
            return;
        }
        this.o.m.put(this.k, this.l);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b();
        boolean zIsEmpty = this.l.isEmpty();
        boolean zAdd = this.l.add(obj);
        if (!zAdd || !zIsEmpty) {
            return zAdd;
        }
        a();
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.l).addAll(i, collection);
        if (zAddAll) {
            this.l.size();
            if (size == 0) {
                a();
                return true;
            }
        }
        return zAddAll;
    }

    public final void b() {
        fk7 fk7Var = this.m;
        if (fk7Var != null) {
            fk7Var.b();
            if (fk7Var.l == this.n) {
                return;
            }
            lw.c();
            return;
        }
        if (this.l.isEmpty()) {
            Collection collection = (Collection) this.o.m.get(this.k);
            if (collection != null) {
                this.l = collection;
            }
        }
    }

    public final void c() {
        fk7 fk7Var = this.m;
        if (fk7Var != null) {
            fk7Var.c();
        } else if (this.l.isEmpty()) {
            this.o.m.remove(this.k);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (size() == 0) {
            return;
        }
        this.l.clear();
        c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        b();
        return this.l.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        b();
        return this.l.containsAll(collection);
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        b();
        return this.l.equals(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        b();
        return ((List) this.l).get(i);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        b();
        return this.l.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        b();
        return ((List) this.l).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        b();
        return new mc4(this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        b();
        return ((List) this.l).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        b();
        return new dk7(this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        b();
        Object objRemove = ((List) this.l).remove(i);
        c();
        return objRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        size();
        boolean zRemoveAll = this.l.removeAll(collection);
        if (zRemoveAll) {
            this.l.size();
            c();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        size();
        boolean zRetainAll = this.l.retainAll(collection);
        if (zRetainAll) {
            this.l.size();
            c();
        }
        return zRetainAll;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        b();
        return ((List) this.l).set(i, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        b();
        return this.l.size();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        b();
        List listSubList = ((List) this.l).subList(i, i2);
        fk7 fk7Var = this.m;
        if (fk7Var == null) {
            fk7Var = this;
        }
        boolean z = listSubList instanceof RandomAccess;
        Object obj = this.k;
        nk7 nk7Var = this.p;
        return z ? new vj7(nk7Var, obj, listSubList, fk7Var) : new fk7(nk7Var, obj, listSubList, fk7Var);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        b();
        return this.l.toString();
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        b();
        return new dk7(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        b();
        boolean zRemove = this.l.remove(obj);
        if (zRemove) {
            c();
        }
        return zRemove;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        b();
        boolean zIsEmpty = this.l.isEmpty();
        ((List) this.l).add(i, obj);
        if (zIsEmpty) {
            a();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.l.addAll(collection);
        if (zAddAll) {
            this.l.size();
            if (size == 0) {
                a();
                return true;
            }
        }
        return zAddAll;
    }
}
