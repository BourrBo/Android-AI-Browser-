package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jb0 implements o82 {
    public final /* synthetic */ byte k = 0;
    public final /* synthetic */ fx3 l;

    public /* synthetic */ jb0(fx3 fx3Var) {
        this.l = fx3Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        fx3 fx3Var = this.l;
        z92 z92Var = (z92) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    uc0.a(fx3Var, z92Var, 0);
                }
                break;
            default:
                num.getClass();
                uc0.a(fx3Var, z92Var, hw2.z(1));
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ jb0(fx3 fx3Var, int i) {
        this.l = fx3Var;
    }
}
