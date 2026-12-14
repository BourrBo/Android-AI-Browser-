package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@tn5
public final class gr4 {
    public static final fr4 Companion = new fr4();
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final boolean f;
    public final boolean g;
    public final long h;
    public final long i;

    public /* synthetic */ gr4(int i, String str, String str2, String str3, int i2, String str4, boolean z, boolean z2, long j, long j2) {
        if (511 != (i & 511)) {
            ll7.a(i, 511, er4.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i2;
        this.e = str4;
        this.f = z;
        this.g = z2;
        this.h = j;
        this.i = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gr4)) {
            return false;
        }
        gr4 gr4Var = (gr4) obj;
        return qp2.o(this.a, gr4Var.a) && qp2.o(this.b, gr4Var.b) && qp2.o(this.c, gr4Var.c) && this.d == gr4Var.d && qp2.o(this.e, gr4Var.e) && this.f == gr4Var.f && this.g == gr4Var.g && this.h == gr4Var.h && this.i == gr4Var.i;
    }

    public final int hashCode() {
        int iB = ps4.b(this.d, ps4.c(ps4.c(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31);
        String str = this.e;
        return Long.hashCode(this.i) + gt2.g(this.h, gt2.f(gt2.f((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.f), 31, this.g), 31);
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("PortableTab(id=", this.a, ", url=", this.b, ", title=");
        sbR.append(this.c);
        sbR.append(", position=");
        sbR.append(this.d);
        sbR.append(", groupId=");
        sbR.append(this.e);
        sbR.append(", isPinned=");
        sbR.append(this.f);
        sbR.append(", isActive=");
        sbR.append(this.g);
        sbR.append(", createdAt=");
        sbR.append(this.h);
        return l8.k(sbR, ", lastAccessedAt=", this.i, ")");
    }

    public gr4(String str, String str2, String str3, int i, String str4, boolean z, boolean z2, long j, long j2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = str4;
        this.f = z;
        this.g = z2;
        this.h = j;
        this.i = j2;
    }
}
