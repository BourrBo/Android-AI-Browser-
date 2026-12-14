package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class tc4 implements hi0 {
    protected final vh0 k;

    public tc4() {
        this.k = new vh0();
    }

    public static tc4 c(vh0 vh0Var) {
        th0 th0VarS0 = vh0Var.s0(ci0.Z4);
        if (ci0.w3.equals(th0VarS0)) {
            hc4 hc4Var = new hc4(vh0Var);
            th0 th0VarS1 = vh0Var.s0(ci0.Z4);
            ci0 ci0Var = ci0.w3;
            if (th0VarS1.equals(ci0Var)) {
                return hc4Var;
            }
            lw.v("Provided dictionary is not of type '", ci0Var, "'");
            throw null;
        }
        if (!ci0.y3.equals(th0VarS0)) {
            return new tc4(vh0Var);
        }
        ic4 ic4Var = new ic4(vh0Var);
        th0 th0VarS2 = vh0Var.s0(ci0.Z4);
        ci0 ci0Var2 = ci0.y3;
        if (th0VarS2.equals(ci0Var2)) {
            return ic4Var;
        }
        lw.v("Provided dictionary is not of type '", ci0Var2, "'");
        throw null;
    }

    @Override // com.aibrowser.runtime.hi0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public vh0 G() {
        return this.k;
    }

    public tc4(vh0 vh0Var) {
        this.k = vh0Var;
    }
}
