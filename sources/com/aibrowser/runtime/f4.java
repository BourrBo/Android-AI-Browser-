package com.aibrowser.runtime;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class f4 extends y52 {
    public final /* synthetic */ byte t = 0;
    public final /* synthetic */ View u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.u = actionMenuItemView;
    }

    @Override // com.aibrowser.runtime.y52
    public final ir5 b() {
        h4 h4Var;
        byte b = this.t;
        View view = this.u;
        switch (b) {
            case 0:
                g4 g4Var = ((ActionMenuItemView) view).w;
                if (g4Var == null || (h4Var = ((i4) g4Var).a.D) == null) {
                    return null;
                }
                return h4Var.a();
            default:
                h4 h4Var2 = ((k4) view).n.C;
                if (h4Var2 == null) {
                    return null;
                }
                return h4Var2.a();
        }
    }

    @Override // com.aibrowser.runtime.y52
    public final boolean c() {
        ir5 ir5VarB;
        byte b = this.t;
        View view = this.u;
        switch (b) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) view;
                fn3 fn3Var = actionMenuItemView.u;
                return fn3Var != null && fn3Var.b(actionMenuItemView.r) && (ir5VarB = b()) != null && ir5VarB.b();
            default:
                ((k4) view).n.l();
                return true;
        }
    }

    @Override // com.aibrowser.runtime.y52
    public boolean d() {
        switch (this.t) {
            case 1:
                l4 l4Var = ((k4) this.u).n;
                if (l4Var.E != null) {
                    return false;
                }
                l4Var.h();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(k4 k4Var, k4 k4Var2) {
        super(k4Var2);
        this.u = k4Var;
    }
}
