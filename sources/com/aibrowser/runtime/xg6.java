package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class xg6 extends iu3 {
    public final iu3 o;
    public final boolean p;
    public final boolean q;
    public k82 r;
    public k82 s;
    public final long t;

    /* JADX WARN: Illegal instructions before constructor call */
    public xg6(iu3 iu3Var, k82 k82Var, k82 k82Var2, boolean z, boolean z2) {
        k82 k82VarI;
        k82 k82VarE;
        so5 so5Var = sv5.a;
        super(0L, pv5.o, sv5.i(k82Var, (iu3Var == null || (k82VarE = iu3Var.e()) == null) ? sv5.j.e : k82VarE, z), sv5.j(k82Var2, (iu3Var == null || (k82VarI = iu3Var.i()) == null) ? sv5.j.f : k82VarI));
        this.o = iu3Var;
        this.p = z;
        this.q = z2;
        this.r = this.e;
        this.s = this.f;
        this.t = hq2.o();
    }

    @Override // com.aibrowser.runtime.iu3
    public final void B(eu3 eu3Var) {
        kv7.a();
        throw null;
    }

    @Override // com.aibrowser.runtime.iu3
    public final iu3 C(k82 k82Var, k82 k82Var2) {
        k82 k82VarI = sv5.i(k82Var, this.r, true);
        k82 k82VarJ = sv5.j(k82Var2, this.s);
        return !this.p ? new xg6(D().C(null, k82VarJ), k82VarI, k82VarJ, false, true) : D().C(k82VarI, k82VarJ);
    }

    public final iu3 D() {
        iu3 iu3Var = this.o;
        return iu3Var == null ? sv5.j : iu3Var;
    }

    @Override // com.aibrowser.runtime.iu3, com.aibrowser.runtime.jv5
    public final void c() {
        iu3 iu3Var;
        this.c = true;
        if (!this.q || (iu3Var = this.o) == null) {
            return;
        }
        iu3Var.c();
    }

    @Override // com.aibrowser.runtime.jv5
    public final pv5 d() {
        return D().d();
    }

    @Override // com.aibrowser.runtime.iu3, com.aibrowser.runtime.jv5
    public final k82 e() {
        return this.r;
    }

    @Override // com.aibrowser.runtime.jv5
    public final boolean f() {
        return D().f();
    }

    @Override // com.aibrowser.runtime.jv5
    public final long g() {
        return D().g();
    }

    @Override // com.aibrowser.runtime.iu3, com.aibrowser.runtime.jv5
    public final int h() {
        return D().h();
    }

    @Override // com.aibrowser.runtime.iu3, com.aibrowser.runtime.jv5
    public final k82 i() {
        return this.s;
    }

    @Override // com.aibrowser.runtime.iu3, com.aibrowser.runtime.jv5
    public final void k() {
        kv7.a();
        throw null;
    }

    @Override // com.aibrowser.runtime.iu3, com.aibrowser.runtime.jv5
    public final void l() {
        kv7.a();
        throw null;
    }

    @Override // com.aibrowser.runtime.iu3, com.aibrowser.runtime.jv5
    public final void m() {
        D().m();
    }

    @Override // com.aibrowser.runtime.iu3, com.aibrowser.runtime.jv5
    public final void n(bz5 bz5Var) {
        D().n(bz5Var);
    }

    @Override // com.aibrowser.runtime.jv5
    public final void r(pv5 pv5Var) {
        kv7.a();
        throw null;
    }

    @Override // com.aibrowser.runtime.jv5
    public final void s(long j) {
        kv7.a();
        throw null;
    }

    @Override // com.aibrowser.runtime.iu3, com.aibrowser.runtime.jv5
    public final void t(int i) {
        D().t(i);
    }

    @Override // com.aibrowser.runtime.iu3, com.aibrowser.runtime.jv5
    public final jv5 u(k82 k82Var) {
        k82 k82VarI = sv5.i(k82Var, this.r, true);
        return !this.p ? sv5.e(D().u(null), k82VarI, true) : D().u(k82VarI);
    }

    @Override // com.aibrowser.runtime.iu3
    public final hw2 w() {
        return D().w();
    }

    @Override // com.aibrowser.runtime.iu3
    public final eu3 x() {
        return D().x();
    }

    @Override // com.aibrowser.runtime.iu3
    /* JADX INFO: renamed from: y */
    public final k82 e() {
        return this.r;
    }
}
