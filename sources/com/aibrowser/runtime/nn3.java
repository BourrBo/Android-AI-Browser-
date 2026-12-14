package com.aibrowser.runtime;

import android.view.ActionProvider;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nn3 implements ActionProvider.VisibilityListener {
    public ln3 a;
    public final ActionProvider b;

    public nn3(qn3 qn3Var, ActionProvider actionProvider) {
        this.b = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        ln3 ln3Var = this.a;
        if (ln3Var != null) {
            gn3 gn3Var = ((mn3) ln3Var.l).n;
            gn3Var.h = true;
            gn3Var.p(true);
        }
    }
}
