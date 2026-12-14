package com.aibrowser.runtime;

import java.util.Set;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vq4 implements sa2 {
    public static final vq4 a;
    private static final nn5 descriptor;

    static {
        vq4 vq4Var = new vq4();
        a = vq4Var;
        so4 so4Var = new so4("com.aibrowser.runtime.xq4", vq4Var, 19);
        so4Var.l("theme", false);
        so4Var.l("dynamicColor", false);
        so4Var.l("highContrast", false);
        so4Var.l("toolbarPlacement", false);
        so4Var.l("showHomeShortcuts", false);
        so4Var.l("showHomePrivacyCard", false);
        so4Var.l("showHomePrivacyDashboard", false);
        so4Var.l("appLanguage", false);
        so4Var.l("enabledExtensionIds", false);
        so4Var.l("httpsOnly", false);
        so4Var.l("safeBrowsing", false);
        so4Var.l("cookiePolicy", false);
        so4Var.l("blockTrackers", false);
        so4Var.l("fingerprintingProtection", false);
        so4Var.l("blockSuspiciousNavigation", false);
        so4Var.l("blockRiskyDownloads", false);
        so4Var.l("clearSiteDataOnBackground", false);
        so4Var.l("customUserAgent", false);
        so4Var.l("searchEngineId", false);
        descriptor = so4Var;
    }

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        xq4 xq4Var = (xq4) obj;
        xq4Var.getClass();
        nn5 nn5Var = descriptor;
        he heVarK = heVar.k(nn5Var);
        b73[] b73VarArr = xq4.t;
        heVarK.P(nn5Var, 0, (zz2) b73VarArr[0].getValue(), xq4Var.a);
        heVarK.A(nn5Var, 1, xq4Var.b);
        heVarK.A(nn5Var, 2, xq4Var.c);
        heVarK.P(nn5Var, 3, (zz2) b73VarArr[3].getValue(), xq4Var.d);
        heVarK.A(nn5Var, 4, xq4Var.e);
        heVarK.A(nn5Var, 5, xq4Var.f);
        heVarK.A(nn5Var, 6, xq4Var.g);
        heVarK.P(nn5Var, 7, (zz2) b73VarArr[7].getValue(), xq4Var.h);
        heVarK.P(nn5Var, 8, (zz2) b73VarArr[8].getValue(), xq4Var.i);
        heVarK.A(nn5Var, 9, xq4Var.j);
        heVarK.A(nn5Var, 10, xq4Var.k);
        heVarK.P(nn5Var, 11, (zz2) b73VarArr[11].getValue(), xq4Var.l);
        heVarK.A(nn5Var, 12, xq4Var.m);
        heVarK.A(nn5Var, 13, xq4Var.n);
        heVarK.A(nn5Var, 14, xq4Var.o);
        heVarK.A(nn5Var, 15, xq4Var.p);
        heVarK.A(nn5Var, 16, xq4Var.q);
        heVarK.T(nn5Var, 17, xq4Var.r);
        heVarK.T(nn5Var, 18, xq4Var.s);
        heVarK.V(nn5Var);
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        int i;
        nn5 nn5Var = descriptor;
        kx0 kx0VarA = t91Var.a(nn5Var);
        b73[] b73VarArr = xq4.t;
        Set set = null;
        p11 p11Var = null;
        vv vvVar = null;
        ue6 ue6Var = null;
        mr mrVar = null;
        String strJ = null;
        String strJ2 = null;
        boolean z = true;
        int i2 = 0;
        boolean zY = false;
        boolean zY2 = false;
        boolean zY3 = false;
        boolean zY4 = false;
        boolean zY5 = false;
        boolean zY6 = false;
        boolean zY7 = false;
        boolean zY8 = false;
        boolean zY9 = false;
        boolean zY10 = false;
        boolean zY11 = false;
        boolean zY12 = false;
        while (z) {
            int iL = kx0VarA.l(nn5Var);
            switch (iL) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    continue;
                case 0:
                    vvVar = (vv) kx0VarA.o(nn5Var, 0, (zz2) b73VarArr[0].getValue(), vvVar);
                    i2 |= 1;
                    continue;
                case 1:
                    zY = kx0VarA.y(nn5Var, 1);
                    i2 |= 2;
                    continue;
                case 2:
                    zY2 = kx0VarA.y(nn5Var, 2);
                    i2 |= 4;
                    continue;
                case 3:
                    ue6Var = (ue6) kx0VarA.o(nn5Var, 3, (zz2) b73VarArr[3].getValue(), ue6Var);
                    i2 |= 8;
                    continue;
                case 4:
                    zY3 = kx0VarA.y(nn5Var, 4);
                    i2 |= 16;
                    continue;
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                    zY4 = kx0VarA.y(nn5Var, 5);
                    i2 |= 32;
                    continue;
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                    zY5 = kx0VarA.y(nn5Var, 6);
                    i2 |= 64;
                    continue;
                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                    mrVar = (mr) kx0VarA.o(nn5Var, 7, (zz2) b73VarArr[7].getValue(), mrVar);
                    i2 |= 128;
                    continue;
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                    set = (Set) kx0VarA.o(nn5Var, 8, (zz2) b73VarArr[8].getValue(), set);
                    i2 |= 256;
                    continue;
                case lo8.a /* 9 */:
                    zY6 = kx0VarA.y(nn5Var, 9);
                    i2 |= 512;
                    continue;
                case lo8.b /* 10 */:
                    zY7 = kx0VarA.y(nn5Var, 10);
                    i2 |= 1024;
                    continue;
                case 11:
                    p11Var = (p11) kx0VarA.o(nn5Var, 11, (zz2) b73VarArr[11].getValue(), p11Var);
                    i2 |= 2048;
                    continue;
                case lo8.c /* 12 */:
                    zY8 = kx0VarA.y(nn5Var, 12);
                    i2 |= 4096;
                    continue;
                case 13:
                    zY9 = kx0VarA.y(nn5Var, 13);
                    i2 |= 8192;
                    continue;
                case 14:
                    zY10 = kx0VarA.y(nn5Var, 14);
                    i2 |= 16384;
                    continue;
                case xb8.e /* 15 */:
                    zY11 = kx0VarA.y(nn5Var, 15);
                    i = 32768;
                    break;
                case 16:
                    zY12 = kx0VarA.y(nn5Var, 16);
                    i = 65536;
                    break;
                case 17:
                    strJ = kx0VarA.j(nn5Var, 17);
                    i = 131072;
                    break;
                case 18:
                    strJ2 = kx0VarA.j(nn5Var, 18);
                    i = 262144;
                    break;
                default:
                    throw new pm6(iL);
            }
            i2 |= i;
        }
        kx0VarA.r(nn5Var);
        return new xq4(i2, vvVar, zY, zY2, ue6Var, zY3, zY4, zY5, mrVar, set, zY6, zY7, p11Var, zY8, zY9, zY10, zY11, zY12, strJ, strJ2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.sa2
    public final zz2[] c() {
        b73[] b73VarArr = xq4.t;
        f60 f60Var = f60.a;
        e06 e06Var = e06.a;
        return new zz2[]{b73VarArr[0].getValue(), f60Var, f60Var, b73VarArr[3].getValue(), f60Var, f60Var, f60Var, b73VarArr[7].getValue(), b73VarArr[8].getValue(), f60Var, f60Var, b73VarArr[11].getValue(), f60Var, f60Var, f60Var, f60Var, f60Var, e06Var, e06Var};
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return descriptor;
    }
}
