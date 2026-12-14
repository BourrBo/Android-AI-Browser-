package com.aibrowser.runtime;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i1 extends a1 {
    public abstract i1 b(int i, Object obj);

    public abstract i1 c(Object obj);

    @Override // com.aibrowser.runtime.g0, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.aibrowser.runtime.g0, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public i1 e(Collection collection) {
        mm4 mm4VarF = f();
        mm4VarF.addAll(collection);
        return mm4VarF.c();
    }

    public abstract mm4 f();

    public abstract i1 g(h1 h1Var);

    public abstract i1 h(int i);

    public abstract i1 i(int i, Object obj);

    @Override // com.aibrowser.runtime.a1, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // com.aibrowser.runtime.a1, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // com.aibrowser.runtime.a1, java.util.List
    public final List subList(int i, int i2) {
        return new tj2(this, i, i2);
    }
}
