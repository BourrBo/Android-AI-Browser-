package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hl extends a53 implements o82 {
    public final /* synthetic */ byte l = 1;
    public final /* synthetic */ pg6 m;
    public final /* synthetic */ k82 n;
    public final /* synthetic */ lq3 o;
    public final /* synthetic */ mv0 p;
    public final /* synthetic */ int q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hl(pg6 pg6Var, k82 k82Var, lq3 lq3Var, pt1 pt1Var, gw1 gw1Var, o82 o82Var, mv0 mv0Var, int i) {
        super(2);
        this.m = pg6Var;
        this.n = k82Var;
        this.o = lq3Var;
        this.r = pt1Var;
        this.s = gw1Var;
        this.t = o82Var;
        this.p = mv0Var;
        this.q = i;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.l;
        nm6 nm6Var = nm6.a;
        int i = this.q;
        Object obj3 = this.t;
        Object obj4 = this.s;
        Object obj5 = this.r;
        switch (b) {
            case 0:
                ((Number) obj2).intValue();
                int iZ = hw2.z(i | 1);
                pg6 pg6Var = this.m;
                lq3 lq3Var = this.o;
                k82 k82Var = this.n;
                b91.b(pg6Var, lq3Var, k82Var, (bb) obj3, (k82) obj5, (k82) obj4, this.p, (z92) obj, iZ);
                break;
            default:
                ((Number) obj2).intValue();
                int iZ2 = hw2.z(i | 1);
                pg6 pg6Var2 = this.m;
                k82 k82Var2 = this.n;
                lq3 lq3Var2 = this.o;
                qp2.b(pg6Var2, k82Var2, lq3Var2, (pt1) obj5, (gw1) obj4, (o82) obj3, this.p, (z92) obj, iZ2);
                break;
        }
        return nm6Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hl(pg6 pg6Var, lq3 lq3Var, k82 k82Var, bb bbVar, k82 k82Var2, k82 k82Var3, mv0 mv0Var, int i) {
        super(2);
        this.m = pg6Var;
        this.o = lq3Var;
        this.n = k82Var;
        this.t = bbVar;
        this.r = k82Var2;
        this.s = k82Var3;
        this.p = mv0Var;
        this.q = i;
    }
}
