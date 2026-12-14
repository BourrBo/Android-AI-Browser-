package com.aibrowser.runtime;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lv6 extends AnimatorListenerAdapter {
    public final /* synthetic */ sv6 a;
    public final /* synthetic */ View b;

    public lv6(View view, sv6 sv6Var) {
        this.a = sv6Var;
        this.b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        sv6 sv6Var = this.a;
        sv6Var.a.e(1.0f);
        nv6.f(this.b, sv6Var);
    }
}
