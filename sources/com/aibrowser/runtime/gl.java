package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gl extends a53 implements o82 {
    public final /* synthetic */ byte l = 0;
    public final /* synthetic */ k82 m;
    public final /* synthetic */ lq3 n;
    public final /* synthetic */ mv0 o;
    public final /* synthetic */ int p;
    public final /* synthetic */ pg6 q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl(pg6 pg6Var, lq3 lq3Var, k82 k82Var, bb bbVar, k82 k82Var2, mv0 mv0Var, int i) {
        super(2);
        this.q = pg6Var;
        this.n = lq3Var;
        this.m = k82Var;
        this.s = bbVar;
        this.r = k82Var2;
        this.o = mv0Var;
        this.p = i;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.l;
        nm6 nm6Var = nm6.a;
        int i = this.p;
        Object obj3 = this.s;
        Object obj4 = this.r;
        switch (b) {
            case 0:
                ((Number) obj2).intValue();
                int iZ = hw2.z(i | 1);
                pg6 pg6Var = this.q;
                lq3 lq3Var = this.n;
                k82 k82Var = this.m;
                b91.a(pg6Var, lq3Var, k82Var, (bb) obj3, (k82) obj4, this.o, (z92) obj, iZ);
                break;
            default:
                ((Number) obj2).intValue();
                int iZ2 = hw2.z(i | 1);
                k82 k82Var2 = this.m;
                lq3 lq3Var2 = this.n;
                qp2.e((rg6) this.q, k82Var2, lq3Var2, (pt1) obj4, (gw1) obj3, this.o, (z92) obj, iZ2);
                break;
        }
        return nm6Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl(rg6 rg6Var, k82 k82Var, lq3 lq3Var, pt1 pt1Var, gw1 gw1Var, mv0 mv0Var, int i) {
        super(2);
        this.q = rg6Var;
        this.m = k82Var;
        this.n = lq3Var;
        this.r = pt1Var;
        this.s = gw1Var;
        this.o = mv0Var;
        this.p = i;
    }
}
