package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p80 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ hj2 l;

    public /* synthetic */ p80(hj2 hj2Var, byte b) {
        this.k = b;
        this.l = hj2Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    li2.a(this.l, null, null, 0L, z92Var, 48, 12);
                }
                break;
            case 1:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                } else {
                    li2.a(this.l, null, null, ((us0) z92Var2.j(ws0.a)).a, z92Var2, 48, 4);
                }
                break;
            case 2:
                z92 z92Var3 = (z92) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!z92Var3.N(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    z92Var3.Q();
                } else {
                    li2.a(this.l, null, null, 0L, z92Var3, 48, 12);
                }
                break;
            default:
                z92 z92Var4 = (z92) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!z92Var4.N(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    z92Var4.Q();
                } else {
                    li2.a(this.l, null, null, ((us0) z92Var4.j(ws0.a)).a, z92Var4, 48, 4);
                }
                break;
        }
        return nm6Var;
    }
}
