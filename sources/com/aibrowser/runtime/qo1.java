package com.aibrowser.runtime;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qo1 {
    public abstract void a(Window window);

    public void b(r36 r36Var, r36 r36Var2, Window window, View view, boolean z, boolean z2) {
        vp2 ow6Var;
        r36Var.getClass();
        r36Var2.getClass();
        window.getClass();
        view.getClass();
        fo2.A(window, false);
        window.setStatusBarColor(z ? r36Var.b : r36Var.a);
        window.setNavigationBarColor(z2 ? r36Var2.b : r36Var2.a);
        nv5 nv5Var = new nv5(view);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            ow6Var = new pw6(window, nv5Var);
        } else {
            ow6Var = i >= 30 ? new ow6(window, nv5Var) : new nw6(window, nv5Var);
        }
        ow6Var.w(!z);
        ow6Var.v(!z2);
    }
}
