package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class rj2 {
    public static final rj2 g = new rj2(false, 0, true, 1, 1, qh3.m);
    public final boolean a;
    public final int b;
    public final boolean c;
    public final int d;
    public final int e;
    public final qh3 f;

    public rj2(boolean z, int i, boolean z2, int i2, int i3, qh3 qh3Var) {
        this.a = z;
        this.b = i;
        this.c = z2;
        this.d = i2;
        this.e = i3;
        this.f = qh3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rj2)) {
            return false;
        }
        rj2 rj2Var = (rj2) obj;
        return this.a == rj2Var.a && this.b == rj2Var.b && this.c == rj2Var.c && this.d == rj2Var.d && this.e == rj2Var.e && qp2.o(this.f, rj2Var.f);
    }

    public final int hashCode() {
        return this.f.k.hashCode() + ps4.b(this.e, ps4.b(this.d, gt2.f(ps4.b(this.b, Boolean.hashCode(this.a) * 31, 31), 31, this.c), 31), 961);
    }

    public final String toString() {
        return "ImeOptions(singleLine=" + this.a + ", capitalization=" + w03.a(this.b) + ", autoCorrect=" + this.c + ", keyboardType=" + y03.a(this.d) + ", imeAction=" + lj2.a(this.e) + ", platformImeOptions=null, hintLocales=" + this.f + ")";
    }
}
