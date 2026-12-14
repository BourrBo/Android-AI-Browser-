package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class em extends a53 implements o82 {
    public final /* synthetic */ byte l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ lq3 n;
    public final /* synthetic */ pt1 o;
    public final /* synthetic */ gw1 p;
    public final /* synthetic */ String q;
    public final /* synthetic */ mv0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ em(boolean z, lq3 lq3Var, pt1 pt1Var, gw1 gw1Var, String str, mv0 mv0Var, int i, byte b) {
        super(2);
        this.l = b;
        this.m = z;
        this.n = lq3Var;
        this.o = pt1Var;
        this.p = gw1Var;
        this.q = str;
        this.r = mv0Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.l;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                ((Number) obj2).intValue();
                int iZ = hw2.z(196657);
                qp2.c(this.m, this.n, this.o, this.p, this.q, this.r, (z92) obj, iZ);
                break;
            default:
                ((Number) obj2).intValue();
                int iZ2 = hw2.z(1600519);
                qp2.d(this.m, this.n, this.o, this.p, this.q, this.r, (z92) obj, iZ2);
                break;
        }
        return nm6Var;
    }
}
