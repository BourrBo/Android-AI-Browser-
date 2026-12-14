package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class h02 implements Iterator, az2 {
    public final Iterator k;
    public Iterator l;
    public byte m;
    public final /* synthetic */ i02 n;

    public h02(i02 i02Var) {
        this.n = i02Var;
        this.k = i02Var.a.iterator();
    }

    public final boolean a() {
        Iterator it;
        Iterator it2 = this.l;
        if (it2 != null && it2.hasNext()) {
            this.m = (byte) 1;
            return true;
        }
        do {
            Iterator it3 = this.k;
            if (!it3.hasNext()) {
                this.m = (byte) 2;
                this.l = null;
                return false;
            }
            Object next = it3.next();
            i02 i02Var = this.n;
            it = (Iterator) i02Var.c.A(i02Var.b.A(next));
        } while (!it.hasNext());
        this.l = it;
        this.m = (byte) 1;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.m;
        if (b == 1) {
            return true;
        }
        if (b == 2) {
            return false;
        }
        return a();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.m;
        if (b == 2) {
            zu3.r();
            return null;
        }
        if (b == 0 && !a()) {
            zu3.r();
            return null;
        }
        this.m = (byte) 0;
        Iterator it = this.l;
        it.getClass();
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
