package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class r91 {
    public final xl4 a;
    public final fs4 b;

    public r91(xl4 xl4Var, fs4 fs4Var) {
        xl4Var.getClass();
        this.a = xl4Var;
        this.b = fs4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r91)) {
            return false;
        }
        r91 r91Var = (r91) obj;
        return qp2.o(this.a, r91Var.a) && this.b == r91Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "DecodedState(persisted=" + this.a + ", integrity=" + this.b + ")";
    }
}
