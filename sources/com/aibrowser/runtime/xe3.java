package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xe3 implements Iterator {
    public ze3 k;
    public ze3 l = null;
    public int m;
    public final /* synthetic */ af3 n;
    public final /* synthetic */ byte o;

    public xe3(af3 af3Var, byte b) {
        this.o = b;
        this.n = af3Var;
        this.k = af3Var.o.n;
        this.m = af3Var.n;
    }

    public final ze3 a() {
        ze3 ze3Var = this.k;
        af3 af3Var = this.n;
        if (ze3Var == af3Var.o) {
            zu3.r();
            return null;
        }
        if (af3Var.n != this.m) {
            lw.c();
            return null;
        }
        this.k = ze3Var.n;
        this.l = ze3Var;
        return ze3Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.k != this.n.o;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.o) {
            case 0:
                return a();
            default:
                return a().p;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        ze3 ze3Var = this.l;
        if (ze3Var == null) {
            throw new IllegalStateException();
        }
        af3 af3Var = this.n;
        af3Var.c(ze3Var, true);
        this.l = null;
        this.m = af3Var.n;
    }
}
