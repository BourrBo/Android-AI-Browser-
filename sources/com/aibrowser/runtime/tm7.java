package com.aibrowser.runtime;

import android.graphics.Bitmap;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class tm7 {
    public static final Object a = new Object();

    public static final bj1 a(yi2 yi2Var, wb1 wb1Var) {
        g56 g56Var = yi2Var.c;
        if (!(g56Var instanceof bb2)) {
            return new ln3(wb1Var, (byte) 3);
        }
        zs6 zs6VarF = kb8.f(((bb2) g56Var).getView());
        synchronized (zs6VarF) {
            xs6 xs6Var = zs6VarF.k;
            if (xs6Var != null) {
                Bitmap.Config[] configArr = dp6.a;
                if (qp2.o(Looper.myLooper(), Looper.getMainLooper()) && zs6VarF.n) {
                    zs6VarF.n = false;
                    xs6Var.k = wb1Var;
                    return xs6Var;
                }
            }
            vx5 vx5Var = zs6VarF.l;
            if (vx5Var != null) {
                vx5Var.a(null);
            }
            zs6VarF.l = null;
            xs6 xs6Var2 = new xs6();
            xs6Var2.k = wb1Var;
            zs6VarF.k = xs6Var2;
            return xs6Var2;
        }
    }
}
