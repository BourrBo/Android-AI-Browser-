package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gf6 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public gf6(long j, long j2, long j3, long j4, long j5, long j6) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof gf6)) {
            return false;
        }
        gf6 gf6Var = (gf6) obj;
        long j = gf6Var.a;
        int i = ps0.h;
        return pl6.a(this.a, j) && pl6.a(this.b, gf6Var.b) && pl6.a(this.c, gf6Var.c) && pl6.a(this.d, gf6Var.d) && pl6.a(this.e, gf6Var.e) && pl6.a(this.f, gf6Var.f);
    }

    public final int hashCode() {
        int i = ps0.h;
        return Long.hashCode(this.f) + gt2.g(this.e, gt2.g(this.d, gt2.g(this.c, gt2.g(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31);
    }
}
