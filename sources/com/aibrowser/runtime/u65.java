package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class u65 extends a1 {
    public final List k;

    public u65(List list) {
        list.getClass();
        this.k = list;
    }

    @Override // com.aibrowser.runtime.g0
    public final int a() {
        return this.k.size();
    }

    @Override // java.util.List
    public final Object get(int i) {
        return this.k.get(is0.V0(i, this));
    }

    @Override // com.aibrowser.runtime.a1, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new t65(this, 0);
    }

    @Override // com.aibrowser.runtime.a1, java.util.List
    public final ListIterator listIterator() {
        return new t65(this, 0);
    }

    @Override // com.aibrowser.runtime.a1, java.util.List
    public final ListIterator listIterator(int i) {
        return new t65(this, i);
    }
}
