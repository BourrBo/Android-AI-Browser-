package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nk3 implements eq4 {
    public final u95 k;
    public eo2 l;
    public p53 m;
    public eo2 n;
    public vn2 o;

    public nk3(u95 u95Var) {
        this.k = u95Var;
    }

    @Override // com.aibrowser.runtime.eq4
    public final long M(zn2 zn2Var, long j, p53 p53Var, long j2) {
        vn2 vn2Var = this.o;
        if (vn2Var != null) {
            eo2 eo2Var = this.l;
            if ((eo2Var == null ? false : eo2.a(eo2Var.a, j)) && this.m == p53Var) {
                eo2 eo2Var2 = this.n;
                if (eo2Var2 != null ? eo2.a(eo2Var2.a, j2) : false) {
                    return vn2Var.a;
                }
            }
        }
        long jM = this.k.M(zn2Var, j, p53Var, j2);
        this.l = new eo2(j);
        this.m = p53Var;
        this.n = new eo2(j2);
        this.o = new vn2(jM);
        return jM;
    }
}
