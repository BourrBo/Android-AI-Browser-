package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class k04 implements k82 {
    public final /* synthetic */ byte k;
    public final o l;

    public /* synthetic */ k04(o oVar, byte b) {
        this.k = b;
        this.l = oVar;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        o oVar = this.l;
        switch (b) {
            case 0:
                c62 c62Var = (c62) obj;
                c62Var.getClass();
                return new oq1((xq3) oVar.m, c62Var, (byte) 0);
            default:
                l04 l04Var = (l04) obj;
                l04Var.getClass();
                aq0 aq0Var = l04Var.a;
                List list = l04Var.b;
                if (aq0Var.c) {
                    b35.g("Unresolved local class: ", aq0Var);
                    return null;
                }
                aq0 aq0VarE = aq0Var.e();
                fq0 fq0VarW = aq0VarE != null ? oVar.w(aq0VarE, is0.A0(1, list)) : (fq0) ((xh3) oVar.n).A(aq0Var.a);
                boolean zG = aq0Var.g();
                ci3 ci3Var = (ci3) oVar.l;
                cv3 cv3VarF = aq0Var.f();
                Integer num = (Integer) is0.F0(list);
                return new m04(ci3Var, fq0VarW, cv3VarF, zG, num != null ? num.intValue() : 0);
        }
    }
}
