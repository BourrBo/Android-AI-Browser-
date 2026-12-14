package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class yk7 {
    public static final mv0 a = new mv0(-1739318618, false, new qv0((byte) 5));

    public static final qi4 a(Integer num, Integer num2, Integer num3, sx sxVar, String str, boolean z) {
        int iIntValue;
        lq1 lq1Var;
        int iIntValue2 = num.intValue() + (z ? 1 : 0);
        if (num2 != null) {
            iIntValue = num2.intValue();
            if (z) {
                iIntValue++;
            }
        } else {
            iIntValue = Integer.MAX_VALUE;
        }
        int iIntValue3 = num3 != null ? num3.intValue() : 0;
        int iMin = Math.min(iIntValue, iIntValue3);
        if (iIntValue2 >= iMin) {
            return b(z, sxVar, str, iIntValue2, iIntValue);
        }
        qi4 qi4VarB = b(z, sxVar, str, iIntValue2, iIntValue2);
        while (true) {
            lq1Var = lq1.k;
            if (iIntValue2 >= iMin) {
                break;
            }
            iIntValue2++;
            qi4VarB = new qi4(lq1Var, qp2.W(b(z, sxVar, str, iIntValue2, iIntValue2), xk7.a(qp2.W(new qi4(qp2.V(new ym4(" ")), lq1Var), qi4VarB))));
        }
        if (iIntValue3 > iIntValue) {
            return xk7.a(qp2.W(new qi4(qp2.V(new ym4(q06.Y(iIntValue3 - iIntValue, " "))), lq1Var), qi4VarB));
        }
        return iIntValue3 == iIntValue ? qi4VarB : new qi4(lq1Var, qp2.W(b(z, sxVar, str, iIntValue3 + 1, iIntValue), qi4VarB));
    }

    public static final qi4 b(boolean z, sx sxVar, String str, int i, int i2) {
        if (i2 < (z ? 1 : 0) + 1) {
            lw.r("Check failed.");
            return null;
        }
        df3 df3VarF = qp2.F();
        if (z) {
            df3VarF.add(new ym4("-"));
        }
        df3VarF.add(new n14(qp2.V(new in6(Integer.valueOf(i - (z ? 1 : 0)), Integer.valueOf(i2 - (z ? 1 : 0)), sxVar, str, z))));
        return new qi4(qp2.t(df3VarF), lq1.k);
    }
}
