package com.aibrowser.runtime;

import android.window.OnBackInvokedDispatcher;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class f44 {
    public final Runnable a;
    public final o36 b = new o36(new ai(this, 21));

    public f44(Runnable runnable) {
        this.a = runnable;
    }

    public final void a(od3 od3Var, z34 z34Var) {
        z34Var.getClass();
        final rd3 rd3VarM = od3Var.m();
        if (rd3VarM.i == cd3.k) {
            return;
        }
        y34 y34Var = new y34(z34Var, new a44(od3Var, z34Var));
        z34Var.a.add(y34Var);
        y34Var.g(false);
        u51.i(b().c, y34Var);
        final xa1 xa1Var = new xa1(y34Var, this, rd3VarM);
        rd3VarM.a(xa1Var);
        z34Var.c.add(new AutoCloseable() { // from class: com.aibrowser.runtime.b44
            @Override // java.lang.AutoCloseable
            public final void close() {
                rd3VarM.f(xa1Var);
            }
        });
    }

    public final d44 b() {
        return (d44) this.b.getValue();
    }

    public final void c(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        b().c.k(new v34(onBackInvokedDispatcher, 0), 1);
        b().c.k(new v34(onBackInvokedDispatcher, 1000000), 0);
    }
}
