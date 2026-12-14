package com.aibrowser.runtime;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class zy5 implements ListIterator, az2 {
    public final cw5 k;
    public int l;
    public int m = -1;
    public int n;

    public zy5(cw5 cw5Var, int i) {
        this.k = cw5Var;
        this.l = i - 1;
        this.n = t60.C(cw5Var);
    }

    public final void a() {
        if (t60.C(this.k) == this.n) {
            return;
        }
        lw.c();
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i = this.l + 1;
        cw5 cw5Var = this.k;
        cw5Var.add(i, obj);
        this.m = -1;
        this.l++;
        this.n = t60.C(cw5Var);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.l < this.k.size() - 1;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.l >= 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        int i = this.l + 1;
        this.m = i;
        cw5 cw5Var = this.k;
        t60.X(i, cw5Var.size());
        Object obj = cw5Var.get(i);
        this.l = i;
        return obj;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.l + 1;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        int i = this.l;
        cw5 cw5Var = this.k;
        t60.X(i, cw5Var.size());
        int i2 = this.l;
        this.m = i2;
        Object obj = cw5Var.get(i2);
        this.l--;
        return obj;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.l;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i = this.m;
        cw5 cw5Var = this.k;
        cw5Var.remove(i);
        this.l--;
        this.m = -1;
        this.n = t60.C(cw5Var);
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i = this.m;
        if (i < 0) {
            lw.r("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
            return;
        }
        cw5 cw5Var = this.k;
        cw5Var.set(i, obj);
        this.n = t60.C(cw5Var);
    }
}
