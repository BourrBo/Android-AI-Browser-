package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sh0 implements List {
    public final rh0 k;
    public final ArrayList l;
    public final boolean m;
    public vh0 n;
    public final ci0 o;

    public sh0(Comparable comparable, ci0 ci0Var, vh0 vh0Var, ci0 ci0Var2) {
        this.m = false;
        rh0 rh0Var = new rh0();
        this.k = rh0Var;
        rh0Var.f0(ci0Var);
        ArrayList arrayList = new ArrayList();
        this.l = arrayList;
        arrayList.add(comparable);
        this.n = vh0Var;
        this.o = ci0Var2;
    }

    public static sh0 a(rh0 rh0Var) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < rh0Var.k.size(); i++) {
            arrayList.add(((li0) rh0Var.j0(i)).f0());
        }
        return new sh0(arrayList, rh0Var);
    }

    public static rh0 b(List list) {
        if (list == null) {
            return null;
        }
        if (list instanceof sh0) {
            return ((sh0) list).k;
        }
        rh0 rh0Var = new rh0();
        for (Object obj : list) {
            if (obj instanceof String) {
                rh0Var.f0(new li0((String) obj));
            } else if ((obj instanceof Integer) || (obj instanceof Long)) {
                rh0Var.f0(bi0.j0(((Number) obj).longValue()));
            } else if ((obj instanceof Float) || (obj instanceof Double)) {
                rh0Var.f0(new yh0(((Number) obj).floatValue()));
            } else if (obj instanceof hi0) {
                rh0Var.f0(((hi0) obj).G());
            } else {
                if (obj != null) {
                    throw new IllegalArgumentException("Error: Don't know how to convert type to COSBase '" + obj.getClass().getName() + "'");
                }
                rh0Var.f0(di0.k);
            }
        }
        return rh0Var;
    }

    public static ArrayList c(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object obj : collection) {
            if (obj instanceof String) {
                arrayList.add(new li0((String) obj));
            } else {
                arrayList.add(((hi0) obj).G());
            }
        }
        return arrayList;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        rh0 rh0Var = this.k;
        ArrayList arrayList = rh0Var.k;
        if (this.m) {
            lw.w("Adding an element in a filtered List is not permitted");
            return;
        }
        vh0 vh0Var = this.n;
        if (vh0Var != null) {
            vh0Var.z0(this.o, rh0Var);
            this.n = null;
        }
        this.l.add(i, obj);
        if (obj instanceof String) {
            arrayList.add(i, new li0((String) obj));
        } else {
            arrayList.add(i, ((hi0) obj).G());
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (this.m) {
            lw.w("Adding to a filtered List is not permitted");
            return false;
        }
        vh0 vh0Var = this.n;
        rh0 rh0Var = this.k;
        if (vh0Var != null && collection.size() > 0) {
            this.n.z0(this.o, rh0Var);
            this.n = null;
        }
        rh0Var.k.addAll(c(collection));
        return this.l.addAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        vh0 vh0Var = this.n;
        if (vh0Var != null) {
            vh0Var.w0(this.o);
        }
        this.l.clear();
        this.k.k.clear();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.l.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.l.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean equals(Object obj) {
        return this.l.equals(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        return this.l.get(i);
    }

    @Override // java.util.List, java.util.Collection
    public final int hashCode() {
        return this.l.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.l.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.l.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.l.iterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return this.l.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return this.l.listIterator();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        if (this.m) {
            lw.w("removing entries from a filtered List is not permitted");
            return false;
        }
        ArrayList arrayList = this.l;
        int iIndexOf = arrayList.indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        arrayList.remove(iIndexOf);
        this.k.k0(iIndexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            th0 th0VarG = ((hi0) it.next()).G();
            rh0 rh0Var = this.k;
            for (int size = rh0Var.k.size() - 1; size >= 0; size--) {
                if (th0VarG.equals(rh0Var.j0(size))) {
                    rh0Var.k0(size);
                }
            }
        }
        return this.l.removeAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            th0 th0VarG = ((hi0) it.next()).G();
            rh0 rh0Var = this.k;
            for (int size = rh0Var.k.size() - 1; size >= 0; size--) {
                if (!th0VarG.equals(rh0Var.j0(size))) {
                    rh0Var.k0(size);
                }
            }
        }
        return this.l.retainAll(collection);
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        if (this.m) {
            lw.w("Replacing an element in a filtered List is not permitted");
            return null;
        }
        boolean z = obj instanceof String;
        rh0 rh0Var = this.k;
        ci0 ci0Var = this.o;
        if (z) {
            li0 li0Var = new li0((String) obj);
            vh0 vh0Var = this.n;
            if (vh0Var != null && i == 0) {
                vh0Var.z0(ci0Var, li0Var);
            }
            rh0Var.m0(i, li0Var);
        } else {
            vh0 vh0Var2 = this.n;
            if (vh0Var2 != null && i == 0) {
                vh0Var2.z0(ci0Var, ((hi0) obj).G());
            }
            rh0Var.m0(i, ((hi0) obj).G());
        }
        return this.l.set(i, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.l.size();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        return this.l.subList(i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return this.l.toArray();
    }

    public final String toString() {
        return "COSArrayList{" + this.k.toString() + "}";
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return this.l.listIterator(i);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.l.toArray(objArr);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        if (!this.m) {
            this.k.k0(i);
            return this.l.remove(i);
        }
        lw.w("removing entries from a filtered List is not permitted");
        return null;
    }

    public sh0(ci0 ci0Var, vh0 vh0Var) {
        this.m = false;
        this.k = new rh0();
        this.l = new ArrayList();
        this.n = vh0Var;
        this.o = ci0Var;
    }

    public sh0(ArrayList arrayList, rh0 rh0Var) {
        this.m = false;
        this.l = arrayList;
        this.k = rh0Var;
        if (arrayList.size() != rh0Var.k.size()) {
            this.m = true;
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        if (!this.m) {
            vh0 vh0Var = this.n;
            rh0 rh0Var = this.k;
            if (vh0Var != null && collection.size() > 0) {
                this.n.z0(this.o, rh0Var);
                this.n = null;
            }
            rh0Var.k.addAll(i, c(collection));
            return this.l.addAll(i, collection);
        }
        lw.w("Inserting to a filtered List is not permitted");
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        vh0 vh0Var = this.n;
        rh0 rh0Var = this.k;
        if (vh0Var != null) {
            vh0Var.z0(this.o, rh0Var);
            this.n = null;
        }
        if (obj instanceof String) {
            rh0Var.f0(new li0((String) obj));
        } else {
            rh0Var.f0(((hi0) obj).G());
        }
        return this.l.add(obj);
    }
}
