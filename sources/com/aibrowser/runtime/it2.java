package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class it2 extends ft2 {
    public final kt2 o;
    public final jt2 p;
    public final vo0 q;
    public final Object r;

    public it2(kt2 kt2Var, jt2 jt2Var, vo0 vo0Var, Object obj) {
        this.o = kt2Var;
        this.p = jt2Var;
        this.q = vo0Var;
        this.r = obj;
    }

    @Override // com.aibrowser.runtime.ft2
    public final boolean m() {
        return false;
    }

    @Override // com.aibrowser.runtime.ft2
    public final void n(Throwable th) {
        vo0 vo0Var = this.q;
        vo0 vo0VarZ = kt2.Z(vo0Var);
        kt2 kt2Var = this.o;
        jt2 jt2Var = this.p;
        Object obj = this.r;
        if (vo0VarZ == null || !kt2Var.i0(jt2Var, vo0VarZ, obj)) {
            jt2Var.k.e(new ef3(2), 2);
            vo0 vo0VarZ2 = kt2.Z(vo0Var);
            if (vo0VarZ2 == null || !kt2Var.i0(jt2Var, vo0VarZ2, obj)) {
                kt2Var.n(kt2Var.C(jt2Var, obj));
            }
        }
    }
}
