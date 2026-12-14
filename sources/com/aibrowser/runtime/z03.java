package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class z03 {
    public final Float a;
    public go1 b;

    public z03(Float f, go1 go1Var) {
        this.a = f;
        this.b = go1Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z03)) {
            return false;
        }
        z03 z03Var = (z03) obj;
        return z03Var.a.equals(this.a) && qp2.o(z03Var.b, this.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ps4.b(0, this.a.hashCode() * 31, 31);
    }
}
