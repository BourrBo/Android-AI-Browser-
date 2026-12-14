package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ve4 extends kq3 implements z53 {
    public se4 y;

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        float fD = this.y.d(cm3Var.getLayoutDirection());
        float fC = this.y.c();
        float fB = this.y.b(cm3Var.getLayoutDirection());
        float fA = this.y.a();
        if (!((vk1.a(fD, 0.0f) >= 0) & (vk1.a(fC, 0.0f) >= 0) & (vk1.a(fB, 0.0f) >= 0) & (vk1.a(fA, 0.0f) >= 0))) {
            pl2.a("Padding must be non-negative");
        }
        int iB0 = cm3Var.B0(fD);
        int iB1 = cm3Var.B0(fB) + iB0;
        int iB2 = cm3Var.B0(fC);
        int iB3 = cm3Var.B0(fA) + iB2;
        um4 um4VarF = vl3Var.F(uz0.i(j, -iB1, -iB3));
        return cm3Var.Z(uz0.g(j, um4VarF.k + iB1), uz0.f(j, um4VarF.l + iB3), mq1.k, new bp3(um4VarF, iB0, iB2));
    }
}
