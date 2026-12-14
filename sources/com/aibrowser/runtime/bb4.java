package com.aibrowser.runtime;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class bb4 extends fe4 implements z94 {
    public v84 l;
    public final lc m;

    public bb4(ki0 ki0Var) {
        super(ki0Var, ci0.W1);
        this.m = null;
    }

    @Override // com.aibrowser.runtime.z94
    public final sl3 c() {
        return sl3.d(((ki0) this.k.l).l0(ci0.b3));
    }

    @Override // com.aibrowser.runtime.z94
    public final vc4 d() {
        rh0 rh0Var = (rh0) ((ki0) this.k.l).l0(ci0.R);
        if (rh0Var != null) {
            return new vc4(rh0Var);
        }
        return null;
    }

    @Override // com.aibrowser.runtime.z94
    public final InputStream e() {
        ki0 ki0Var = (ki0) this.k.l;
        ki0Var.getClass();
        return ki0Var.F0(o91.b);
    }

    @Override // com.aibrowser.runtime.z94
    public final wc4 f() {
        ki0 ki0Var = (ki0) this.k.l;
        ci0 ci0Var = ci0.k4;
        vh0 vh0VarI0 = ki0Var.i0(ci0Var);
        if (vh0VarI0 != null) {
            return new wc4(vh0VarI0, this.m);
        }
        if (ki0Var.k.containsKey(ci0Var)) {
            return new wc4();
        }
        return null;
    }

    public final void h(vc4 vc4Var) {
        ki0 ki0Var = (ki0) this.k.l;
        if (vc4Var == null) {
            ki0Var.w0(ci0.R);
        } else {
            ki0Var.z0(ci0.R, vc4Var.k);
        }
    }

    public final void i(g6 g6Var) {
        rh0 rh0Var = new rh0();
        double[] dArr = new double[6];
        g6Var.c(dArr);
        for (int i = 0; i < 6; i++) {
            rh0Var.f0(new yh0((float) dArr[i]));
        }
        ((ki0) this.k.l).z0(ci0.b3, rh0Var);
    }

    public bb4(ki0 ki0Var, lc lcVar) {
        super(ki0Var, ci0.W1);
        this.m = lcVar;
    }

    public bb4(ga4 ga4Var) {
        super(ga4Var, ci0.W1);
        this.m = null;
    }
}
