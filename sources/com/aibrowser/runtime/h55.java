package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class h55 {
    public final String a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final it5 e;

    public h55(String str, boolean z, boolean z2, boolean z3, it5 it5Var) {
        this.a = str;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = it5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h55)) {
            return false;
        }
        h55 h55Var = (h55) obj;
        return this.a.equals(h55Var.a) && this.b == h55Var.b && this.c == h55Var.c && this.d == h55Var.d && this.e.equals(h55Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + gt2.f(gt2.f(gt2.f(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        return "ResolvedSiteProtection(host=" + this.a + ", blockTrackers=" + this.b + ", blockThirdPartyCookies=" + this.c + ", cookiesAllowed=" + this.d + ", overrides=" + this.e + ")";
    }
}
