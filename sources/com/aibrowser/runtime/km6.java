package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class km6 implements jv6 {
    public final jv6 a;
    public final jv6 b;

    public km6(jv6 jv6Var, jv6 jv6Var2) {
        this.a = jv6Var;
        this.b = jv6Var2;
    }

    @Override // com.aibrowser.runtime.jv6
    public final int a(wc1 wc1Var) {
        return Math.max(this.a.a(wc1Var), this.b.a(wc1Var));
    }

    @Override // com.aibrowser.runtime.jv6
    public final int b(wc1 wc1Var, p53 p53Var) {
        return Math.max(this.a.b(wc1Var, p53Var), this.b.b(wc1Var, p53Var));
    }

    @Override // com.aibrowser.runtime.jv6
    public final int c(wc1 wc1Var) {
        return Math.max(this.a.c(wc1Var), this.b.c(wc1Var));
    }

    @Override // com.aibrowser.runtime.jv6
    public final int d(wc1 wc1Var, p53 p53Var) {
        return Math.max(this.a.d(wc1Var, p53Var), this.b.d(wc1Var, p53Var));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof km6)) {
            return false;
        }
        km6 km6Var = (km6) obj;
        return qp2.o(km6Var.a, this.a) && qp2.o(km6Var.b, this.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public final String toString() {
        return "(" + this.a + " ∪ " + this.b + ")";
    }
}
