package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zw0 implements o82 {
    public final /* synthetic */ byte k = 1;
    public final /* synthetic */ bx0 l;
    public final /* synthetic */ sd m;
    public final /* synthetic */ mv0 n;

    public /* synthetic */ zw0(sd sdVar, bx0 bx0Var, mv0 mv0Var) {
        this.m = sdVar;
        this.l = bx0Var;
        this.n = mv0Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        mv0 mv0Var = this.n;
        sd sdVar = this.m;
        bx0 bx0Var = this.l;
        z92 z92Var = (z92) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    z92Var.W(866651995);
                    ay0.a(sdVar, bx0Var.l, mv0Var, z92Var, 0);
                    z92Var.p(false);
                }
                break;
            default:
                num.getClass();
                bx0Var.a(sdVar, mv0Var, z92Var, hw2.z(1));
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ zw0(bx0 bx0Var, sd sdVar, mv0 mv0Var, int i) {
        this.l = bx0Var;
        this.m = sdVar;
        this.n = mv0Var;
    }
}
