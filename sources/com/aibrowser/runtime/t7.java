package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class t7 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final Long h;
    public final String i;
    public final String j;

    public t7(String str, String str2, String str3, String str4, String str5, String str6, String str7, Long l, String str8, String str9) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = l;
        this.i = str8;
        this.j = str9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t7)) {
            return false;
        }
        t7 t7Var = (t7) obj;
        return this.a.equals(t7Var.a) && this.b.equals(t7Var.b) && this.c.equals(t7Var.c) && this.d.equals(t7Var.d) && qp2.o(this.e, t7Var.e) && qp2.o(this.f, t7Var.f) && qp2.o(this.g, t7Var.g) && qp2.o(this.h, t7Var.h) && qp2.o(this.i, t7Var.i) && qp2.o(this.j, t7Var.j);
    }

    public final int hashCode() {
        int iC = ps4.c(ps4.c(ps4.c(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31);
        String str = this.e;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.h;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str4 = this.i;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.j;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("AiBrowserSearchResult(title=", this.a, ", url=", this.b, ", excerpt=");
        l8.o(sbR, this.c, ", engines=", this.d, ", thumbnailUrl=");
        l8.o(sbR, this.e, ", publishedDate=", this.f, ", author=");
        sbR.append(this.g);
        sbR.append(", durationSeconds=");
        sbR.append(this.h);
        sbR.append(", resolution=");
        sbR.append(this.i);
        sbR.append(", source=");
        sbR.append(this.j);
        sbR.append(")");
        return sbR.toString();
    }
}
