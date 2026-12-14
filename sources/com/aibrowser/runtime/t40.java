package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class t40 {
    public final xf0 a;
    public final int b;

    public t40(xf0 xf0Var, int i) {
        xf0Var.getClass();
        this.a = xf0Var;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t40)) {
            return false;
        }
        t40 t40Var = (t40) obj;
        return qp2.o(this.a, t40Var.a) && this.b == t40Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BitString(byteString=" + this.a + ", unusedBitsCount=" + this.b + ')';
    }
}
