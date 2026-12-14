package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ed5 {
    public final float a;
    public final long b;
    public final mz1 c;

    public ed5(float f, long j, mz1 mz1Var) {
        this.a = f;
        this.b = j;
        this.c = mz1Var;
    }

    public static ed5 a(ed5 ed5Var) {
        long j = ed5Var.b;
        mz1 mz1Var = ed5Var.c;
        ed5Var.getClass();
        return new ed5(1.0f, j, mz1Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ed5)) {
            return false;
        }
        ed5 ed5Var = (ed5) obj;
        return Float.compare(this.a, ed5Var.a) == 0 && wf6.a(this.b, ed5Var.b) && qp2.o(this.c, ed5Var.c);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.a) * 31;
        int i = wf6.c;
        return this.c.hashCode() + gt2.g(this.b, iHashCode, 31);
    }

    public final String toString() {
        return "Scale(scale=" + this.a + ", transformOrigin=" + wf6.b(this.b) + ", animationSpec=" + this.c + ")";
    }
}
