package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xg5 {
    public final long a;
    public final String b;
    public final long c;

    public xg5(long j, long j2, String str) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = j2;
    }

    public final long a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final long c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xg5)) {
            return false;
        }
        xg5 xg5Var = (xg5) obj;
        return this.a == xg5Var.a && qp2.o(this.b, xg5Var.b) && this.c == xg5Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + ps4.c(Long.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchHistoryEntity(id=");
        sb.append(this.a);
        sb.append(", query=");
        sb.append(this.b);
        return l8.k(sb, ", searchedAt=", this.c, ")");
    }
}
