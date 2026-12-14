package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hc6 {
    public final String a;
    public String b;
    public boolean c = false;
    public lh4 d = null;

    public hc6(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final lh4 a() {
        return this.d;
    }

    public final String b() {
        return this.b;
    }

    public final boolean c() {
        return this.c;
    }

    public final void d(lh4 lh4Var) {
        this.d = lh4Var;
    }

    public final void e(boolean z) {
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hc6)) {
            return false;
        }
        hc6 hc6Var = (hc6) obj;
        return qp2.o(this.a, hc6Var.a) && qp2.o(this.b, hc6Var.b) && this.c == hc6Var.c && qp2.o(this.d, hc6Var.d);
    }

    public final void f(String str) {
        this.b = str;
    }

    public final int hashCode() {
        int iF = gt2.f(ps4.c(this.a.hashCode() * 31, this.b, 31), 31, this.c);
        lh4 lh4Var = this.d;
        return iF + (lh4Var == null ? 0 : lh4Var.hashCode());
    }

    public final String toString() {
        return "TextSubstitution(layoutCache=" + this.d + ", isShowingSubstitution=" + this.c + ")";
    }
}
