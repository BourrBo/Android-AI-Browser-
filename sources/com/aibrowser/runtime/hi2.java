package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hi2 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public hi2(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof hi2)) {
            return false;
        }
        hi2 hi2Var = (hi2) obj;
        long j = hi2Var.a;
        int i = ps0.h;
        return pl6.a(this.a, j) && pl6.a(this.b, hi2Var.b) && pl6.a(this.c, hi2Var.c) && pl6.a(this.d, hi2Var.d);
    }

    public final int hashCode() {
        int i = ps0.h;
        return Long.hashCode(this.d) + gt2.g(this.c, gt2.g(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }
}
