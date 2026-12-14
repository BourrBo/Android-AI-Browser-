package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ei5 implements q82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ List l;
    public final /* synthetic */ lf5 m;

    public /* synthetic */ ei5(List list, lf5 lf5Var, byte b) {
        this.k = b;
        this.l = list;
        this.m = lf5Var;
    }

    @Override // com.aibrowser.runtime.q82
    public final Object F(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        lf5 lf5Var = this.m;
        List list = this.l;
        switch (b) {
            case 0:
                h83 h83Var = (h83) obj;
                int iIntValue = ((Number) obj2).intValue();
                z92 z92Var = (z92) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                int i = (iIntValue2 & 6) == 0 ? iIntValue2 | (z92Var.f(h83Var) ? 4 : 2) : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i |= z92Var.d(iIntValue) ? 32 : 16;
                }
                if (!z92Var.N(i & 1, (i & 147) != 146)) {
                    z92Var.Q();
                } else {
                    c54 c54Var = (c54) list.get(iIntValue);
                    z92Var.W(-955363936);
                    bt7.j(c54Var, lf5Var.i, z92Var, 0);
                    z92Var.p(false);
                }
                break;
            default:
                h83 h83Var2 = (h83) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                z92 z92Var2 = (z92) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i2 = (iIntValue4 & 6) == 0 ? iIntValue4 | (z92Var2.f(h83Var2) ? 4 : 2) : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i2 |= z92Var2.d(iIntValue3) ? 32 : 16;
                }
                if (!z92Var2.N(i2 & 1, (i2 & 147) != 146)) {
                    z92Var2.Q();
                } else {
                    zb5 zb5Var = (zb5) list.get(iIntValue3);
                    z92Var2.W(-1854475565);
                    bt7.s(zb5Var, lf5Var.s, lf5Var.t, z92Var2, 0);
                    z92Var2.p(false);
                }
                break;
        }
        return nm6Var;
    }
}
