package com.aibrowser.runtime;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class cx6 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ View k;
    public final /* synthetic */ y05 l;

    public cx6(View view, y05 y05Var) {
        this.k = view;
        this.l = y05Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.k.removeOnAttachStateChangeListener(this);
        this.l.x();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
