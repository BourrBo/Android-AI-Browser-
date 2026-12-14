package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class u32 extends ic1 implements d24, ux0 {
    public final w32 A;
    public fa3 B;

    public u32() {
        w32 w32Var = new w32(0, new uw1(2, this, u32.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0, (byte) 1), 9);
        e1(w32Var);
        this.A = w32Var;
    }

    @Override // com.aibrowser.runtime.d24
    public final void z0() {
        m15 m15Var = new m15();
        fo2.z(this, new f8(m15Var, this, (byte) 23));
        fa3 fa3Var = (fa3) m15Var.k;
        if (this.A.j1().b()) {
            fa3 fa3Var2 = this.B;
            if (fa3Var2 != null) {
                fa3Var2.b();
            }
            if (fa3Var != null) {
                fa3Var.a();
            } else {
                fa3Var = null;
            }
            this.B = fa3Var;
        }
    }
}
