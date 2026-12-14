package com.aibrowser.runtime;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class fa5 extends he {
    public final zz2 T;
    public final LinkedHashMap U;
    public final lr0 V = rl3.M;
    public final LinkedHashMap W = new LinkedHashMap();
    public int X = -1;

    public fa5(zz2 zz2Var, LinkedHashMap linkedHashMap) {
        this.T = zz2Var;
        this.U = linkedHashMap;
    }

    @Override // com.aibrowser.runtime.he
    public final void E(nn5 nn5Var, int i) {
        nn5Var.getClass();
        this.X = i;
    }

    @Override // com.aibrowser.runtime.he
    public final he H(nn5 nn5Var) {
        nn5Var.getClass();
        if (fo2.y(nn5Var)) {
            this.X = 0;
        }
        return this;
    }

    @Override // com.aibrowser.runtime.he
    public final void N() {
        r0(null);
    }

    @Override // com.aibrowser.runtime.he
    public final void Q(zz2 zz2Var, Object obj) {
        zz2Var.getClass();
        r0(obj);
    }

    @Override // com.aibrowser.runtime.he
    public final void U(Object obj) {
        r0(obj);
    }

    @Override // com.aibrowser.runtime.he
    public final lr0 Z() {
        return this.V;
    }

    public final void r0(Object obj) {
        String strF = this.T.d().f(this.X);
        dx3 dx3Var = (dx3) this.U.get(strF);
        if (dx3Var != null) {
            this.W.put(strF, dx3Var instanceof hs0 ? ((hs0) dx3Var).h(obj) : qp2.V(dx3Var.f(obj)));
        } else {
            zu3.e(ps4.l("Cannot find NavType for argument ", strF, ". Please provide NavType through typeMap."));
        }
    }
}
