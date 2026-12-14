package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class g36 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final long l;
    public final long m;
    public final long n;
    public final long o;
    public final long p;

    public g36(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
        this.i = j9;
        this.j = j10;
        this.k = j11;
        this.l = j12;
        this.m = j13;
        this.n = j14;
        this.o = j15;
        this.p = j16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof g36)) {
            return false;
        }
        g36 g36Var = (g36) obj;
        long j = g36Var.a;
        int i = ps0.h;
        return pl6.a(this.a, j) && pl6.a(this.b, g36Var.b) && pl6.a(this.c, g36Var.c) && pl6.a(this.d, g36Var.d) && pl6.a(this.e, g36Var.e) && pl6.a(this.f, g36Var.f) && pl6.a(this.g, g36Var.g) && pl6.a(this.h, g36Var.h) && pl6.a(this.i, g36Var.i) && pl6.a(this.j, g36Var.j) && pl6.a(this.k, g36Var.k) && pl6.a(this.l, g36Var.l) && pl6.a(this.m, g36Var.m) && pl6.a(this.n, g36Var.n) && pl6.a(this.o, g36Var.o) && pl6.a(this.p, g36Var.p);
    }

    public final int hashCode() {
        int i = ps0.h;
        return Long.hashCode(this.p) + gt2.g(this.o, gt2.g(this.n, gt2.g(this.m, gt2.g(this.l, gt2.g(this.k, gt2.g(this.j, gt2.g(this.i, gt2.g(this.h, gt2.g(this.g, gt2.g(this.f, gt2.g(this.e, gt2.g(this.d, gt2.g(this.c, gt2.g(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
