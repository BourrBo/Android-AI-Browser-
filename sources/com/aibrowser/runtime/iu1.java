package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class iu1 extends wp0 {
    /* JADX WARN: Illegal instructions before constructor call */
    public iu1(cv3 cv3Var) {
        xu1 xu1Var = xu1.a;
        nu1 nu1Var = xu1.b;
        uh3 uh3Var = ci3.e;
        fq3 fq3Var = fq3.n;
        cq0 cq0Var = cq0.k;
        List list = lq1.k;
        super(nu1Var, cv3Var, fq3Var, cq0Var, list, uh3Var);
        qp0 qp0Var = new qp0(this, null, pm8.m, true, 1, qw5.h);
        qp0Var.G0(list, vf1.e);
        String str = qp0Var.getName().k;
        str.getClass();
        ru1 ru1VarB = xu1.b(su1.SCOPE_FOR_ERROR_CLASS, str, "");
        vu1 vu1Var = vu1.F;
        qp0Var.q = new tu1(xu1.d(vu1Var, new String[0]), ru1VarB, vu1Var, list, false, new String[0]);
        B0(ru1VarB, hw2.w(qp0Var), qp0Var);
    }

    @Override // com.aibrowser.runtime.s
    /* JADX INFO: renamed from: A0 */
    public final uq3 g(gk6 gk6Var) {
        gk6Var.getClass();
        return this;
    }

    @Override // com.aibrowser.runtime.s, com.aibrowser.runtime.q16
    public final h91 g(gk6 gk6Var) {
        gk6Var.getClass();
        return this;
    }

    @Override // com.aibrowser.runtime.uq3
    public final um3 m0(ek6 ek6Var, x43 x43Var) {
        String str = getName().k;
        str.getClass();
        return xu1.b(su1.SCOPE_FOR_ERROR_CLASS, str, ek6Var.toString());
    }

    @Override // com.aibrowser.runtime.wp0
    public final String toString() {
        String strB = getName().b();
        strB.getClass();
        return strB;
    }
}
