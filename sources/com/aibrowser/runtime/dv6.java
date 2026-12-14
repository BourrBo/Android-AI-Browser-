package com.aibrowser.runtime;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dv6 extends ib8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gv6 b;

    public /* synthetic */ dv6(gv6 gv6Var, byte b) {
        this.a = b;
        this.b = gv6Var;
    }

    @Override // com.aibrowser.runtime.us6
    public final void c() {
        View view;
        byte b = this.a;
        gv6 gv6Var = this.b;
        switch (b) {
            case 0:
                if (gv6Var.o && (view = gv6Var.g) != null) {
                    view.setTranslationY(0.0f);
                    gv6Var.d.setTranslationY(0.0f);
                }
                gv6Var.d.setVisibility(8);
                gv6Var.d.setTransitioning(false);
                gv6Var.s = null;
                eh0 eh0Var = gv6Var.k;
                if (eh0Var != null) {
                    eh0Var.V(gv6Var.j);
                    gv6Var.j = null;
                    gv6Var.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = gv6Var.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = xr6.a;
                    actionBarOverlayLayout.requestApplyInsets();
                }
                break;
            default:
                gv6Var.s = null;
                gv6Var.d.requestLayout();
                break;
        }
    }
}
