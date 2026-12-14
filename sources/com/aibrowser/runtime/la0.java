package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class la0 implements p82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ mv0 l;

    public /* synthetic */ la0(mv0 mv0Var, byte b) {
        this.k = b;
        this.l = mv0Var;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        mv0 mv0Var = this.l;
        ht0 ht0Var = (ht0) obj;
        z92 z92Var = (z92) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        switch (b) {
            case 0:
                ht0Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= z92Var.f(ht0Var) ? 4 : 2;
                }
                if (!z92Var.N(iIntValue & 1, (iIntValue & 19) != 18)) {
                    z92Var.Q();
                } else {
                    ea8.d(0, z92Var);
                    mv0Var.f(ht0Var, z92Var, Integer.valueOf(iIntValue & 14));
                }
                break;
            default:
                ht0Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= z92Var.f(ht0Var) ? 4 : 2;
                }
                if (!z92Var.N(iIntValue & 1, (iIntValue & 19) != 18)) {
                    z92Var.Q();
                } else {
                    ea8.d(0, z92Var);
                    mv0Var.f(ht0Var, z92Var, Integer.valueOf(iIntValue & 14));
                }
                break;
        }
        return nm6Var;
    }
}
