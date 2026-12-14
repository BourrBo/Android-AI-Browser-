package com.aibrowser.runtime;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.MediaController;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ba0 extends MediaController implements AutoCloseable {
    public final fa0 k;

    public ba0(ga0 ga0Var, Context context) {
        super(context);
        this.k = new fa0(ga0Var, new n8(0, this, ba0.class, "removePopup", "removePopup()V", 0, (byte) 10));
    }

    public final void a() {
        super.hide();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.k.close();
    }

    public boolean getCanUseMedia() {
        fa0 fa0Var = this.k;
        return fa0Var.k.a() && !fa0Var.m;
    }

    @Override // android.widget.MediaController
    public final void hide() {
        this.k.a();
    }

    @Override // android.widget.MediaController
    public final void show(int i) {
        if (getCanUseMedia()) {
            super.show(i);
            View rootView = getRootView();
            rootView.getClass();
            fa0 fa0Var = this.k;
            fa0Var.getClass();
            if (fa0Var.n != rootView) {
                fa0Var.n = rootView;
                ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
                WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
                fa0Var.o = layoutParams2 != null ? layoutParams2.flags : 0;
                fa0Var.p = rootView.getVisibility();
                fa0Var.q = rootView.getAlpha();
                fa0Var.r = rootView.getImportantForAccessibility();
            }
            if (!fa0Var.k.a() || fa0Var.m) {
                fa0Var.a();
                return;
            }
            fa0.b(rootView, fa0Var.o | 8192);
            rootView.setVisibility(fa0Var.p);
            rootView.setAlpha(fa0Var.q);
            rootView.setImportantForAccessibility(fa0Var.r);
        }
    }

    public MediaController getMediaController() {
        return this;
    }
}
