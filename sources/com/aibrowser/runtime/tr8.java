package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class tr8 {
    public static final mw3 a(kw0 kw0Var, boolean z, z92 z92Var) {
        hx3 hx3Var = (hx3) z92Var.j(dh3.a);
        if (hx3Var == null) {
            lw.r("No NavigationEventDispatcher was provided via LocalNavigationEventDispatcherOwner");
            return null;
        }
        Object objB = hx3Var.b();
        boolean zF = z92Var.f(kw0Var);
        Object objK = z92Var.K();
        Object obj = dx0.a;
        if (zF || objK == obj) {
            objK = new mw3(kw0Var);
            z92Var.g0(objK);
        }
        mw3 mw3Var = (mw3) objK;
        Boolean boolValueOf = Boolean.valueOf(z);
        boolean zH = z92Var.h(mw3Var) | z92Var.g(z);
        Object objK2 = z92Var.K();
        if (zH || objK2 == obj) {
            objK2 = new mt(mw3Var, z);
            z92Var.g0(objK2);
        }
        fo2.a(boolValueOf, mw3Var, null, (k82) objK2, z92Var, 0);
        boolean zH2 = z92Var.h(objB) | z92Var.h(mw3Var);
        Object objK3 = z92Var.K();
        if (zH2 || objK3 == obj) {
            objK3 = new gl1(objB, mw3Var, (byte) 12);
            z92Var.g0(objK3);
        }
        rl3.g(objB, mw3Var, (k82) objK3, z92Var);
        return mw3Var;
    }
}
