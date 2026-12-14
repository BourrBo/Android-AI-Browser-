package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class h15 implements cy1 {
    public final q0 a;

    public h15() {
        xa2 xa2Var = uy6.a;
        xa2Var.getClass();
        this.a = xa2Var;
    }

    @Override // com.aibrowser.runtime.cy1
    public final ey0 a() {
        return new ey0();
    }

    @Override // com.aibrowser.runtime.cy1
    public final qi4 b() {
        q0 q0Var = this.a;
        pu4 pu4VarA = q0Var.a();
        String strC = q0Var.c();
        pu4VarA.getClass();
        strC.getClass();
        List listV = qp2.V(new n14(qp2.V(new g15(pu4VarA, strC))));
        lq1 lq1Var = lq1.k;
        return new qi4(lq1Var, qp2.W(new qi4(listV, lq1Var), new qi4(qp2.W(new ym4("+"), new n14(qp2.V(new in6(null, null, pu4VarA, strC, false)))), lq1Var), new qi4(qp2.W(new ym4("-"), new n14(qp2.V(new in6(null, null, pu4VarA, strC, true)))), lq1Var)));
    }

    @Override // com.aibrowser.runtime.cy1
    public final q0 c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return obj instanceof h15;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (Integer.hashCode(1970) * 31);
    }
}
