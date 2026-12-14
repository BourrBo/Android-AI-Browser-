package com.aibrowser.runtime;

import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pl7 extends AbstractCollection {
    public final /* synthetic */ byte k = 1;
    public final AbstractMap l;

    public pl7(nj7 nj7Var) {
        this.l = nj7Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        byte b = this.k;
        AbstractMap abstractMap = this.l;
        switch (b) {
            case 0:
                ((xl7) abstractMap).clear();
                break;
            default:
                ((nj7) abstractMap).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        switch (this.k) {
            case 1:
                return ((nj7) this.l).containsValue(obj);
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.k) {
            case 1:
                return ((nj7) this.l).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.k;
        AbstractMap abstractMap = this.l;
        switch (b) {
            case 0:
                xl7 xl7Var = (xl7) abstractMap;
                Map mapD = xl7Var.d();
                return mapD != null ? mapD.values().iterator() : new wk7(xl7Var, (byte) 2);
            default:
                return new vn7(((nj7) abstractMap).entrySet().iterator());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.k) {
            case 1:
                nj7 nj7Var = (nj7) this.l;
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    for (Map.Entry entry : nj7Var.entrySet()) {
                        if (yd8.c(obj, entry.getValue())) {
                            nj7Var.remove(entry.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.k) {
            case 1:
                nj7 nj7Var = (nj7) this.l;
                try {
                    if (collection != null) {
                        return super.removeAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : nj7Var.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return nj7Var.n.b().removeAll(hashSet);
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.k) {
            case 1:
                nj7 nj7Var = (nj7) this.l;
                try {
                    if (collection != null) {
                        return super.retainAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : nj7Var.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return nj7Var.n.b().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        byte b = this.k;
        AbstractMap abstractMap = this.l;
        switch (b) {
            case 0:
                return ((xl7) abstractMap).size();
            default:
                return ((nj7) abstractMap).m.size();
        }
    }

    public pl7(xl7 xl7Var) {
        this.l = xl7Var;
    }
}
