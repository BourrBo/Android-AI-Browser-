package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nh5 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ ki5 l;
    public final /* synthetic */ lf5 m;

    public /* synthetic */ nh5(ki5 ki5Var, lf5 lf5Var, int i, byte b) {
        this.k = b;
        this.l = ki5Var;
        this.m = lf5Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        lf5 lf5Var = this.m;
        ki5 ki5Var = this.l;
        z92 z92Var = (z92) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                bt7.g(ki5Var, lf5Var, z92Var, hw2.z(9));
                break;
            case 1:
                bt7.e(ki5Var, lf5Var, z92Var, hw2.z(9));
                break;
            default:
                bt7.d(ki5Var, lf5Var, z92Var, hw2.z(9));
                break;
        }
        return nm6Var;
    }
}
