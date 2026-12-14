package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class wk implements jv6 {
    public final short a;
    public final String b;
    public final hi4 c = ip2.A(qm2.e);
    public final hi4 d = ip2.A(Boolean.TRUE);

    /* JADX WARN: Multi-variable type inference failed */
    public wk(int i, String str) {
        this.a = i;
        this.b = str;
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

    public final qm2 e() {
        return (qm2) this.c.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof wk) {
            return this.a == ((wk) obj).a;
        }
        return false;
    }

    public final void f(boolean z) {
        this.d.setValue(Boolean.valueOf(z));
    }

    public final void g(mw6 mw6Var, int i) {
        short s = this.a;
        if (i == 0 || (i & s) != 0) {
            this.c.setValue(mw6Var.a.i(s));
            f(mw6Var.a.u(s));
        }
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return this.b + "(" + e().a + ", " + e().b + ", " + e().c + ", " + e().d + ")";
    }
}
