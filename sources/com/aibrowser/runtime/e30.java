package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e30 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ int l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    public /* synthetic */ e30(mv0 mv0Var, Object obj, Object obj2, Object obj3, int i) {
        this.k = (byte) 2;
        this.n = mv0Var;
        this.m = obj;
        this.o = obj2;
        this.p = obj3;
        this.l = i;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        Object obj3 = this.p;
        Object obj4 = this.o;
        Object obj5 = this.m;
        nm6 nm6Var = nm6.a;
        int i = this.l;
        Object obj6 = this.n;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                i98.a((eq4) obj5, (mv0) obj6, (ff6) obj3, (mv0) obj4, (z92) obj, hw2.z(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                uc0.r((uk) obj5, (ea0) obj6, (fx3) obj4, (lq3) obj3, (z92) obj, hw2.z(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iZ = hw2.z(i) | 1;
                ((mv0) obj6).k(this.m, this.o, this.p, (z92) obj, iZ);
                break;
            case 3:
                ((Integer) obj2).intValue();
                gs8.b((i24) obj5, (z72) obj6, (z72) obj4, (z72) obj3, (z92) obj, hw2.z(i | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                ir7.g((jj4) obj5, (z72) obj6, (p82) obj4, (k82) obj3, (z92) obj, hw2.z(i | 1));
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ e30(eq4 eq4Var, mv0 mv0Var, ff6 ff6Var, mv0 mv0Var2, int i) {
        this.k = (byte) 0;
        this.m = eq4Var;
        this.n = mv0Var;
        this.p = ff6Var;
        this.o = mv0Var2;
        this.l = i;
    }

    public /* synthetic */ e30(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.k = b;
        this.m = obj;
        this.n = obj2;
        this.o = obj3;
        this.p = obj4;
        this.l = i;
    }
}
