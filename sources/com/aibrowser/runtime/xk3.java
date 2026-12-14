package com.aibrowser.runtime;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xk3 extends AbstractCollection implements Collection, bz2 {
    public final /* synthetic */ byte k;
    public final Object l;

    public /* synthetic */ xk3(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.k) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        switch (this.k) {
            case 0:
                collection.getClass();
                throw new UnsupportedOperationException();
            default:
                return super.addAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((vk3) obj).clear();
                break;
            default:
                ((yl4) obj).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.k;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                return ((vk3) obj2).containsValue(obj);
            default:
                return ((yl4) obj2).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.k) {
            case 0:
                return ((vk3) this.l).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.k;
        Object obj = this.l;
        byte b2 = 1;
        switch (b) {
            case 0:
                return new uk3((vk3) obj, b2);
            default:
                yl4 yl4Var = (yl4) obj;
                kh6[] kh6VarArr = new kh6[8];
                for (int i = 0; i < 8; i++) {
                    kh6VarArr[i] = new mh6((byte) 1);
                }
                return new fm4(yl4Var, kh6VarArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.k) {
            case 0:
                vk3 vk3Var = (vk3) this.l;
                vk3Var.c();
                int iH = vk3Var.h(obj);
                if (iH < 0) {
                    return false;
                }
                vk3Var.k(iH);
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.k) {
            case 0:
                collection.getClass();
                ((vk3) this.l).c();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.k) {
            case 0:
                collection.getClass();
                ((vk3) this.l).c();
                break;
        }
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                return ((vk3) obj).s;
            default:
                return ((yl4) obj).o;
        }
    }
}
