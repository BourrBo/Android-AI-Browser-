package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class em3 implements vl3 {
    public final vl3 k;
    public final gm3 l;
    public final hm3 m;

    public em3(vl3 vl3Var, gm3 gm3Var, hm3 hm3Var) {
        this.k = vl3Var;
        this.l = gm3Var;
        this.m = hm3Var;
    }

    @Override // com.aibrowser.runtime.vl3
    public final um4 F(long j) {
        gm3 gm3Var = gm3.l;
        vl3 vl3Var = this.k;
        hm3 hm3Var = this.m;
        hm3 hm3Var2 = hm3.k;
        gm3 gm3Var2 = this.l;
        if (hm3Var == hm3Var2) {
            return new fm3(gm3Var2 == gm3Var ? vl3Var.w(tz0.g(j)) : vl3Var.q(tz0.g(j)), tz0.c(j) ? tz0.g(j) : 32767);
        }
        return new fm3(tz0.d(j) ? tz0.h(j) : 32767, gm3Var2 == gm3Var ? vl3Var.b(tz0.h(j)) : vl3Var.V(tz0.h(j)));
    }

    @Override // com.aibrowser.runtime.vl3
    public final Object J() {
        return this.k.J();
    }

    @Override // com.aibrowser.runtime.vl3
    public final int V(int i) {
        return this.k.V(i);
    }

    @Override // com.aibrowser.runtime.vl3
    public final int b(int i) {
        return this.k.b(i);
    }

    @Override // com.aibrowser.runtime.vl3
    public final int q(int i) {
        return this.k.q(i);
    }

    @Override // com.aibrowser.runtime.vl3
    public final int w(int i) {
        return this.k.w(i);
    }
}
