package com.aibrowser.runtime;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class a4 implements Runnable {
    public final /* synthetic */ byte k;
    public final /* synthetic */ ActionBarOverlayLayout l;

    public /* synthetic */ a4(ActionBarOverlayLayout actionBarOverlayLayout, byte b) {
        this.k = b;
        this.l = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.k;
        ActionBarOverlayLayout actionBarOverlayLayout = this.l;
        switch (b) {
            case 0:
                actionBarOverlayLayout.b();
                actionBarOverlayLayout.J = actionBarOverlayLayout.n.animate().translationY(0.0f).setListener(actionBarOverlayLayout.K);
                break;
            default:
                actionBarOverlayLayout.b();
                actionBarOverlayLayout.J = actionBarOverlayLayout.n.animate().translationY(-actionBarOverlayLayout.n.getHeight()).setListener(actionBarOverlayLayout.K);
                break;
        }
    }
}
