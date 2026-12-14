package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class oe5 extends ic1 implements ux0, d24 {
    public bf5 A;
    public c74 B;
    public boolean C;
    public la1 D;
    public gt3 E;
    public a80 F;
    public boolean G;
    public mf H;
    public af5 I;
    public hc1 J;
    public nf K;
    public mf L;
    public boolean M;

    @Override // com.aibrowser.runtime.kq3
    public final boolean T0() {
        return false;
    }

    @Override // com.aibrowser.runtime.hc1
    public final void V() {
        boolean zI1 = i1();
        if (this.M != zI1) {
            this.M = zI1;
            bf5 bf5Var = this.A;
            c74 c74Var = this.B;
            boolean z = this.G;
            mf mfVar = z ? this.L : this.H;
            j1(mfVar, this.F, this.D, this.E, c74Var, bf5Var, z, this.C);
        }
    }

    @Override // com.aibrowser.runtime.kq3
    public final void W0() {
        this.M = i1();
        h1();
        if (this.I == null) {
            bf5 bf5Var = this.A;
            mf mfVar = this.G ? this.L : this.H;
            af5 af5Var = new af5(mfVar, this.F, this.D, this.E, this.B, bf5Var, this.C, this.M);
            e1(af5Var);
            this.I = af5Var;
        }
    }

    @Override // com.aibrowser.runtime.kq3
    public final void X0() {
        hc1 hc1Var = this.J;
        if (hc1Var != null) {
            f1(hc1Var);
        }
    }

    public final void h1() {
        hc1 hc1Var = this.J;
        if (hc1Var != null) {
            if (((kq3) hc1Var).k.x) {
                return;
            }
            e1(hc1Var);
            return;
        }
        if (this.G) {
            fo2.z(this, new ne5(this, (byte) 0));
        }
        mf mfVar = this.G ? this.L : this.H;
        if (mfVar != null) {
            ic1 ic1Var = mfVar.i;
            if (ic1Var.k.x) {
                return;
            }
            e1(ic1Var);
            this.J = ic1Var;
        }
    }

    public final boolean i1() {
        return (this.x ? t60.Q(this).J : p53.k) != p53.l || this.B == c74.k;
    }

    public final void j1(mf mfVar, a80 a80Var, la1 la1Var, gt3 gt3Var, c74 c74Var, bf5 bf5Var, boolean z, boolean z2) {
        boolean z3;
        this.A = bf5Var;
        this.B = c74Var;
        boolean z4 = true;
        if (this.G != z) {
            this.G = z;
            z3 = true;
        } else {
            z3 = false;
        }
        if (qp2.o(this.H, mfVar)) {
            z4 = false;
        } else {
            this.H = mfVar;
        }
        if (z3 || (z4 && !z)) {
            hc1 hc1Var = this.J;
            if (hc1Var != null) {
                f1(hc1Var);
            }
            this.J = null;
            h1();
        }
        this.C = z2;
        this.D = la1Var;
        this.E = gt3Var;
        this.F = a80Var;
        boolean zI1 = i1();
        this.M = zI1;
        af5 af5Var = this.I;
        if (af5Var != null) {
            af5Var.A1(this.G ? this.L : this.H, a80Var, la1Var, gt3Var, c74Var, bf5Var, z2, zI1);
        }
    }

    @Override // com.aibrowser.runtime.d24
    public final void z0() {
        nf nfVar = (nf) t60.s(this, b84.a);
        if (qp2.o(nfVar, this.K)) {
            return;
        }
        this.K = nfVar;
        this.L = null;
        hc1 hc1Var = this.J;
        if (hc1Var != null) {
            f1(hc1Var);
        }
        this.J = null;
        h1();
        af5 af5Var = this.I;
        if (af5Var != null) {
            bf5 bf5Var = this.A;
            c74 c74Var = this.B;
            mf mfVar = this.G ? this.L : this.H;
            af5Var.A1(mfVar, this.F, this.D, this.E, c74Var, bf5Var, this.C, this.M);
        }
    }
}
