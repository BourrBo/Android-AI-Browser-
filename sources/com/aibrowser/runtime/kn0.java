package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class kn0 extends jn0 {
    public kn0(e12 e12Var, u21 u21Var, int i, kd0 kd0Var, int i2) {
        super((i2 & 4) != 0 ? -3 : i, (i2 & 8) != 0 ? kd0.k : kd0Var, (i2 & 2) != 0 ? iq1.k : u21Var, e12Var);
    }

    @Override // com.aibrowser.runtime.hn0
    public final hn0 c(u21 u21Var, int i, kd0 kd0Var) {
        return new kn0(i, kd0Var, u21Var, this.n);
    }

    @Override // com.aibrowser.runtime.hn0
    public final e12 d() {
        return this.n;
    }
}
