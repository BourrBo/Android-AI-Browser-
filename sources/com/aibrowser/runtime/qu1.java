package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qu1 implements cj2 {
    public final ni2 a;
    public final yi2 b;
    public final Throwable c;

    public qu1(ni2 ni2Var, yi2 yi2Var, Throwable th) {
        this.a = ni2Var;
        this.b = yi2Var;
        this.c = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qu1)) {
            return false;
        }
        qu1 qu1Var = (qu1) obj;
        return qp2.o(this.a, qu1Var.a) && qp2.o(this.b, qu1Var.b) && this.c.equals(qu1Var.c);
    }

    public final int hashCode() {
        ni2 ni2Var = this.a;
        int iHashCode = ni2Var == null ? 0 : ni2Var.hashCode();
        return this.c.hashCode() + ((this.b.hashCode() + (iHashCode * 31)) * 31);
    }

    @Override // com.aibrowser.runtime.cj2
    public final ni2 j() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.cj2
    public final yi2 k() {
        return this.b;
    }

    public final String toString() {
        return "ErrorResult(image=" + this.a + ", request=" + this.b + ", throwable=" + this.c + ")";
    }
}
