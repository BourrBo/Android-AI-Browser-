package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hr4 implements sa2 {
    public static final hr4 a;
    private static final nn5 descriptor;

    static {
        hr4 hr4Var = new hr4();
        a = hr4Var;
        so4 so4Var = new so4("com.aibrowser.runtime.jr4", hr4Var, 5);
        so4Var.l("id", false);
        so4Var.l("name", false);
        so4Var.l("colorArgb", false);
        so4Var.l("position", false);
        so4Var.l("createdAt", false);
        descriptor = so4Var;
    }

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        jr4 jr4Var = (jr4) obj;
        jr4Var.getClass();
        nn5 nn5Var = descriptor;
        he heVarK = heVar.k(nn5Var);
        heVarK.T(nn5Var, 0, jr4Var.a);
        heVarK.T(nn5Var, 1, jr4Var.b);
        heVarK.M(nn5Var, 2, jr4Var.c);
        heVarK.K(3, jr4Var.d, nn5Var);
        heVarK.M(nn5Var, 4, jr4Var.e);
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
        long jX2 = 0;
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
            } else if (iL == 3) {
                iB = kx0VarA.b(nn5Var, 3);
                i |= 8;
            } else {
                if (iL != 4) {
                    throw new pm6(iL);
                }
                jX2 = kx0VarA.x(nn5Var, 4);
                i |= 16;
            }
        }
        kx0VarA.r(nn5Var);
        return new jr4(i, strJ, strJ2, jX, iB, jX2);
    }

    @Override // com.aibrowser.runtime.sa2
    public final zz2[] c() {
        e06 e06Var = e06.a;
        yi3 yi3Var = yi3.a;
        return new zz2[]{e06Var, e06Var, yi3Var, co2.a, yi3Var};
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return descriptor;
    }
}
