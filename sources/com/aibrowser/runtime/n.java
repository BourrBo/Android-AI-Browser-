package com.aibrowser.runtime;

import java.util.HashSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class n implements o82 {
    public static final n l = new n(0);
    public static final n m = new n(1);
    public static final n n = new n(2);
    public static final n o = new n(3);
    public static final n p = new n(4);
    public static final n q = new n(5);
    public static final n r = new n(6);
    public static final n s = new n(7);
    public static final n t = new n(8);
    public static final n u = new n(9);
    public static final n v = new n(10);
    public static final n w = new n(11);
    public static final n x = new n(12);
    public final /* synthetic */ byte k;

    public /* synthetic */ n(byte b) {
        this.k = b;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                xn xnVar = (xn) obj;
                wm3 wm3Var = (wm3) obj2;
                xnVar.getClass();
                wm3Var.getClass();
                return xnVar.c.get(wm3Var);
            case 1:
                xn xnVar2 = (xn) obj;
                wm3 wm3Var2 = (wm3) obj2;
                xnVar2.getClass();
                wm3Var2.getClass();
                return xnVar2.b.get(wm3Var2);
            case 2:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                }
                return nm6Var;
            case 3:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                }
                return nm6Var;
            case 4:
                z92 z92Var3 = (z92) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                if (!z92Var3.N(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    z92Var3.Q();
                }
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                z92 z92Var4 = (z92) obj;
                int iIntValue4 = ((Number) obj2).intValue();
                if (!z92Var4.N(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    z92Var4.Q();
                }
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                z92 z92Var5 = (z92) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                if (z92Var5.N(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    q60.a.a(null, 0.0f, 0.0f, null, 0L, z92Var5, 196608);
                } else {
                    z92Var5.Q();
                }
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                z92 z92Var6 = (z92) obj;
                int iIntValue6 = ((Number) obj2).intValue();
                if (z92Var6.N(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    q60.a.a(null, 0.0f, 0.0f, null, 0L, z92Var6, 196608);
                } else {
                    z92Var6.Q();
                }
                return nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                z92 z92Var7 = (z92) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                if (!z92Var7.N(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    z92Var7.Q();
                }
                return nm6Var;
            case lo8.a /* 9 */:
                return Boolean.FALSE;
            case lo8.b /* 10 */:
                pm3 pm3Var = (pm3) obj;
                gw4 gw4Var = (gw4) obj2;
                HashSet hashSet = oy2.n;
                pm3Var.getClass();
                gw4Var.getClass();
                return pm3Var.g(gw4Var, true);
            case 11:
                pm3 pm3Var2 = (pm3) obj;
                gw4 gw4Var2 = (gw4) obj2;
                int i = pz2.n;
                pm3Var2.getClass();
                gw4Var2.getClass();
                return pm3Var2.g(gw4Var2, true);
            default:
                z92 z92Var8 = (z92) obj;
                ((Number) obj2).intValue();
                z92Var8.W(-511854661);
                q60 q60Var = q60.a;
                WeakHashMap weakHashMap = qw6.w;
                be3 be3Var = new be3(hq2.n(z92Var8).l, 48);
                z92Var8.p(false);
                return be3Var;
        }
    }
}
