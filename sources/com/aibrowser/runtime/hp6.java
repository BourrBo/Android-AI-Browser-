package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class hp6 implements k34, jq6 {
    public final int k;
    public final int l;
    public final Object m;

    public hp6(int i, int i2, go1 go1Var) {
        this.k = i;
        this.l = i2;
        this.m = new u51(new b12(i, i2, go1Var));
    }

    @Override // com.aibrowser.runtime.hq6
    public tm c(long j, tm tmVar, tm tmVar2, tm tmVar3) {
        return ((u51) this.m).c(j, tmVar, tmVar2, tmVar3);
    }

    @Override // com.aibrowser.runtime.k34
    public int e(int i) {
        int iE = ((k34) this.m).e(i);
        if (i >= 0 && i <= this.l) {
            ip6.c(iE, this.k, i);
        }
        return iE;
    }

    @Override // com.aibrowser.runtime.hq6
    public tm f(long j, tm tmVar, tm tmVar2, tm tmVar3) {
        return ((u51) this.m).f(j, tmVar, tmVar2, tmVar3);
    }

    @Override // com.aibrowser.runtime.jq6
    public int g() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.jq6
    public int h() {
        return this.k;
    }

    @Override // com.aibrowser.runtime.k34
    public int i(int i) {
        int i2 = ((k34) this.m).i(i);
        if (i >= 0 && i <= this.k) {
            ip6.b(i2, this.l, i);
        }
        return i2;
    }

    public hp6(k34 k34Var, int i, int i2) {
        this.m = k34Var;
        this.k = i;
        this.l = i2;
    }
}
