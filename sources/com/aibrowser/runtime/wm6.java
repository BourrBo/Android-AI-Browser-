package com.aibrowser.runtime;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wm6 extends AbstractList implements RandomAccess, cc3 {
    public final bc3 k;

    public wm6(bc3 bc3Var) {
        this.k = bc3Var;
    }

    @Override // com.aibrowser.runtime.cc3
    public final wf0 L(int i) {
        return this.k.L(i);
    }

    @Override // com.aibrowser.runtime.cc3
    public final List d() {
        return Collections.unmodifiableList(this.k.k);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return (String) this.k.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        vm6 vm6Var = new vm6();
        vm6Var.k = this.k.iterator();
        return vm6Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        um6 um6Var = new um6();
        um6Var.k = this.k.listIterator(i);
        return um6Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.k.size();
    }

    @Override // com.aibrowser.runtime.cc3
    public final void x(eg3 eg3Var) {
        throw new UnsupportedOperationException();
    }

    @Override // com.aibrowser.runtime.cc3
    public final wm6 T() {
        return this;
    }
}
