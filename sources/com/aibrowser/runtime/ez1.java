package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ez1 implements Iterator, az2 {
    public final Iterator l;
    public Object n;
    public final /* synthetic */ fn5 o;
    public final /* synthetic */ byte k = 0;
    public int m = -1;

    public ez1(fz1 fz1Var) {
        this.o = fz1Var;
        this.l = fz1Var.a.iterator();
    }

    public void a() {
        Object next;
        fz1 fz1Var = (fz1) this.o;
        do {
            Iterator it = this.l;
            if (!it.hasNext()) {
                this.m = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) fz1Var.c.A(next)).booleanValue() != fz1Var.b);
        this.n = next;
        this.m = 1;
    }

    public void b() {
        Iterator it = this.l;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((k82) ((nj1) this.o).c).A(next)).booleanValue()) {
                this.m = 1;
                this.n = next;
                return;
            }
        }
        this.m = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.k) {
            case 0:
                if (this.m == -1) {
                    a();
                }
                return this.m == 1;
            default:
                if (this.m == -1) {
                    b();
                }
                return this.m == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.k) {
            case 0:
                if (this.m == -1) {
                    a();
                }
                if (this.m == 0) {
                    zu3.r();
                    return null;
                }
                Object obj = this.n;
                this.n = null;
                this.m = -1;
                return obj;
            default:
                if (this.m == -1) {
                    b();
                }
                if (this.m == 0) {
                    zu3.r();
                    return null;
                }
                Object obj2 = this.n;
                this.n = null;
                this.m = -1;
                return obj2;
        }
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

    public ez1(nj1 nj1Var) {
        this.o = nj1Var;
        this.l = nj1Var.b.iterator();
    }
}
