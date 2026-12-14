package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ii5 {
    public final hi5 a;
    public final gi5 b;

    public ii5(hi5 hi5Var, gi5 gi5Var) {
        this.a = hi5Var;
        this.b = gi5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ii5)) {
            return false;
        }
        ii5 ii5Var = (ii5) obj;
        return this.a == ii5Var.a && qp2.o(this.b, ii5Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        gi5 gi5Var = this.b;
        return iHashCode + (gi5Var == null ? 0 : gi5Var.hashCode());
    }

    public final String toString() {
        return "SearchServiceInspection(health=" + this.a + ", capabilities=" + this.b + ")";
    }
}
