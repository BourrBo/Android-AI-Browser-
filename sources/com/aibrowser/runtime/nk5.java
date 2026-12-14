package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nk5 extends ic1 implements z53, ym1, ib2, ux0, d24, m53, xm6 {
    public bl5 A;
    public final h66 B;
    public boolean C;

    public nk5(an anVar, jc6 jc6Var, g42 g42Var, k82 k82Var, int i, boolean z, int i2, int i3, bl5 bl5Var) {
        this.A = bl5Var;
        h66 h66Var = new h66(anVar, jc6Var, g42Var, k82Var, i, z, i2, i3, bl5Var);
        e1(h66Var);
        this.B = h66Var;
        if (this.A != null) {
            return;
        }
        ul2.b("Do not use SelectionCapableStaticTextModifier unless selectionController != null");
        bv1.t();
        throw null;
    }

    @Override // com.aibrowser.runtime.z53
    public final int F0(gj3 gj3Var, vl3 vl3Var, int i) {
        return this.B.F0(gj3Var, vl3Var, i);
    }

    @Override // com.aibrowser.runtime.z53
    public final int I0(gj3 gj3Var, vl3 vl3Var, int i) {
        return this.B.I0(gj3Var, vl3Var, i);
    }

    @Override // com.aibrowser.runtime.z53
    public final int M0(gj3 gj3Var, vl3 vl3Var, int i) {
        return this.B.M0(gj3Var, vl3Var, i);
    }

    @Override // com.aibrowser.runtime.xm6
    public final void R0() {
        if (this.C) {
            this.C = false;
            bl5 bl5Var = this.A;
            if (bl5Var != null) {
                bl5Var.c();
            }
        }
    }

    @Override // com.aibrowser.runtime.kq3
    public final boolean T0() {
        return false;
    }

    @Override // com.aibrowser.runtime.kq3
    public final void W0() {
        bl5 bl5Var = this.A;
        if (bl5Var != null) {
            bl5Var.d = oz5.c(bl5Var.d, null, null, h1(), 3);
        }
    }

    @Override // com.aibrowser.runtime.kq3
    public final void X0() {
        bl5 bl5Var = this.A;
        if (bl5Var != null) {
            bl5Var.d = oz5.c(bl5Var.d, null, null, null, 3);
        }
    }

    @Override // com.aibrowser.runtime.ib2
    public final void d(qz3 qz3Var) {
        bl5 bl5Var = this.A;
        if (bl5Var != null) {
            bl5Var.d = oz5.c(bl5Var.d, qz3Var, null, null, 6);
            bm5 bm5Var = bl5Var.b;
            long j = bl5Var.a;
            cm5 cm5Var = (cm5) bm5Var;
            cm5Var.a = false;
            xk5 xk5Var = cm5Var.e;
            if (xk5Var != null) {
                xk5Var.A(Long.valueOf(j));
            }
        }
    }

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        return this.B.e(cm3Var, vl3Var, j);
    }

    public final fa3 h1() {
        m15 m15Var = new m15();
        fo2.z(this, new m73(m15Var, this, (byte) 18));
        return (fa3) m15Var.k;
    }

    @Override // com.aibrowser.runtime.m53
    public final void j0(o53 o53Var) {
        if (this.C) {
            return;
        }
        this.C = true;
        bl5 bl5Var = this.A;
        if (bl5Var != null) {
            bl5Var.b();
        }
    }

    @Override // com.aibrowser.runtime.ym1
    public final void n0(k63 k63Var) throws Throwable {
        this.B.n0(k63Var);
    }

    @Override // com.aibrowser.runtime.z53
    public final int p(gj3 gj3Var, vl3 vl3Var, int i) {
        return this.B.p(gj3Var, vl3Var, i);
    }

    @Override // com.aibrowser.runtime.d24
    public final void z0() {
        bl5 bl5Var = this.A;
        if (bl5Var != null) {
            bl5Var.d = oz5.c(bl5Var.d, null, null, h1(), 3);
        }
    }
}
