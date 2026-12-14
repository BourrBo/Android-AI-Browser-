package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class yg6 extends jv5 {
    public final jv5 e;
    public final boolean f;
    public final boolean g;
    public k82 h;
    public final long i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yg6(jv5 jv5Var, k82 k82Var, boolean z, boolean z2) {
        k82 k82VarE;
        super(0L, pv5.o);
        so5 so5Var = sv5.a;
        this.e = jv5Var;
        this.f = z;
        this.g = z2;
        this.h = sv5.i(k82Var, (jv5Var == null || (k82VarE = jv5Var.e()) == null) ? sv5.j.e : k82VarE, z);
        this.i = hq2.o();
    }

    @Override // com.aibrowser.runtime.jv5
    public final void c() {
        jv5 jv5Var;
        this.c = true;
        if (!this.g || (jv5Var = this.e) == null) {
            return;
        }
        jv5Var.c();
    }

    @Override // com.aibrowser.runtime.jv5
    public final pv5 d() {
        return v().d();
    }

    @Override // com.aibrowser.runtime.jv5
    public final k82 e() {
        return this.h;
    }

    @Override // com.aibrowser.runtime.jv5
    public final boolean f() {
        return v().f();
    }

    @Override // com.aibrowser.runtime.jv5
    public final long g() {
        return v().g();
    }

    @Override // com.aibrowser.runtime.jv5
    public final k82 i() {
        return null;
    }

    @Override // com.aibrowser.runtime.jv5
    public final void k() {
        kv7.a();
        throw null;
    }

    @Override // com.aibrowser.runtime.jv5
    public final void l() {
        kv7.a();
        throw null;
    }

    @Override // com.aibrowser.runtime.jv5
    public final void m() {
        v().m();
    }

    @Override // com.aibrowser.runtime.jv5
    public final void n(bz5 bz5Var) {
        v().n(bz5Var);
    }

    @Override // com.aibrowser.runtime.jv5
    public final jv5 u(k82 k82Var) {
        k82 k82VarI = sv5.i(k82Var, this.h, true);
        return !this.f ? sv5.e(v().u(null), k82VarI, true) : v().u(k82VarI);
    }

    public final jv5 v() {
        jv5 jv5Var = this.e;
        return jv5Var == null ? sv5.j : jv5Var;
    }
}
