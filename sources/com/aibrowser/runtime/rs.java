package com.aibrowser.runtime;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rs implements sa2 {
    public static final rs a;
    private static final nn5 descriptor;

    static {
        rs rsVar = new rs();
        a = rsVar;
        so4 so4Var = new so4("com.aibrowser.runtime.ts", rsVar, 7);
        so4Var.l("schemaVersion", false);
        so4Var.l("algorithm", false);
        so4Var.l("iterations", false);
        so4Var.l("saltBase64", false);
        so4Var.l("verifierBase64", false);
        so4Var.l("createdAtEpochMillis", false);
        so4Var.l("integrityVersion", false);
        descriptor = so4Var;
    }

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        ts tsVar = (ts) obj;
        tsVar.getClass();
        nn5 nn5Var = descriptor;
        he heVarK = heVar.k(nn5Var);
        heVarK.K(0, tsVar.a, nn5Var);
        heVarK.T(nn5Var, 1, tsVar.b);
        heVarK.K(2, tsVar.c, nn5Var);
        heVarK.T(nn5Var, 3, tsVar.d);
        heVarK.T(nn5Var, 4, tsVar.e);
        heVarK.M(nn5Var, 5, tsVar.f);
        heVarK.K(6, tsVar.g, nn5Var);
        heVarK.V(nn5Var);
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        nn5 nn5Var = descriptor;
        kx0 kx0VarA = t91Var.a(nn5Var);
        int i = 0;
        int iB = 0;
        int iB2 = 0;
        int iB3 = 0;
        String strJ = null;
        String strJ2 = null;
        String strJ3 = null;
        long jX = 0;
        boolean z = true;
        while (z) {
            int iL = kx0VarA.l(nn5Var);
            switch (iL) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    break;
                case 0:
                    iB = kx0VarA.b(nn5Var, 0);
                    i |= 1;
                    break;
                case 1:
                    strJ = kx0VarA.j(nn5Var, 1);
                    i |= 2;
                    break;
                case 2:
                    iB2 = kx0VarA.b(nn5Var, 2);
                    i |= 4;
                    break;
                case 3:
                    strJ2 = kx0VarA.j(nn5Var, 3);
                    i |= 8;
                    break;
                case 4:
                    strJ3 = kx0VarA.j(nn5Var, 4);
                    i |= 16;
                    break;
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                    jX = kx0VarA.x(nn5Var, 5);
                    i |= 32;
                    break;
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                    iB3 = kx0VarA.b(nn5Var, 6);
                    i |= 64;
                    break;
                default:
                    throw new pm6(iL);
            }
        }
        kx0VarA.r(nn5Var);
        return new ts(i, iB, strJ, iB2, strJ2, strJ3, jX, iB3);
    }

    @Override // com.aibrowser.runtime.sa2
    public final zz2[] c() {
        co2 co2Var = co2.a;
        e06 e06Var = e06.a;
        return new zz2[]{co2Var, e06Var, co2Var, e06Var, e06Var, yi3.a, co2Var};
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return descriptor;
    }
}
