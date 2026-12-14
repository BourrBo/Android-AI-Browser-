package com.aibrowser.runtime;

import android.window.OnBackInvokedDispatcher;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qu0 implements ld3 {
    public final /* synthetic */ f44 k;
    public final /* synthetic */ zu0 l;

    public /* synthetic */ qu0(f44 f44Var, zu0 zu0Var) {
        this.k = f44Var;
        this.l = zu0Var;
    }

    @Override // com.aibrowser.runtime.ld3
    public final void b(od3 od3Var, bd3 bd3Var) {
        if (bd3Var == bd3.ON_CREATE) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = this.l.getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.getClass();
            this.k.c(onBackInvokedDispatcher);
        }
    }
}
