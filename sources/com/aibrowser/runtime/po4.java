package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class po4 {
    public final io4 a;
    public final xn4 b;

    public po4(io4 io4Var, xn4 xn4Var) {
        this.a = io4Var;
        this.b = xn4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof po4)) {
            return false;
        }
        po4 po4Var = (po4) obj;
        return qp2.o(this.b, po4Var.b) && qp2.o(this.a, po4Var.a);
    }

    public final int hashCode() {
        io4 io4Var = this.a;
        int iHashCode = (io4Var != null ? io4Var.hashCode() : 0) * 31;
        xn4 xn4Var = this.b;
        return iHashCode + (xn4Var != null ? xn4Var.hashCode() : 0);
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=" + this.a + ", paragraphSyle=" + this.b + ")";
    }
}
