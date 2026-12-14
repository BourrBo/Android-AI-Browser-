package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ct1 extends a53 implements k82 {
    public final /* synthetic */ pt1 l;
    public final /* synthetic */ gw1 m;
    public final /* synthetic */ nq5 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ct1(pt1 pt1Var, gw1 gw1Var, nq5 nq5Var) {
        super(1);
        this.l = pt1Var;
        this.m = gw1Var;
        this.n = nq5Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        int iOrdinal = ((xs1) obj).ordinal();
        float f = 1.0f;
        if (iOrdinal == 0) {
            dx1 dx1Var = this.l.a.a;
            if (dx1Var != null) {
                f = dx1Var.a;
            }
        } else if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                lw.q();
                return null;
            }
            dx1 dx1Var2 = this.m.a.a;
            f = dx1Var2 != null ? dx1Var2.a : this.n.f();
        }
        return Float.valueOf(f);
    }
}
