package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class lj1 implements e12 {
    public final e12 k;
    public final k82 l;
    public final o82 m;

    public lj1(e12 e12Var, k82 k82Var, o82 o82Var) {
        this.k = e12Var;
        this.l = k82Var;
        this.m = o82Var;
    }

    @Override // com.aibrowser.runtime.e12
    public final Object f0(f12 f12Var, g11 g11Var) {
        m15 m15Var = new m15();
        m15Var.k = b91.e;
        Object objF0 = this.k.f0(new cm(this, m15Var, f12Var, (byte) 1), g11Var);
        return objF0 == e31.k ? objF0 : nm6.a;
    }
}
