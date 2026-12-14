package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ta implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ mv0 l;

    public /* synthetic */ ta(mv0 mv0Var, byte b) {
        this.k = b;
        this.l = mv0Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        mv0 mv0Var = this.l;
        z92 z92Var = (z92) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                ya.b(mv0Var, z92Var, hw2.z(439));
                break;
            case 1:
                num.getClass();
                g98.b(mv0Var, z92Var, hw2.z(7));
                break;
            case 2:
                int iIntValue = num.intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    ea8.d(0, z92Var);
                    mv0Var.invoke(z92Var, 0);
                }
                break;
            case 3:
                int iIntValue2 = num.intValue();
                if (!z92Var.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var.Q();
                } else {
                    mv0Var.invoke(z92Var, 0);
                }
                break;
            default:
                num.getClass();
                uq5.a(mv0Var, z92Var, hw2.z(55));
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ ta(mv0 mv0Var, int i, byte b) {
        this.k = b;
        this.l = mv0Var;
    }
}
