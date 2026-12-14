package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r86 implements o82 {
    public final /* synthetic */ long k;
    public final /* synthetic */ jc6 l;
    public final /* synthetic */ o82 m;

    public r86(long j, jc6 jc6Var, o82 o82Var) {
        this.k = j;
        this.l = jc6Var;
        this.m = o82Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        z92 z92Var = (z92) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
            et2.b(this.k, this.l, this.m, z92Var, 0);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
