package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ef0 implements o82 {
    public final /* synthetic */ byte k = 1;
    public final /* synthetic */ z72 l;
    public final /* synthetic */ lq3 m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ bq5 o;
    public final /* synthetic */ n60 p;
    public final /* synthetic */ mv0 q;
    public final /* synthetic */ int r;
    public final /* synthetic */ short s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ef0(z72 z72Var, lq3 lq3Var, boolean z, bq5 bq5Var, ye0 ye0Var, n60 n60Var, se4 se4Var, mv0 mv0Var, int i, int i2) {
        this.l = z72Var;
        this.m = lq3Var;
        this.n = z;
        this.o = bq5Var;
        this.t = ye0Var;
        this.p = n60Var;
        this.u = se4Var;
        this.q = mv0Var;
        this.r = i;
        this.s = i2;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        int i = this.r;
        Object obj3 = this.u;
        Object obj4 = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iZ = hw2.z(i | 1);
                y75.i(this.l, this.m, this.n, this.o, (ye0) obj4, this.p, (se4) obj3, this.q, (z92) obj, iZ, this.s);
                break;
            default:
                ((Integer) obj2).getClass();
                int iZ2 = hw2.z(i | 1);
                b91.d(this.l, this.m, this.n, this.o, (gm0) obj4, (km0) obj3, this.p, this.q, (z92) obj, iZ2, this.s);
                break;
        }
        return nm6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ef0(z72 z72Var, lq3 lq3Var, boolean z, bq5 bq5Var, gm0 gm0Var, km0 km0Var, n60 n60Var, mv0 mv0Var, int i, int i2) {
        this.l = z72Var;
        this.m = lq3Var;
        this.n = z;
        this.o = bq5Var;
        this.t = gm0Var;
        this.u = km0Var;
        this.p = n60Var;
        this.q = mv0Var;
        this.r = i;
        this.s = i2;
    }
}
