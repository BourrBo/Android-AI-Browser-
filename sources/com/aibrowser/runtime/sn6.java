package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class sn6 implements s21 {
    public final sn6 k;
    public final o61 l;

    public sn6(sn6 sn6Var, o61 o61Var) {
        this.k = sn6Var;
        this.l = o61Var;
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

    public final void c(o61 o61Var) {
        if (this.l == o61Var) {
            lw.r("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        sn6 sn6Var = this.k;
        if (sn6Var != null) {
            sn6Var.c(o61Var);
        }
    }

    @Override // com.aibrowser.runtime.s21
    public final t21 getKey() {
        return wz7.x;
    }
}
