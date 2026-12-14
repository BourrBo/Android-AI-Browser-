package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class u83 {
    public final cv3 a;
    public final a25 b;

    public u83(cv3 cv3Var, a25 a25Var) {
        cv3Var.getClass();
        this.a = cv3Var;
        this.b = a25Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u83) {
            return qp2.o(this.a, ((u83) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
