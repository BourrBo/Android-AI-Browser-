package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ze2 {
    public final long a;
    public final String b;
    public final String c;
    public final long d;
    public final int e;

    public ze2(int i, long j, long j2, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = j2;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ze2)) {
            return false;
        }
        ze2 ze2Var = (ze2) obj;
        return this.a == ze2Var.a && qp2.o(this.b, ze2Var.b) && qp2.o(this.c, ze2Var.c) && this.d == ze2Var.d && this.e == ze2Var.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + gt2.g(this.d, ps4.c(ps4.c(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), 31);
    }

    public final String toString() {
        return "HistoryEntity(id=" + this.a + ", url=" + this.b + ", title=" + this.c + ", lastVisitedAt=" + this.d + ", visitCount=" + this.e + ")";
    }
}
