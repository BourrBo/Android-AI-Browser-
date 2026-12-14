package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cj0 {
    public static final cj0 b = new cj0();
    public final uy3 a;

    public cj0() {
        this.a = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cj0) {
            return qp2.o(this.a, ((cj0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        uy3 uy3Var = this.a;
        if (uy3Var != null) {
            return uy3Var.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "WriteResult(response=" + this.a + ")";
    }

    public cj0(uy3 uy3Var) {
        this.a = uy3Var;
    }
}
