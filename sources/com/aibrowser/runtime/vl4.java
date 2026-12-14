package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vl4 implements sa2 {
    public static final vl4 a;
    private static final nn5 descriptor;

    static {
        vl4 vl4Var = new vl4();
        a = vl4Var;
        so4 so4Var = new so4("com.aibrowser.runtime.xl4", vl4Var, 2);
        so4Var.l("settings", true);
        so4Var.l("signingCertificateBaseline", true);
        descriptor = so4Var;
    }

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        xl4 xl4Var = (xl4) obj;
        xl4Var.getClass();
        String str = xl4Var.b;
        nj5 nj5Var = xl4Var.a;
        nn5 nn5Var = descriptor;
        he heVarK = heVar.k(nn5Var);
        if (heVarK.l0(nn5Var) || !qp2.o(nj5Var, new nj5())) {
            heVarK.P(nn5Var, 0, lj5.a, nj5Var);
        }
        if (heVarK.l0(nn5Var) || str != null) {
            heVarK.O(nn5Var, 1, e06.a, str);
        }
        heVarK.V(nn5Var);
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        nn5 nn5Var = descriptor;
        kx0 kx0VarA = t91Var.a(nn5Var);
        nj5 nj5Var = null;
        boolean z = true;
        int i = 0;
        String str = null;
        while (z) {
            int iL = kx0VarA.l(nn5Var);
            if (iL == -1) {
                z = false;
            } else if (iL == 0) {
                nj5Var = (nj5) kx0VarA.o(nn5Var, 0, lj5.a, nj5Var);
                i |= 1;
            } else {
                if (iL != 1) {
                    throw new pm6(iL);
                }
                str = (String) kx0VarA.k(nn5Var, 1, e06.a, str);
                i |= 2;
            }
        }
        kx0VarA.r(nn5Var);
        return new xl4(i, nj5Var, str);
    }

    @Override // com.aibrowser.runtime.sa2
    public final zz2[] c() {
        return new zz2[]{lj5.a, pa8.e(e06.a)};
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return descriptor;
    }
}
