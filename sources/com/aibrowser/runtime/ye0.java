package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ye0 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public ye0(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ye0)) {
            return false;
        }
        ye0 ye0Var = (ye0) obj;
        long j = ye0Var.a;
        int i = ps0.h;
        return pl6.a(this.a, j) && pl6.a(this.b, ye0Var.b) && pl6.a(this.c, ye0Var.c) && pl6.a(this.d, ye0Var.d);
    }

    public final int hashCode() {
        int i = ps0.h;
        return Long.hashCode(this.d) + gt2.g(this.c, gt2.g(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }
}
