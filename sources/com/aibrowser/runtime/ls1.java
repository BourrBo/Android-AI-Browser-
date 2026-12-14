package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ls1 {
    public final k82 a;
    public final k82 b;

    public ls1(k82 k82Var, k82 k82Var2) {
        k82Var2.getClass();
        this.a = k82Var;
        this.b = k82Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ls1)) {
            return false;
        }
        ls1 ls1Var = (ls1) obj;
        return this.a.equals(ls1Var.a) && qp2.o(this.b, ls1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "EngineDisplayCallbacks(onOpenPdf=" + this.a + ", onShowFullscreen=" + this.b + ")";
    }
}
