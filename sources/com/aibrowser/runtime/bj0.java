package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bj0 {
    public final ty3 a;
    public final uy3 b;

    public bj0(ty3 ty3Var) {
        this.a = ty3Var;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bj0)) {
            return false;
        }
        bj0 bj0Var = (bj0) obj;
        return qp2.o(this.a, bj0Var.a) && qp2.o(this.b, bj0Var.b);
    }

    public final int hashCode() {
        ty3 ty3Var = this.a;
        int iHashCode = (ty3Var != null ? ty3Var.hashCode() : 0) * 31;
        uy3 uy3Var = this.b;
        return iHashCode + (uy3Var != null ? uy3Var.hashCode() : 0);
    }

    public final String toString() {
        return "ReadResult(request=" + this.a + ", response=" + this.b + ")";
    }

    public bj0(uy3 uy3Var) {
        this.a = null;
        this.b = uy3Var;
    }
}
