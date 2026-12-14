package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class db0 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ z72 p;
    public final /* synthetic */ Object q;

    public /* synthetic */ db0(hi3 hi3Var, no5 no5Var, ct ctVar, ct ctVar2, ct ctVar3, z72 z72Var, int i) {
        this.k = (byte) 3;
        this.l = hi3Var;
        this.m = no5Var;
        this.n = ctVar;
        this.o = ctVar2;
        this.q = ctVar3;
        this.p = z72Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj3 = this.q;
        Object obj4 = this.o;
        Object obj5 = this.n;
        Object obj6 = this.m;
        Object obj7 = this.l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iZ = hw2.z(196617);
                uc0.v((m46) obj7, (q90) obj6, (fx3) obj5, (yb0) obj4, this.p, (z72) obj3, (z92) obj, iZ);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iZ2 = hw2.z(1769481);
                uc0.t((m46) obj7, (q90) obj6, (fx3) obj5, (yb0) obj4, this.p, (z72) obj3, (z92) obj, iZ2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iZ3 = hw2.z(196617);
                uc0.L((m46) obj7, (q90) obj6, (fx3) obj5, (yb0) obj4, this.p, (z72) obj3, (z92) obj, iZ3);
                break;
            default:
                ((Integer) obj2).getClass();
                int iZ4 = hw2.z(1);
                g85.a((hi3) obj7, (no5) obj6, (ct) obj5, (ct) obj4, (ct) obj3, this.p, (z92) obj, iZ4);
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ db0(m46 m46Var, q90 q90Var, fx3 fx3Var, yb0 yb0Var, z72 z72Var, z72 z72Var2, int i, byte b) {
        this.k = b;
        this.l = m46Var;
        this.m = q90Var;
        this.n = fx3Var;
        this.o = yb0Var;
        this.p = z72Var;
        this.q = z72Var2;
    }
}
