package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q90 {
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final int h;
    public final hg4 i;
    public final ea0 j;

    public q90(String str, String str2, int i, boolean z, boolean z2, boolean z3, boolean z4, int i2, hg4 hg4Var, ea0 ea0Var) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.g = z4;
        this.h = i2;
        this.i = hg4Var;
        this.j = ea0Var;
    }

    public static q90 a(q90 q90Var, String str, String str2, int i, boolean z, boolean z2, boolean z3, boolean z4, int i2, hg4 hg4Var, ea0 ea0Var, int i3) {
        if ((i3 & 1) != 0) {
            str = q90Var.a;
        }
        String str3 = str;
        if ((i3 & 2) != 0) {
            str2 = q90Var.b;
        }
        String str4 = str2;
        if ((i3 & 4) != 0) {
            i = q90Var.c;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            z = q90Var.d;
        }
        boolean z5 = z;
        boolean z6 = (i3 & 16) != 0 ? q90Var.e : z2;
        boolean z7 = (i3 & 32) != 0 ? q90Var.f : z3;
        boolean z8 = (i3 & 64) != 0 ? q90Var.g : z4;
        int i5 = (i3 & 128) != 0 ? q90Var.h : i2;
        hg4 hg4Var2 = (i3 & 256) != 0 ? q90Var.i : hg4Var;
        ea0 ea0Var2 = (i3 & 512) != 0 ? q90Var.j : ea0Var;
        q90Var.getClass();
        str3.getClass();
        str4.getClass();
        hg4Var2.getClass();
        return new q90(str3, str4, i4, z5, z6, z7, z8, i5, hg4Var2, ea0Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q90)) {
            return false;
        }
        q90 q90Var = (q90) obj;
        return qp2.o(this.a, q90Var.a) && qp2.o(this.b, q90Var.b) && this.c == q90Var.c && this.d == q90Var.d && this.e == q90Var.e && this.f == q90Var.f && this.g == q90Var.g && this.h == q90Var.h && this.i == q90Var.i && qp2.o(this.j, q90Var.j);
    }

    public final int hashCode() {
        int iHashCode = (this.i.hashCode() + ps4.b(this.h, gt2.f(gt2.f(gt2.f(gt2.f(ps4.b(this.c, ps4.c(this.a.hashCode() * 31, this.b, 31), 31), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31)) * 31;
        ea0 ea0Var = this.j;
        return iHashCode + (ea0Var == null ? 0 : ea0Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("BrowserEngineState(url=", this.a, ", title=", this.b, ", progress=");
        sbR.append(this.c);
        sbR.append(", isLoading=");
        sbR.append(this.d);
        sbR.append(", canGoBack=");
        sbR.append(this.e);
        sbR.append(", canGoForward=");
        sbR.append(this.f);
        sbR.append(", isDesktopMode=");
        sbR.append(this.g);
        sbR.append(", blockedTrackerCount=");
        sbR.append(this.h);
        sbR.append(", security=");
        sbR.append(this.i);
        sbR.append(", pageProblem=");
        sbR.append(this.j);
        sbR.append(")");
        return sbR.toString();
    }

    public /* synthetic */ q90() {
        this("about:blank", "", 0, false, false, false, false, 0, hg4.n, null);
    }
}
