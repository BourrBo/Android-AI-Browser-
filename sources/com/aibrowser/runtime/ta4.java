package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ta4 implements Iterator {
    public final long[] k;
    public final long[] l;
    public int m = 0;
    public long n;
    public long o;
    public final long p;

    public ta4(rh0 rh0Var) throws IOException {
        this.n = 0L;
        this.o = 0L;
        this.p = 0L;
        ArrayList arrayList = rh0Var.k;
        int size = arrayList.size() / 2;
        this.k = new long[size];
        this.l = new long[size];
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            th0 th0Var = (th0) it.next();
            if (!(th0Var instanceof bi0)) {
                lw.u("Xref stream must have integer in /Index array");
                throw null;
            }
            long j = ((bi0) th0Var).k;
            if (!it.hasNext()) {
                break;
            }
            th0 th0Var2 = (th0) it.next();
            if (!(th0Var2 instanceof bi0)) {
                lw.u("Xref stream must have integer in /Index array");
                throw null;
            }
            long j2 = ((bi0) th0Var2).k;
            this.k[i] = j;
            this.l[i] = j + j2;
            i++;
        }
        this.o = this.k[0];
        long[] jArr = this.l;
        this.n = jArr[0];
        this.p = jArr[i - 1];
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.o < this.p;
    }

    @Override // java.util.Iterator
    public final Long next() {
        long j = this.o;
        if (j >= this.p) {
            zu3.r();
            return null;
        }
        if (j < this.n) {
            this.o = 1 + j;
            return Long.valueOf(j);
        }
        int i = this.m + 1;
        this.m = i;
        long j2 = this.k[i];
        this.o = j2;
        this.n = this.l[i];
        this.o = 1 + j2;
        return Long.valueOf(j2);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
