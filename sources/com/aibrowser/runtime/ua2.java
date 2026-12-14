package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ua2 implements Iterator, az2 {
    public Object k;
    public int l = -2;
    public final /* synthetic */ va2 m;

    public ua2(va2 va2Var) {
        this.m = va2Var;
    }

    public final void a() {
        Object objA;
        int i = this.l;
        va2 va2Var = this.m;
        if (i == -2) {
            objA = va2Var.a.a();
        } else {
            k82 k82Var = va2Var.b;
            Object obj = this.k;
            obj.getClass();
            objA = k82Var.A(obj);
        }
        this.k = objA;
        this.l = objA == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.l < 0) {
            a();
        }
        return this.l == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.l < 0) {
            a();
        }
        if (this.l == 0) {
            zu3.r();
            return null;
        }
        Object obj = this.k;
        obj.getClass();
        this.l = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
