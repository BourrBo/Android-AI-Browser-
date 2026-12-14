package com.aibrowser.runtime;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class or implements sa2 {
    public static final or a;
    private static final nn5 descriptor;

    static {
        or orVar = new or();
        a = orVar;
        so4 so4Var = new so4("com.aibrowser.runtime.qr", orVar, 7);
        so4Var.l("schemaVersion", true);
        so4Var.l("mode", true);
        so4Var.l("credential", true);
        so4Var.l("quickUnlockEnabled", true);
        so4Var.l("timeout", true);
        so4Var.l("failedPasswordAttempts", true);
        so4Var.l("cooldownUntilEpochMillis", true);
        descriptor = so4Var;
    }

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        qr qrVar = (qr) obj;
        qrVar.getClass();
        long j = qrVar.g;
        int i = qrVar.f;
        xu xuVar = qrVar.e;
        boolean z = qrVar.d;
        ts tsVar = qrVar.c;
        bt btVar = qrVar.b;
        int i2 = qrVar.a;
        nn5 nn5Var = descriptor;
        he heVarK = heVar.k(nn5Var);
        b73[] b73VarArr = qr.h;
        if (heVarK.l0(nn5Var) || i2 != 1) {
            heVarK.K(0, i2, nn5Var);
        }
        if (heVarK.l0(nn5Var) || btVar != bt.l) {
            heVarK.P(nn5Var, 1, (zz2) b73VarArr[1].getValue(), btVar);
        }
        if (heVarK.l0(nn5Var) || tsVar != null) {
            heVarK.O(nn5Var, 2, rs.a, tsVar);
        }
        if (heVarK.l0(nn5Var) || z) {
            heVarK.A(nn5Var, 3, z);
        }
        if (heVarK.l0(nn5Var) || xuVar != xu.n) {
            heVarK.P(nn5Var, 4, (zz2) b73VarArr[4].getValue(), xuVar);
        }
        if (heVarK.l0(nn5Var) || i != 0) {
            heVarK.K(5, i, nn5Var);
        }
        if (heVarK.l0(nn5Var) || j != 0) {
            heVarK.M(nn5Var, 6, j);
        }
        heVarK.V(nn5Var);
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        nn5 nn5Var = descriptor;
        kx0 kx0VarA = t91Var.a(nn5Var);
        b73[] b73VarArr = qr.h;
        int i = 0;
        int iB = 0;
        boolean zY = false;
        int iB2 = 0;
        bt btVar = null;
        ts tsVar = null;
        xu xuVar = null;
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
                    btVar = (bt) kx0VarA.o(nn5Var, 1, (zz2) b73VarArr[1].getValue(), btVar);
                    i |= 2;
                    break;
                case 2:
                    tsVar = (ts) kx0VarA.k(nn5Var, 2, rs.a, tsVar);
                    i |= 4;
                    break;
                case 3:
                    zY = kx0VarA.y(nn5Var, 3);
                    i |= 8;
                    break;
                case 4:
                    xuVar = (xu) kx0VarA.o(nn5Var, 4, (zz2) b73VarArr[4].getValue(), xuVar);
                    i |= 16;
                    break;
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                    iB2 = kx0VarA.b(nn5Var, 5);
                    i |= 32;
                    break;
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                    jX = kx0VarA.x(nn5Var, 6);
                    i |= 64;
                    break;
                default:
                    throw new pm6(iL);
            }
        }
        kx0VarA.r(nn5Var);
        return new qr(i, iB, btVar, tsVar, zY, xuVar, iB2, jX);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.sa2
    public final zz2[] c() {
        b73[] b73VarArr = qr.h;
        co2 co2Var = co2.a;
        return new zz2[]{co2Var, b73VarArr[1].getValue(), pa8.e(rs.a), f60.a, b73VarArr[4].getValue(), co2Var, yi3.a};
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return descriptor;
    }
}
