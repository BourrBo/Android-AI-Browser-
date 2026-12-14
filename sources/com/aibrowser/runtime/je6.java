package com.aibrowser.runtime;

import android.view.autofill.AutofillValue;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class je6 extends zq0 {
    public boolean W;
    public k82 X;
    public final ne5 Y;

    public je6(boolean z, gt3 gt3Var, boolean z2, boolean z3, l75 l75Var, k82 k82Var) {
        super(gt3Var, null, z2, z3, null, l75Var, new e21(k82Var, z, (byte) 2));
        this.W = z;
        this.X = k82Var;
        this.Y = new ne5(this, (byte) 9);
    }

    @Override // com.aibrowser.runtime.zq0
    public final void h1(um5 um5Var) {
        sm5.q(um5Var, this.W ? ke6.k : ke6.l);
        sm5.f(um5Var, lr0.C);
        sm5.j(um5Var, new pf(AutofillValue.forToggle(this.W)));
        sm5.c(um5Var, new xo0(um5Var, (byte) 1));
    }
}
