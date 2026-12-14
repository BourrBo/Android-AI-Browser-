package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class sd1 implements z72 {
    public final /* synthetic */ byte k;
    public final ud1 l;
    public final fy2 m;

    public /* synthetic */ sd1(ud1 ud1Var, fy2 fy2Var, byte b) {
        this.k = b;
        this.l = ud1Var;
        this.m = fy2Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        switch (this.k) {
            case 0:
                ud1 ud1Var = this.l;
                fy2 fy2Var = this.m;
                cf1 cf1VarV = ud1Var.V();
                h03 h03VarB = fy2Var.b(ud1Var.getName(), ud1Var.getTypeParameters());
                h03 h03Var = h03.c;
                a03 a03Var = h03VarB.b(cf1VarV, j03.k).b;
                if (a03Var != null) {
                    return a03Var;
                }
                jx1.f(ud1Var.getName());
                throw null;
            default:
                ud1 ud1Var2 = this.l;
                fy2 fy2Var2 = this.m;
                List<tj6> typeParameters = ud1Var2.W().getTypeParameters();
                typeParameters.getClass();
                ArrayList<c03> arrayList = new ArrayList(js0.p0(typeParameters, 10));
                for (tj6 tj6Var : typeParameters) {
                    r25 r25VarI = t25.i(ud1Var2);
                    tj6Var.getClass();
                    arrayList.add(new c03(r25VarI, tj6Var));
                }
                h03 h03VarB2 = fy2Var2.b(ud1Var2.getName(), arrayList);
                for (c03 c03Var : arrayList) {
                    List<a03> upperBounds = c03Var.getUpperBounds();
                    ArrayList arrayList2 = new ArrayList(js0.p0(upperBounds, 10));
                    for (a03 a03Var2 : upperBounds) {
                        h03 h03Var2 = h03.c;
                        a03 a03Var3 = h03VarB2.b(a03Var2, j03.k).b;
                        if (a03Var3 == null) {
                            jx1.f(ud1Var2.getName());
                            throw null;
                        }
                        arrayList2.add(a03Var3);
                    }
                    c03Var.p = arrayList2;
                }
                return arrayList;
        }
    }
}
