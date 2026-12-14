package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class s50 {
    public final long a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;

    public s50(long j, String str, String str2, long j2, long j3) {
        str.getClass();
        str2.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = j2;
        this.e = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s50)) {
            return false;
        }
        s50 s50Var = (s50) obj;
        return this.a == s50Var.a && qp2.o(this.b, s50Var.b) && qp2.o(this.c, s50Var.c) && this.d == s50Var.d && this.e == s50Var.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + gt2.g(this.d, ps4.c(ps4.c(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BookmarkEntity(id=");
        sb.append(this.a);
        sb.append(", url=");
        sb.append(this.b);
        sb.append(", title=");
        sb.append(this.c);
        sb.append(", createdAt=");
        sb.append(this.d);
        return l8.k(sb, ", updatedAt=", this.e, ")");
    }

    public /* synthetic */ s50(String str, String str2, long j, long j2) {
        this(0L, str, str2, j, j2);
    }
}
