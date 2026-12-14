package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class if0 implements o82 {
    public final /* synthetic */ long k;
    public final /* synthetic */ se4 l;
    public final /* synthetic */ p82 m;

    public if0(long j, se4 se4Var, p82 p82Var) {
        this.k = j;
        this.l = se4Var;
        this.m = p82Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        z92 z92Var = (z92) obj;
        int iIntValue = ((Number) obj2).intValue();
        byte b = 0;
        if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
            hq2.d(this.k, ((zk6) z92Var.j(bl6.a)).m, ds3.e0(417635459, new hf0(this.l, this.m, b), z92Var), z92Var, 384);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
