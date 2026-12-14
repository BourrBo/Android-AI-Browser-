package com.aibrowser.runtime;

import android.content.Context;
import android.view.View;
import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class h4 extends xn3 {
    public final /* synthetic */ byte l = 1;
    public final /* synthetic */ l4 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(l4 l4Var, Context context, z06 z06Var, View view) {
        super(context, z06Var, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = l4Var;
        if ((z06Var.A.x & 32) != 32) {
            View view2 = l4Var.s;
            this.e = view2 == null ? (View) l4Var.r : view2;
        }
        sj3 sj3Var = l4Var.G;
        this.h = sj3Var;
        vn3 vn3Var = this.i;
        if (vn3Var != null) {
            vn3Var.c(sj3Var);
        }
    }

    @Override // com.aibrowser.runtime.xn3
    public final void c() {
        byte b = this.l;
        l4 l4Var = this.m;
        switch (b) {
            case 0:
                l4Var.D = null;
                super.c();
                break;
            default:
                gn3 gn3Var = l4Var.m;
                if (gn3Var != null) {
                    gn3Var.c(true);
                }
                l4Var.C = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(l4 l4Var, Context context, gn3 gn3Var, View view) {
        super(context, gn3Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = l4Var;
        this.f = 8388613;
        sj3 sj3Var = l4Var.G;
        this.h = sj3Var;
        vn3 vn3Var = this.i;
        if (vn3Var != null) {
            vn3Var.c(sj3Var);
        }
    }
}
