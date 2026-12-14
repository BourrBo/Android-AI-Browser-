package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ur3 {
    public final long a;
    public final long b;
    public final boolean c;

    public ur3(long j, long j2, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = z;
    }

    public final ur3 a(ur3 ur3Var) {
        return new ur3(c34.f(this.a, ur3Var.a), Math.max(this.b, ur3Var.b), this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ur3)) {
            return false;
        }
        ur3 ur3Var = (ur3) obj;
        return c34.b(this.a, ur3Var.a) && this.b == ur3Var.b && this.c == ur3Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + gt2.g(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "MouseWheelScrollDelta(value=" + c34.h(this.a) + ", timeMillis=" + this.b + ", shouldApplyImmediately=" + this.c + ")";
    }
}
