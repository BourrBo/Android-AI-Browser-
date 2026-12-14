package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class xm2 extends sm2 implements z53 {
    public jv6 A;

    public xm2(jv6 jv6Var) {
        this.A = jv6Var;
    }

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        int iB = this.z.b(cm3Var, cm3Var.getLayoutDirection()) - this.y.b(cm3Var, cm3Var.getLayoutDirection());
        int iC = this.z.c(cm3Var) - this.y.c(cm3Var);
        int iD = (this.z.d(cm3Var, cm3Var.getLayoutDirection()) - this.y.d(cm3Var, cm3Var.getLayoutDirection())) + iB;
        int iA = (this.z.a(cm3Var) - this.y.a(cm3Var)) + iC;
        um4 um4VarF = vl3Var.F(uz0.i(j, -iD, -iA));
        return cm3Var.Z(uz0.g(j, um4VarF.k + iD), uz0.f(j, um4VarF.l + iA), mq1.k, new wm2(um4VarF, iB, iC, (byte) 0));
    }

    @Override // com.aibrowser.runtime.sm2
    public final jv6 e1(jv6 jv6Var) {
        return new km6(jv6Var, this.A);
    }

    @Override // com.aibrowser.runtime.sm2
    public final void f1() {
        super.f1();
        ip2.y(this);
    }
}
