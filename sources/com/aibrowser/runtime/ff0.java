package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ff0 implements o82 {
    public final /* synthetic */ byte k = 1;
    public final /* synthetic */ lq3 l;
    public final /* synthetic */ se4 m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ int o;
    public final /* synthetic */ short p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ w82 v;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ff0(z72 z72Var, lq3 lq3Var, boolean z, bq5 bq5Var, ye0 ye0Var, df0 df0Var, n60 n60Var, se4 se4Var, p82 p82Var, int i, int i2) {
        this.q = z72Var;
        this.l = lq3Var;
        this.n = z;
        this.r = bq5Var;
        this.s = ye0Var;
        this.t = df0Var;
        this.u = n60Var;
        this.m = se4Var;
        this.v = p82Var;
        this.o = i;
        this.p = i2;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        int i = this.o;
        w82 w82Var = this.v;
        Object obj3 = this.u;
        Object obj4 = this.t;
        Object obj5 = this.s;
        Object obj6 = this.r;
        Object obj7 = this.q;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iZ = hw2.z(i | 1);
                y75.a((z72) obj7, this.l, this.n, (bq5) obj6, (ye0) obj5, (df0) obj4, (n60) obj3, this.m, (p82) w82Var, (z92) obj, iZ, this.p);
                break;
            default:
                ((Integer) obj2).getClass();
                int iZ2 = hw2.z(i | 1);
                qu2.b(this.l, (nb3) obj7, this.m, (qw) obj6, (ab) obj5, (la1) obj4, this.n, (mf) obj3, (k82) w82Var, (z92) obj, iZ2, this.p);
                break;
        }
        return nm6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ff0(lq3 lq3Var, nb3 nb3Var, se4 se4Var, qw qwVar, ab abVar, la1 la1Var, boolean z, mf mfVar, k82 k82Var, int i, int i2) {
        this.l = lq3Var;
        this.q = nb3Var;
        this.m = se4Var;
        this.r = qwVar;
        this.s = abVar;
        this.t = la1Var;
        this.n = z;
        this.u = mfVar;
        this.v = k82Var;
        this.o = i;
        this.p = i2;
    }
}
