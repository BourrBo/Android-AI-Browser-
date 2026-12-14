package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class m70 {
    public final wc1 a;
    public final long b;

    public m70(f16 f16Var, long j) {
        this.a = f16Var;
        this.b = j;
    }

    public final float a() {
        long j = this.b;
        if (!tz0.d(j)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.a.S(tz0.h(j));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m70)) {
            return false;
        }
        m70 m70Var = (m70) obj;
        return qp2.o(this.a, m70Var.a) && tz0.b(this.b, m70Var.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.a + ", constraints=" + tz0.l(this.b) + ")";
    }
}
