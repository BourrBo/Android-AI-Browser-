package com.aibrowser.runtime;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class om0 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte k;
    public final /* synthetic */ vn3 l;

    public /* synthetic */ om0(vn3 vn3Var, byte b) {
        this.k = b;
        this.l = vn3Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        byte b = this.k;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.k;
        vn3 vn3Var = this.l;
        switch (b) {
            case 0:
                rm0 rm0Var = (rm0) vn3Var;
                ViewTreeObserver viewTreeObserver = rm0Var.H;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        rm0Var.H = view.getViewTreeObserver();
                    }
                    rm0Var.H.removeGlobalOnLayoutListener(rm0Var.s);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                cy5 cy5Var = (cy5) vn3Var;
                ViewTreeObserver viewTreeObserver2 = cy5Var.y;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        cy5Var.y = view.getViewTreeObserver();
                    }
                    cy5Var.y.removeGlobalOnLayoutListener(cy5Var.s);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
