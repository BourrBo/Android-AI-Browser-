package com.aibrowser.runtime;

import android.view.ActionMode;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class bj implements w66 {
    public final View a;
    public final k82 b;
    public final z72 c;
    public final wu3 d = new wu3();
    public final ew5 e = new ew5(new ui(this, 0));
    public final ui f = new ui(this, 1);
    public final ui g = new ui(this, 2);
    public ActionMode h;
    public zi i;
    public Runnable j;

    public bj(View view, k82 k82Var, z72 z72Var) {
        this.a = view;
        this.b = k82Var;
        this.c = z72Var;
    }

    @Override // com.aibrowser.runtime.w66
    public final Object a(n66 n66Var, x26 x26Var) {
        g11 g11Var = null;
        ub ubVar = new ub(this, n66Var, g11Var, (byte) 1);
        wu3 wu3Var = this.d;
        wu3Var.getClass();
        Object objE = qp2.E(new yo2(qu3.k, wu3Var, ubVar, g11Var, (byte) 1), x26Var);
        return objE == e31.k ? objE : nm6.a;
    }
}
