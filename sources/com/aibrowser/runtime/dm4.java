package com.aibrowser.runtime;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dm4 extends g1 {
    public final /* synthetic */ byte k;
    public final Object l;

    public /* synthetic */ dm4(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    @Override // com.aibrowser.runtime.g1
    public final int a() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                return ((yl4) obj).o;
            case 1:
                return ((yl4) obj).o;
            default:
                return ((vk3) obj).s;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.k) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        switch (this.k) {
            case 2:
                collection.getClass();
                throw new UnsupportedOperationException();
            default:
                return super.addAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((yl4) obj).clear();
                break;
            case 1:
                ((yl4) obj).clear();
                break;
            default:
                ((vk3) obj).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.k;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    yl4 yl4Var = (yl4) this.l;
                    Object obj3 = yl4Var.get(entry.getKey());
                    if (obj3 != null) {
                        return obj3.equals(entry.getValue());
                    }
                    if (entry.getValue() == null && yl4Var.containsKey(entry.getKey())) {
                        return true;
                    }
                }
                return false;
            case 1:
                return ((yl4) obj2).containsKey(obj);
            default:
                return ((vk3) obj2).containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        switch (this.k) {
            case 2:
                return ((vk3) this.l).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.k;
        byte b2 = 0;
        Object obj = this.l;
        switch (b) {
            case 0:
                return new em4((yl4) obj);
            case 1:
                yl4 yl4Var = (yl4) obj;
                kh6[] kh6VarArr = new kh6[8];
                for (int i = 0; i < 8; i++) {
                    kh6VarArr[i] = new mh6((byte) 0);
                }
                return new fm4(yl4Var, kh6VarArr);
            default:
                return new uk3((vk3) obj, b2);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.k;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return ((yl4) this.l).remove(entry.getKey(), entry.getValue());
            case 1:
                yl4 yl4Var = (yl4) obj2;
                if (!yl4Var.containsKey(obj)) {
                    return false;
                }
                yl4Var.remove(obj);
                return true;
            default:
                vk3 vk3Var = (vk3) obj2;
                vk3Var.c();
                int iG = vk3Var.g(obj);
                if (iG < 0) {
                    return false;
                }
                vk3Var.k(iG);
                return true;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        switch (this.k) {
            case 2:
                collection.getClass();
                ((vk3) this.l).c();
                return super.removeAll(collection);
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        switch (this.k) {
            case 2:
                collection.getClass();
                ((vk3) this.l).c();
                break;
        }
        return super.retainAll(collection);
    }
}
