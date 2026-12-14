package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class bj4 implements qy0 {
    public final wa5 k;
    public final String l;
    public final o82 m;
    public final o36 n = new o36(new ai(this, (byte) 23));

    public bj4(wa5 wa5Var, String str, o82 o82Var) {
        this.k = wa5Var;
        this.l = str;
        this.m = o82Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        o36 o36Var = this.n;
        if (o36Var.l != es3.r) {
            ((va5) o36Var.getValue()).close();
        }
    }

    @Override // com.aibrowser.runtime.qy0
    public final Object r(boolean z, o82 o82Var, h11 h11Var) {
        aj4 aj4Var = (aj4) h11Var.getContext().b0(aj4.l);
        zi4 zi4VarC = aj4Var != null ? aj4Var.c() : null;
        if (zi4VarC != null) {
            return o82Var.invoke(zi4VarC, h11Var);
        }
        zi4 zi4Var = new zi4(this.m, (va5) this.n.getValue());
        return qp2.o0(new aj4(zi4Var), new r12(o82Var, zi4Var, null, (byte) 10), h11Var);
    }
}
