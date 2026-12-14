package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mk7 extends ck7 {
    public final transient sk7 o;
    public final transient pk7 p;

    public mk7(sk7 sk7Var, pk7 pk7Var) {
        super((byte) 0);
        this.o = sk7Var;
        this.p = pk7Var;
    }

    @Override // com.aibrowser.runtime.jj7
    public final int a(Object[] objArr) {
        return this.p.a(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.o.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.p.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.o.p;
    }
}
