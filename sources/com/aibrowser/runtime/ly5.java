package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ly5 implements nm {
    public final nm a;
    public final long b;

    public ly5(mz1 mz1Var, long j) {
        this.a = mz1Var;
        this.b = j;
    }

    @Override // com.aibrowser.runtime.nm
    public final hq6 a(ji6 ji6Var) {
        return new my5(this.a.a(ji6Var), this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ly5)) {
            return false;
        }
        ly5 ly5Var = (ly5) obj;
        return ly5Var.b == this.b && qp2.o(ly5Var.a, this.a);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }
}
