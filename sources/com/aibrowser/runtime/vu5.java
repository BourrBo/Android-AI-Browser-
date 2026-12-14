package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vu5 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ xu5 l;

    public vu5(xu5 xu5Var, byte b) {
        this.k = b;
        switch (b) {
            case 1:
                this.l = xu5Var;
                break;
            default:
                mv0 mv0Var = cw0.a;
                this.l = xu5Var;
                break;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        xu5 xu5Var = this.l;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (!z92Var.N(1 & iIntValue, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    mv0 mv0Var = cw0.a;
                    xu5Var.getClass();
                    mv0Var.f(xu5Var, z92Var, 0);
                }
                break;
            default:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                } else {
                    mb6.b(xu5Var.a.a, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var2, 0, 0, 262142);
                }
                break;
        }
        return nm6Var;
    }
}
