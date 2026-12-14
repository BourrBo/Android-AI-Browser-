package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fe4 implements hi0 {
    public final id4 k;

    public fe4(ga4 ga4Var, ci0 ci0Var) {
        id4 id4Var = new id4(ga4Var);
        this.k = id4Var;
        ki0 ki0Var = (ki0) id4Var.l;
        ki0Var.B0(ci0.Z4, ci0.r5.k);
        ki0Var.B0(ci0.M4, ci0Var.k);
    }

    public static fe4 g(th0 th0Var, wc4 wc4Var) throws IOException {
        if (th0Var == null) {
            return null;
        }
        if (!(th0Var instanceof ki0)) {
            lw.u("Unexpected object type: ".concat(th0Var.getClass().getName()));
            return null;
        }
        ki0 ki0Var = (ki0) th0Var;
        String strU0 = ki0Var.u0(ci0.M4);
        if (ci0.s2.k.equals(strU0)) {
            return new ob4(new id4(ki0Var), wc4Var);
        }
        if (ci0.W1.k.equals(strU0)) {
            lc lcVar = wc4Var != null ? wc4Var.l : null;
            vh0 vh0VarI0 = ki0Var.i0(ci0.d2);
            return (vh0VarI0 == null || !ci0.W4.equals(vh0VarI0.j0(ci0.t4))) ? new bb4(ki0Var, lcVar) : new ud4(ki0Var, lcVar);
        }
        ci0 ci0Var = ci0.b4;
        if (ci0Var.k.equals(strU0)) {
            return new rc4(ki0Var, ci0Var);
        }
        lw.u(ps4.k("Invalid XObject Subtype: ", strU0));
        return null;
    }

    @Override // com.aibrowser.runtime.hi0
    public final th0 G() {
        return (ki0) this.k.l;
    }

    public fe4(id4 id4Var, ci0 ci0Var) {
        this.k = id4Var;
        ki0 ki0Var = (ki0) id4Var.l;
        ki0Var.B0(ci0.Z4, ci0.r5.k);
        ki0Var.B0(ci0.M4, ci0Var.k);
    }

    public fe4(ki0 ki0Var, ci0 ci0Var) {
        this.k = new id4(ki0Var);
        ki0Var.B0(ci0.Z4, ci0.r5.k);
        ki0Var.B0(ci0.M4, ci0Var.k);
    }
}
