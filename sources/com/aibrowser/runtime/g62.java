package com.aibrowser.runtime;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g62 implements Runnable {
    public final /* synthetic */ byte k;
    public final /* synthetic */ l62 l;
    public final /* synthetic */ Bundle m;

    public /* synthetic */ g62(l62 l62Var, Bundle bundle, byte b) {
        this.k = b;
        this.l = l62Var;
        this.m = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.k;
        Bundle bundle = this.m;
        l62 l62Var = this.l;
        switch (b) {
            case 0:
                l62Var.H(bundle);
                break;
            default:
                l62Var.O(bundle);
                break;
        }
    }
}
