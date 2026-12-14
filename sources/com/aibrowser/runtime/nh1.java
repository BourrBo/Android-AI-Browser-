package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nh1 {
    public final gj5 c;
    public final boolean a = true;
    public final boolean b = true;
    public final boolean d = true;
    public final boolean e = true;
    public final String f = "";
    public final byte g = 2;

    public nh1(gj5 gj5Var, int i) {
        this.c = gj5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nh1)) {
            return false;
        }
        nh1 nh1Var = (nh1) obj;
        return this.a == nh1Var.a && this.b == nh1Var.b && this.c == nh1Var.c && this.d == nh1Var.d && this.e == nh1Var.e && this.g == nh1Var.g;
    }

    public final int hashCode() {
        return (gt2.f(gt2.f((this.c.hashCode() + gt2.f(Boolean.hashCode(this.a) * 31, 31, this.b)) * 31, 31, this.d), 31, this.e) + this.g) * 31;
    }
}
