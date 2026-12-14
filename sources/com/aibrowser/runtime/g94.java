package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g94 extends b94 {
    public final float[] C() {
        th0 th0VarL0 = this.k.l0(ci0.d4);
        if (th0VarL0 instanceof rh0) {
            return ((rh0) th0VarL0).n0();
        }
        return null;
    }

    @Override // com.aibrowser.runtime.b94, com.aibrowser.runtime.x84
    public final void c(ga4 ga4Var) {
        u84 ae4Var;
        if ("Highlight".equals(l())) {
            ae4Var = new mb4(this, ga4Var);
        } else if ("Squiggly".equals(l())) {
            ae4Var = new gd4(this, ga4Var);
        } else if ("StrikeOut".equals(l())) {
            ae4Var = new jd4(this, ga4Var);
        } else {
            ae4Var = sb4.C0.equals(l()) ? new ae4(this, ga4Var) : null;
        }
        if (ae4Var != null) {
            ae4Var.g();
        }
    }

    @Override // com.aibrowser.runtime.x84
    public final String l() {
        return this.k.u0(ci0.M4);
    }
}
