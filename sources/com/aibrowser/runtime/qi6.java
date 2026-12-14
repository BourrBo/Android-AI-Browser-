package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qi6 extends g92 implements xz0 {
    public static final nr5 Q = new nr5();
    public final ci3 N;
    public final vg1 O;
    public qp0 P;

    public qi6(ci3 ci3Var, vg1 vg1Var, qp0 qp0Var, qi6 qi6Var, wn wnVar, int i, qw5 qw5Var) {
        super(i, wnVar, vg1Var, qi6Var, kx5.e, qw5Var);
        this.N = ci3Var;
        this.O = vg1Var;
        h2 h2Var = new h2((byte) 24, this, qp0Var, false);
        ci3Var.getClass();
        new zh3(ci3Var, h2Var);
        this.P = qp0Var;
    }

    @Override // com.aibrowser.runtime.g92, com.aibrowser.runtime.q16
    /* JADX INFO: renamed from: C0 */
    public final qi6 g(gk6 gk6Var) {
        gk6Var.getClass();
        e92 e92VarG = super.g(gk6Var);
        e92VarG.getClass();
        qi6 qi6Var = (qi6) e92VarG;
        s43 s43Var = qi6Var.q;
        s43Var.getClass();
        qp0 qp0VarG = this.P.s0().g(gk6.d(s43Var));
        if (qp0VarG == null) {
            return null;
        }
        qi6Var.P = qp0VarG;
        return qi6Var;
    }

    @Override // com.aibrowser.runtime.ck0
    public final ck0 P(f91 f91Var, fq3 fq3Var, uf1 uf1Var) throws fk6 {
        uf1Var.getClass();
        f92 f92VarY0 = y0(gk6.b);
        f92VarY0.l = f91Var;
        f92VarY0.m = fq3Var;
        f92VarY0.n = uf1Var;
        f92VarY0.p = 2;
        f92VarY0.w = false;
        g92 g92VarV0 = f92VarY0.H.v0(f92VarY0);
        g92VarV0.getClass();
        return (qi6) g92VarV0;
    }

    @Override // com.aibrowser.runtime.i91, com.aibrowser.runtime.g91, com.aibrowser.runtime.f91
    /* JADX INFO: renamed from: a */
    public final ak0 s0() {
        e92 e92VarS0 = super.s0();
        e92VarS0.getClass();
        return (qi6) e92VarS0;
    }

    @Override // com.aibrowser.runtime.g92, com.aibrowser.runtime.ak0
    public final s43 k() {
        s43 s43Var = this.q;
        s43Var.getClass();
        return s43Var;
    }

    @Override // com.aibrowser.runtime.i91, com.aibrowser.runtime.f91
    public final qq0 q() {
        return this.O;
    }

    @Override // com.aibrowser.runtime.i91
    public final h91 s0() {
        e92 e92VarS0 = super.s0();
        e92VarS0.getClass();
        return (qi6) e92VarS0;
    }

    @Override // com.aibrowser.runtime.g92
    public final g92 u0(int i, wn wnVar, f91 f91Var, e92 e92Var, cv3 cv3Var, qw5 qw5Var) {
        f91Var.getClass();
        if (i == 0) {
            throw null;
        }
        wnVar.getClass();
        if (i != 1) {
        }
        return new qi6(this.N, this.O, this.P, this, wnVar, 1, qw5Var);
    }

    @Override // com.aibrowser.runtime.i91, com.aibrowser.runtime.f91
    public final f91 q() {
        return this.O;
    }

    @Override // com.aibrowser.runtime.i91, com.aibrowser.runtime.g91, com.aibrowser.runtime.f91
    /* JADX INFO: renamed from: a */
    public final ck0 s0() {
        e92 e92VarS0 = super.s0();
        e92VarS0.getClass();
        return (qi6) e92VarS0;
    }

    @Override // com.aibrowser.runtime.i91, com.aibrowser.runtime.g91, com.aibrowser.runtime.f91
    /* JADX INFO: renamed from: a */
    public final f91 s0() {
        e92 e92VarS0 = super.s0();
        e92VarS0.getClass();
        return (qi6) e92VarS0;
    }

    @Override // com.aibrowser.runtime.g92, com.aibrowser.runtime.i91, com.aibrowser.runtime.g91, com.aibrowser.runtime.f91
    /* JADX INFO: renamed from: a */
    public final e92 s0() {
        e92 e92VarS0 = super.s0();
        e92VarS0.getClass();
        return (qi6) e92VarS0;
    }
}
