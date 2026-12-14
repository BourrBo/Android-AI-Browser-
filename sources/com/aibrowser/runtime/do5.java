package com.aibrowser.runtime;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class do5 extends g1 implements Serializable {
    public static final do5 l = new do5(vk3.x);
    public final vk3 k;

    public do5() {
        this.k = new vk3();
    }

    @Override // com.aibrowser.runtime.g1
    public final int a() {
        return this.k.s;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        return this.k.a(obj) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        collection.getClass();
        this.k.c();
        return super.addAll(collection);
    }

    public final do5 b() {
        vk3 vk3Var = this.k;
        vk3Var.b();
        return vk3Var.s > 0 ? this : l;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.k.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.k.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.k.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new uk3(this.k, (byte) 0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        vk3 vk3Var = this.k;
        vk3Var.c();
        int iG = vk3Var.g(obj);
        if (iG < 0) {
            return false;
        }
        vk3Var.k(iG);
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        this.k.c();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        this.k.c();
        return super.retainAll(collection);
    }

    public do5(vk3 vk3Var) {
        vk3Var.getClass();
        this.k = vk3Var;
    }
}
