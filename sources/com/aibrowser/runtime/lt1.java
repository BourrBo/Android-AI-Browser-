package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class lt1 extends a53 implements k82 {
    public final /* synthetic */ ot1 l;
    public final /* synthetic */ uy5 m;
    public final /* synthetic */ long n;
    public final /* synthetic */ long o;
    public final /* synthetic */ um4 p;
    public final /* synthetic */ long q;
    public final /* synthetic */ dt1 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lt1(ot1 ot1Var, hg6 hg6Var, long j, long j2, long j3, um4 um4Var, long j4, dt1 dt1Var) {
        super(1);
        this.l = ot1Var;
        this.m = hg6Var;
        this.n = j2;
        this.o = j3;
        this.p = um4Var;
        this.q = j4;
        this.r = dt1Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        tm4 tm4Var = (tm4) obj;
        ot1 ot1Var = this.l;
        nq5 nq5Var = ot1Var.E;
        long jA = 0;
        uy5 uy5Var = this.m;
        long jC = nq5Var.c(uy5Var != null ? ((vn2) uy5Var.getValue()).a : 0L);
        bb bbVar = ot1Var.I;
        if (bbVar != null) {
            jA = bbVar.a(this.n, this.o, p53.k);
        }
        long jC2 = vn2.c(jA, jC);
        long j = this.q;
        um4 um4Var = this.p;
        tm4Var.e(um4Var);
        um4Var.h0(vn2.c((((long) (((int) (jC2 >> 32)) + ((int) (j >> 32)))) << 32) | (((long) (((int) (jC2 & 4294967295L)) + ((int) (j & 4294967295L)))) & 4294967295L), um4Var.o), 0.0f, this.r);
        return nm6.a;
    }
}
