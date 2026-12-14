package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kx3 {
    public u51 a;
    public boolean b;

    public final void a() {
        u51 u51Var = this.a;
        if (u51Var == null) {
            lw.r("This input is not added to any dispatcher.");
            return;
        }
        if (!this.b) {
            u51Var.m(this, null);
        }
        lx3 lx3Var = (lx3) u51Var.l;
        c44 c44Var = (c44) u51Var.k;
        if (equals(lx3Var.h) && -1 == lx3Var.g) {
            ix3 ix3VarC = lx3Var.f;
            if (ix3VarC == null) {
                ix3VarC = lx3Var.c(-1);
            }
            lx3Var.f = null;
            lx3Var.g = 0;
            lx3Var.h = null;
            if (ix3VarC == null) {
                ((f44) c44Var.a).a.run();
            } else {
                ix3VarC.b();
            }
            lx3Var.a.j(null, mx3.b);
        }
        this.b = false;
    }

    public void b(boolean z) {
    }
}
