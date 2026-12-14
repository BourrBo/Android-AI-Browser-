package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k02 extends pn6 implements n02 {
    public final zr5 l;
    public final zr5 m;

    public k02(zr5 zr5Var, zr5 zr5Var2) {
        zr5Var.getClass();
        zr5Var2.getClass();
        this.l = zr5Var;
        this.m = zr5Var2;
    }

    @Override // com.aibrowser.runtime.s43
    public um3 J() {
        return v0().J();
    }

    @Override // com.aibrowser.runtime.s43
    public final List m0() {
        return v0().m0();
    }

    @Override // com.aibrowser.runtime.s43
    public final ui6 n0() {
        return v0().n0();
    }

    @Override // com.aibrowser.runtime.s43
    public final zi6 o0() {
        return v0().o0();
    }

    @Override // com.aibrowser.runtime.s43
    public final boolean p0() {
        return v0().p0();
    }

    public String toString() {
        return mf1.e.P(this);
    }

    public zr5 v0() {
        return this.l;
    }

    public String w0(mf1 mf1Var, mf1 mf1Var2) {
        boolean zP = mf1Var2.a.p();
        zr5 zr5Var = this.m;
        zr5 zr5Var2 = this.l;
        if (!zP) {
            return mf1Var.w(mf1Var.P(zr5Var2), mf1Var.P(zr5Var), u98.e(this));
        }
        return "(" + mf1Var.P(zr5Var2) + ".." + mf1Var.P(zr5Var) + ')';
    }
}
