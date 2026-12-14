package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nb0 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ int o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ nb0(mv0 mv0Var, Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, int i) {
        this.k = (byte) 2;
        this.l = mv0Var;
        this.p = obj;
        this.m = bool;
        this.n = obj2;
        this.q = obj3;
        this.r = obj4;
        this.o = i;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        Object obj3 = this.r;
        Object obj4 = this.q;
        Object obj5 = this.n;
        Object obj6 = this.p;
        nm6 nm6Var = nm6.a;
        int i = this.o;
        Object obj7 = this.m;
        Object obj8 = this.l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                uc0.i((m46) obj8, (uk) obj6, (cp) obj7, (r46) obj5, (zc0) obj4, (ku3) obj3, (z92) obj, hw2.z(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                uc0.e((String) obj6, (m46) obj8, (cp) obj7, (av5) obj4, (w80) obj3, (r46) obj5, (z92) obj, hw2.z(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iZ = hw2.z(i) | 1;
                ((mv0) obj8).g(this.p, (Boolean) obj7, this.n, this.q, this.r, (z92) obj, iZ);
                break;
            default:
                ((Integer) obj2).intValue();
                lr7.d((ml4) obj8, (z72) obj6, (k82) obj7, (z72) obj5, (o82) obj4, (z72) obj3, (z92) obj, hw2.z(i | 1));
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ nb0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i, byte b) {
        this.k = b;
        this.l = obj;
        this.p = obj2;
        this.m = obj3;
        this.n = obj4;
        this.q = obj5;
        this.r = obj6;
        this.o = i;
    }

    public /* synthetic */ nb0(String str, m46 m46Var, cp cpVar, av5 av5Var, w80 w80Var, r46 r46Var, int i) {
        this.k = (byte) 1;
        this.p = str;
        this.l = m46Var;
        this.m = cpVar;
        this.q = av5Var;
        this.r = w80Var;
        this.n = r46Var;
        this.o = i;
    }
}
