package com.aibrowser.runtime;

import android.webkit.CookieManager;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h6 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ lw3 l;
    public final /* synthetic */ xk4 m;

    public /* synthetic */ h6(lw3 lw3Var, xk4 xk4Var, byte b) {
        this.k = b;
        this.l = lw3Var;
        this.m = xk4Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        xk4 xk4Var = this.m;
        lw3 lw3Var = this.l;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                if (!aa8.a(str)) {
                    lw3.a(lw3Var, new v80(str));
                } else {
                    lw3.a(lw3Var, new sk4(xk4Var.e(new x80(str, "", null, CookieManager.getInstance().getCookie(str), false))));
                }
                break;
            default:
                x80 x80Var = (x80) obj;
                x80Var.getClass();
                lw3.a(lw3Var, new sk4(xk4Var.e(x80Var)));
                break;
        }
        return nm6Var;
    }
}
