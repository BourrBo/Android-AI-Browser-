package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q04 extends kc1 implements h41 {
    public final zr5 l;

    public q04(zr5 zr5Var) {
        zr5Var.getClass();
        this.l = zr5Var;
    }

    @Override // com.aibrowser.runtime.h41
    public final pn6 R(s43 s43Var) {
        s43Var.getClass();
        pn6 pn6VarR0 = s43Var.r0();
        if (!lk6.f(pn6VarR0) && !lk6.e(pn6VarR0)) {
            return pn6VarR0;
        }
        if (pn6VarR0 instanceof zr5) {
            zr5 zr5Var = (zr5) pn6VarR0;
            zr5 zr5VarS0 = zr5Var.s0(false);
            return !lk6.f(zr5Var) ? zr5VarS0 : new q04(zr5VarS0);
        }
        if (!(pn6VarR0 instanceof k02)) {
            bv1.p();
            return null;
        }
        k02 k02Var = (k02) pn6VarR0;
        zr5 zr5Var2 = k02Var.l;
        zr5 zr5VarS1 = zr5Var2.s0(false);
        if (lk6.f(zr5Var2)) {
            zr5VarS1 = new q04(zr5VarS1);
        }
        zr5 zr5Var3 = k02Var.m;
        zr5 zr5VarS2 = zr5Var3.s0(false);
        if (lk6.f(zr5Var3)) {
            zr5VarS2 = new q04(zr5VarS2);
        }
        return v98.d(yo8.a(zr5VarS1, zr5VarS2), v98.b(pn6VarR0));
    }

    @Override // com.aibrowser.runtime.h41
    public final boolean f0() {
        return true;
    }

    @Override // com.aibrowser.runtime.kc1, com.aibrowser.runtime.s43
    public final boolean p0() {
        return false;
    }

    @Override // com.aibrowser.runtime.pn6
    public final pn6 u0(ui6 ui6Var) {
        ui6Var.getClass();
        return new q04(this.l.u0(ui6Var));
    }

    @Override // com.aibrowser.runtime.zr5
    /* JADX INFO: renamed from: v0 */
    public final zr5 s0(boolean z) {
        return z ? this.l.s0(true) : this;
    }

    @Override // com.aibrowser.runtime.zr5
    /* JADX INFO: renamed from: w0 */
    public final zr5 u0(ui6 ui6Var) {
        ui6Var.getClass();
        return new q04(this.l.u0(ui6Var));
    }

    @Override // com.aibrowser.runtime.kc1
    public final zr5 x0() {
        return this.l;
    }
}
