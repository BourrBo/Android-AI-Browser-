package com.aibrowser.runtime;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class dw6 extends cw6 {
    public qm2 t;
    public qm2 u;
    public qm2 v;

    public dw6(mw6 mw6Var, WindowInsets windowInsets) {
        super(mw6Var, windowInsets);
        this.t = null;
        this.u = null;
        this.v = null;
    }

    @Override // com.aibrowser.runtime.iw6
    public qm2 k() {
        qm2 qm2Var = this.u;
        if (qm2Var != null) {
            return qm2Var;
        }
        qm2 qm2VarC = qm2.c(this.c.getMandatorySystemGestureInsets());
        this.u = qm2VarC;
        return qm2VarC;
    }

    @Override // com.aibrowser.runtime.iw6
    public qm2 m() {
        qm2 qm2Var = this.t;
        if (qm2Var != null) {
            return qm2Var;
        }
        qm2 qm2VarC = qm2.c(this.c.getSystemGestureInsets());
        this.t = qm2VarC;
        return qm2VarC;
    }

    @Override // com.aibrowser.runtime.iw6
    public qm2 o() {
        qm2 qm2Var = this.v;
        if (qm2Var != null) {
            return qm2Var;
        }
        qm2 qm2VarC = qm2.c(this.c.getTappableElementInsets());
        this.v = qm2VarC;
        return qm2VarC;
    }

    @Override // com.aibrowser.runtime.aw6, com.aibrowser.runtime.iw6
    public mw6 r(int i, int i2, int i3, int i4) {
        return mw6.c(this.c.inset(i, i2, i3, i4), null);
    }

    public dw6(mw6 mw6Var, dw6 dw6Var) {
        super(mw6Var, dw6Var);
        this.t = null;
        this.u = null;
        this.v = null;
    }
}
