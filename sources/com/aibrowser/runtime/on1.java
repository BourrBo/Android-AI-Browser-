package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class on1 implements Iterator, az2 {
    public final /* synthetic */ byte k = 0;
    public int l;
    public final Iterator m;

    public on1(u46 u46Var) {
        this.l = u46Var.b;
        this.m = u46Var.a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.k;
        Iterator it = this.m;
        switch (b) {
            case 0:
                break;
            default:
                return this.l > 0 && it.hasNext();
        }
        while (this.l > 0 && it.hasNext()) {
            it.next();
            this.l--;
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.k;
        Iterator it = this.m;
        switch (b) {
            case 0:
                break;
            default:
                int i = this.l;
                if (i != 0) {
                    this.l = i - 1;
                    return it.next();
                }
                zu3.r();
                return null;
        }
        while (this.l > 0 && it.hasNext()) {
            it.next();
            this.l--;
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.k) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public on1(pn1 pn1Var) {
        this.m = pn1Var.a.iterator();
        this.l = pn1Var.b;
    }
}
