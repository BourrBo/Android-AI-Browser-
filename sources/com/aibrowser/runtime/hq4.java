package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hq4 implements sa2 {
    public static final hq4 a;
    private static final nn5 descriptor;

    static {
        hq4 hq4Var = new hq4();
        a = hq4Var;
        so4 so4Var = new so4("com.aibrowser.runtime.jq4", hq4Var, 4);
        so4Var.l("schemaVersion", false);
        so4Var.l("createdAtEpochMillis", false);
        so4Var.l("preferences", false);
        so4Var.l("browserData", false);
        descriptor = so4Var;
    }

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        jq4 jq4Var = (jq4) obj;
        jq4Var.getClass();
        nn5 nn5Var = descriptor;
        he heVarK = heVar.k(nn5Var);
        heVarK.K(0, jq4Var.a, nn5Var);
        heVarK.M(nn5Var, 1, jq4Var.b);
        heVarK.P(nn5Var, 2, vq4.a, jq4Var.c);
        heVarK.P(nn5Var, 3, oq4.a, jq4Var.d);
        heVarK.V(nn5Var);
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        nn5 nn5Var = descriptor;
        kx0 kx0VarA = t91Var.a(nn5Var);
        int i = 0;
        int iB = 0;
        long jX = 0;
        xq4 xq4Var = null;
        qq4 qq4Var = null;
        boolean z = true;
        while (z) {
            int iL = kx0VarA.l(nn5Var);
            if (iL == -1) {
                z = false;
            } else if (iL == 0) {
                iB = kx0VarA.b(nn5Var, 0);
                i |= 1;
            } else if (iL == 1) {
                jX = kx0VarA.x(nn5Var, 1);
                i |= 2;
            } else if (iL == 2) {
                xq4Var = (xq4) kx0VarA.o(nn5Var, 2, vq4.a, xq4Var);
                i |= 4;
            } else {
                if (iL != 3) {
                    throw new pm6(iL);
                }
                qq4Var = (qq4) kx0VarA.o(nn5Var, 3, oq4.a, qq4Var);
                i |= 8;
            }
        }
        kx0VarA.r(nn5Var);
        return new jq4(i, iB, jX, xq4Var, qq4Var);
    }

    @Override // com.aibrowser.runtime.sa2
    public final zz2[] c() {
        return new zz2[]{co2.a, yi3.a, vq4.a, oq4.a};
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return descriptor;
    }
}
