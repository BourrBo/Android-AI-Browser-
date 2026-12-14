package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cg5 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;
    public final boolean g;
    public final long h;
    public final long i;
    public final long j;

    public cg5(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, long j, long j2, long j3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = z;
        this.g = z2;
        this.h = j;
        this.i = j2;
        this.j = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cg5)) {
            return false;
        }
        cg5 cg5Var = (cg5) obj;
        return qp2.o(this.a, cg5Var.a) && qp2.o(this.b, cg5Var.b) && qp2.o(this.c, cg5Var.c) && qp2.o(this.d, cg5Var.d) && qp2.o(this.e, cg5Var.e) && this.f == cg5Var.f && this.g == cg5Var.g && this.h == cg5Var.h && this.i == cg5Var.i && this.j == cg5Var.j;
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + gt2.g(this.i, gt2.g(this.h, gt2.f(gt2.f(ps4.c(ps4.c(ps4.c(ps4.c(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), 31, this.f), 31, this.g), 31), 31);
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("SearchConnectorEntity(id=", this.a, ", name=", this.b, ", baseUrl=");
        l8.o(sbR, this.c, ", categories=", this.d, ", certificatePins=");
        sbR.append(this.e);
        sbR.append(", authenticated=");
        sbR.append(this.f);
        sbR.append(", enabled=");
        sbR.append(this.g);
        sbR.append(", consentedAt=");
        sbR.append(this.h);
        sbR.append(", createdAt=");
        sbR.append(this.i);
        sbR.append(", updatedAt=");
        sbR.append(this.j);
        sbR.append(")");
        return sbR.toString();
    }
}
