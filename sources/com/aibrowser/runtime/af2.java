package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class af2 {
    public final long a;
    public final String b;
    public final String c;
    public final long d;
    public final int e;

    public af2(int i, long j, long j2, String str, String str2) {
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
        if (!(obj instanceof af2)) {
            return false;
        }
        af2 af2Var = (af2) obj;
        return this.a == af2Var.a && qp2.o(this.b, af2Var.b) && qp2.o(this.c, af2Var.c) && this.d == af2Var.d && this.e == af2Var.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + gt2.g(this.d, ps4.c(ps4.c(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), 31);
    }

    public final String toString() {
        return "HistoryEntry(id=" + this.a + ", url=" + this.b + ", title=" + this.c + ", lastVisitedAt=" + this.d + ", visitCount=" + this.e + ")";
    }
}
