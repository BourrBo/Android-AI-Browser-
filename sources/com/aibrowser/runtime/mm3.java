package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class mm3 implements z72 {
    public final /* synthetic */ byte k;
    public final Object l;
    public final Object m;
    public final int n;

    public /* synthetic */ mm3(byte b, int i, Object obj, Object obj2) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = i;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        List listJ1;
        byte b = this.k;
        lq1 lq1Var = lq1.k;
        int i = this.n;
        Object obj = this.m;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                pm3 pm3Var = (pm3) obj2;
                d1 d1Var = (d1) obj;
                xf1 xf1Var = pm3Var.a;
                ix4 ix4VarA = pm3Var.a(xf1Var.c);
                listJ1 = ix4VarA != null ? is0.j1(xf1Var.a.e.s(ix4VarA, d1Var, i)) : null;
                return listJ1 == null ? lq1Var : listJ1;
            case 1:
                pm3 pm3Var2 = (pm3) obj2;
                d1 d1Var2 = (d1) obj;
                xf1 xf1Var2 = pm3Var2.a;
                ix4 ix4VarA2 = pm3Var2.a(xf1Var2.c);
                listJ1 = ix4VarA2 != null ? xf1Var2.a.e.b(ix4VarA2, d1Var2, i) : null;
                return listJ1 == null ? lq1Var : listJ1;
            default:
                qr5 qr5Var = (qr5) obj2;
                c2 c2Var = (c2) ((ArrayList) obj).get(i);
                boolean z = c2Var.c == null;
                on onVar = (on) qr5Var.e;
                boolean z2 = onVar == on.TYPE_PARAMETER_BOUNDS;
                if (!z && !z2) {
                    onVar = on.TYPE_USE;
                }
                vs2 vs2Var = c2Var.b;
                if (vs2Var != null) {
                    return (cr2) vs2Var.a.get(onVar);
                }
                return null;
        }
    }
}
