package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ke2 extends kq3 implements ux0, z53, d24 {
    public int A;
    public boolean B;
    public int C;
    public int D;
    public jc6 E;
    public uk6 F;
    public jc6 y;
    public int z;

    @Override // com.aibrowser.runtime.z53
    public final int I0(gj3 gj3Var, vl3 vl3Var, int i) {
        f1(gj3Var);
        int i2 = this.C;
        int i3 = this.D;
        if (i2 == i3) {
            return i3;
        }
        int iB = vl3Var.b(i);
        int i4 = this.C;
        int i5 = this.D;
        if (iB < i4) {
            iB = i4;
        }
        return iB > i5 ? i5 : iB;
    }

    @Override // com.aibrowser.runtime.kq3
    public final boolean T0() {
        return false;
    }

    @Override // com.aibrowser.runtime.hc1
    public final void V() {
        this.E = ip2.H(this.y, t60.Q(this).J);
        this.B = true;
        ip2.y(this);
    }

    @Override // com.aibrowser.runtime.kq3
    public final void W0() {
        g42 g42Var = (g42) t60.s(this, ay0.k);
        this.E = ip2.H(this.y, t60.Q(this).J);
        h42 h42Var = g1().a.f;
        k52 k52Var = g1().a.c;
        if (k52Var == null) {
            k52Var = k52.m;
        }
        i52 i52Var = g1().a.d;
        int i = i52Var != null ? i52Var.a : 0;
        j52 j52Var = g1().a.e;
        this.F = ((i42) g42Var).b(h42Var, k52Var, i, j52Var != null ? j52Var.a : 65535);
        fo2.z(this, new ai(this, (byte) 9));
        this.B = true;
    }

    @Override // com.aibrowser.runtime.kq3
    public final void X0() {
        this.E = null;
        this.F = null;
        this.B = false;
    }

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        if (this.B) {
            e1(cm3Var, g1(), (g42) t60.s(this, ay0.k));
            this.B = false;
        }
        int i = this.C;
        int iO = i != -1 ? et2.o(i, tz0.i(j), tz0.g(j)) : tz0.i(j);
        int i2 = this.D;
        um4 um4VarF = vl3Var.F(tz0.a(j, 0, 0, iO, i2 != -1 ? et2.o(i2, tz0.i(j), tz0.g(j)) : tz0.g(j), 3));
        return cm3Var.Z(um4VarF.k, um4VarF.l, mq1.k, new kd(um4VarF, (byte) 2));
    }

    public final void e1(cm3 cm3Var, jc6 jc6Var, g42 g42Var) {
        nb6 nb6Var = g86.b(jc6Var, cm3Var, g42Var, 3, true).d;
        float fG = nb6Var.g(0);
        float fG2 = nb6Var.g(1);
        float fG3 = nb6Var.g(2);
        this.C = rl3.x(fG, fG2, fG3, this.z, 1);
        this.D = rl3.x(fG, fG2, fG3, this.A, Integer.MAX_VALUE);
    }

    @Override // com.aibrowser.runtime.hc1, com.aibrowser.runtime.ep4
    public final void f() {
        this.B = true;
        ip2.y(this);
    }

    public final void f1(gj3 gj3Var) {
        if (this.B) {
            e1(gj3Var, g1(), (g42) t60.s(this, ay0.k));
            this.B = false;
        }
        int i = this.C;
        this.C = i >= 0 ? i : 0;
        int i2 = this.D;
        if (i2 == -1) {
            i2 = Integer.MAX_VALUE;
        }
        this.D = i2;
    }

    public final jc6 g1() {
        jc6 jc6Var = this.E;
        if (jc6Var != null) {
            return jc6Var;
        }
        ul2.b("Resolved style is not set.");
        lw.m();
        return null;
    }

    @Override // com.aibrowser.runtime.z53
    public final int p(gj3 gj3Var, vl3 vl3Var, int i) {
        f1(gj3Var);
        int i2 = this.C;
        if (i2 == this.D) {
            return i2;
        }
        int iV = vl3Var.V(i);
        int i3 = this.C;
        int i4 = this.D;
        if (iV < i3) {
            iV = i3;
        }
        return iV > i4 ? i4 : iV;
    }

    @Override // com.aibrowser.runtime.d24
    public final void z0() {
        if (this.F != null) {
            fo2.z(this, new s6(this, (byte) 24));
        }
        this.B = true;
        ip2.y(this);
    }
}
