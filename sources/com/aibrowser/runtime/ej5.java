package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ej5 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final long h;
    public final long i;

    public ej5(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, long j2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = j;
        this.i = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ej5)) {
            return false;
        }
        ej5 ej5Var = (ej5) obj;
        return qp2.o(this.a, ej5Var.a) && qp2.o(this.b, ej5Var.b) && qp2.o(this.c, ej5Var.c) && qp2.o(this.d, ej5Var.d) && qp2.o(this.e, ej5Var.e) && qp2.o(this.f, ej5Var.f) && qp2.o(this.g, ej5Var.g) && this.h == ej5Var.h && this.i == ej5Var.i;
    }

    public final int hashCode() {
        int iC = ps4.c(ps4.c(ps4.c(ps4.c(ps4.c(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31);
        String str = this.g;
        return Long.hashCode(this.i) + gt2.g(this.h, (iC + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("SearchWorkspaceEntity(id=", this.a, ", name=", this.b, ", query=");
        l8.o(sbR, this.c, ", category=", this.d, ", timeRange=");
        l8.o(sbR, this.e, ", language=", this.f, ", domain=");
        sbR.append(this.g);
        sbR.append(", createdAt=");
        sbR.append(this.h);
        return l8.k(sbR, ", updatedAt=", this.i, ")");
    }
}
