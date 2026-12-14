package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dj5 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public dj5(String str, String str2, String str3, String str4, String str5, String str6) {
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
        this.f = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dj5)) {
            return false;
        }
        dj5 dj5Var = (dj5) obj;
        return qp2.o(this.a, dj5Var.a) && qp2.o(this.b, dj5Var.b) && qp2.o(this.c, dj5Var.c) && qp2.o(this.d, dj5Var.d) && qp2.o(this.e, dj5Var.e) && qp2.o(this.f, dj5Var.f);
    }

    public final int hashCode() {
        int iC = ps4.c(ps4.c(ps4.c(ps4.c(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31);
        String str = this.f;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("SearchWorkspaceDraft(name=", this.a, ", query=", this.b, ", category=");
        l8.o(sbR, this.c, ", timeRange=", this.d, ", language=");
        sbR.append(this.e);
        sbR.append(", domain=");
        sbR.append(this.f);
        sbR.append(")");
        return sbR.toString();
    }
}
