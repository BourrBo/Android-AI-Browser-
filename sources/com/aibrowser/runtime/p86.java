package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class p86 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ long l;
    public final /* synthetic */ o82 m;

    public /* synthetic */ p86(long j, o82 o82Var, byte b) {
        this.k = b;
        this.l = j;
        this.m = o82Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        o82 o82Var = this.m;
        long j = this.l;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    et2.c(j, o82Var, z92Var, 0);
                }
                break;
            default:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                } else {
                    et2.c(j, o82Var, z92Var2, 0);
                }
                break;
        }
        return nm6Var;
    }
}
