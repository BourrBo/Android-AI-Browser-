package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class fc4 implements hi0 {
    public static final String l = "OBJR";
    private final vh0 k;

    public fc4() {
        vh0 vh0Var = new vh0();
        this.k = vh0Var;
        vh0Var.B0(ci0.Z4, l);
    }

    @Override // com.aibrowser.runtime.hi0
    /* JADX INFO: renamed from: c */
    public vh0 G() {
        return this.k;
    }

    public hi0 d() {
        fe4 fe4VarG;
        th0 th0VarL0 = G().l0(ci0.t3);
        if (!(th0VarL0 instanceof vh0)) {
            return null;
        }
        try {
            if ((th0VarL0 instanceof ki0) && (fe4VarG = fe4.g(th0VarL0, null)) != null) {
                return fe4VarG;
            }
            vh0 vh0Var = (vh0) th0VarL0;
            x84 x84VarD = x84.d(th0VarL0);
            if (!(x84VarD instanceof h94) || ci0.y.equals(vh0Var.l0(ci0.Z4))) {
                return x84VarD;
            }
        } catch (IOException unused) {
        }
        return null;
    }

    public void e(x84 x84Var) {
        G().A0(ci0.t3, x84Var);
    }

    public void f(fe4 fe4Var) {
        G().A0(ci0.t3, fe4Var);
    }

    public fc4(vh0 vh0Var) {
        this.k = vh0Var;
    }
}
