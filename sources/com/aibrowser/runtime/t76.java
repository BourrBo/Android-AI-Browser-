package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/t76;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/d86;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class t76 extends sq3 {
    public final bg6 k;
    public final rb6 l;
    public final ra6 m;
    public final o n;
    public final boolean o;
    public final x03 p;
    public final jt q;
    public final boolean r;
    public final gt3 s;
    public final boolean t;
    public final hu3 u;

    public t76(bg6 bg6Var, rb6 rb6Var, ra6 ra6Var, o oVar, boolean z, x03 x03Var, jt jtVar, boolean z2, gt3 gt3Var, boolean z3, hu3 hu3Var) {
        this.k = bg6Var;
        this.l = rb6Var;
        this.m = ra6Var;
        this.n = oVar;
        this.o = z;
        this.p = x03Var;
        this.q = jtVar;
        this.r = z2;
        this.s = gt3Var;
        this.t = z3;
        this.u = hu3Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new d86(this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u);
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        b42 b42Var;
        vx5 vx5Var;
        d86 d86Var = (d86) kq3Var;
        f36 f36Var = d86Var.M;
        b42 b42Var2 = d86Var.L;
        boolean z = d86Var.E;
        bg6 bg6Var = d86Var.A;
        x03 x03Var = d86Var.F;
        ra6 ra6Var = d86Var.C;
        gt3 gt3Var = d86Var.I;
        boolean z2 = d86Var.J;
        hu3 hu3Var = d86Var.K;
        bg6 bg6Var2 = this.k;
        d86Var.A = bg6Var2;
        d86Var.B = this.l;
        ra6 ra6Var2 = this.m;
        d86Var.C = ra6Var2;
        d86Var.D = this.n;
        boolean z3 = this.o;
        d86Var.E = z3;
        x03 x03Var2 = this.p;
        d86Var.F = x03Var2;
        d86Var.G = this.q;
        d86Var.H = this.r;
        gt3 gt3Var2 = this.s;
        d86Var.I = gt3Var2;
        boolean z4 = this.t;
        d86Var.J = z4;
        hu3 hu3Var2 = this.u;
        d86Var.K = hu3Var2;
        byte b = 0;
        if (z3 != z || !qp2.o(bg6Var2, bg6Var) || !x03Var2.equals(x03Var) || !qp2.o(hu3Var2, hu3Var)) {
            if (z3 && (d86Var.j1() || d86Var.T != null)) {
                d86Var.m1(false);
            } else if (!z3) {
                d86Var.h1();
            }
        }
        if (z3 != z || z3 != z || x03Var2.a() != x03Var.a() || z4 != z2) {
            hw2.q(d86Var);
        }
        if (ra6Var2 != ra6Var) {
            f36Var.g1();
            if (d86Var.x) {
                ra6Var2.n = d86Var.U;
                if (d86Var.j1() && (vx5Var = d86Var.Q) != null) {
                    vx5Var.a(null);
                    d86Var.Q = qp2.U(d86Var.S0(), null, null, new c86(ra6Var2, null, b), 3);
                }
            }
            ra6Var2.m = new w76(d86Var, (byte) 2);
        }
        if (qp2.o(gt3Var2, gt3Var)) {
            b42Var = b42Var2;
        } else {
            f36Var.g1();
            b42Var = b42Var2;
            if (b42Var.x) {
                b42Var.j1(gt3Var2);
            }
        }
        if (z3 != z) {
            if (!z3) {
                d86Var.f1(b42Var);
            } else {
                d86Var.e1(b42Var);
                b42Var.j1(gt3Var2);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t76) {
            t76 t76Var = (t76) obj;
            if (qp2.o(this.k, t76Var.k) && qp2.o(this.l, t76Var.l) && this.m == t76Var.m && qp2.o(this.n, t76Var.n) && this.o == t76Var.o && this.p.equals(t76Var.p) && qp2.o(this.q, t76Var.q) && this.r == t76Var.r && qp2.o(this.s, t76Var.s) && this.t == t76Var.t && qp2.o(this.u, t76Var.u)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.m.hashCode() + ((this.l.hashCode() + (this.k.hashCode() * 31)) * 31)) * 31;
        o oVar = this.n;
        int iHashCode2 = (this.p.hashCode() + gt2.f(gt2.f((iHashCode + (oVar == null ? 0 : oVar.hashCode())) * 31, 31, this.o), 31, false)) * 31;
        jt jtVar = this.q;
        int iF = gt2.f((this.s.hashCode() + gt2.f((iHashCode2 + (jtVar == null ? 0 : jtVar.hashCode())) * 31, 31, this.r)) * 31, 31, this.t);
        hu3 hu3Var = this.u;
        return iF + (hu3Var != null ? hu3Var.hashCode() : 0);
    }

    public final String toString() {
        return "TextFieldDecoratorModifier(textFieldState=" + this.k + ", textLayoutState=" + this.l + ", textFieldSelectionState=" + this.m + ", filter=" + this.n + ", enabled=" + this.o + ", readOnly=false, keyboardOptions=" + this.p + ", keyboardActionHandler=" + this.q + ", singleLine=" + this.r + ", interactionSource=" + this.s + ", isPassword=" + this.t + ", stylusHandwritingTrigger=" + this.u + ")";
    }
}
