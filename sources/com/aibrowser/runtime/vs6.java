package com.aibrowser.runtime;

import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vs6 implements ViewTreeObserver.OnPreDrawListener {
    public boolean k;
    public final /* synthetic */ k05 l;
    public final /* synthetic */ ViewTreeObserver m;
    public final /* synthetic */ jl0 n;

    public vs6(k05 k05Var, ViewTreeObserver viewTreeObserver, jl0 jl0Var) {
        this.l = k05Var;
        this.m = viewTreeObserver;
        this.n = jl0Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() throws ni1 {
        k05 k05Var = this.l;
        jt5 jt5VarC = k05Var.c();
        if (jt5VarC != null) {
            ViewTreeObserver viewTreeObserver = this.m;
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this);
            } else {
                k05Var.k.getViewTreeObserver().removeOnPreDrawListener(this);
            }
            if (!this.k) {
                this.k = true;
                this.n.resumeWith(jt5VarC);
            }
        }
        return true;
    }
}
