package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class lq6 implements hq6 {
    public final jq6 k;
    public final long l;
    public final long m = 0;

    public lq6(jq6 jq6Var) {
        this.k = jq6Var;
        this.l = ((long) (jq6Var.h() + jq6Var.g())) * 1000000;
    }

    @Override // com.aibrowser.runtime.hq6
    public final boolean a() {
        return true;
    }

    @Override // com.aibrowser.runtime.hq6
    public final long b(tm tmVar, tm tmVar2, tm tmVar3) {
        return Long.MAX_VALUE;
    }

    @Override // com.aibrowser.runtime.hq6
    public final tm c(long j, tm tmVar, tm tmVar2, tm tmVar3) {
        return this.k.c(e(j), tmVar, tmVar2, i(j, tmVar, tmVar3, tmVar2));
    }

    public final long e(long j) {
        long j2 = j + this.m;
        if (j2 <= 0) {
            return 0L;
        }
        long j3 = this.l;
        return j2 - ((j2 / j3) * j3);
    }

    @Override // com.aibrowser.runtime.hq6
    public final tm f(long j, tm tmVar, tm tmVar2, tm tmVar3) {
        return this.k.f(e(j), tmVar, tmVar2, i(j, tmVar, tmVar3, tmVar2));
    }

    public final tm i(long j, tm tmVar, tm tmVar2, tm tmVar3) {
        long j2 = this.m;
        long j3 = j + j2;
        long j4 = this.l;
        return j3 > j4 ? this.k.f(j4 - j2, tmVar, tmVar3, tmVar2) : tmVar2;
    }
}
