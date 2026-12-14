package com.aibrowser.runtime;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class cp3 extends kq3 implements ux0, z53 {
    public LinkedHashMap y;

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        float f = ((vk1) t60.s(this, po2.c)).k;
        if (f < 0.0f) {
            f = 0.0f;
        }
        um4 um4VarF = vl3Var.F(j);
        boolean z = this.x && !Float.isNaN(f) && vk1.a(f, 0.0f) > 0;
        int iB0 = !Float.isNaN(f) ? cm3Var.B0(f) : 0;
        int iMax = um4VarF.k;
        if (z) {
            iMax = Math.max(iMax, iB0);
        }
        int iMax2 = um4VarF.l;
        if (z) {
            iMax2 = Math.max(iMax2, iB0);
        }
        if (z) {
            LinkedHashMap linkedHashMap = this.y;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
                this.y = linkedHashMap;
            }
            hr6 hr6Var = po2.b;
            int iRound = Math.round((iB0 - um4VarF.k) / 2.0f);
            if (iRound < 0) {
                iRound = 0;
            }
            linkedHashMap.put(hr6Var, Integer.valueOf(iRound));
            fg2 fg2Var = po2.a;
            int iRound2 = Math.round((iB0 - um4VarF.l) / 2.0f);
            linkedHashMap.put(fg2Var, Integer.valueOf(iRound2 >= 0 ? iRound2 : 0));
        }
        Map map = this.y;
        if (map == null) {
            map = mq1.k;
        }
        return cm3Var.Z(iMax, iMax2, map, new bp3(iMax, um4VarF, iMax2));
    }
}
