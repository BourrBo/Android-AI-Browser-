package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kq4 implements sa2 {
    public static final kq4 a;
    private static final nn5 descriptor;

    static {
        kq4 kq4Var = new kq4();
        a = kq4Var;
        so4 so4Var = new so4("com.aibrowser.runtime.mq4", kq4Var, 4);
        so4Var.l("url", false);
        so4Var.l("title", false);
        so4Var.l("createdAt", false);
        so4Var.l("updatedAt", false);
        descriptor = so4Var;
    }

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        mq4 mq4Var = (mq4) obj;
        mq4Var.getClass();
        nn5 nn5Var = descriptor;
        he heVarK = heVar.k(nn5Var);
        heVarK.T(nn5Var, 0, mq4Var.a);
        heVarK.T(nn5Var, 1, mq4Var.b);
        heVarK.M(nn5Var, 2, mq4Var.c);
        heVarK.M(nn5Var, 3, mq4Var.d);
        heVarK.V(nn5Var);
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        nn5 nn5Var = descriptor;
        kx0 kx0VarA = t91Var.a(nn5Var);
        int i = 0;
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
            } else {
                if (iL != 3) {
                    throw new pm6(iL);
                }
                jX2 = kx0VarA.x(nn5Var, 3);
                i |= 8;
            }
        }
        kx0VarA.r(nn5Var);
        return new mq4(i, jX, jX2, strJ, strJ2);
    }

    @Override // com.aibrowser.runtime.sa2
    public final zz2[] c() {
        e06 e06Var = e06.a;
        yi3 yi3Var = yi3.a;
        return new zz2[]{e06Var, e06Var, yi3Var, yi3Var};
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return descriptor;
    }
}
