package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jh5 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ t7 l;
    public final /* synthetic */ k82 m;

    public /* synthetic */ jh5(t7 t7Var, k82 k82Var, int i, byte b) {
        this.k = b;
        this.l = t7Var;
        this.m = k82Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        k82 k82Var = this.m;
        t7 t7Var = this.l;
        z92 z92Var = (z92) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                bt7.I(t7Var, k82Var, z92Var, hw2.z(1));
                break;
            case 1:
                bt7.i(t7Var, k82Var, z92Var, hw2.z(1));
                break;
            default:
                bt7.J(t7Var, k82Var, z92Var, hw2.z(1));
                break;
        }
        return nm6Var;
    }
}
