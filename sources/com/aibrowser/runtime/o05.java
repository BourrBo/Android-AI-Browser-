package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class o05 {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;

    public o05(long j, String str, String str2, String str3, long j2) {
        str.getClass();
        str2.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o05)) {
            return false;
        }
        o05 o05Var = (o05) obj;
        return this.a == o05Var.a && qp2.o(this.b, o05Var.b) && qp2.o(this.c, o05Var.c) && qp2.o(this.d, o05Var.d) && this.e == o05Var.e;
    }

    public final int hashCode() {
        int iC = ps4.c(ps4.c(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31);
        String str = this.d;
        return Long.hashCode(this.e) + ((iC + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecentlyClosedTab(id=");
        sb.append(this.a);
        sb.append(", url=");
        sb.append(this.b);
        l8.o(sb, ", title=", this.c, ", groupName=", this.d);
        return l8.k(sb, ", closedAt=", this.e, ")");
    }
}
