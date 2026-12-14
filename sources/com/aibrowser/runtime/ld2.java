package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ld2 implements eq4 {
    public final bb k;
    public final l34 l;
    public long m = 0;

    public ld2(bb bbVar, l34 l34Var) {
        this.k = bbVar;
        this.l = l34Var;
    }

    @Override // com.aibrowser.runtime.eq4
    public final long M(zn2 zn2Var, long j, p53 p53Var, long j2) {
        long jA = this.l.a();
        if ((9223372034707292159L & jA) == 9205357640488583168L) {
            jA = this.m;
        }
        this.m = jA;
        return vn2.c(vn2.c((((long) zn2Var.b) & 4294967295L) | (((long) zn2Var.a) << 32), pj6.q0(jA)), this.k.a(j2, 0L, p53Var));
    }
}
