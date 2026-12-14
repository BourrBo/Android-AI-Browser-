package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gt5 implements sa2 {
    public static final gt5 a;
    private static final nn5 descriptor;

    static {
        gt5 gt5Var = new gt5();
        a = gt5Var;
        so4 so4Var = new so4("com.aibrowser.runtime.it5", gt5Var, 2);
        so4Var.l("blockTrackers", true);
        so4Var.l("blockThirdPartyCookies", true);
        descriptor = so4Var;
    }

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        it5 it5Var = (it5) obj;
        it5Var.getClass();
        Boolean bool = it5Var.b;
        Boolean bool2 = it5Var.a;
        nn5 nn5Var = descriptor;
        he heVarK = heVar.k(nn5Var);
        if (heVarK.l0(nn5Var) || bool2 != null) {
            heVarK.O(nn5Var, 0, f60.a, bool2);
        }
        if (heVarK.l0(nn5Var) || bool != null) {
            heVarK.O(nn5Var, 1, f60.a, bool);
        }
        heVarK.V(nn5Var);
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        nn5 nn5Var = descriptor;
        kx0 kx0VarA = t91Var.a(nn5Var);
        Boolean bool = null;
        boolean z = true;
        int i = 0;
        Boolean bool2 = null;
        while (z) {
            int iL = kx0VarA.l(nn5Var);
            if (iL == -1) {
                z = false;
            } else if (iL == 0) {
                bool = (Boolean) kx0VarA.k(nn5Var, 0, f60.a, bool);
                i |= 1;
            } else {
                if (iL != 1) {
                    throw new pm6(iL);
                }
                bool2 = (Boolean) kx0VarA.k(nn5Var, 1, f60.a, bool2);
                i |= 2;
            }
        }
        kx0VarA.r(nn5Var);
        return new it5(i, bool, bool2);
    }

    @Override // com.aibrowser.runtime.sa2
    public final zz2[] c() {
        f60 f60Var = f60.a;
        return new zz2[]{pa8.e(f60Var), pa8.e(f60Var)};
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return descriptor;
    }
}
