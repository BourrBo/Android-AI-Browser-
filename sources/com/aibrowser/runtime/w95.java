package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class w95 implements Iterator {
    public final wa4 k;
    public rf0 l;
    public int m;

    public w95(x95 x95Var) {
        wa4 wa4Var = new wa4(x95Var);
        this.k = wa4Var;
        this.l = new rf0(wa4Var.b());
        this.m = x95Var.l;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.m > 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.l.hasNext()) {
            this.l = new rf0(this.k.b());
        }
        this.m--;
        return Byte.valueOf(this.l.a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
