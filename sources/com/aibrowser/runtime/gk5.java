package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class gk5 {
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

    public gk5(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13) {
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
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof gk5)) {
            return false;
        }
        gk5 gk5Var = (gk5) obj;
        long j = gk5Var.a;
        int i = ps0.h;
        return pl6.a(this.a, j) && pl6.a(this.b, gk5Var.b) && pl6.a(this.c, gk5Var.c) && pl6.a(this.d, gk5Var.d) && pl6.a(this.e, gk5Var.e) && pl6.a(this.f, gk5Var.f) && pl6.a(this.g, gk5Var.g) && pl6.a(this.h, gk5Var.h) && pl6.a(this.i, gk5Var.i) && pl6.a(this.j, gk5Var.j) && pl6.a(this.k, gk5Var.k) && pl6.a(this.l, gk5Var.l) && pl6.a(this.m, gk5Var.m);
    }

    public final int hashCode() {
        int i = ps0.h;
        return Long.hashCode(this.m) + gt2.g(this.l, gt2.g(this.k, gt2.g(this.j, gt2.g(this.i, gt2.g(this.h, gt2.g(this.g, gt2.g(this.f, gt2.g(this.e, gt2.g(this.d, gt2.g(this.c, gt2.g(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
