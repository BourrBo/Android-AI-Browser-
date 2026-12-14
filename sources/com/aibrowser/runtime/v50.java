package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v50 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ tb3 l;
    public final /* synthetic */ z72 m;
    public final /* synthetic */ k82 n;
    public final /* synthetic */ k82 o;
    public final /* synthetic */ int p;

    public /* synthetic */ v50(tb3 tb3Var, z72 z72Var, k82 k82Var, k82 k82Var2, int i, byte b) {
        this.k = b;
        this.l = tb3Var;
        this.m = z72Var;
        this.n = k82Var;
        this.o = k82Var2;
        this.p = i;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        int i = this.p;
        switch (b) {
            case 0:
                ((Integer) obj2).intValue();
                int iZ = hw2.z(i | 1);
                qk7.c(this.l, this.m, this.n, this.o, (z92) obj, iZ);
                break;
            default:
                ((Integer) obj2).intValue();
                int iZ2 = hw2.z(i | 1);
                jm7.d(this.l, this.m, this.n, this.o, (z92) obj, iZ2);
                break;
        }
        return nm6Var;
    }
}
