package com.aibrowser.runtime;

import android.widget.AbsListView;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yf3 implements AbsListView.OnScrollListener {
    public final /* synthetic */ ag3 a;

    public yf3(ag3 ag3Var) {
        this.a = ag3Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        ag3 ag3Var = this.a;
        wf3 wf3Var = ag3Var.A;
        fq fqVar = ag3Var.I;
        if (i != 1 || fqVar.getInputMethodMode() == 2 || fqVar.getContentView() == null) {
            return;
        }
        ag3Var.E.removeCallbacks(wf3Var);
        wf3Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
