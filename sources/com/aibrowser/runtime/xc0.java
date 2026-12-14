package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xc0 {
    public final String a;
    public final String b;
    public final long c;
    public final int d;
    public final long e;

    public xc0(int i, long j, long j2, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = i;
        this.e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xc0)) {
            return false;
        }
        xc0 xc0Var = (xc0) obj;
        return qp2.o(this.a, xc0Var.a) && qp2.o(this.b, xc0Var.b) && this.c == xc0Var.c && this.d == xc0Var.d && this.e == xc0Var.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + ps4.b(this.d, gt2.g(this.c, ps4.c(this.a.hashCode() * 31, this.b, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("BrowserTabGroup(id=", this.a, ", name=", this.b, ", colorArgb=");
        sbR.append(this.c);
        sbR.append(", position=");
        sbR.append(this.d);
        return l8.k(sbR, ", createdAt=", this.e, ")");
    }
}
