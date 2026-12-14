package com.aibrowser.runtime;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class er4 implements sa2 {
    public static final er4 a;
    private static final nn5 descriptor;

    static {
        er4 er4Var = new er4();
        a = er4Var;
        so4 so4Var = new so4("com.aibrowser.runtime.gr4", er4Var, 9);
        so4Var.l("id", false);
        so4Var.l("url", false);
        so4Var.l("title", false);
        so4Var.l("position", false);
        so4Var.l("groupId", false);
        so4Var.l("isPinned", false);
        so4Var.l("isActive", false);
        so4Var.l("createdAt", false);
        so4Var.l("lastAccessedAt", false);
        descriptor = so4Var;
    }

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        gr4 gr4Var = (gr4) obj;
        gr4Var.getClass();
        nn5 nn5Var = descriptor;
        he heVarK = heVar.k(nn5Var);
        heVarK.T(nn5Var, 0, gr4Var.a);
        heVarK.T(nn5Var, 1, gr4Var.b);
        heVarK.T(nn5Var, 2, gr4Var.c);
        heVarK.K(3, gr4Var.d, nn5Var);
        heVarK.O(nn5Var, 4, e06.a, gr4Var.e);
        heVarK.A(nn5Var, 5, gr4Var.f);
        heVarK.A(nn5Var, 6, gr4Var.g);
        heVarK.M(nn5Var, 7, gr4Var.h);
        heVarK.M(nn5Var, 8, gr4Var.i);
        heVarK.V(nn5Var);
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        nn5 nn5Var = descriptor;
        kx0 kx0VarA = t91Var.a(nn5Var);
        int i = 0;
        int iB = 0;
        boolean zY = false;
        boolean zY2 = false;
        String strJ = null;
        String strJ2 = null;
        String strJ3 = null;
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
                    iB = kx0VarA.b(nn5Var, 3);
                    i |= 8;
                    break;
                case 4:
                    str = (String) kx0VarA.k(nn5Var, 4, e06.a, str);
                    i |= 16;
                    break;
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                    zY = kx0VarA.y(nn5Var, 5);
                    i |= 32;
                    break;
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                    zY2 = kx0VarA.y(nn5Var, 6);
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
        return new gr4(i, strJ, strJ2, strJ3, iB, str, zY, zY2, jX, jX2);
    }

    @Override // com.aibrowser.runtime.sa2
    public final zz2[] c() {
        e06 e06Var = e06.a;
        zz2 zz2VarE = pa8.e(e06Var);
        f60 f60Var = f60.a;
        yi3 yi3Var = yi3.a;
        return new zz2[]{e06Var, e06Var, e06Var, co2.a, zz2VarE, f60Var, f60Var, yi3Var, yi3Var};
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return descriptor;
    }
}
