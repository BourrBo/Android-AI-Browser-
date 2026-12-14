package com.aibrowser.runtime;

import androidx.appcompat.widget.Toolbar;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ne6 implements Runnable {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Toolbar l;

    public /* synthetic */ ne6(Toolbar toolbar, byte b) {
        this.k = b;
        this.l = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.k;
        Toolbar toolbar = this.l;
        switch (b) {
            case 0:
                oe6 oe6Var = toolbar.V;
                mn3 mn3Var = oe6Var == null ? null : oe6Var.l;
                if (mn3Var != null) {
                    mn3Var.collapseActionView();
                }
                break;
            default:
                toolbar.m();
                break;
        }
    }
}
