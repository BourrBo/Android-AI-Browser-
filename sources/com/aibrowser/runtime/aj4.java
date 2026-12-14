package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class aj4 implements s21 {
    public static final sr8 l = new sr8((byte) 27);
    public final zi4 k;

    public aj4(zi4 zi4Var) {
        this.k = zi4Var;
    }

    @Override // com.aibrowser.runtime.u21
    public final u21 J(t21 t21Var) {
        return t60.H(this, t21Var);
    }

    @Override // com.aibrowser.runtime.u21
    public final Object S(o82 o82Var, Object obj) {
        return o82Var.invoke(obj, this);
    }

    @Override // com.aibrowser.runtime.u21
    public final u21 T(u21 u21Var) {
        return t60.L(this, u21Var);
    }

    @Override // com.aibrowser.runtime.u21
    public final s21 b0(t21 t21Var) {
        return t60.z(this, t21Var);
    }

    public final zi4 c() {
        return this.k;
    }

    @Override // com.aibrowser.runtime.s21
    public final t21 getKey() {
        return l;
    }
}
