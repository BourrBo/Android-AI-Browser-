package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qb0 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ int l;
    public final /* synthetic */ Object m;

    public /* synthetic */ qb0(Object obj, int i, byte b) {
        this.k = b;
        this.m = obj;
        this.l = i;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        int i = this.l;
        Object obj3 = this.m;
        switch (b) {
            case 0:
                hj2 hj2Var = (hj2) obj3;
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    li2.a(hj2Var, ao2.B(i, z92Var), qt5.h(iq3.k, 20.0f), 0L, z92Var, 384, 8);
                }
                break;
            case 1:
                l73 l73Var = (l73) obj3;
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                } else {
                    hp2 hp2VarB = l73Var.b.c.b(i);
                    ((i73) hp2VarB.c).d.F(o73.a, Integer.valueOf(i - hp2VarB.a), z92Var2, 6);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                ir7.d((mj4) obj3, (z92) obj, hw2.z(i | 1));
                break;
        }
        return nm6Var;
    }
}
