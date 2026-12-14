package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xb1 implements u21 {
    public final u21 k;

    public xb1(u21 u21Var) {
        this.k = u21Var;
    }

    @Override // com.aibrowser.runtime.u21
    public final u21 J(t21 t21Var) {
        u21 u21VarJ = this.k.J(t21Var);
        int i = zo6.b;
        hq3 hq3Var = hq3.m;
        s21 s21VarB0 = b0(hq3Var);
        w21 w21Var = s21VarB0 instanceof w21 ? (w21) s21VarB0 : null;
        s21 s21VarB1 = u21VarJ.b0(hq3Var);
        w21 w21Var2 = s21VarB1 instanceof w21 ? (w21) s21VarB1 : null;
        if ((w21Var instanceof yb1) && w21Var != w21Var2) {
            ((yb1) w21Var).n = 0;
        }
        return new xb1(u21VarJ);
    }

    @Override // com.aibrowser.runtime.u21
    public final Object S(o82 o82Var, Object obj) {
        return this.k.S(o82Var, obj);
    }

    @Override // com.aibrowser.runtime.u21
    public final u21 T(u21 u21Var) {
        u21 u21VarT = this.k.T(u21Var);
        int i = zo6.b;
        hq3 hq3Var = hq3.m;
        s21 s21VarB0 = b0(hq3Var);
        w21 w21Var = s21VarB0 instanceof w21 ? (w21) s21VarB0 : null;
        s21 s21VarB1 = u21VarT.b0(hq3Var);
        w21 w21Var2 = s21VarB1 instanceof w21 ? (w21) s21VarB1 : null;
        if ((w21Var instanceof yb1) && w21Var != w21Var2) {
            ((yb1) w21Var).n = 0;
        }
        return new xb1(u21VarT);
    }

    @Override // com.aibrowser.runtime.u21
    public final s21 b0(t21 t21Var) {
        return this.k.b0(t21Var);
    }

    public final boolean equals(Object obj) {
        return qp2.o(this.k, obj);
    }

    public final int hashCode() {
        return this.k.hashCode();
    }

    public final String toString() {
        return "ForwardingCoroutineContext(delegate=" + this.k + ")";
    }
}
