package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jk1 {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final lk1 e;
    public final long f;
    public final long g;
    public final String h;
    public final Integer i;
    public final long j;
    public final long k;

    public jk1(long j, String str, String str2, String str3, lk1 lk1Var, long j2, long j3, String str4, Integer num, long j4, long j5) {
        str.getClass();
        str2.getClass();
        lk1Var.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = lk1Var;
        this.f = j2;
        this.g = j3;
        this.h = str4;
        this.i = num;
        this.j = j4;
        this.k = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jk1)) {
            return false;
        }
        jk1 jk1Var = (jk1) obj;
        return this.a == jk1Var.a && qp2.o(this.b, jk1Var.b) && qp2.o(this.c, jk1Var.c) && qp2.o(this.d, jk1Var.d) && this.e == jk1Var.e && this.f == jk1Var.f && this.g == jk1Var.g && qp2.o(this.h, jk1Var.h) && qp2.o(this.i, jk1Var.i) && this.j == jk1Var.j && this.k == jk1Var.k;
    }

    public final int hashCode() {
        int iC = ps4.c(ps4.c(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31);
        String str = this.d;
        int iG = gt2.g(this.g, gt2.g(this.f, (this.e.hashCode() + ((iC + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31), 31);
        String str2 = this.h;
        int iHashCode = (iG + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.i;
        return Long.hashCode(this.k) + gt2.g(this.j, (iHashCode + (num != null ? num.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DownloadRecord(systemId=");
        sb.append(this.a);
        sb.append(", url=");
        sb.append(this.b);
        l8.o(sb, ", fileName=", this.c, ", mimeType=", this.d);
        sb.append(", status=");
        sb.append(this.e);
        sb.append(", bytesDownloaded=");
        sb.append(this.f);
        sb.append(", totalBytes=");
        sb.append(this.g);
        sb.append(", localUri=");
        sb.append(this.h);
        sb.append(", failureReason=");
        sb.append(this.i);
        sb.append(", createdAt=");
        sb.append(this.j);
        return l8.k(sb, ", updatedAt=", this.k, ")");
    }
}
