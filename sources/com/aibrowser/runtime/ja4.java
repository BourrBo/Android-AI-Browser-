package com.aibrowser.runtime;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ja4 implements hi0 {
    public final vh0 k;

    public ja4() {
        vh0 vh0Var = new vh0();
        this.k = vh0Var;
        vh0Var.z0(ci0.Z4, ci0.B1);
    }

    @Override // com.aibrowser.runtime.hi0
    public final th0 G() {
        return this.k;
    }

    public final b04 c() {
        b04 b04Var;
        th0 th0VarL0 = this.k.l0(ci0.a0);
        HashMap map = b04.c;
        if (th0VarL0 instanceof ci0) {
            b04Var = (b04) map.get(th0VarL0);
        } else {
            b04 b04Var2 = null;
            if (th0VarL0 instanceof rh0) {
                rh0 rh0Var = (rh0) th0VarL0;
                for (int i = 0; i < rh0Var.k.size() && (b04Var2 = (b04) map.get(rh0Var.j0(i))) == null; i++) {
                }
            }
            b04Var = b04Var2;
        }
        return b04Var != null ? b04Var : b04.a;
    }

    public final Float d(ci0 ci0Var) {
        th0 th0VarL0 = this.k.l0(ci0Var);
        if (th0VarL0 instanceof ei0) {
            return Float.valueOf(((ei0) th0VarL0).f0());
        }
        return null;
    }

    public final void e() {
        this.k.z0(ci0.u, uh0.o);
    }

    public final void f(b04 b04Var) {
        this.k.z0(ci0.a0, (ci0) b04.d.get(b04Var));
    }

    public final void g(Float f) {
        this.k.z0(ci0.k0, new yh0(f.floatValue()));
    }

    public final void h(Float f) {
        this.k.z0(ci0.j0, new yh0(f.floatValue()));
    }

    public ja4(vh0 vh0Var) {
        this.k = vh0Var;
    }
}
