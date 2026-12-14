package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a8 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ y8 l;

    public /* synthetic */ a8(y8 y8Var, int i, byte b) {
        this.k = b;
        this.l = y8Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        y8 y8Var = this.l;
        z92 z92Var = (z92) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                x8.e(y8Var, z92Var, hw2.z(9));
                break;
            default:
                x8.f(y8Var, z92Var, hw2.z(9));
                break;
        }
        return nm6Var;
    }
}
