package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class c46 {
    public final String a;
    public final boolean b;
    public final gz4 c;
    public final boolean d;
    public final boolean e;
    public final g80 f;
    public final zs5 g;
    public final String h;

    public c46(String str, boolean z, gz4 gz4Var, boolean z2, boolean z3, g80 g80Var, zs5 zs5Var, String str2) {
        this.a = str;
        this.b = z;
        this.c = gz4Var;
        this.d = z2;
        this.e = z3;
        this.f = g80Var;
        this.g = zs5Var;
        this.h = str2;
    }

    public static c46 a(c46 c46Var, String str, boolean z, gz4 gz4Var, boolean z2, boolean z3, g80 g80Var, zs5 zs5Var, String str2, int i) {
        if ((i & 1) != 0) {
            str = c46Var.a;
        }
        String str3 = str;
        if ((i & 2) != 0) {
            z = c46Var.b;
        }
        boolean z4 = z;
        if ((i & 4) != 0) {
            gz4Var = c46Var.c;
        }
        gz4 gz4Var2 = gz4Var;
        if ((i & 8) != 0) {
            z2 = c46Var.d;
        }
        boolean z5 = z2;
        if ((i & 16) != 0) {
            z3 = c46Var.e;
        }
        boolean z6 = z3;
        if ((i & 32) != 0) {
            g80Var = c46Var.f;
        }
        g80 g80Var2 = g80Var;
        zs5 zs5Var2 = (i & 64) != 0 ? c46Var.g : zs5Var;
        String str4 = (i & 128) != 0 ? c46Var.h : str2;
        c46Var.getClass();
        return new c46(str3, z4, gz4Var2, z5, z6, g80Var2, zs5Var2, str4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c46)) {
            return false;
        }
        c46 c46Var = (c46) obj;
        return qp2.o(this.a, c46Var.a) && this.b == c46Var.b && qp2.o(this.c, c46Var.c) && this.d == c46Var.d && this.e == c46Var.e && this.f == c46Var.f && qp2.o(this.g, c46Var.g) && qp2.o(this.h, c46Var.h);
    }

    public final int hashCode() {
        String str = this.a;
        int iF = gt2.f((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        gz4 gz4Var = this.c;
        int iF2 = gt2.f(gt2.f((iF + (gz4Var == null ? 0 : gz4Var.hashCode())) * 31, 31, this.d), 31, this.e);
        g80 g80Var = this.f;
        int iHashCode = (iF2 + (g80Var == null ? 0 : g80Var.hashCode())) * 31;
        zs5 zs5Var = this.g;
        int iHashCode2 = (iHashCode + (zs5Var == null ? 0 : zs5Var.hashCode())) * 31;
        String str2 = this.h;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "TabControls(addressOverride=" + this.a + ", isTabSwitcherVisible=" + this.b + ", readerPage=" + this.c + ", isReaderLoading=" + this.d + ", isAiContextLoading=" + this.e + ", pendingAiDestination=" + this.f + ", pendingSitePermission=" + this.g + ", message=" + this.h + ")";
    }
}
