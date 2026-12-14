package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class a11 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public a11(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof a11)) {
            return false;
        }
        a11 a11Var = (a11) obj;
        long j = a11Var.a;
        int i = ps0.h;
        return pl6.a(this.a, j) && pl6.a(this.b, a11Var.b) && pl6.a(this.c, a11Var.c) && pl6.a(this.d, a11Var.d) && pl6.a(this.e, a11Var.e);
    }

    public final int hashCode() {
        int i = ps0.h;
        return Long.hashCode(this.e) + gt2.g(this.d, gt2.g(this.c, gt2.g(this.b, Long.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        String strH = ps0.h(this.a);
        String strH2 = ps0.h(this.b);
        String strH3 = ps0.h(this.c);
        String strH4 = ps0.h(this.d);
        String strH5 = ps0.h(this.e);
        StringBuilder sbR = ps4.r("ContextMenuColors(backgroundColor=", strH, ", textColor=", strH2, ", iconColor=");
        l8.o(sbR, strH3, ", disabledTextColor=", strH4, ", disabledIconColor=");
        return ps4.n(sbR, strH5, ")");
    }
}
