package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class a44 extends hq2 {
    public final z34 a;
    public final od3 b;

    public a44(od3 od3Var, z34 z34Var) {
        z34Var.getClass();
        this.a = z34Var;
        this.b = od3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a44)) {
            return false;
        }
        a44 a44Var = (a44) obj;
        return qp2.o(this.a, a44Var.a) && qp2.o(this.b, a44Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        od3 od3Var = this.b;
        return iHashCode + (od3Var == null ? 0 : od3Var.hashCode());
    }

    public final String toString() {
        return "OnBackPressedCallbackInfo(callback=" + this.a + ", owner=" + this.b + ')';
    }
}
