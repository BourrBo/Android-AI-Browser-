package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hk implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ lq3 l;
    public final /* synthetic */ byte m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ hk(lq3 lq3Var, a11 a11Var, k82 k82Var, int i, int i2) {
        this.k = (byte) 2;
        this.l = lq3Var;
        this.o = a11Var;
        this.n = k82Var;
        this.m = i2;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj3 = this.n;
        Object obj4 = this.o;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iZ = hw2.z(49);
                fn2.b((k82) obj3, this.l, (k82) obj4, (z92) obj, iZ, this.m);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iZ2 = hw2.z(49);
                uc0.y((w80) obj3, this.l, (z72) obj4, (z92) obj, iZ2, this.m);
                break;
            default:
                ((Integer) obj2).getClass();
                int iZ3 = hw2.z(1);
                d11.b(this.l, (a11) obj4, (k82) obj3, (z92) obj, iZ3, this.m);
                break;
        }
        return nm6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ hk(Object obj, lq3 lq3Var, w82 w82Var, int i, int i2, byte b) {
        this.k = b;
        this.n = obj;
        this.l = lq3Var;
        this.o = w82Var;
        this.m = i2;
    }
}
