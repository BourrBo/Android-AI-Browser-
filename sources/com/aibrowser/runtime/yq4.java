package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yq4 implements sa2 {
    public static final yq4 a;
    private static final nn5 descriptor;

    static {
        yq4 yq4Var = new yq4();
        a = yq4Var;
        so4 so4Var = new so4("com.aibrowser.runtime.ar4", yq4Var, 2);
        so4Var.l("query", false);
        so4Var.l("searchedAt", false);
        descriptor = so4Var;
    }

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        ar4 ar4Var = (ar4) obj;
        ar4Var.getClass();
        nn5 nn5Var = descriptor;
        he heVarK = heVar.k(nn5Var);
        heVarK.T(nn5Var, 0, ar4Var.a);
        heVarK.M(nn5Var, 1, ar4Var.b);
        heVarK.V(nn5Var);
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        nn5 nn5Var = descriptor;
        kx0 kx0VarA = t91Var.a(nn5Var);
        String strJ = null;
        long jX = 0;
        boolean z = true;
        int i = 0;
        while (z) {
            int iL = kx0VarA.l(nn5Var);
            if (iL == -1) {
                z = false;
            } else if (iL == 0) {
                strJ = kx0VarA.j(nn5Var, 0);
                i |= 1;
            } else {
                if (iL != 1) {
                    throw new pm6(iL);
                }
                jX = kx0VarA.x(nn5Var, 1);
                i |= 2;
            }
        }
        kx0VarA.r(nn5Var);
        return new ar4(i, jX, strJ);
    }

    @Override // com.aibrowser.runtime.sa2
    public final zz2[] c() {
        return new zz2[]{e06.a, yi3.a};
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return descriptor;
    }
}
