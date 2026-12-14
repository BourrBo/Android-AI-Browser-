package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sq4 implements sa2 {
    public static final sq4 a;
    private static final nn5 descriptor;

    static {
        sq4 sq4Var = new sq4();
        a = sq4Var;
        so4 so4Var = new so4("com.aibrowser.runtime.uq4", sq4Var, 4);
        so4Var.l("url", false);
        so4Var.l("title", false);
        so4Var.l("lastVisitedAt", false);
        so4Var.l("visitCount", false);
        descriptor = so4Var;
    }

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        uq4 uq4Var = (uq4) obj;
        uq4Var.getClass();
        nn5 nn5Var = descriptor;
        he heVarK = heVar.k(nn5Var);
        heVarK.T(nn5Var, 0, uq4Var.a);
        heVarK.T(nn5Var, 1, uq4Var.b);
        heVarK.M(nn5Var, 2, uq4Var.c);
        heVarK.K(3, uq4Var.d, nn5Var);
        heVarK.V(nn5Var);
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        nn5 nn5Var = descriptor;
        kx0 kx0VarA = t91Var.a(nn5Var);
        int i = 0;
        int iB = 0;
        String strJ = null;
        String strJ2 = null;
        long jX = 0;
        boolean z = true;
        while (z) {
            int iL = kx0VarA.l(nn5Var);
            if (iL == -1) {
                z = false;
            } else if (iL == 0) {
                strJ = kx0VarA.j(nn5Var, 0);
                i |= 1;
            } else if (iL == 1) {
                strJ2 = kx0VarA.j(nn5Var, 1);
                i |= 2;
            } else if (iL == 2) {
                jX = kx0VarA.x(nn5Var, 2);
                i |= 4;
            } else {
                if (iL != 3) {
                    throw new pm6(iL);
                }
                iB = kx0VarA.b(nn5Var, 3);
                i |= 8;
            }
        }
        kx0VarA.r(nn5Var);
        return new uq4(i, strJ, strJ2, jX, iB);
    }

    @Override // com.aibrowser.runtime.sa2
    public final zz2[] c() {
        e06 e06Var = e06.a;
        return new zz2[]{e06Var, e06Var, yi3.a, co2.a};
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return descriptor;
    }
}
