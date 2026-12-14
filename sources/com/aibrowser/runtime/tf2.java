package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tf2 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ z72 l;

    public /* synthetic */ tf2(z72 z72Var, int i, byte b) {
        this.k = b;
        this.l = z72Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        z72 z72Var = this.l;
        z92 z92Var = (z92) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                xf2.j(z72Var, z92Var, hw2.z(1));
                break;
            case 1:
                hq2.f(z72Var, z92Var, hw2.z(1));
                break;
            case 2:
                hq2.f(z72Var, z92Var, hw2.z(1));
                break;
            default:
                ds3.t(z72Var, z92Var, hw2.z(1));
                break;
        }
        return nm6Var;
    }
}
