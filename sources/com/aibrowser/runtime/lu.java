package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lu implements o82 {
    public final /* synthetic */ byte k = 0;
    public final /* synthetic */ z72 l;
    public final /* synthetic */ no5 m;

    public /* synthetic */ lu(z72 z72Var, no5 no5Var) {
        this.l = z72Var;
        this.m = no5Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        no5 no5Var = this.m;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    y75.a(this.l, he.n0(iq3.k, "lock_settings_submit"), !no5Var.a, null, null, null, null, null, ds3.e0(-352079748, new z50(no5Var, (byte) 7), z92Var), z92Var, 805306416, 504);
                }
                break;
            default:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                } else {
                    y75.l(this.l, null, !no5Var.a, null, null, null, cl7.e, z92Var2, 805306368, 506);
                }
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ lu(no5 no5Var, z72 z72Var) {
        this.m = no5Var;
        this.l = z72Var;
    }
}
