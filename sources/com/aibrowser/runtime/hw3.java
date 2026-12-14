package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class hw3 implements Iterator, az2 {
    public int k = -1;
    public boolean l;
    public final /* synthetic */ iw3 m;

    public hw3(iw3 iw3Var) {
        this.m = iw3Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.k + 1 < this.m.b.e();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            zu3.r();
            return null;
        }
        this.l = true;
        ax5 ax5Var = this.m.b;
        int i = this.k + 1;
        this.k = i;
        return (bw3) ax5Var.f(i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.l) {
            lw.r("You must call next() before you can remove an element");
            return;
        }
        ax5 ax5Var = this.m.b;
        ((bw3) ax5Var.f(this.k)).m = null;
        int i = this.k;
        Object[] objArr = ax5Var.m;
        Object obj = objArr[i];
        Object obj2 = qp2.g;
        if (obj != obj2) {
            objArr[i] = obj2;
            ax5Var.k = true;
        }
        this.k = i - 1;
        this.l = false;
    }
}
