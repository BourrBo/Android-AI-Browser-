package com.aibrowser.runtime;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nh implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ cq4 l;

    public /* synthetic */ nh(cq4 cq4Var, byte b) {
        this.k = b;
        this.l = cq4Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        cq4 cq4Var = this.l;
        switch (b) {
            case 0:
                cq4Var.m2setPopupContentSizefhxjrPA((eo2) obj);
                cq4Var.r();
                break;
            case 1:
                o53 o53VarK = ((o53) obj).K();
                o53VarK.getClass();
                cq4Var.q(o53VarK);
                break;
            default:
                z72 z72Var = (z72) obj;
                Handler handler = cq4Var.getHandler();
                if ((handler != null ? handler.getLooper() : null) != Looper.myLooper()) {
                    Handler handler2 = cq4Var.getHandler();
                    if (handler2 != null) {
                        handler2.post(new ed(z72Var, (byte) 4));
                    }
                } else {
                    z72Var.a();
                }
                break;
        }
        return nm6Var;
    }
}
