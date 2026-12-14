package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class g01 {
    public final v70 a;
    public final jl0 b;

    public g01(v70 v70Var, jl0 jl0Var) {
        this.a = v70Var;
        this.b = jl0Var;
    }

    public final String toString() {
        jl0 jl0Var = this.b;
        String str = ((z21) jl0Var.o.b0(z21.l)) != null ? "Room Invalidation Tracker Refresh" : null;
        int iHashCode = hashCode();
        rl3.u(16);
        String string = Integer.toString(iHashCode, 16);
        string.getClass();
        return "Request@" + string + (str != null ? ps4.l("[", str, "](") : "(") + "currentBounds()=" + this.a.a() + ", continuation=" + jl0Var + ")";
    }
}
