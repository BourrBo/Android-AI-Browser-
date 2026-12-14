package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ov1 implements jv6 {
    public final jv6 a;
    public final jv6 b;

    public ov1(jv6 jv6Var, jv6 jv6Var2) {
        this.a = jv6Var;
        this.b = jv6Var2;
    }

    @Override // com.aibrowser.runtime.jv6
    public final int a(wc1 wc1Var) {
        int iA = this.a.a(wc1Var) - this.b.a(wc1Var);
        if (iA < 0) {
            return 0;
        }
        return iA;
    }

    @Override // com.aibrowser.runtime.jv6
    public final int b(wc1 wc1Var, p53 p53Var) {
        int iB = this.a.b(wc1Var, p53Var) - this.b.b(wc1Var, p53Var);
        if (iB < 0) {
            return 0;
        }
        return iB;
    }

    @Override // com.aibrowser.runtime.jv6
    public final int c(wc1 wc1Var) {
        int iC = this.a.c(wc1Var) - this.b.c(wc1Var);
        if (iC < 0) {
            return 0;
        }
        return iC;
    }

    @Override // com.aibrowser.runtime.jv6
    public final int d(wc1 wc1Var, p53 p53Var) {
        int iD = this.a.d(wc1Var, p53Var) - this.b.d(wc1Var, p53Var);
        if (iD < 0) {
            return 0;
        }
        return iD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ov1)) {
            return false;
        }
        ov1 ov1Var = (ov1) obj;
        return qp2.o(ov1Var.a, this.a) && qp2.o(ov1Var.b, this.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.a + " - " + this.b + ")";
    }
}
