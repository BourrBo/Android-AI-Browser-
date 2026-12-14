package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rf3 {
    public static int a(jp2 jp2Var, ArrayList arrayList, int i, o82 o82Var) {
        int iIntValue;
        int iIntValue2;
        int i2;
        List list = (List) arrayList.get(0);
        List list2 = (List) arrayList.get(1);
        List list3 = (List) arrayList.get(2);
        List list4 = (List) arrayList.get(3);
        List list5 = (List) arrayList.get(4);
        int iM = hq2.M(i, jp2Var.B0(32.0f));
        vl3 vl3Var = (vl3) is0.F0(list4);
        if (vl3Var != null) {
            iIntValue = ((Number) o82Var.invoke(vl3Var, Integer.valueOf(iM))).intValue();
            iM = hq2.M(iM, vl3Var.w(Integer.MAX_VALUE));
        } else {
            iIntValue = 0;
        }
        vl3 vl3Var2 = (vl3) is0.F0(list5);
        if (vl3Var2 != null) {
            iIntValue2 = ((Number) o82Var.invoke(vl3Var2, Integer.valueOf(iM))).intValue();
            iM = hq2.M(iM, vl3Var2.w(Integer.MAX_VALUE));
        } else {
            iIntValue2 = 0;
        }
        Object obj = (vl3) is0.F0(list2);
        int iIntValue3 = obj != null ? ((Number) o82Var.invoke(obj, Integer.valueOf(iM))).intValue() : 0;
        Object obj2 = (vl3) is0.F0(list);
        int iIntValue4 = obj2 != null ? ((Number) o82Var.invoke(obj2, Integer.valueOf(iM))).intValue() : 0;
        Object obj3 = (vl3) is0.F0(list3);
        int iIntValue5 = obj3 != null ? ((Number) o82Var.invoke(obj3, Integer.valueOf(iM))).intValue() : 0;
        boolean z = iIntValue5 > jp2Var.w0(vp2.l(30));
        boolean z2 = iIntValue3 > 0;
        boolean z3 = iIntValue5 > 0;
        if ((z2 && z3) || z) {
            i2 = 3;
        } else {
            i2 = (z2 || z3) ? 2 : 1;
        }
        return vp8.d(jp2Var, iIntValue, iIntValue2, iIntValue4, iIntValue3, iIntValue5, i2, jp2Var.B0((i2 == 3 ? 12.0f : 8.0f) * 2.0f), uz0.b(0, 0, 0, 0, 15));
    }

    public static int b(jp2 jp2Var, ArrayList arrayList, int i, o82 o82Var) {
        List list = (List) arrayList.get(0);
        List list2 = (List) arrayList.get(1);
        List list3 = (List) arrayList.get(2);
        List list4 = (List) arrayList.get(3);
        List list5 = (List) arrayList.get(4);
        vl3 vl3Var = (vl3) is0.F0(list4);
        int iIntValue = vl3Var != null ? ((Number) o82Var.invoke(vl3Var, Integer.valueOf(i))).intValue() : 0;
        vl3 vl3Var2 = (vl3) is0.F0(list5);
        int iIntValue2 = vl3Var2 != null ? ((Number) o82Var.invoke(vl3Var2, Integer.valueOf(i))).intValue() : 0;
        vl3 vl3Var3 = (vl3) is0.F0(list);
        int iIntValue3 = vl3Var3 != null ? ((Number) o82Var.invoke(vl3Var3, Integer.valueOf(i))).intValue() : 0;
        vl3 vl3Var4 = (vl3) is0.F0(list2);
        int iIntValue4 = vl3Var4 != null ? ((Number) o82Var.invoke(vl3Var4, Integer.valueOf(i))).intValue() : 0;
        vl3 vl3Var5 = (vl3) is0.F0(list3);
        int iIntValue5 = vl3Var5 != null ? ((Number) o82Var.invoke(vl3Var5, Integer.valueOf(i))).intValue() : 0;
        int iB0 = jp2Var.B0(32.0f);
        long jB = uz0.b(0, 0, 0, 0, 15);
        if (tz0.d(jB)) {
            return tz0.h(jB);
        }
        return iB0 + iIntValue + Math.max(iIntValue3, Math.max(iIntValue4, iIntValue5)) + iIntValue2;
    }
}
