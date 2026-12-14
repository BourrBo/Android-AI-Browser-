package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ve6 {
    public c76 a;
    public se6 b = se6.k;

    public final void a() {
        w66 w66Var;
        if (this.b == se6.k) {
            ul2.c("ToolbarRequester is not initialized.");
        }
        c76 c76Var = this.a;
        if (c76Var == null || !c76Var.x) {
            return;
        }
        vx5 vx5Var = c76Var.E;
        if ((vx5Var == null || !vx5Var.b()) && (w66Var = (w66) t60.s(c76Var, x66.b)) != null) {
            c76Var.E = qp2.U(c76Var.S0(), null, g31.n, new b0(c76Var, w66Var, null, (byte) 10), 1);
        }
    }
}
