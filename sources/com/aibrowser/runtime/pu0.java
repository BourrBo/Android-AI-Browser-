package com.aibrowser.runtime;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pu0 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ zu0 l;

    public /* synthetic */ pu0(zu0 zu0Var, byte b) {
        this.k = b;
        this.l = zu0Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        byte b2 = 0;
        zu0 zu0Var = this.l;
        switch (b) {
            case 0:
                zu0Var.reportFullyDrawn();
                return nm6.a;
            case 1:
                return new x72(zu0Var.p, new pu0(zu0Var, b2));
            case 2:
                yh1 yh1Var = new yh1();
                zu0Var.b().j(yh1Var);
                return yh1Var;
            case 3:
                return new lc5(zu0Var.getApplication(), zu0Var, zu0Var.getIntent() != null ? zu0Var.getIntent().getExtras() : null);
            default:
                f44 f44Var = new f44(new nu0(zu0Var, (byte) 0));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (qp2.o(Looper.myLooper(), Looper.getMainLooper())) {
                        zu0Var.k.a(new qu0(f44Var, zu0Var));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new ou0(zu0Var, f44Var, b2));
                    }
                }
                return f44Var;
        }
    }
}
