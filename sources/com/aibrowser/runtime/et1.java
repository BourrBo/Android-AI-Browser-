package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class et1 extends a53 implements k82 {
    public final /* synthetic */ byte l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ et1(Object obj, Object obj2, byte b) {
        super(1);
        this.l = b;
        this.m = obj;
        this.n = obj2;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        mz1 mz1Var;
        mz1 mz1Var2;
        byte b = this.l;
        Object obj2 = this.m;
        Object obj3 = this.n;
        switch (b) {
            case 0:
                kg6 kg6Var = (kg6) obj;
                xs1 xs1Var = xs1.k;
                xs1 xs1Var2 = xs1.l;
                if (kg6Var.b(xs1Var, xs1Var2)) {
                    ed5 ed5Var = ((pt1) obj2).a.d;
                    return (ed5Var == null || (mz1Var2 = ed5Var.c) == null) ? jt1.b : mz1Var2;
                }
                if (!kg6Var.b(xs1Var2, xs1.m)) {
                    return jt1.b;
                }
                ed5 ed5Var2 = ((gw1) obj3).a.d;
                return (ed5Var2 == null || (mz1Var = ed5Var2.c) == null) ? jt1.b : mz1Var;
            default:
                um4 um4Var = (um4) obj2;
                float f = ((bz6) obj3).y;
                ((tm4) obj).e(um4Var);
                um4Var.h0(vn2.c(0L, um4Var.o), f, null);
                return nm6.a;
        }
    }
}
