package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class no0 {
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

    public no0(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12) {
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
    }

    public static qx5 a(ke6 ke6Var, z92 z92Var) {
        if (ke6Var == ke6.l) {
            z92Var.W(1539262271);
            qx5 qx5VarA = vp2.A(qr3.n, z92Var);
            z92Var.p(false);
            return qx5VarA;
        }
        z92Var.W(1539355581);
        qx5 qx5VarA2 = vp2.A(qr3.m, z92Var);
        z92Var.p(false);
        return qx5VarA2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof no0)) {
            return false;
        }
        no0 no0Var = (no0) obj;
        long j = no0Var.a;
        int i = ps0.h;
        return pl6.a(this.a, j) && pl6.a(this.b, no0Var.b) && pl6.a(this.c, no0Var.c) && pl6.a(this.d, no0Var.d) && pl6.a(this.e, no0Var.e) && pl6.a(this.f, no0Var.f) && pl6.a(this.g, no0Var.g) && pl6.a(this.h, no0Var.h) && pl6.a(this.i, no0Var.i) && pl6.a(this.j, no0Var.j) && pl6.a(this.k, no0Var.k) && pl6.a(this.l, no0Var.l);
    }

    public final int hashCode() {
        int i = ps0.h;
        return Long.hashCode(this.l) + gt2.g(this.k, gt2.g(this.j, gt2.g(this.i, gt2.g(this.h, gt2.g(this.g, gt2.g(this.f, gt2.g(this.e, gt2.g(this.d, gt2.g(this.c, gt2.g(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
