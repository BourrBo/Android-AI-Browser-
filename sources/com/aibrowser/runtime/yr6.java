package com.aibrowser.runtime;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yr6 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ k0 k;
    public final /* synthetic */ m15 l;

    public yr6(k0 k0Var, m15 m15Var) {
        this.k = k0Var;
        this.l = m15Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        k0 k0Var = this.k;
        od3 od3VarQ = qu2.q(k0Var);
        if (od3VarQ != null) {
            this.l.k = eb8.a(k0Var, od3VarQ.m());
            k0Var.removeOnAttachStateChangeListener(this);
            return;
        }
        rl2.c("View tree for " + k0Var + " has no ViewTreeLifecycleOwner");
        bv1.t();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
