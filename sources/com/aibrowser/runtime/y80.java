package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y80 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final String f;

    public y80(String str, String str2, String str3, String str4, long j, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = j;
        this.f = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y80)) {
            return false;
        }
        y80 y80Var = (y80) obj;
        return this.a.equals(y80Var.a) && this.b.equals(y80Var.b) && qp2.o(this.c, y80Var.c) && qp2.o(this.d, y80Var.d) && this.e == y80Var.e && qp2.o(this.f, y80Var.f);
    }

    public final int hashCode() {
        int iC = ps4.c(this.a.hashCode() * 31, this.b, 31);
        String str = this.c;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iG = gt2.g(this.e, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.f;
        return iG + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("BrowserDownloadRequest(url=", this.a, ", userAgent=", this.b, ", contentDisposition=");
        l8.o(sbR, this.c, ", mimeType=", this.d, ", contentLength=");
        sbR.append(this.e);
        sbR.append(", referringUrl=");
        sbR.append(this.f);
        sbR.append(")");
        return sbR.toString();
    }
}
