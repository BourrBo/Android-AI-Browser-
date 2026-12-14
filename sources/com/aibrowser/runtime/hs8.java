package com.aibrowser.runtime;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class hs8 {
    public static final xg a(k82 k82Var, z92 z92Var) {
        k82Var.getClass();
        Context applicationContext = ((Context) z92Var.j(ie.b)).getApplicationContext();
        ku3 ku3VarE = ip2.E(k82Var, z92Var);
        boolean zF = z92Var.f(applicationContext);
        Object objK = z92Var.K();
        Object obj = dx0.a;
        if (zF || objK == obj) {
            applicationContext.getClass();
            objK = new xg(applicationContext, new e8(ku3VarE, (byte) 12));
            z92Var.g0(objK);
        }
        xg xgVar = (xg) objK;
        boolean zH = z92Var.h(xgVar);
        Object objK2 = z92Var.K();
        if (zH || objK2 == obj) {
            objK2 = new rm1(xgVar, (byte) 18);
            z92Var.g0(objK2);
        }
        rl3.f(xgVar, (k82) objK2, z92Var);
        return xgVar;
    }
}
