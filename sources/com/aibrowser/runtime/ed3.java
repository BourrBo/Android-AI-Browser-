package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ed3 implements ld3, d31 {
    public final rd3 k;
    public final u21 l;

    public ed3(rd3 rd3Var, u21 u21Var) {
        u21Var.getClass();
        this.k = rd3Var;
        this.l = u21Var;
        if (rd3Var.i == cd3.k) {
            et2.k(u21Var, null);
        }
    }

    @Override // com.aibrowser.runtime.ld3
    public final void b(od3 od3Var, bd3 bd3Var) {
        rd3 rd3Var = this.k;
        if (rd3Var.i.compareTo(cd3.k) <= 0) {
            rd3Var.f(this);
            et2.k(this.l, null);
        }
    }

    @Override // com.aibrowser.runtime.d31
    public final u21 w() {
        return this.l;
    }
}
