package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nm0 implements o82 {
    public final /* synthetic */ byte k = 1;
    public final /* synthetic */ z72 l;
    public final /* synthetic */ lq3 m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ int o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ nm0(mv0 mv0Var, z72 z72Var, lq3 lq3Var, o82 o82Var, boolean z, jn3 jn3Var, se4 se4Var, int i) {
        this.s = mv0Var;
        this.l = z72Var;
        this.m = lq3Var;
        this.p = o82Var;
        this.n = z;
        this.q = jn3Var;
        this.r = se4Var;
        this.o = i;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        int i = this.o;
        Object obj3 = this.r;
        Object obj4 = this.q;
        Object obj5 = this.p;
        Object obj6 = this.s;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iZ = hw2.z(i | 1);
                b91.i(this.l, this.m, this.n, (bq5) obj5, (gm0) obj4, (km0) obj3, (mv0) obj6, (z92) obj, iZ);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iZ2 = hw2.z(i | 1);
                rc8.c((ke6) obj5, this.l, (r06) obj4, (r06) obj3, this.m, this.n, (no0) obj6, (z92) obj, iZ2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iZ3 = hw2.z(i | 1);
                nn7.b((mv0) obj6, this.l, this.m, (o82) obj5, this.n, (jn3) obj4, (se4) obj3, (z92) obj, iZ3);
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ nm0(z72 z72Var, lq3 lq3Var, boolean z, bq5 bq5Var, gm0 gm0Var, km0 km0Var, mv0 mv0Var, int i) {
        this.l = z72Var;
        this.m = lq3Var;
        this.n = z;
        this.p = bq5Var;
        this.q = gm0Var;
        this.r = km0Var;
        this.s = mv0Var;
        this.o = i;
    }

    public /* synthetic */ nm0(ke6 ke6Var, z72 z72Var, r06 r06Var, r06 r06Var2, lq3 lq3Var, boolean z, no0 no0Var, int i) {
        this.p = ke6Var;
        this.l = z72Var;
        this.q = r06Var;
        this.r = r06Var2;
        this.m = lq3Var;
        this.n = z;
        this.s = no0Var;
        this.o = i;
    }
}
