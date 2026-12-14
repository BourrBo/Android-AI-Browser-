package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qt2 extends fu2 implements Iterable {
    public final ArrayList k = new ArrayList();

    @Override // com.aibrowser.runtime.fu2
    public final String b() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        if (size == 1) {
            return ((fu2) arrayList.get(0)).b();
        }
        lw.r(ps4.h(size, "Array must have size 1, but has size "));
        return null;
    }

    public final void c(fu2 fu2Var) {
        if (fu2Var == null) {
            fu2Var = vu2.k;
        }
        this.k.add(fu2Var);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof qt2) && ((qt2) obj).k.equals(this.k);
        }
        return true;
    }

    public final int hashCode() {
        return this.k.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.k.iterator();
    }
}
