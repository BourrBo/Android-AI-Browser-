package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class s80 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final y80 e;
    public final y80 f;

    public s80(String str, String str2, String str3, String str4, y80 y80Var, y80 y80Var2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = y80Var;
        this.f = y80Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s80)) {
            return false;
        }
        s80 s80Var = (s80) obj;
        return this.a.equals(s80Var.a) && qp2.o(this.b, s80Var.b) && qp2.o(this.c, s80Var.c) && qp2.o(this.d, s80Var.d) && qp2.o(this.e, s80Var.e) && qp2.o(this.f, s80Var.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        y80 y80Var = this.e;
        int iHashCode5 = (iHashCode4 + (y80Var == null ? 0 : y80Var.hashCode())) * 31;
        y80 y80Var2 = this.f;
        return iHashCode5 + (y80Var2 != null ? y80Var2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("BrowserContextMenuRequest(pageUrl=", this.a, ", linkUrl=", this.b, ", imageUrl=");
        l8.o(sbR, this.c, ", title=", this.d, ", linkDownload=");
        sbR.append(this.e);
        sbR.append(", imageDownload=");
        sbR.append(this.f);
        sbR.append(")");
        return sbR.toString();
    }
}
