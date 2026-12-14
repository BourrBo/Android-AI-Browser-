package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t80 implements sa2 {
    public static final t80 a;
    private static final nn5 descriptor;

    static {
        t80 t80Var = new t80();
        a = t80Var;
        so4 so4Var = new so4("com.aibrowser.runtime.v80", t80Var, 1);
        so4Var.l("initialUrl", true);
        descriptor = so4Var;
    }

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        v80 v80Var = (v80) obj;
        v80Var.getClass();
        String str = v80Var.a;
        nn5 nn5Var = descriptor;
        he heVarK = heVar.k(nn5Var);
        if (heVarK.l0(nn5Var) || !qp2.o(str, "about:blank")) {
            heVarK.T(nn5Var, 0, str);
        }
        heVarK.V(nn5Var);
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        nn5 nn5Var = descriptor;
        kx0 kx0VarA = t91Var.a(nn5Var);
        String strJ = null;
        boolean z = true;
        int i = 0;
        while (z) {
            int iL = kx0VarA.l(nn5Var);
            if (iL == -1) {
                z = false;
            } else {
                if (iL != 0) {
                    throw new pm6(iL);
                }
                strJ = kx0VarA.j(nn5Var, 0);
                i = 1;
            }
        }
        kx0VarA.r(nn5Var);
        return new v80(i, strJ);
    }

    @Override // com.aibrowser.runtime.sa2
    public final zz2[] c() {
        return new zz2[]{e06.a};
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return descriptor;
    }
}
