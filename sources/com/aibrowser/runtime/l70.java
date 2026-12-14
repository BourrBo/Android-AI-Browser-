package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l70 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ int m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    public /* synthetic */ l70(mv0 mv0Var, Object obj, Object obj2, int i) {
        this.k = (byte) 1;
        this.l = mv0Var;
        this.n = obj;
        this.o = obj2;
        this.m = i;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        int i = this.m;
        Object obj3 = this.l;
        Object obj4 = this.o;
        nm6 nm6Var = nm6.a;
        Object obj5 = this.n;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                b91.c((lq3) obj5, (bb) obj4, (mv0) obj3, (z92) obj, hw2.z(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                ((mv0) obj3).h(obj5, obj4, (z92) obj, hw2.z(i) | 1);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iZ = hw2.z(1);
                ip2.d((y93) obj5, this.o, this.m, this.l, (z92) obj, iZ);
                break;
            case 3:
                ((Integer) obj2).getClass();
                ((wb3) obj5).f(obj4, (mv0) obj3, (z92) obj, hw2.z(i | 1));
                break;
            case 4:
                ((Integer) obj2).intValue();
                fo2.b((od3) obj5, (wd3) obj4, (k82) obj3, (z92) obj, hw2.z(i | 1));
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ((Integer) obj2).getClass();
                ((sb5) obj5).f(obj4, (mv0) obj3, (z92) obj, hw2.z(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                y75.k((e16) obj4, (lq3) obj5, (o82) obj3, (z92) obj, hw2.z(i | 1));
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ l70(y93 y93Var, Object obj, int i, Object obj2, int i2) {
        this.k = (byte) 2;
        this.n = y93Var;
        this.o = obj;
        this.m = i;
        this.l = obj2;
    }

    public /* synthetic */ l70(e16 e16Var, lq3 lq3Var, o82 o82Var, int i) {
        this.k = (byte) 6;
        this.o = e16Var;
        this.n = lq3Var;
        this.l = o82Var;
        this.m = i;
    }

    public /* synthetic */ l70(Object obj, Object obj2, w82 w82Var, int i, byte b) {
        this.k = b;
        this.n = obj;
        this.o = obj2;
        this.l = w82Var;
        this.m = i;
    }
}
