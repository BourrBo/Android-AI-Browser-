package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nx1 extends i56 {
    public final /* synthetic */ ha5 e;
    public final /* synthetic */ ox1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nx1(String str, ha5 ha5Var, ox1 ox1Var) {
        super(str, true);
        this.e = ha5Var;
        this.f = ox1Var;
    }

    @Override // com.aibrowser.runtime.i56
    public final long c() throws InterruptedException {
        ga5 ga5Var;
        ha5 ha5Var = this.e;
        try {
            ga5Var = ha5Var.e();
        } catch (Throwable th) {
            ga5Var = new ga5(ha5Var, th, 2);
        }
        ox1 ox1Var = this.f;
        if (!ox1Var.n.contains(ha5Var)) {
            return -1L;
        }
        ox1Var.o.put(ga5Var);
        return -1L;
    }
}
