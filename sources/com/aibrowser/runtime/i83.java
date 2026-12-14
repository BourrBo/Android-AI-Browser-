package com.aibrowser.runtime;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class i83 implements z72 {
    public final /* synthetic */ byte k;
    public final j83 l;

    public /* synthetic */ i83(j83 j83Var, byte b) {
        this.k = b;
        this.l = j83Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() throws IllegalAccessException, InvocationTargetException {
        byte b = this.k;
        j83 j83Var = this.l;
        switch (b) {
            case 0:
                return p15.a(hw2.m(hw2.j(j83Var.b.a))).a();
            case 1:
                c62 c62VarE = j83Var.e();
                q15 q15Var = j83Var.b;
                o oVar = j83Var.a;
                if (c62VarE == null) {
                    return xu1.c(vu1.O, q15Var.toString());
                }
                is2 is2Var = (is2) oVar.l;
                y23 y23Var = is2Var.h.n;
                y23Var.getClass();
                String str = os2.a;
                aq0 aq0VarG = os2.g(c62VarE);
                uq3 uq3VarJ = aq0VarG != null ? y23Var.j(aq0VarG.a()) : null;
                if (uq3VarJ == null) {
                    a25 a25Var = new a25(hw2.m(hw2.j(q15Var.a)));
                    fr2 fr2Var = (fr2) is2Var.f.l;
                    if (fr2Var == null) {
                        qp2.m0("resolver");
                        throw null;
                    }
                    uq3VarJ = fr2Var.C(a25Var);
                    if (uq3VarJ == null) {
                        uq3VarJ = yi8.c(is2Var.h, new aq0(c62VarE.b(), c62VarE.a.g()), is2Var.d.c().l);
                    }
                }
                return uq3VarJ.Z();
            default:
                ArrayList<r15> arrayListB = j83Var.b.b();
                ArrayList arrayList = new ArrayList();
                for (r15 r15Var : arrayListB) {
                    cv3 cv3Var = r15Var.a;
                    if (cv3Var == null) {
                        cv3Var = sv2.b;
                    }
                    rz0 rz0VarA = j83Var.a(r15Var);
                    gh4 gh4Var = rz0VarA != null ? new gh4(cv3Var, rz0VarA) : null;
                    if (gh4Var != null) {
                        arrayList.add(gh4Var);
                    }
                }
                return il3.X(arrayList);
        }
    }
}
