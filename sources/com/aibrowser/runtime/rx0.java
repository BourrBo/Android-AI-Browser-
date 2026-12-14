package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class rx0 implements m64, s21 {
    public static final lr0 l = new lr0((byte) 12);
    public final z92 k;

    public rx0(z92 z92Var) {
        this.k = z92Var;
    }

    @Override // com.aibrowser.runtime.u21
    public final /* bridge */ u21 J(t21 t21Var) {
        return t60.H(this, t21Var);
    }

    @Override // com.aibrowser.runtime.u21
    public final Object S(o82 o82Var, Object obj) {
        return o82Var.invoke(obj, this);
    }

    @Override // com.aibrowser.runtime.u21
    public final /* bridge */ u21 T(u21 u21Var) {
        return t60.L(this, u21Var);
    }

    @Override // com.aibrowser.runtime.u21
    public final /* bridge */ s21 b0(t21 t21Var) {
        return t60.z(this, t21Var);
    }

    @Override // com.aibrowser.runtime.s21
    public final t21 getKey() {
        return l;
    }

    @Override // com.aibrowser.runtime.m64
    public final List k(Integer num) {
        return this.k.D();
    }

    @Override // com.aibrowser.runtime.m64
    public final boolean l() {
        return this.k.C;
    }
}
