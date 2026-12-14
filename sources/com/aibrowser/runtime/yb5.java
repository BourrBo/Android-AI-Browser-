package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yb5 {
    public final long a;
    public final String b;
    public final String c;
    public final String d;

    public yb5(long j, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yb5)) {
            return false;
        }
        yb5 yb5Var = (yb5) obj;
        return this.a == yb5Var.a && qp2.o(this.b, yb5Var.b) && qp2.o(this.c, yb5Var.c) && this.d.equals(yb5Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ps4.c(ps4.c(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SavedCredential(id=");
        sb.append(this.a);
        sb.append(", origin=");
        sb.append(this.b);
        l8.o(sb, ", username=", this.c, ", password=", this.d);
        sb.append(")");
        return sb.toString();
    }
}
