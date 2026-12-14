package com.aibrowser.runtime;

import android.graphics.drawable.Drawable;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gn1 implements Drawable.Callback {
    public final /* synthetic */ hn1 k;

    public gn1(hn1 hn1Var) {
        this.k = hn1Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        drawable.getClass();
        hn1 hn1Var = this.k;
        hi4 hi4Var = hn1Var.q;
        hi4Var.setValue(Integer.valueOf(((Number) hi4Var.getValue()).intValue() + 1));
        hn1Var.r.setValue(new kt5(in1.a(hn1Var.p)));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        drawable.getClass();
        runnable.getClass();
        ((Handler) in1.a.getValue()).postAtTime(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        drawable.getClass();
        runnable.getClass();
        ((Handler) in1.a.getValue()).removeCallbacks(runnable);
    }
}
