package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class bt1 extends a53 implements k82 {
    public final /* synthetic */ pt1 l;
    public final /* synthetic */ gw1 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bt1(pt1 pt1Var, gw1 gw1Var) {
        super(1);
        this.l = pt1Var;
        this.m = gw1Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        mz1 mz1Var;
        mz1 mz1Var2;
        kg6 kg6Var = (kg6) obj;
        xs1 xs1Var = xs1.k;
        xs1 xs1Var2 = xs1.l;
        if (kg6Var.b(xs1Var, xs1Var2)) {
            dx1 dx1Var = this.l.a.a;
            return (dx1Var == null || (mz1Var2 = dx1Var.b) == null) ? jt1.b : mz1Var2;
        }
        if (!kg6Var.b(xs1Var2, xs1.m)) {
            return jt1.b;
        }
        dx1 dx1Var2 = this.m.a.a;
        return (dx1Var2 == null || (mz1Var = dx1Var2.b) == null) ? jt1.b : mz1Var;
    }
}
