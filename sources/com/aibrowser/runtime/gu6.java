package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gu6 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public gu6(String str, String str2, String str3, String str4) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gu6)) {
            return false;
        }
        gu6 gu6Var = (gu6) obj;
        return this.a.equals(gu6Var.a) && qp2.o(this.b, gu6Var.b) && this.c.equals(gu6Var.c) && qp2.o(this.d, gu6Var.d);
    }

    public final int hashCode() {
        int iC = ps4.c(ps4.c(this.a.hashCode() * 31, this.b, 31), this.c, 31);
        String str = this.d;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("WebAppManifestRequest(pageUrl=", this.a, ", manifestUrl=", this.b, ", userAgent=");
        sbR.append(this.c);
        sbR.append(", cookieHeader=");
        sbR.append(this.d);
        sbR.append(")");
        return sbR.toString();
    }
}
