package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class z84 extends b94 {
    @Override // com.aibrowser.runtime.b94, com.aibrowser.runtime.x84
    public final void c(ga4 ga4Var) {
        new tb4(this, ga4Var).g();
    }

    @Override // com.aibrowser.runtime.b94
    public final j94 p() {
        th0 th0VarL0 = this.k.l0(ci0.e0);
        if (th0VarL0 instanceof vh0) {
            return new j94((vh0) th0VarL0, (byte) 4);
        }
        return null;
    }

    @Override // com.aibrowser.runtime.b94
    public final String r() {
        th0 th0VarL0 = this.k.l0(ci0.L2);
        if (!(th0VarL0 instanceof rh0)) {
            return "None";
        }
        rh0 rh0Var = (rh0) th0VarL0;
        return rh0Var.k.size() >= 2 ? rh0Var.i0(1, null) : "None";
    }

    @Override // com.aibrowser.runtime.b94
    public final w94 u() {
        return g(ci0.k2);
    }

    @Override // com.aibrowser.runtime.b94
    public final String y() {
        th0 th0VarL0 = this.k.l0(ci0.L2);
        if (!(th0VarL0 instanceof rh0)) {
            return "None";
        }
        rh0 rh0Var = (rh0) th0VarL0;
        return rh0Var.k.size() >= 2 ? rh0Var.i0(0, null) : "None";
    }
}
