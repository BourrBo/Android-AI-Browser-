package com.aibrowser.runtime;

import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class sv6 {
    public rv6 a;

    public sv6(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new qv6(c5.j(i, interpolator, j));
        } else {
            this.a = new nv6(i, interpolator, j);
        }
    }

    public static void a(View view, vn0 vn0Var) {
        if (Build.VERSION.SDK_INT >= 30) {
            view.setWindowInsetsAnimationCallback(vn0Var != null ? new pv6(vn0Var) : null);
        } else {
            nv6.k(view, vn0Var);
        }
    }
}
