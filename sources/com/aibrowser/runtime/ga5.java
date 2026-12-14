package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ga5 {
    public final ha5 a;
    public final ha5 b;
    public final Throwable c;

    public ga5(ha5 ha5Var, oy0 oy0Var, Throwable th) {
        this.a = ha5Var;
        this.b = oy0Var;
        this.c = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ga5)) {
            return false;
        }
        ga5 ga5Var = (ga5) obj;
        return qp2.o(this.a, ga5Var.a) && qp2.o(this.b, ga5Var.b) && qp2.o(this.c, ga5Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        ha5 ha5Var = this.b;
        int iHashCode2 = (iHashCode + (ha5Var == null ? 0 : ha5Var.hashCode())) * 31;
        Throwable th = this.c;
        return iHashCode2 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "ConnectResult(plan=" + this.a + ", nextPlan=" + this.b + ", throwable=" + this.c + ')';
    }

    public /* synthetic */ ga5(ha5 ha5Var, Throwable th, int i) {
        this(ha5Var, (oy0) null, (i & 4) != 0 ? null : th);
    }
}
