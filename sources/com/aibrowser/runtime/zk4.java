package com.aibrowser.runtime;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zk4 implements q82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ zk4(Object obj, Object obj2, Object obj3, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
    }

    @Override // com.aibrowser.runtime.q82
    public final Object F(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj5 = this.n;
        Object obj6 = this.m;
        Object obj7 = this.l;
        switch (b) {
            case 0:
                ml4 ml4Var = (ml4) obj7;
                o82 o82Var = (o82) obj6;
                di4 di4Var = (di4) obj5;
                Integer num = (Integer) obj2;
                int iIntValue = num.intValue();
                z92 z92Var = (z92) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((h83) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= z92Var.d(iIntValue) ? 32 : 16;
                }
                if (z92Var.N(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    lr7.b(iIntValue, (Bitmap) ml4Var.d.get(num), di4Var.g(), o82Var, z92Var, (iIntValue2 >> 3) & 14);
                } else {
                    z92Var.Q();
                }
                return nm6Var;
            default:
                tb3 tb3Var = (tb3) obj7;
                mf5 mf5Var = (mf5) obj6;
                k82 k82Var = (k82) obj5;
                int iIntValue3 = ((Integer) obj2).intValue();
                z92 z92Var2 = (z92) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                ((h83) obj).getClass();
                if ((iIntValue4 & 48) == 0) {
                    iIntValue4 |= z92Var2.d(iIntValue3) ? 32 : 16;
                }
                if (!z92Var2.N(iIntValue4 & 1, (iIntValue4 & 145) != 144)) {
                    z92Var2.Q();
                    return nm6Var;
                }
                t7 t7Var = (t7) tb3Var.a(iIntValue3);
                if (t7Var == null) {
                    z92Var2.W(-2070341307);
                    z92Var2.p(false);
                    return nm6Var;
                }
                z92Var2.W(-2070341306);
                int iOrdinal = mf5Var.ordinal();
                if (iOrdinal == 0) {
                    z92Var2.W(2135919307);
                    bt7.J(t7Var, k82Var, z92Var2, 0);
                    z92Var2.p(false);
                } else if (iOrdinal == 1) {
                    z92Var2.W(2135927084);
                    z92Var2.p(false);
                } else if (iOrdinal == 2) {
                    z92Var2.W(2135921836);
                    bt7.i(t7Var, k82Var, z92Var2, 0);
                    z92Var2.p(false);
                } else {
                    if (iOrdinal != 3) {
                        z92Var2.W(2135917678);
                        z92Var2.p(false);
                        bv1.p();
                        return null;
                    }
                    z92Var2.W(2135924461);
                    bt7.I(t7Var, k82Var, z92Var2, 0);
                    z92Var2.p(false);
                }
                z92Var2.p(false);
                return nm6Var;
        }
    }
}
