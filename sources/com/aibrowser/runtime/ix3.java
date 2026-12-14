package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ix3 {
    public hq2 a;
    public List b;
    public List c;
    public boolean d;
    public u51 e;

    public ix3(hq2 hq2Var, boolean z) {
        this.a = hq2Var;
        lq1 lq1Var = lq1.k;
        this.b = lq1Var;
        this.c = lq1Var;
        this.d = z;
    }

    public abstract void b();

    public void d(gx3 gx3Var) {
        gx3Var.getClass();
    }

    public final void e() {
        u51 u51Var = this.e;
        if (u51Var == null || !((ut3) u51Var.m).h(this)) {
            return;
        }
        lx3 lx3Var = (lx3) u51Var.l;
        if (equals(lx3Var.f)) {
            if (lx3Var.g == -1) {
                a();
            }
            lx3Var.f = null;
            lx3Var.g = 0;
            lx3Var.h = null;
        }
        lx3Var.d.remove(this);
        lx3Var.e.remove(this);
        this.e = null;
        lx3Var.b();
    }

    public final void f(boolean z) {
        if (this.d == z) {
            return;
        }
        this.d = z;
        u51 u51Var = this.e;
        if (u51Var != null) {
            ((lx3) u51Var.l).b();
        }
    }

    public void a() {
    }

    public void c(gx3 gx3Var) {
    }
}
