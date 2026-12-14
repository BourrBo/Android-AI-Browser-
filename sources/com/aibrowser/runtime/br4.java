package com.aibrowser.runtime;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class br4 implements sa2 {
    public static final br4 a;
    private static final nn5 descriptor;

    static {
        br4 br4Var = new br4();
        a = br4Var;
        so4 so4Var = new so4("com.aibrowser.runtime.dr4", br4Var, 9);
        so4Var.l("id", false);
        so4Var.l("name", false);
        so4Var.l("query", false);
        so4Var.l("category", false);
        so4Var.l("timeRange", false);
        so4Var.l("language", false);
        so4Var.l("domain", false);
        so4Var.l("createdAt", false);
        so4Var.l("updatedAt", false);
        descriptor = so4Var;
    }

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        dr4 dr4Var = (dr4) obj;
        dr4Var.getClass();
        nn5 nn5Var = descriptor;
        he heVarK = heVar.k(nn5Var);
        heVarK.T(nn5Var, 0, dr4Var.a);
        heVarK.T(nn5Var, 1, dr4Var.b);
        heVarK.T(nn5Var, 2, dr4Var.c);
        heVarK.T(nn5Var, 3, dr4Var.d);
        heVarK.T(nn5Var, 4, dr4Var.e);
        heVarK.T(nn5Var, 5, dr4Var.f);
        heVarK.O(nn5Var, 6, e06.a, dr4Var.g);
        heVarK.M(nn5Var, 7, dr4Var.h);
        heVarK.M(nn5Var, 8, dr4Var.i);
        heVarK.V(nn5Var);
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        nn5 nn5Var = descriptor;
        kx0 kx0VarA = t91Var.a(nn5Var);
        int i = 0;
        String strJ = null;
        String strJ2 = null;
        String strJ3 = null;
        String strJ4 = null;
        String strJ5 = null;
        String strJ6 = null;
        String str = null;
        long jX = 0;
        long jX2 = 0;
        boolean z = true;
        while (z) {
            int iL = kx0VarA.l(nn5Var);
            switch (iL) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    break;
                case 0:
                    strJ = kx0VarA.j(nn5Var, 0);
                    i |= 1;
                    break;
                case 1:
                    strJ2 = kx0VarA.j(nn5Var, 1);
                    i |= 2;
                    break;
                case 2:
                    strJ3 = kx0VarA.j(nn5Var, 2);
                    i |= 4;
                    break;
                case 3:
                    strJ4 = kx0VarA.j(nn5Var, 3);
                    i |= 8;
                    break;
                case 4:
                    strJ5 = kx0VarA.j(nn5Var, 4);
                    i |= 16;
                    break;
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                    strJ6 = kx0VarA.j(nn5Var, 5);
                    i |= 32;
                    break;
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                    str = (String) kx0VarA.k(nn5Var, 6, e06.a, str);
                    i |= 64;
                    break;
                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                    jX = kx0VarA.x(nn5Var, 7);
                    i |= 128;
                    break;
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                    jX2 = kx0VarA.x(nn5Var, 8);
                    i |= 256;
                    break;
                default:
                    throw new pm6(iL);
            }
        }
        kx0VarA.r(nn5Var);
        return new dr4(i, strJ, strJ2, strJ3, strJ4, strJ5, strJ6, str, jX, jX2);
    }

    @Override // com.aibrowser.runtime.sa2
    public final zz2[] c() {
        e06 e06Var = e06.a;
        zz2 zz2VarE = pa8.e(e06Var);
        yi3 yi3Var = yi3.a;
        return new zz2[]{e06Var, e06Var, e06Var, e06Var, e06Var, e06Var, zz2VarE, yi3Var, yi3Var};
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return descriptor;
    }
}
