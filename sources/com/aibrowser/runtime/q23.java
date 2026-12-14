package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q23 {
    public static final q23 c = new q23(null, null);
    public final s23 a;
    public final n23 b;

    public q23(s23 s23Var, n23 n23Var) {
        this.a = s23Var;
        this.b = n23Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q23)) {
            return false;
        }
        q23 q23Var = (q23) obj;
        return this.a == q23Var.a && qp2.o(this.b, q23Var.b);
    }

    public final int hashCode() {
        s23 s23Var = this.a;
        int iHashCode = (s23Var == null ? 0 : s23Var.hashCode()) * 31;
        n23 n23Var = this.b;
        return iHashCode + (n23Var != null ? n23Var.hashCode() : 0);
    }

    public final String toString() {
        return "KmTypeProjection(variance=" + this.a + ", type=" + this.b + ')';
    }
}
