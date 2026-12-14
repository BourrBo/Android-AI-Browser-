package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wk7 implements Iterator {
    public int k;
    public int l;
    public int m;
    public final /* synthetic */ xl7 n;
    public final /* synthetic */ byte o;
    public final /* synthetic */ xl7 p;

    public wk7(xl7 xl7Var, byte b) {
        this.o = b;
        this.p = xl7Var;
        this.n = xl7Var;
        this.k = xl7Var.o;
        this.l = xl7Var.isEmpty() ? -1 : 0;
        this.m = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.l >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object ml7Var;
        xl7 xl7Var = this.n;
        if (xl7Var.o != this.k) {
            lw.c();
            return null;
        }
        if (!hasNext()) {
            zu3.r();
            return null;
        }
        int i = this.l;
        this.m = i;
        byte b = this.o;
        xl7 xl7Var2 = this.p;
        switch (b) {
            case 0:
                Object obj = xl7.t;
                ml7Var = xl7Var2.b()[i];
                break;
            case 1:
                ml7Var = new ml7(xl7Var2, i);
                break;
            default:
                Object obj2 = xl7.t;
                ml7Var = xl7Var2.c()[i];
                break;
        }
        int i2 = this.l + 1;
        if (i2 >= xl7Var.p) {
            i2 = -1;
        }
        this.l = i2;
        return ml7Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        xl7 xl7Var = this.n;
        int i = xl7Var.o;
        int i2 = this.k;
        if (i != i2) {
            lw.c();
            return;
        }
        int i3 = this.m;
        if (!(i3 >= 0)) {
            lw.r("no calls to next() since the last call to remove()");
            return;
        }
        this.k = i2 + 32;
        xl7Var.remove(xl7Var.b()[i3]);
        this.l--;
        this.m = -1;
    }
}
