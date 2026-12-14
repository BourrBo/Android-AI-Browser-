package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g64 extends l64 {
    public static final g64 c = new g64(1, 0, 2);

    @Override // com.aibrowser.runtime.l64
    public final void a(zr0 zr0Var, dw dwVar, eu5 eu5Var, v35 v35Var, m64 m64Var) {
        int iB = zr0Var.b(0);
        int i = eu5Var.v;
        int iM = eu5Var.M(eu5Var.b, eu5Var.q(i));
        int iF = eu5Var.f(eu5Var.b, eu5Var.q(i + 1));
        for (int iMax = Math.max(iM, iF - iB); iMax < iF; iMax++) {
            Object obj = eu5Var.c[eu5Var.g(iMax)];
            if (obj instanceof ea2) {
                v35Var.e((ea2) obj);
            } else if (obj instanceof s05) {
                ((s05) obj).c();
            }
        }
        if (iB <= 0) {
            ix0.a("Check failed");
        }
        int i2 = eu5Var.v;
        int iM2 = eu5Var.M(eu5Var.b, eu5Var.q(i2));
        int iF2 = eu5Var.f(eu5Var.b, eu5Var.q(i2 + 1)) - iB;
        if (iF2 < iM2) {
            ix0.a("Check failed");
        }
        eu5Var.I(iF2, iB, i2);
        int i3 = eu5Var.i;
        if (i3 >= iM2) {
            eu5Var.i = i3 - iB;
        }
    }
}
