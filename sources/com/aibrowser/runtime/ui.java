package com.aibrowser.runtime;

import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ui implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ bj l;

    public /* synthetic */ ui(bj bjVar, byte b) {
        this.k = b;
        this.l = bjVar;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        bj bjVar = this.l;
        switch (b) {
            case 0:
                z72 z72Var = (z72) obj;
                View view = bjVar.a;
                Handler handler = view.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    z72Var.a();
                } else {
                    Handler handler2 = view.getHandler();
                    if (handler2 != null) {
                        handler2.post(new ed(z72Var, (byte) 1));
                    }
                }
                return nm6Var;
            case 1:
                ActionMode actionMode = bjVar.h;
                if (actionMode != null) {
                    actionMode.invalidate();
                }
                return nm6Var;
            case 2:
                ActionMode actionMode2 = bjVar.h;
                if (actionMode2 != null) {
                    m78.c(actionMode2);
                }
                return nm6Var;
            default:
                bjVar.e.e();
                return new dj(bjVar, (byte) 0);
        }
    }
}
