package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class a43 extends v25 {
    public final o33 l;
    public final r23 m;
    public final int n;
    public final qz2 o;
    public final String p;
    public final b73 q;

    public a43(o33 o33Var, r23 r23Var, int i, qz2 qz2Var, xj6 xj6Var) {
        r23Var.getClass();
        xj6Var.getClass();
        this.l = o33Var;
        this.m = r23Var;
        this.n = i;
        this.o = qz2Var;
        String str = r23Var.b;
        this.p = q06.c0(str, "<", false) ? null : str;
        this.q = hw2.t(fc3.k, new h2((byte) 18, this, xj6Var, false));
    }

    @Override // com.aibrowser.runtime.rz2
    public final boolean E() {
        return this.m.d != null;
    }

    @Override // com.aibrowser.runtime.rz2
    public final boolean R() {
        o33 o33Var = this.l;
        if ((o33Var instanceof m43) || (o33Var.D() instanceof pz2) || t25.f(o33Var)) {
            yz2[] yz2VarArr = dz.a;
            r23 r23Var = this.m;
            r23Var.getClass();
            return dz.A.I(dz.a[54], r23Var);
        }
        StringBuilder sb = new StringBuilder("Only constructors and top-level callables are supported for now: ");
        sb.append(o33Var.D());
        bv1.o(sb, o33Var.getName(), this.p);
        return false;
    }

    @Override // com.aibrowser.runtime.v25
    public final r25 a() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.v25
    public final boolean f() {
        yz2[] yz2VarArr = dz.a;
        r23 r23Var = this.m;
        r23Var.getClass();
        return dz.A.I(dz.a[54], r23Var);
    }

    @Override // com.aibrowser.runtime.rz2
    public final int getIndex() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.rz2
    public final String getName() {
        return this.p;
    }

    @Override // com.aibrowser.runtime.rz2
    public final a03 getType() {
        return (a03) this.q.getValue();
    }

    @Override // com.aibrowser.runtime.rz2
    public final qz2 h() {
        return this.o;
    }
}
