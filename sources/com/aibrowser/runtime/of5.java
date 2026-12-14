package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class of5 {
    public final js1 a;
    public final ay6 b;
    public final gh5 c;
    public final ob5 d;
    public final boolean e;

    public of5(js1 js1Var, ay6 ay6Var, gh5 gh5Var, ob5 ob5Var, boolean z) {
        js1Var.getClass();
        ay6Var.getClass();
        gh5Var.getClass();
        this.a = js1Var;
        this.b = ay6Var;
        this.c = gh5Var;
        this.d = ob5Var;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof of5)) {
            return false;
        }
        of5 of5Var = (of5) obj;
        return qp2.o(this.a, of5Var.a) && qp2.o(this.b, of5Var.b) && qp2.o(this.c, of5Var.c) && this.d == of5Var.d && this.e == of5Var.e;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        ob5 ob5Var = this.d;
        return Boolean.hashCode(this.e) + ((iHashCode + (ob5Var == null ? 0 : ob5Var.hashCode())) * 31);
    }

    public final String toString() {
        return "SearchConfiguration(endpoint=" + this.a + ", workspace=" + this.b + ", operations=" + this.c + ", safeSearch=" + this.d + ", safeSearchSaveError=" + this.e + ")";
    }
}
