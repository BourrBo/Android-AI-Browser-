package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class t81 implements zz2 {
    public static final t81 a = new t81();
    public static final b73 b = hw2.t(fc3.k, new t6(22));

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        m81 m81Var = (m81) obj;
        m81Var.getClass();
        nn5 nn5VarD = d();
        he heVarK = heVar.k(nn5VarD);
        heVarK.K(0, m81Var.b, a.d());
        heVarK.V(nn5VarD);
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        nn5 nn5VarD = d();
        kx0 kx0VarA = t91Var.a(nn5VarD);
        boolean z = false;
        int iB = 0;
        while (true) {
            t81 t81Var = a;
            int iL = kx0VarA.l(t81Var.d());
            if (iL == -1) {
                kx0VarA.r(nn5VarD);
                if (z) {
                    return new m81(iB);
                }
                throw new ep3("days", d().a());
            }
            if (iL != 0) {
                ye8.a(iL);
                throw null;
            }
            iB = kx0VarA.b(t81Var.d(), 0);
            z = true;
        }
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return (nn5) b.getValue();
    }
}
