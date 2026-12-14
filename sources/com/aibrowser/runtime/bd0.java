package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bd0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final Long g;

    public bd0(String str, String str2, String str3, String str4, String str5, String str6, Long l) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bd0)) {
            return false;
        }
        bd0 bd0Var = (bd0) obj;
        return qp2.o(this.a, bd0Var.a) && this.b.equals(bd0Var.b) && this.c.equals(bd0Var.c) && this.d.equals(bd0Var.d) && this.e.equals(bd0Var.e) && this.f.equals(bd0Var.f) && qp2.o(this.g, bd0Var.g);
    }

    public final int hashCode() {
        int iC = ps4.c(ps4.c(ps4.c(ps4.c(ps4.c(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31);
        Long l = this.g;
        return iC + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("BrowserWebAppManifest(manifestUrl=", this.a, ", startUrl=", this.b, ", scopeUrl=");
        l8.o(sbR, this.c, ", name=", this.d, ", shortName=");
        l8.o(sbR, this.e, ", displayMode=", this.f, ", themeColorArgb=");
        sbR.append(this.g);
        sbR.append(")");
        return sbR.toString();
    }
}
