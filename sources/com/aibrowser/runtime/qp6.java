package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class qp6 implements jv6 {
    public final String a;
    public final hi4 b;

    public qp6(zm2 zm2Var, String str) {
        this.a = str;
        this.b = ip2.A(zm2Var);
    }

    @Override // com.aibrowser.runtime.jv6
    public final int a(wc1 wc1Var) {
        return e().d;
    }

    @Override // com.aibrowser.runtime.jv6
    public final int b(wc1 wc1Var, p53 p53Var) {
        return e().a;
    }

    @Override // com.aibrowser.runtime.jv6
    public final int c(wc1 wc1Var) {
        return e().b;
    }

    @Override // com.aibrowser.runtime.jv6
    public final int d(wc1 wc1Var, p53 p53Var) {
        return e().c;
    }

    public final zm2 e() {
        return (zm2) this.b.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qp6) {
            return qp2.o(e(), ((qp6) obj).e());
        }
        return false;
    }

    public final void f(zm2 zm2Var) {
        this.b.setValue(zm2Var);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a + "(left=" + e().a + ", top=" + e().b + ", right=" + e().c + ", bottom=" + e().d + ")";
    }
}
