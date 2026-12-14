package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nt5 extends a53 implements k82 {
    public final /* synthetic */ long l;
    public final /* synthetic */ int m;
    public final /* synthetic */ int n;
    public final /* synthetic */ cm3 o;
    public final /* synthetic */ um4 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nt5(ot5 ot5Var, long j, int i, int i2, cm3 cm3Var, um4 um4Var) {
        super(1);
        this.l = j;
        this.m = i;
        this.n = i2;
        this.o = cm3Var;
        this.p = um4Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        tm4 tm4Var = (tm4) obj;
        long j = (((long) this.m) << 32) | (((long) this.n) & 4294967295L);
        p53 layoutDirection = this.o.getLayoutDirection();
        long j2 = this.l;
        float f = (((int) (j >> 32)) - ((int) (j2 >> 32))) / 2.0f;
        float f2 = (((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L))) / 2.0f;
        float f3 = layoutDirection == p53.k ? -1.0f : (-1.0f) * (-1.0f);
        float f4 = (1.0f - 1.0f) * f2;
        int iRound = Math.round((f3 + 1.0f) * f);
        tm4.g(tm4Var, this.p, (((long) Math.round(f4)) & 4294967295L) | (((long) iRound) << 32));
        return nm6.a;
    }
}
