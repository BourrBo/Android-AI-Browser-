package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class m46 {
    public final vc0 a;
    public final wc0 b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final gz4 g;
    public final boolean h;
    public final boolean i;
    public final g80 j;
    public final zs5 k;
    public final h55 l;
    public final ue6 m;
    public final String n;

    public /* synthetic */ m46(vc0 vc0Var, wc0 wc0Var, String str, boolean z, boolean z2, boolean z3, gz4 gz4Var, boolean z4, boolean z5, g80 g80Var, zs5 zs5Var, String str2, int i) {
        this((i & 1) != 0 ? new vc0() : vc0Var, (i & 2) != 0 ? null : wc0Var, (i & 4) != 0 ? "" : str, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2, z3, (i & 64) != 0 ? null : gz4Var, (i & 128) != 0 ? false : z4, (i & 256) != 0 ? false : z5, (i & 512) != 0 ? null : g80Var, (i & 1024) != 0 ? null : zs5Var, null, ue6.l, (i & 8192) != 0 ? null : str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m46)) {
            return false;
        }
        m46 m46Var = (m46) obj;
        return qp2.o(this.a, m46Var.a) && qp2.o(this.b, m46Var.b) && qp2.o(this.c, m46Var.c) && this.d == m46Var.d && this.e == m46Var.e && this.f == m46Var.f && qp2.o(this.g, m46Var.g) && this.h == m46Var.h && this.i == m46Var.i && this.j == m46Var.j && qp2.o(this.k, m46Var.k) && qp2.o(this.l, m46Var.l) && this.m == m46Var.m && qp2.o(this.n, m46Var.n);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        wc0 wc0Var = this.b;
        int iF = gt2.f(gt2.f(gt2.f(ps4.c((iHashCode + (wc0Var == null ? 0 : wc0Var.hashCode())) * 31, this.c, 31), 31, this.d), 31, this.e), 31, this.f);
        gz4 gz4Var = this.g;
        int iF2 = gt2.f(gt2.f((iF + (gz4Var == null ? 0 : gz4Var.hashCode())) * 31, 31, this.h), 31, this.i);
        g80 g80Var = this.j;
        int iHashCode2 = (iF2 + (g80Var == null ? 0 : g80Var.hashCode())) * 31;
        zs5 zs5Var = this.k;
        int iHashCode3 = (iHashCode2 + (zs5Var == null ? 0 : zs5Var.hashCode())) * 31;
        h55 h55Var = this.l;
        int iHashCode4 = (this.m.hashCode() + ((iHashCode3 + (h55Var == null ? 0 : h55Var.hashCode())) * 31)) * 31;
        String str = this.n;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "TabsUiState(session=" + this.a + ", activeTab=" + this.b + ", address=" + this.c + ", isBookmarked=" + this.d + ", isTabSwitcherVisible=" + this.e + ", isIncognitoSupported=" + this.f + ", readerPage=" + this.g + ", isReaderLoading=" + this.h + ", isAiContextLoading=" + this.i + ", pendingAiDestination=" + this.j + ", pendingSitePermission=" + this.k + ", siteProtection=" + this.l + ", toolbarPlacement=" + this.m + ", message=" + this.n + ")";
    }

    public m46(vc0 vc0Var, wc0 wc0Var, String str, boolean z, boolean z2, boolean z3, gz4 gz4Var, boolean z4, boolean z5, g80 g80Var, zs5 zs5Var, h55 h55Var, ue6 ue6Var, String str2) {
        vc0Var.getClass();
        str.getClass();
        ue6Var.getClass();
        this.a = vc0Var;
        this.b = wc0Var;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.g = gz4Var;
        this.h = z4;
        this.i = z5;
        this.j = g80Var;
        this.k = zs5Var;
        this.l = h55Var;
        this.m = ue6Var;
        this.n = str2;
    }
}
