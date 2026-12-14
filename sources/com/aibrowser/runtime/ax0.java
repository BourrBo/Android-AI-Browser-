package com.aibrowser.runtime;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ax0 implements ComponentCallbacks2, ViewTreeObserver.OnWindowFocusChangeListener {
    public final /* synthetic */ bx0 k;

    public ax0(bx0 bx0Var) {
        this.k = bx0Var;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.k.f(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        bx0 bx0Var = this.k;
        bx0Var.g.a.clear();
        k55 k55Var = bx0Var.h;
        synchronized (k55Var) {
            k55Var.a.c();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        bx0 bx0Var = this.k;
        bx0Var.g.a.clear();
        k55 k55Var = bx0Var.h;
        synchronized (k55Var) {
            k55Var.a.c();
        }
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        this.k.t.a.setValue(Boolean.valueOf(z));
    }
}
