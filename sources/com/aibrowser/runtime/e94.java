package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class e94 extends b94 {
    @Override // com.aibrowser.runtime.b94
    public final void A(float f) {
        B(f, f, f, f);
    }

    @Override // com.aibrowser.runtime.b94
    public final void B(float f, float f2, float f3, float f4) {
        rh0 rh0Var = new rh0();
        rh0Var.f0(new yh0(f));
        rh0Var.f0(new yh0(f2));
        rh0Var.f0(new yh0(f3));
        rh0Var.f0(new yh0(f4));
        this.k.z0(ci0.g4, rh0Var);
    }

    @Override // com.aibrowser.runtime.b94, com.aibrowser.runtime.x84
    public final void c(ga4 ga4Var) {
        if (wb4.p.equals(l())) {
            new v94(this, ga4Var).g();
        } else if (wb4.v.equals(l())) {
            new fd4(this, ga4Var).g();
        }
    }

    @Override // com.aibrowser.runtime.x84
    public final String l() {
        return this.k.u0(ci0.M4);
    }

    @Override // com.aibrowser.runtime.b94
    public final j94 o() {
        vh0 vh0Var = (vh0) this.k.l0(ci0.T);
        if (vh0Var != null) {
            return new j94(vh0Var, (byte) 3);
        }
        return null;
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
    public final w94 u() {
        return g(ci0.k2);
    }

    @Override // com.aibrowser.runtime.b94
    public final vc4 v() {
        rh0 rh0Var = (rh0) this.k.l0(ci0.g4);
        if (rh0Var != null) {
            return new vc4(rh0Var);
        }
        return null;
    }

    @Override // com.aibrowser.runtime.b94
    public final float[] x() {
        th0 th0VarS0 = this.k.s0(ci0.g4);
        return th0VarS0 instanceof rh0 ? ((rh0) th0VarS0).n0() : new float[0];
    }

    @Override // com.aibrowser.runtime.b94
    public final void z(vc4 vc4Var) {
        this.k.A0(ci0.g4, vc4Var);
    }
}
