package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h8 implements o82 {
    public final /* synthetic */ byte k = 1;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    public /* synthetic */ h8(wc0 wc0Var, String str, boolean z, k36 k36Var, int i) {
        this.m = wc0Var;
        this.n = str;
        this.l = z;
        this.o = k36Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj3 = this.o;
        Object obj4 = this.n;
        Object obj5 = this.m;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iZ = hw2.z(1);
                x8.c((z72) obj5, (z72) obj4, (z72) obj3, this.l, (z92) obj, iZ);
                break;
            default:
                ((Integer) obj2).getClass();
                int iZ2 = hw2.z(1);
                uc0.P((wc0) obj5, (String) obj4, this.l, (k36) obj3, (z92) obj, iZ2);
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ h8(z72 z72Var, z72 z72Var2, z72 z72Var3, boolean z, int i) {
        this.m = z72Var;
        this.n = z72Var2;
        this.o = z72Var3;
        this.l = z;
    }
}
