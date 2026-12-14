package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qu implements o82 {
    public final /* synthetic */ byte k = 1;
    public final /* synthetic */ up5 l;

    public /* synthetic */ qu(up5 up5Var) {
        this.l = up5Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        up5 up5Var = this.l;
        z92 z92Var = (z92) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                g85.b(up5Var, z92Var, hw2.z(9));
                break;
            default:
                int iIntValue = num.intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    g85.b(up5Var, z92Var, 8);
                }
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ qu(up5 up5Var, int i) {
        this.l = up5Var;
    }
}
