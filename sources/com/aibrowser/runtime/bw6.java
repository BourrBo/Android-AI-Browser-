package com.aibrowser.runtime;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class bw6 extends aw6 {
    public qm2 s;

    public bw6(mw6 mw6Var, bw6 bw6Var) {
        super(mw6Var, bw6Var);
        this.s = null;
        this.s = bw6Var.s;
    }

    @Override // com.aibrowser.runtime.iw6
    public mw6 b() {
        return mw6.c(this.c.consumeStableInsets(), null);
    }

    @Override // com.aibrowser.runtime.iw6
    public mw6 c() {
        return mw6.c(this.c.consumeSystemWindowInsets(), null);
    }

    @Override // com.aibrowser.runtime.iw6
    public final qm2 l() {
        qm2 qm2Var = this.s;
        if (qm2Var != null) {
            return qm2Var;
        }
        WindowInsets windowInsets = this.c;
        qm2 qm2VarB = qm2.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.s = qm2VarB;
        return qm2VarB;
    }

    @Override // com.aibrowser.runtime.iw6
    public boolean s() {
        return this.c.isConsumed();
    }

    public bw6(mw6 mw6Var, WindowInsets windowInsets) {
        super(mw6Var, windowInsets);
        this.s = null;
    }
}
