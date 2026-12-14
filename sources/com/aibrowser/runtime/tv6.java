package com.aibrowser.runtime;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class tv6 extends zv6 {
    public final WindowInsets.Builder e;

    public tv6(mw6 mw6Var) {
        super(mw6Var);
        WindowInsets windowInsetsB = mw6Var.b();
        this.e = windowInsetsB != null ? new WindowInsets.Builder(windowInsetsB) : new WindowInsets.Builder();
    }

    @Override // com.aibrowser.runtime.zv6
    public mw6 b() {
        a();
        mw6 mw6VarC = mw6.c(this.e.build(), null);
        qm2[] qm2VarArr = this.b;
        iw6 iw6Var = mw6VarC.a;
        iw6Var.w(qm2VarArr);
        iw6Var.v(null);
        iw6Var.A(this.c);
        iw6Var.B(this.d);
        return mw6VarC;
    }

    @Override // com.aibrowser.runtime.zv6
    public void e(qm2 qm2Var) {
        this.e.setMandatorySystemGestureInsets(qm2Var.d());
    }

    @Override // com.aibrowser.runtime.zv6
    public void f(qm2 qm2Var) {
        this.e.setStableInsets(qm2Var.d());
    }

    @Override // com.aibrowser.runtime.zv6
    public void g(qm2 qm2Var) {
        this.e.setSystemGestureInsets(qm2Var.d());
    }

    @Override // com.aibrowser.runtime.zv6
    public void h(qm2 qm2Var) {
        this.e.setSystemWindowInsets(qm2Var.d());
    }

    @Override // com.aibrowser.runtime.zv6
    public void i(qm2 qm2Var) {
        this.e.setTappableElementInsets(qm2Var.d());
    }

    public tv6() {
        this.e = new WindowInsets.Builder();
    }
}
