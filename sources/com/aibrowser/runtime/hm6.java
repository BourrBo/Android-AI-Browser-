package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class hm6 extends pd5 {
    public final ThreadLocal p;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public hm6(g11 g11Var, u21 u21Var) {
        ol0 ol0Var = ol0.m;
        super(g11Var, u21Var.b0(ol0Var) == null ? u21Var.T(ol0Var) : u21Var);
        this.p = new ThreadLocal();
        if (g11Var.getContext().b0(hq3.m) instanceof w21) {
            return;
        }
        Object objQ = y75.Q(u21Var, null);
        y75.K(u21Var, objQ);
        p0(u21Var, objQ);
    }

    @Override // com.aibrowser.runtime.pd5
    public final void m0() {
        o0();
    }

    public final boolean n0() {
        boolean z = this.threadLocalIsSet && this.p.get() == null;
        this.p.remove();
        return !z;
    }

    @Override // com.aibrowser.runtime.pd5, com.aibrowser.runtime.kt2
    public final void o(Object obj) {
        o0();
        Object objR = rl3.R(obj);
        g11 g11Var = this.o;
        u21 context = g11Var.getContext();
        Object objQ = y75.Q(context, null);
        hm6 hm6VarU = objQ != y75.P ? b91.U(g11Var, context, objQ) : null;
        try {
            g11Var.resumeWith(objR);
        } finally {
            if (hm6VarU == null || hm6VarU.n0()) {
                y75.K(context, objQ);
            }
        }
    }

    public final void o0() {
        if (this.threadLocalIsSet) {
            gh4 gh4Var = (gh4) this.p.get();
            if (gh4Var != null) {
                y75.K((u21) gh4Var.k, gh4Var.l);
            }
            this.p.remove();
        }
    }

    public final void p0(u21 u21Var, Object obj) {
        this.threadLocalIsSet = true;
        this.p.set(new gh4(u21Var, obj));
    }
}
