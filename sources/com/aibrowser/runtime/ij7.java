package com.aibrowser.runtime;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ij7 extends AbstractSet {
    public final /* synthetic */ byte k = 0;
    public final Map l;

    public ij7(nk7 nk7Var, Map map) {
        map.getClass();
        this.l = map;
    }

    public final boolean a(Collection collection) {
        return nd8.b(this, collection);
    }

    public final boolean b(Collection collection) {
        collection.getClass();
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.k) {
            case 0:
                ((nj7) this.l).clear();
                break;
            default:
                Iterator it = iterator();
                while (true) {
                    wa4 wa4Var = (wa4) it;
                    if (wa4Var.hasNext()) {
                        wa4Var.next();
                        wa4Var.remove();
                    }
                    break;
                }
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.k;
        Map map = this.l;
        switch (b) {
            case 0:
                Set setEntrySet = ((nj7) map).m.entrySet();
                setEntrySet.getClass();
                try {
                    return setEntrySet.contains(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            default:
                return map.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.k) {
            case 1:
                return this.l.keySet().containsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        switch (this.k) {
            case 1:
                return this == obj || this.l.keySet().equals(obj);
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public int hashCode() {
        switch (this.k) {
            case 1:
                return this.l.keySet().hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        byte b = this.k;
        Map map = this.l;
        switch (b) {
            case 0:
                return ((nj7) map).isEmpty();
            default:
                return map.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.k;
        Map map = this.l;
        switch (b) {
            case 0:
                return new mc4((nj7) map);
            default:
                return new wa4(this, map.entrySet().iterator());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Object objRemove;
        byte b = this.k;
        Map map = this.l;
        switch (b) {
            case 0:
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                Object key = entry.getKey();
                xl7 xl7Var = ((nj7) map).n.m;
                xl7Var.getClass();
                try {
                    objRemove = xl7Var.remove(key);
                    break;
                } catch (ClassCastException | NullPointerException unused) {
                    objRemove = null;
                }
                Collection collection = (Collection) objRemove;
                if (collection != null) {
                    collection.size();
                    collection.clear();
                }
                return true;
            default:
                Collection collection2 = (Collection) map.remove(obj);
                if (collection2 == null) {
                    return false;
                }
                int size = collection2.size();
                collection2.clear();
                return size > 0;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        switch (this.k) {
            case 0:
                try {
                    if (collection != null) {
                        return nd8.b(this, collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused) {
                    Iterator it = collection.iterator();
                    boolean zRemove = false;
                    while (it.hasNext()) {
                        zRemove |= remove(it.next());
                    }
                    return zRemove;
                }
            default:
                return a(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        int iCeil;
        switch (this.k) {
            case 0:
                try {
                    if (collection != null) {
                        return b(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused) {
                    int size = collection.size();
                    if (size >= 3) {
                        iCeil = size < 1073741824 ? (int) Math.ceil(((double) size) / 0.75d) : Integer.MAX_VALUE;
                    } else {
                        if (size < 0) {
                            lw.n(ps4.h(size, "expectedSize cannot be negative but was: "));
                            return false;
                        }
                        iCeil = size + 1;
                    }
                    HashSet hashSet = new HashSet(iCeil);
                    for (Object obj : collection) {
                        if (contains(obj) && (obj instanceof Map.Entry)) {
                            hashSet.add(((Map.Entry) obj).getKey());
                        }
                    }
                    nk7 nk7Var = ((nj7) this.l).n;
                    ij7 ij7Var = nk7Var.k;
                    if (ij7Var == null) {
                        ij7Var = new ij7(nk7Var, nk7Var.m);
                        nk7Var.k = ij7Var;
                    }
                    return ij7Var.retainAll(hashSet);
                }
            default:
                return b(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.k;
        Map map = this.l;
        switch (b) {
            case 0:
                return ((nj7) map).m.size();
            default:
                return map.size();
        }
    }

    public ij7(nj7 nj7Var) {
        this.l = nj7Var;
    }
}
