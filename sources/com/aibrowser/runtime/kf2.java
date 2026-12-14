package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kf2 implements p82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ zf2 l;
    public final /* synthetic */ hf2 m;

    public /* synthetic */ kf2(zf2 zf2Var, hf2 hf2Var, byte b) {
        this.k = b;
        this.l = zf2Var;
        this.m = hf2Var;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        hf2 hf2Var = this.m;
        zf2 zf2Var = this.l;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((h83) obj).getClass();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 17) != 16)) {
                    z92Var.Q();
                } else {
                    xf2.e(zf2Var, hf2Var, false, z92Var, 384);
                }
                break;
            default:
                y5 y5Var = (y5) obj;
                z92 z92Var2 = (z92) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                y5Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? z92Var2.f(y5Var) : z92Var2.h(y5Var) ? 4 : 2;
                }
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    z92Var2.Q();
                } else if (y5Var.a == x5.m && !y5Var.b) {
                    z92Var2.W(-748164288);
                    xf2.c(zf2Var, hf2Var, z92Var2, 0);
                    z92Var2.p(false);
                } else {
                    z92Var2.W(-748042272);
                    xf2.b(zf2Var, hf2Var, y5Var, z92Var2, (iIntValue2 << 6) & 896);
                    z92Var2.p(false);
                }
                break;
        }
        return nm6Var;
    }
}
