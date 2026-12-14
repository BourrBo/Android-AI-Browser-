package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@tn5
public final class jr4 {
    public static final ir4 Companion = new ir4();
    public final String a;
    public final String b;
    public final long c;
    public final int d;
    public final long e;

    public /* synthetic */ jr4(int i, String str, String str2, long j, int i2, long j2) {
        if (31 != (i & 31)) {
            ll7.a(i, 31, hr4.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = i2;
        this.e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jr4)) {
            return false;
        }
        jr4 jr4Var = (jr4) obj;
        return qp2.o(this.a, jr4Var.a) && qp2.o(this.b, jr4Var.b) && this.c == jr4Var.c && this.d == jr4Var.d && this.e == jr4Var.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + ps4.b(this.d, gt2.g(this.c, ps4.c(this.a.hashCode() * 31, this.b, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("PortableTabGroup(id=", this.a, ", name=", this.b, ", colorArgb=");
        sbR.append(this.c);
        sbR.append(", position=");
        sbR.append(this.d);
        return l8.k(sbR, ", createdAt=", this.e, ")");
    }

    public jr4(int i, long j, long j2, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = i;
        this.e = j2;
    }
}
