package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yj6 {
    public final tj6 a;
    public final qs2 b;

    public yj6(tj6 tj6Var, qs2 qs2Var) {
        tj6Var.getClass();
        qs2Var.getClass();
        this.a = tj6Var;
        this.b = qs2Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yj6)) {
            return false;
        }
        yj6 yj6Var = (yj6) obj;
        return qp2.o(yj6Var.a, this.a) && qp2.o(yj6Var.b, this.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        return this.b.hashCode() + (iHashCode * 31) + iHashCode;
    }

    public final String toString() {
        return "DataToEraseUpperBound(typeParameter=" + this.a + ", typeAttr=" + this.b + ')';
    }
}
