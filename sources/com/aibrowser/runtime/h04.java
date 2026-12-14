package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class h04 implements og6 {
    public final tg6 a;
    public final cj2 b;

    public h04(tg6 tg6Var, cj2 cj2Var) {
        this.a = tg6Var;
        this.b = cj2Var;
    }

    @Override // com.aibrowser.runtime.og6
    public final void a() {
        cj2 cj2Var = this.b;
        boolean z = cj2Var instanceof t16;
        tg6 tg6Var = this.a;
        if (z) {
            tg6Var.onSuccess(((t16) cj2Var).a);
        } else if (cj2Var instanceof qu1) {
            tg6Var.onError(((qu1) cj2Var).a);
        } else {
            bv1.p();
        }
    }
}
