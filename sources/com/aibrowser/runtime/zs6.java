package com.aibrowser.runtime;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zs6 implements View.OnAttachStateChangeListener {
    public xs6 k;
    public vx5 l;
    public ys6 m;
    public boolean n;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        ys6 ys6Var = this.m;
        if (ys6Var == null) {
            return;
        }
        this.n = true;
        zz4 zz4Var = ys6Var.k;
        yi2 yi2Var = ys6Var.l;
        tm7.a(yi2Var, qp2.r(zz4Var.b, (u21) zz4Var.a.c.getValue(), new xz4(zz4Var, yi2Var, null, (byte) 0), 2));
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ys6 ys6Var = this.m;
        if (ys6Var != null) {
            rd3 rd3Var = ys6Var.n;
            ys6Var.o.a(null);
            bb2 bb2Var = ys6Var.m;
            if (bb2Var != null && rd3Var != null) {
                rd3Var.f(bb2Var);
            }
            if (rd3Var != null) {
                rd3Var.f(ys6Var);
            }
        }
    }
}
