package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gt1 extends a53 implements k82 {
    public final /* synthetic */ wf6 l;
    public final /* synthetic */ pt1 m;
    public final /* synthetic */ gw1 n;
    public final /* synthetic */ nq5 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gt1(wf6 wf6Var, pt1 pt1Var, gw1 gw1Var, nq5 nq5Var) {
        super(1);
        this.l = wf6Var;
        this.m = pt1Var;
        this.n = gw1Var;
        this.o = nq5Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        int iOrdinal = ((xs1) obj).ordinal();
        wf6 wf6Var = null;
        gw1 gw1Var = this.n;
        if (iOrdinal == 0) {
            ed5 ed5Var = this.m.a.d;
            if (ed5Var != null) {
                wf6Var = new wf6(ed5Var.b);
            } else {
                ed5 ed5Var2 = gw1Var.a.d;
                if (ed5Var2 != null) {
                    wf6Var = new wf6(ed5Var2.b);
                }
            }
        } else if (iOrdinal == 1) {
            wf6Var = this.l;
        } else {
            if (iOrdinal != 2) {
                bv1.p();
                return null;
            }
            ed5 ed5Var3 = gw1Var.a.d;
            wf6Var = new wf6(ed5Var3 != null ? ed5Var3.b : this.o.h);
        }
        return new wf6(wf6Var != null ? wf6Var.a : wf6.b);
    }
}
