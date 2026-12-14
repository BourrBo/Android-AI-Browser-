package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class bn0 {
    public final bb a;
    public final k82 b;
    public final mz1 c;
    public final boolean d;

    public bn0(bb bbVar, k82 k82Var, mz1 mz1Var, boolean z) {
        this.a = bbVar;
        this.b = k82Var;
        this.c = mz1Var;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bn0)) {
            return false;
        }
        bn0 bn0Var = (bn0) obj;
        return qp2.o(this.a, bn0Var.a) && qp2.o(this.b, bn0Var.b) && qp2.o(this.c, bn0Var.c) && this.d == bn0Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + l8.c(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "ChangeSize(alignment=" + this.a + ", size=" + this.b + ", animationSpec=" + this.c + ", clip=" + this.d + ")";
    }
}
