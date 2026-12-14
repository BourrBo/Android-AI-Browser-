package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class gm0 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public gm0(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof gm0)) {
            return false;
        }
        gm0 gm0Var = (gm0) obj;
        long j = gm0Var.a;
        int i = ps0.h;
        return pl6.a(this.a, j) && pl6.a(this.b, gm0Var.b) && pl6.a(this.c, gm0Var.c) && pl6.a(this.d, gm0Var.d);
    }

    public final int hashCode() {
        int i = ps0.h;
        return Long.hashCode(this.d) + gt2.g(this.c, gt2.g(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }
}
