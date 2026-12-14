package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class w72 {
    public final uk a;
    public final x90 b;

    public w72(uk ukVar, x90 x90Var) {
        ukVar.getClass();
        this.a = ukVar;
        this.b = x90Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w72)) {
            return false;
        }
        w72 w72Var = (w72) obj;
        return qp2.o(this.a, w72Var.a) && this.b.equals(w72Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "FullscreenPresentation(engine=" + this.a + ", request=" + this.b + ")";
    }
}
