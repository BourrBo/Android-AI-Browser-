package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class re4 extends kq3 implements z53 {
    public float A;
    public float B;
    public boolean C;
    public float y;
    public float z;

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        int iB0 = cm3Var.B0(this.A) + cm3Var.B0(this.y);
        int iB1 = cm3Var.B0(this.B) + cm3Var.B0(this.z);
        um4 um4VarF = vl3Var.F(uz0.i(j, -iB0, -iB1));
        return cm3Var.Z(uz0.g(j, um4VarF.k + iB0), uz0.f(j, um4VarF.l + iB1), mq1.k, new i50(this, um4VarF));
    }
}
