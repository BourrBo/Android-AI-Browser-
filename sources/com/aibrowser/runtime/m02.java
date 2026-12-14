package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class m02 extends k02 implements h41 {
    @Override // com.aibrowser.runtime.h41
    public final pn6 R(s43 s43Var) {
        pn6 pn6VarA;
        s43Var.getClass();
        pn6 pn6VarR0 = s43Var.r0();
        if (pn6VarR0 instanceof k02) {
            pn6VarA = pn6VarR0;
        } else {
            if (!(pn6VarR0 instanceof zr5)) {
                bv1.p();
                return null;
            }
            zr5 zr5Var = (zr5) pn6VarR0;
            pn6VarA = yo8.a(zr5Var, zr5Var.s0(true));
        }
        return v98.c(pn6VarA, pn6VarR0);
    }

    @Override // com.aibrowser.runtime.h41
    public final boolean f0() {
        zr5 zr5Var = this.l;
        return (zr5Var.o0().A() instanceof tj6) && qp2.o(zr5Var.o0(), this.m.o0());
    }

    @Override // com.aibrowser.runtime.s43
    public final s43 q0(x43 x43Var) {
        zr5 zr5Var = this.l;
        zr5Var.getClass();
        zr5 zr5Var2 = this.m;
        zr5Var2.getClass();
        return new m02(zr5Var, zr5Var2);
    }

    @Override // com.aibrowser.runtime.pn6
    public final pn6 s0(boolean z) {
        return yo8.a(this.l.s0(z), this.m.s0(z));
    }

    @Override // com.aibrowser.runtime.pn6
    /* JADX INFO: renamed from: t0 */
    public final pn6 q0(x43 x43Var) {
        zr5 zr5Var = this.l;
        zr5Var.getClass();
        zr5 zr5Var2 = this.m;
        zr5Var2.getClass();
        return new m02(zr5Var, zr5Var2);
    }

    @Override // com.aibrowser.runtime.k02
    public final String toString() {
        return "(" + this.l + ".." + this.m + ')';
    }

    @Override // com.aibrowser.runtime.pn6
    public final pn6 u0(ui6 ui6Var) {
        ui6Var.getClass();
        return yo8.a(this.l.u0(ui6Var), this.m.u0(ui6Var));
    }
}
