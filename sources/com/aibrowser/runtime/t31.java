package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class t31 implements jg6 {
    public final int b;

    public t31(int i) {
        this.b = i;
        if (i > 0) {
            return;
        }
        lw.n("durationMillis must be > 0.");
        throw null;
    }

    @Override // com.aibrowser.runtime.jg6
    public final og6 a(tg6 tg6Var, cj2 cj2Var) {
        if (cj2Var instanceof t16) {
            return ((t16) cj2Var).c == j51.k ? new h04(tg6Var, cj2Var) : new u31(tg6Var, cj2Var, this.b);
        }
        return new h04(tg6Var, cj2Var);
    }
}
