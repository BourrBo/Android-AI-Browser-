package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@tn5
public final class mr4 {
    public static final lr4 Companion = new lr4();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final Long h;
    public final long i;
    public final long j;

    public mr4(String str, String str2, String str3, String str4, String str5, String str6, String str7, Long l, long j, long j2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = l;
        this.i = j;
        this.j = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mr4)) {
            return false;
        }
        mr4 mr4Var = (mr4) obj;
        return qp2.o(this.a, mr4Var.a) && qp2.o(this.b, mr4Var.b) && qp2.o(this.c, mr4Var.c) && qp2.o(this.d, mr4Var.d) && qp2.o(this.e, mr4Var.e) && qp2.o(this.f, mr4Var.f) && qp2.o(this.g, mr4Var.g) && qp2.o(this.h, mr4Var.h) && this.i == mr4Var.i && this.j == mr4Var.j;
    }

    public final int hashCode() {
        int iC = ps4.c(ps4.c(ps4.c(ps4.c(ps4.c(ps4.c(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31), this.g, 31);
        Long l = this.h;
        return Long.hashCode(this.j) + gt2.g(this.i, (iC + (l == null ? 0 : l.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("PortableWebApp(id=", this.a, ", manifestUrl=", this.b, ", startUrl=");
        l8.o(sbR, this.c, ", scopeUrl=", this.d, ", name=");
        l8.o(sbR, this.e, ", shortName=", this.f, ", displayMode=");
        sbR.append(this.g);
        sbR.append(", themeColorArgb=");
        sbR.append(this.h);
        sbR.append(", installedAt=");
        sbR.append(this.i);
        return l8.k(sbR, ", updatedAt=", this.j, ")");
    }

    public /* synthetic */ mr4(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, Long l, long j, long j2) {
        if (1023 != (i & 1023)) {
            ll7.a(i, 1023, kr4.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = l;
        this.i = j;
        this.j = j2;
    }
}
