package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qd6 implements zz2 {
    public static final qd6 a = new qd6();
    public static final b73 b = hw2.t(fc3.k, new nq4(23));

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        q81 q81Var = (q81) obj;
        q81Var.getClass();
        nn5 nn5VarD = d();
        he heVarK = heVar.k(nn5VarD);
        heVarK.M(a.d(), 0, q81Var.b);
        heVarK.V(nn5VarD);
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        nn5 nn5VarD = d();
        kx0 kx0VarA = t91Var.a(nn5VarD);
        long jX = 0;
        boolean z = false;
        while (true) {
            qd6 qd6Var = a;
            int iL = kx0VarA.l(qd6Var.d());
            if (iL == -1) {
                kx0VarA.r(nn5VarD);
                if (z) {
                    return new q81(jX);
                }
                throw new ep3("nanoseconds", d().a());
            }
            if (iL != 0) {
                ye8.a(iL);
                throw null;
            }
            jX = kx0VarA.x(qd6Var.d(), 0);
            z = true;
        }
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return (nn5) b.getValue();
    }
}
