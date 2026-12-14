package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xu5 {
    public final yu5 a;
    public final jl0 b;

    public xu5(yu5 yu5Var, jl0 jl0Var) {
        this.a = yu5Var;
        this.b = jl0Var;
    }

    public final void a() {
        jl0 jl0Var = this.b;
        if (jl0Var.s() instanceof j04) {
            jl0Var.resumeWith(hv5.k);
        }
    }

    public final yu5 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xu5.class == obj.getClass()) {
            xu5 xu5Var = (xu5) obj;
            return qp2.o(this.a, xu5Var.a) && this.b == xu5Var.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
