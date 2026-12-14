package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xo5 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ mp5 l;
    public final /* synthetic */ nj5 m;
    public final /* synthetic */ z72 n;
    public final /* synthetic */ z72 o;
    public final /* synthetic */ mo5 p;

    public /* synthetic */ xo5(mp5 mp5Var, nj5 nj5Var, z72 z72Var, z72 z72Var2, mo5 mo5Var, int i, byte b) {
        this.k = b;
        this.l = mp5Var;
        this.m = nj5Var;
        this.n = z72Var;
        this.o = z72Var2;
        this.p = mo5Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iZ = hw2.z(3081);
                ds3.s(this.l, this.m, this.n, this.o, this.p, (z92) obj, iZ);
                break;
            default:
                ((Integer) obj2).getClass();
                int iZ2 = hw2.z(3081);
                ds3.u(this.l, this.m, this.n, this.o, this.p, (z92) obj, iZ2);
                break;
        }
        return nm6Var;
    }
}
