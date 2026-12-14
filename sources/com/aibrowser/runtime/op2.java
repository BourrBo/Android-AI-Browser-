package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class op2 extends kq3 implements z53 {
    public lp2 y;
    public boolean z;

    @Override // com.aibrowser.runtime.z53
    public final int F0(gj3 gj3Var, vl3 vl3Var, int i) {
        return this.y == lp2.k ? vl3Var.q(i) : vl3Var.w(i);
    }

    @Override // com.aibrowser.runtime.z53
    public final int I0(gj3 gj3Var, vl3 vl3Var, int i) {
        return vl3Var.b(i);
    }

    @Override // com.aibrowser.runtime.z53
    public final int M0(gj3 gj3Var, vl3 vl3Var, int i) {
        return this.y == lp2.k ? vl3Var.q(i) : vl3Var.w(i);
    }

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        int iQ = this.y == lp2.k ? vl3Var.q(tz0.g(j)) : vl3Var.w(tz0.g(j));
        if (iQ < 0) {
            iQ = 0;
        }
        if (iQ < 0) {
            tl2.a("width must be >= 0");
        }
        long jH = uz0.h(iQ, iQ, 0, Integer.MAX_VALUE);
        if (this.z) {
            jH = uz0.e(j, jH);
        }
        um4 um4VarF = vl3Var.F(jH);
        return cm3Var.Z(um4VarF.k, um4VarF.l, mq1.k, new l0(um4VarF, (byte) 4));
    }

    @Override // com.aibrowser.runtime.z53
    public final int p(gj3 gj3Var, vl3 vl3Var, int i) {
        return vl3Var.V(i);
    }
}
