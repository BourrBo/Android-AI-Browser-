package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q24 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final long f;

    public q24(String str, String str2, String str3, String str4, long j, long j2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = j;
        this.f = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q24)) {
            return false;
        }
        q24 q24Var = (q24) obj;
        return qp2.o(this.a, q24Var.a) && qp2.o(this.b, q24Var.b) && qp2.o(this.c, q24Var.c) && qp2.o(this.d, q24Var.d) && this.e == q24Var.e && this.f == q24Var.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + gt2.g(this.e, ps4.c(ps4.c(ps4.c(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), 31);
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("OfflinePageEntity(id=", this.a, ", url=", this.b, ", title=");
        l8.o(sbR, this.c, ", archivePath=", this.d, ", sizeBytes=");
        sbR.append(this.e);
        return l8.k(sbR, ", createdAt=", this.f, ")");
    }
}
