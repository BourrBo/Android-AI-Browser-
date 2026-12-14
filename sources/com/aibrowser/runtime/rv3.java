package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rv3 implements o82 {
    public final /* synthetic */ byte k = 1;
    public final /* synthetic */ pv3 l;
    public final /* synthetic */ rb5 m;
    public final /* synthetic */ mv0 n;

    public /* synthetic */ rv3(pv3 pv3Var, rb5 rb5Var, mv0 mv0Var, int i) {
        this.l = pv3Var;
        this.m = rb5Var;
        this.n = mv0Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        mv0 mv0Var = this.n;
        rb5 rb5Var = this.m;
        pv3 pv3Var = this.l;
        z92 z92Var = (z92) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    qu2.e(rb5Var, ds3.e0(65670941, new wa0(pv3Var, mv0Var, (byte) 29), z92Var), z92Var, 48);
                }
                break;
            default:
                num.getClass();
                qu2.d(pv3Var, rb5Var, mv0Var, z92Var, hw2.z(385));
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ rv3(rb5 rb5Var, pv3 pv3Var, mv0 mv0Var) {
        this.m = rb5Var;
        this.l = pv3Var;
        this.n = mv0Var;
    }
}
