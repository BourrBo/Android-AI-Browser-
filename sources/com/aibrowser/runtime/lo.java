package com.aibrowser.runtime;

import android.window.OnBackInvokedCallback;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lo implements OnBackInvokedCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lo(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void onBackInvoked() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                z72 z72Var = (z72) obj;
                if (z72Var != null) {
                    z72Var.a();
                }
                break;
            case 1:
                ((wp) obj).E();
                break;
            default:
                ((ne6) obj).run();
                break;
        }
    }
}
