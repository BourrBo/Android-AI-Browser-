package com.aibrowser.runtime;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class cj6 implements k82 {
    public final /* synthetic */ byte k;
    public final zz l;

    public /* synthetic */ cj6(zz zzVar, byte b) {
        this.k = b;
        this.l = zzVar;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        zz zzVar = this.l;
        switch (b) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                xf1 xf1Var = (xf1) zzVar.l;
                aq0 aq0VarA = or8.a(xf1Var.b, iIntValue);
                boolean z = aq0VarA.c;
                wf1 wf1Var = xf1Var.a;
                if (!z) {
                    return yi8.b(wf1Var.b, aq0VarA);
                }
                yp0 yp0Var = wf1Var.t;
                Set set = yp0.c;
                return yp0Var.a(aq0VarA, null);
            case 1:
                int iIntValue2 = ((Number) obj).intValue();
                xf1 xf1Var2 = (xf1) zzVar.l;
                aq0 aq0VarA2 = or8.a(xf1Var2.b, iIntValue2);
                if (aq0VarA2.c) {
                    return null;
                }
                xq3 xq3Var = xf1Var2.a.b;
                xq3Var.getClass();
                pq0 pq0VarB = yi8.b(xq3Var, aq0VarA2);
                if (pq0VarB instanceof vg1) {
                    return (vg1) pq0VarB;
                }
                return null;
            default:
                rw4 rw4Var = (rw4) obj;
                rw4Var.getClass();
                return hm7.f(rw4Var, ((xf1) zzVar.l).d);
        }
    }
}
