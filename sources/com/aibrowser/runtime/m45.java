package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class m45 implements ld3 {
    public final /* synthetic */ bd3 k;
    public final /* synthetic */ m15 l;
    public final /* synthetic */ d31 m;
    public final /* synthetic */ bd3 n;
    public final /* synthetic */ jl0 o;
    public final /* synthetic */ bv3 p;
    public final /* synthetic */ o82 q;

    public m45(bd3 bd3Var, m15 m15Var, d31 d31Var, bd3 bd3Var2, jl0 jl0Var, bv3 bv3Var, o82 o82Var) {
        this.k = bd3Var;
        this.l = m15Var;
        this.m = d31Var;
        this.n = bd3Var2;
        this.o = jl0Var;
        this.p = bv3Var;
        this.q = o82Var;
    }

    @Override // com.aibrowser.runtime.ld3
    public final void b(od3 od3Var, bd3 bd3Var) throws ni1 {
        bd3 bd3Var2 = this.k;
        m15 m15Var = this.l;
        if (bd3Var == bd3Var2) {
            m15Var.k = qp2.U(this.m, null, null, new p22(this.p, this.q, (g11) null), 3);
            return;
        }
        if (bd3Var == this.n) {
            bt2 bt2Var = (bt2) m15Var.k;
            if (bt2Var != null) {
                bt2Var.a(null);
            }
            m15Var.k = null;
        }
        if (bd3Var == bd3.ON_DESTROY) {
            this.o.resumeWith(nm6.a);
        }
    }
}
