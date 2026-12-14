package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class nl7 {
    public static final mv0 a = new mv0(553867293, false, new gk((byte) 28));

    public static final int a(nn5 nn5Var, nn5[] nn5VarArr) {
        nn5VarArr.getClass();
        int iHashCode = (nn5Var.a().hashCode() * 31) + Arrays.hashCode(nn5VarArr);
        int iE = nn5Var.e();
        int i = 1;
        while (true) {
            int iHashCode2 = 0;
            if (!(iE > 0)) {
                break;
            }
            int i2 = iE - 1;
            int i3 = i * 31;
            String strA = nn5Var.i(nn5Var.e() - iE).a();
            if (strA != null) {
                iHashCode2 = strA.hashCode();
            }
            i = i3 + iHashCode2;
            iE = i2;
        }
        int iE2 = nn5Var.e();
        int iHashCode3 = 1;
        while (true) {
            if (!(iE2 > 0)) {
                return (((iHashCode * 31) + i) * 31) + iHashCode3;
            }
            int i4 = iE2 - 1;
            int i5 = iHashCode3 * 31;
            et2 et2VarH = nn5Var.i(nn5Var.e() - iE2).h();
            iHashCode3 = i5 + (et2VarH != null ? et2VarH.hashCode() : 0);
            iE2 = i4;
        }
    }

    public static final String b(nn5 nn5Var) {
        return is0.L0(et2.R(0, nn5Var.e()), ", ", nn5Var.a() + '(', ")", new rm1(nn5Var, (byte) 22), 24);
    }
}
