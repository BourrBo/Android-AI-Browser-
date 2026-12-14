package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cu6 implements sa2 {
    public static final cu6 a;
    private static final nn5 descriptor;

    static {
        cu6 cu6Var = new cu6();
        a = cu6Var;
        so4 so4Var = new so4("com.aibrowser.runtime.eu6", cu6Var, 1);
        so4Var.l("initialUrl", false);
        descriptor = so4Var;
    }

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        eu6 eu6Var = (eu6) obj;
        eu6Var.getClass();
        nn5 nn5Var = descriptor;
        he heVarK = heVar.k(nn5Var);
        heVarK.T(nn5Var, 0, eu6Var.a);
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
        return new eu6(i, strJ);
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
