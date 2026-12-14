package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class el2 implements uy5 {
    public Float k;
    public Float l;
    public final hi4 m;
    public h56 n;
    public boolean o;
    public boolean p;
    public long q;
    public final /* synthetic */ gl2 r;

    public el2(gl2 gl2Var, Float f, Float f2, dl2 dl2Var) {
        ji6 ji6Var = t60.M;
        this.r = gl2Var;
        this.k = f;
        this.l = f2;
        this.m = ip2.A(f);
        this.n = new h56(dl2Var, ji6Var, this.k, this.l, null);
    }

    @Override // com.aibrowser.runtime.uy5
    public final Object getValue() {
        return this.m.getValue();
    }
}
