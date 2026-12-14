package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class cb4 implements hi0 {
    private final rh0 k;

    public cb4(rh0 rh0Var) {
        this.k = rh0Var;
        if (rh0Var.k.size() < 4) {
            for (int size = rh0Var.k.size() - 1; size < 4; size++) {
                this.k.f0(di0.k);
            }
        }
    }

    private kb4 e(int i) {
        th0 th0VarJ0 = this.k.j0(i);
        if (th0VarJ0 instanceof rh0) {
            return new kb4((rh0) th0VarJ0);
        }
        return null;
    }

    private void k(int i, kb4 kb4Var) {
        this.k.m0(i, kb4Var == null ? di0.k : kb4Var.k);
    }

    @Override // com.aibrowser.runtime.hi0
    public th0 G() {
        return this.k;
    }

    public kb4 c() {
        return e(1);
    }

    public kb4 d() {
        return e(0);
    }

    public kb4 f() {
        return e(3);
    }

    public kb4 g() {
        return e(2);
    }

    public void h(kb4 kb4Var) {
        k(1, kb4Var);
    }

    public void i(kb4 kb4Var) {
        k(0, kb4Var);
    }

    public void l(kb4 kb4Var) {
        k(3, kb4Var);
    }

    public void n(kb4 kb4Var) {
        k(2, kb4Var);
    }

    public cb4() {
        rh0 rh0Var = new rh0();
        this.k = rh0Var;
        di0 di0Var = di0.k;
        rh0Var.f0(di0Var);
        rh0Var.f0(di0Var);
        rh0Var.f0(di0Var);
        rh0Var.f0(di0Var);
    }
}
