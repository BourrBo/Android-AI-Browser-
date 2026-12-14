package com.aibrowser.runtime;

import android.os.CancellationSignal;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tw0 implements CancellationSignal.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tw0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((vx5) obj).a(null);
                break;
            case 1:
                y96 y96Var = (y96) obj;
                if (y96Var != null) {
                    uc3 uc3Var = y96Var.d;
                    if (uc3Var != null) {
                        uc3Var.e(zb6.b);
                    }
                    uc3 uc3Var2 = y96Var.d;
                    if (uc3Var2 != null) {
                        uc3Var2.f(zb6.b);
                    }
                }
                break;
            default:
                bg6 bg6Var = (bg6) obj;
                yt0 yt0Var = bg6Var.a;
                o oVar = bg6Var.b;
                ((k76) yt0Var.c).a().y();
                k76 k76Var = (k76) yt0Var.c;
                k76Var.s = null;
                bg6Var.l(k76Var);
                yt0Var.b(oVar, true, i86.k);
                yt0Var.i(true);
                yt0Var.h(((k76) yt0Var.c).n);
                break;
        }
    }
}
