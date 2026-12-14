package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ap0 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    public ap0(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
    }

    public final long a(boolean z) {
        return z ? this.a : this.e;
    }

    public final long b(boolean z) {
        return z ? this.b : this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ap0)) {
            return false;
        }
        ap0 ap0Var = (ap0) obj;
        long j = ap0Var.a;
        int i = ps0.h;
        return pl6.a(this.a, j) && pl6.a(this.b, ap0Var.b) && pl6.a(this.c, ap0Var.c) && pl6.a(this.d, ap0Var.d) && pl6.a(this.e, ap0Var.e) && pl6.a(this.f, ap0Var.f) && pl6.a(this.g, ap0Var.g) && pl6.a(this.h, ap0Var.h);
    }

    public final int hashCode() {
        int i = ps0.h;
        return Long.hashCode(this.h) + gt2.g(this.g, gt2.g(this.f, gt2.g(this.e, gt2.g(this.d, gt2.g(this.c, gt2.g(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31);
    }
}
