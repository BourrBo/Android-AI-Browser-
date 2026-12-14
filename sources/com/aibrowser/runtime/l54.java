package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class l54 extends l64 {
    public static final l54 c = new l54(0, 2, 1);

    @Override // com.aibrowser.runtime.l64
    public final void a(zr0 zr0Var, dw dwVar, eu5 eu5Var, v35 v35Var, m64 m64Var) {
        int i;
        bo2 bo2Var = (bo2) zr0Var.c(0);
        int iC = eu5Var.c((t92) zr0Var.c(1));
        if (eu5Var.t >= iC) {
            ix0.a("Check failed");
        }
        be0.c(eu5Var, dwVar, iC);
        int i2 = eu5Var.t;
        int iD = eu5Var.v;
        while (iD >= 0 && !eu5Var.x(iD)) {
            iD = eu5Var.D(eu5Var.b, iD);
        }
        int iT = iD + 1;
        int iK = 0;
        while (iT < i2) {
            if (eu5Var.u(i2, iT)) {
                if (eu5Var.x(iT)) {
                    iK = 0;
                }
                iT++;
            } else {
                iK += eu5Var.x(iT) ? 1 : eu5Var.b[(eu5Var.q(iT) * 5) + 1] & 67108863;
                iT += eu5Var.t(iT);
            }
        }
        while (true) {
            i = eu5Var.t;
            if (i >= iC) {
                break;
            }
            if (eu5Var.u(iC, i)) {
                int i3 = eu5Var.t;
                if (i3 < eu5Var.u && (eu5Var.b[(eu5Var.q(i3) * 5) + 1] & 1073741824) != 0) {
                    dwVar.l(eu5Var.C(eu5Var.t));
                    iK = 0;
                }
                eu5Var.O();
            } else {
                iK += eu5Var.K();
            }
        }
        if (i != iC) {
            ix0.a("Check failed");
        }
        bo2Var.a = iK;
    }
}
