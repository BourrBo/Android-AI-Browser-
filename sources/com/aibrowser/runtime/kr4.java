package com.aibrowser.runtime;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kr4 implements sa2 {
    public static final kr4 a;
    private static final nn5 descriptor;

    static {
        kr4 kr4Var = new kr4();
        a = kr4Var;
        so4 so4Var = new so4("com.aibrowser.runtime.mr4", kr4Var, 10);
        so4Var.l("id", false);
        so4Var.l("manifestUrl", false);
        so4Var.l("startUrl", false);
        so4Var.l("scopeUrl", false);
        so4Var.l("name", false);
        so4Var.l("shortName", false);
        so4Var.l("displayMode", false);
        so4Var.l("themeColorArgb", false);
        so4Var.l("installedAt", false);
        so4Var.l("updatedAt", false);
        descriptor = so4Var;
    }

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        mr4 mr4Var = (mr4) obj;
        mr4Var.getClass();
        nn5 nn5Var = descriptor;
        he heVarK = heVar.k(nn5Var);
        heVarK.T(nn5Var, 0, mr4Var.a);
        heVarK.T(nn5Var, 1, mr4Var.b);
        heVarK.T(nn5Var, 2, mr4Var.c);
        heVarK.T(nn5Var, 3, mr4Var.d);
        heVarK.T(nn5Var, 4, mr4Var.e);
        heVarK.T(nn5Var, 5, mr4Var.f);
        heVarK.T(nn5Var, 6, mr4Var.g);
        heVarK.O(nn5Var, 7, yi3.a, mr4Var.h);
        heVarK.M(nn5Var, 8, mr4Var.i);
        heVarK.M(nn5Var, 9, mr4Var.j);
        heVarK.V(nn5Var);
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        nn5 nn5Var = descriptor;
        kx0 kx0VarA = t91Var.a(nn5Var);
        Long l = null;
        int i = 0;
        String strJ = null;
        String strJ2 = null;
        String strJ3 = null;
        String strJ4 = null;
        String strJ5 = null;
        String strJ6 = null;
        String strJ7 = null;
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
                    strJ7 = kx0VarA.j(nn5Var, 6);
                    i |= 64;
                    break;
                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                    l = (Long) kx0VarA.k(nn5Var, 7, yi3.a, l);
                    i |= 128;
                    break;
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                    jX = kx0VarA.x(nn5Var, 8);
                    i |= 256;
                    break;
                case lo8.a /* 9 */:
                    jX2 = kx0VarA.x(nn5Var, 9);
                    i |= 512;
                    break;
                default:
                    throw new pm6(iL);
            }
        }
        kx0VarA.r(nn5Var);
        return new mr4(i, strJ, strJ2, strJ3, strJ4, strJ5, strJ6, strJ7, l, jX, jX2);
    }

    @Override // com.aibrowser.runtime.sa2
    public final zz2[] c() {
        yi3 yi3Var = yi3.a;
        zz2 zz2VarE = pa8.e(yi3Var);
        e06 e06Var = e06.a;
        return new zz2[]{e06Var, e06Var, e06Var, e06Var, e06Var, e06Var, e06Var, zz2VarE, yi3Var, yi3Var};
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return descriptor;
    }
}
