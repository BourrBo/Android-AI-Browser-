package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class fa3 {
    public final Object a;
    public final ha3 b;
    public int d;
    public fa3 e;
    public boolean f;
    public int c = -1;
    public final hi4 g = ip2.A(null);

    public fa3(Object obj, ha3 ha3Var) {
        this.a = obj;
        this.b = ha3Var;
    }

    public final fa3 a() {
        if (this.f) {
            ul2.c("Pin should not be called on an already disposed item ");
        }
        if (this.d == 0) {
            this.b.k.add(this);
            fa3 fa3Var = (fa3) this.g.getValue();
            if (fa3Var != null) {
                fa3Var.a();
            } else {
                fa3Var = null;
            }
            this.e = fa3Var;
        }
        this.d++;
        return this;
    }

    public final void b() {
        if (this.f) {
            return;
        }
        if (this.d <= 0) {
            ul2.c("Release should only be called once");
        }
        int i = this.d - 1;
        this.d = i;
        if (i == 0) {
            this.b.k.remove(this);
            fa3 fa3Var = this.e;
            if (fa3Var != null) {
                fa3Var.b();
            }
            this.e = null;
        }
    }
}
