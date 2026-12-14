package com.aibrowser.runtime;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class f86 implements k82 {
    public final /* synthetic */ byte k;
    public final Object l;

    public /* synthetic */ f86(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        zj6 zj6VarH;
        byte b = this.k;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                float[] fArr = ((tl3) obj).a;
                o53 o53Var = (o53) obj2;
                if (o53Var.s()) {
                    fo2.n(o53Var).Q(o53Var, fArr);
                }
                return nm6.a;
            case 1:
                d14 d14Var = (d14) obj2;
                yj6 yj6Var = (yj6) obj;
                tj6 tj6Var = yj6Var.a;
                qs2 qs2Var = yj6Var.b;
                Set set = qs2Var.e;
                if (set != null && set.contains(tj6Var.s0())) {
                    return d14Var.K0(qs2Var);
                }
                zr5 zr5VarZ = tj6Var.Z();
                zr5VarZ.getClass();
                LinkedHashSet<tj6> linkedHashSet = new LinkedHashSet();
                u98.d(zr5VarZ, zr5VarZ, linkedHashSet, set);
                int iT = il3.T(js0.p0(linkedHashSet, 10));
                if (iT < 16) {
                    iT = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iT);
                for (tj6 tj6Var2 : linkedHashSet) {
                    if (set == null || !set.contains(tj6Var2)) {
                        Set set2 = qs2Var.e;
                        zj6VarH = sr8.h(tj6Var2, qs2Var, d14Var, d14Var.L0(tj6Var2, qs2.a(qs2Var, null, false, set2 != null ? ko5.D(set2, tj6Var) : hw2.w(tj6Var), null, 47)));
                    } else {
                        zj6VarH = lk6.k(tj6Var2, qs2Var);
                    }
                    linkedHashMap.put(tj6Var2.m(), zj6VarH);
                }
                gk6 gk6Var = new gk6(new ky5(linkedHashMap, (byte) 1));
                List upperBounds = tj6Var.getUpperBounds();
                upperBounds.getClass();
                do5 do5VarA1 = d14Var.a1(gk6Var, upperBounds, qs2Var);
                if (do5VarA1.k.isEmpty()) {
                    return d14Var.K0(qs2Var);
                }
                if (do5VarA1.k.s == 1) {
                    return (s43) is0.Y0(do5VarA1);
                }
                lw.n("Should only be one computed upper bound if no need to intersect all bounds");
                return null;
            default:
                s43 s43Var = (s43) obj2;
                ((xq3) obj).getClass();
                return s43Var;
        }
    }
}
