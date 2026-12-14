package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class um4 {
    public int k;
    public int l;
    public long m = 0;
    public long n = vm4.b;
    public long o = 0;

    public Object J() {
        return null;
    }

    public int W(cb cbVar) {
        return Integer.MIN_VALUE;
    }

    public int a0() {
        return (int) (this.m & 4294967295L);
    }

    public int b0() {
        return (int) (this.m >> 32);
    }

    public final void d0() {
        this.k = et2.o((int) (this.m >> 32), tz0.j(this.n), tz0.h(this.n));
        int iO = et2.o((int) (this.m & 4294967295L), tz0.i(this.n), tz0.g(this.n));
        this.l = iO;
        int i = this.k;
        long j = this.m;
        this.o = (((long) ((i - ((int) (j >> 32))) / 2)) << 32) | (4294967295L & ((long) ((iO - ((int) (j & 4294967295L))) / 2)));
    }

    public final void j0(long j) {
        if (eo2.a(this.m, j)) {
            return;
        }
        this.m = j;
        d0();
    }

    public final void k0(long j) {
        if (tz0.b(this.n, j)) {
            return;
        }
        this.n = j;
        d0();
    }

    public void h0(long j, float f, k82 k82Var) {
    }
}
