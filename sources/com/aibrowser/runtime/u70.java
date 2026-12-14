package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class u70 extends kq3 {
    public t70 y;

    public u70(t70 t70Var) {
        this.y = t70Var;
    }

    @Override // com.aibrowser.runtime.kq3
    public final boolean T0() {
        return false;
    }

    @Override // com.aibrowser.runtime.kq3
    public final void W0() {
        e1(this.y);
    }

    @Override // com.aibrowser.runtime.kq3
    public final void X0() {
        t70 t70Var = this.y;
        if (t70Var instanceof t70) {
            t70Var.a.j(this);
        }
    }

    public final void e1(t70 t70Var) {
        t70 t70Var2 = this.y;
        if (t70Var2 instanceof t70) {
            t70Var2.a.j(this);
        }
        if (t70Var instanceof t70) {
            t70Var.a.b(this);
        }
        this.y = t70Var;
    }
}
