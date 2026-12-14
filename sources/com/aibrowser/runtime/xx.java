package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xx implements ay {
    public final dh4 a;
    public final qu1 b;

    public xx(dh4 dh4Var, qu1 qu1Var) {
        this.a = dh4Var;
        this.b = qu1Var;
    }

    @Override // com.aibrowser.runtime.ay
    public final dh4 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xx)) {
            return false;
        }
        xx xxVar = (xx) obj;
        return qp2.o(this.a, xxVar.a) && this.b.equals(xxVar.b);
    }

    public final int hashCode() {
        dh4 dh4Var = this.a;
        return this.b.hashCode() + ((dh4Var == null ? 0 : dh4Var.hashCode()) * 31);
    }

    public final String toString() {
        return "Error(painter=" + this.a + ", result=" + this.b + ")";
    }
}
