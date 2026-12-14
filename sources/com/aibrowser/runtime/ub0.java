package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ub0 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ fg4 l;

    public /* synthetic */ ub0(fg4 fg4Var, int i) {
        this.k = (byte) 2;
        this.l = fg4Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        fg4 fg4Var = this.l;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    mb6.b(fg4Var.a, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
                }
                break;
            case 1:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                } else {
                    li2.a(fg4Var.b, null, null, 0L, z92Var2, 48, 12);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                uc0.D(fg4Var, (z92) obj, hw2.z(1));
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ ub0(fg4 fg4Var, byte b) {
        this.k = b;
        this.l = fg4Var;
    }
}
