package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ht2 extends jl0 {
    public final kt2 s;

    public ht2(g11 g11Var, kt2 kt2Var) {
        super(1, g11Var);
        this.s = kt2Var;
    }

    @Override // com.aibrowser.runtime.jl0
    public final Throwable o(kt2 kt2Var) {
        Throwable thC;
        Object objK = this.s.K();
        if (!(objK instanceof jt2) || (thC = ((jt2) objK).c()) == null) {
            return objK instanceof ku0 ? ((ku0) objK).a : kt2Var.t();
        }
        return thC;
    }

    @Override // com.aibrowser.runtime.jl0
    public final String z() {
        return "AwaitContinuation";
    }
}
