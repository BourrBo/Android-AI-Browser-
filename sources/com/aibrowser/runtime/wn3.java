package com.aibrowser.runtime;

import android.widget.PopupWindow;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wn3 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ xn3 k;

    public wn3(xn3 xn3Var) {
        this.k = xn3Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.k.c();
    }
}
