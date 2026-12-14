package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kl5 {
    public final kd2 a;
    public final long b;
    public final jl5 c;
    public final boolean d;

    public kl5(kd2 kd2Var, long j, jl5 jl5Var, boolean z) {
        this.a = kd2Var;
        this.b = j;
        this.c = jl5Var;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kl5)) {
            return false;
        }
        kl5 kl5Var = (kl5) obj;
        return this.a == kl5Var.a && c34.b(this.b, kl5Var.b) && this.c == kl5Var.c && this.d == kl5Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + gt2.g(this.b, this.a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "SelectionHandleInfo(handle=" + this.a + ", position=" + c34.h(this.b) + ", anchor=" + this.c + ", visible=" + this.d + ")";
    }
}
