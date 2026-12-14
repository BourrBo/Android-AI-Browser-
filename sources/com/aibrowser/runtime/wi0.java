package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class wi0 extends kq3 implements d24, zd0, ym1 {
    public k82 A;
    public final xi0 y;
    public boolean z;

    public wi0(xi0 xi0Var, k82 k82Var) {
        this.y = xi0Var;
        this.A = k82Var;
        xi0Var.k = this;
    }

    @Override // com.aibrowser.runtime.ym1
    public final void N() {
        e1();
    }

    @Override // com.aibrowser.runtime.hc1
    public final void V() {
        e1();
    }

    @Override // com.aibrowser.runtime.kq3
    public final void Y0() {
        e1();
    }

    @Override // com.aibrowser.runtime.zd0
    public final wc1 a() {
        return t60.Q(this).I;
    }

    public final void e1() {
        this.z = false;
        this.y.l = null;
        t60.D(this);
    }

    @Override // com.aibrowser.runtime.hc1, com.aibrowser.runtime.ep4
    public final void f() {
        e1();
    }

    @Override // com.aibrowser.runtime.zd0
    public final p53 getLayoutDirection() {
        return t60.Q(this).J;
    }

    @Override // com.aibrowser.runtime.zd0
    public final long h() {
        return fo2.D(t60.O(this, 4).m);
    }

    @Override // com.aibrowser.runtime.ym1
    public final void n0(k63 k63Var) {
        boolean z = this.z;
        xi0 xi0Var = this.y;
        if (!z) {
            xi0Var.l = null;
            fo2.z(this, new bl((Object) this, (Object) xi0Var, (byte) 3));
            if (xi0Var.l == null) {
                rl2.c("DrawResult not defined, did you forget to call onDraw?");
                lw.m();
                return;
            }
            this.z = true;
        }
        d45 d45Var = xi0Var.l;
        d45Var.getClass();
        ((k82) d45Var.l).A(k63Var);
    }

    @Override // com.aibrowser.runtime.d24
    public final void z0() {
        e1();
    }

    @Override // com.aibrowser.runtime.kq3
    public final void X0() {
    }
}
