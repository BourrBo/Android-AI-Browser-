package com.aibrowser.runtime;

import android.view.autofill.AutofillValue;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hh6 extends zq0 {
    public ke6 W;

    @Override // com.aibrowser.runtime.zq0
    public final void h1(um5 um5Var) {
        sm5.q(um5Var, this.W);
        sm5.f(um5Var, lr0.C);
        sm5.j(um5Var, new pf(AutofillValue.forToggle(this.W != ke6.m)));
        sm5.c(um5Var, new cl5(um5Var, (byte) 9));
    }
}
