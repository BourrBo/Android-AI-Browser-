package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class va4 implements hi0 {
    public final v84 k;
    public final dc4 l;
    public final vh0 m;

    public va4(v84 v84Var, vh0 vh0Var, dc4 dc4Var) {
        this.k = v84Var;
        this.m = vh0Var;
        this.l = dc4Var;
    }

    @Override // com.aibrowser.runtime.hi0
    public final th0 G() {
        return this.m;
    }

    public final String c() {
        String strV0 = this.m.v0(ci0.O4);
        dc4 dc4Var = this.l;
        String strC = dc4Var != null ? dc4Var.c() : null;
        if (strC != null) {
            return strV0 != null ? ps4.l(strC, ".", strV0) : strC;
        }
        return strV0;
    }

    public final th0 d(ci0 ci0Var) {
        vh0 vh0Var = this.m;
        if (vh0Var.k.containsKey(ci0Var)) {
            return vh0Var.l0(ci0Var);
        }
        dc4 dc4Var = this.l;
        return dc4Var != null ? dc4Var.d(ci0Var) : this.k.l.l0(ci0Var);
    }

    public final String toString() {
        return c() + "{type: " + getClass().getSimpleName() + " value: " + d(ci0.f5) + "}";
    }
}
