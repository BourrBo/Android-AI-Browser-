package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wh2 extends xh2 {
    public final vj0 d;
    public final boolean e;

    public wh2(c55 c55Var, sj0 sj0Var, m11 m11Var, vj0 vj0Var, boolean z) {
        super(c55Var, sj0Var, m11Var);
        this.d = vj0Var;
        this.e = z;
    }

    @Override // com.aibrowser.runtime.xh2
    public final Object a(p34 p34Var, Object[] objArr) {
        tj0 tj0Var = (tj0) this.d.j(p34Var);
        g11 g11Var = (g11) objArr[objArr.length - 1];
        try {
            if (!this.e) {
                return to8.a(tj0Var, g11Var);
            }
            tj0Var.getClass();
            return to8.b(tj0Var, g11Var);
        } catch (LinkageError | ThreadDeath | VirtualMachineError e) {
            throw e;
        } catch (Throwable th) {
            to8.c(th, g11Var);
            return e31.k;
        }
    }
}
