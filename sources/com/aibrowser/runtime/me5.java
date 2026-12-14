package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/me5;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/oe5;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class me5 extends sq3 {
    public final bf5 k;
    public final c74 l;
    public final boolean m;
    public final la1 n;
    public final gt3 o;
    public final a80 p;
    public final boolean q;
    public final mf r;

    public me5(mf mfVar, a80 a80Var, la1 la1Var, gt3 gt3Var, c74 c74Var, bf5 bf5Var, boolean z, boolean z2) {
        this.k = bf5Var;
        this.l = c74Var;
        this.m = z;
        this.n = la1Var;
        this.o = gt3Var;
        this.p = a80Var;
        this.q = z2;
        this.r = mfVar;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        oe5 oe5Var = new oe5();
        oe5Var.A = this.k;
        oe5Var.B = this.l;
        oe5Var.C = this.m;
        oe5Var.D = this.n;
        oe5Var.E = this.o;
        oe5Var.F = this.p;
        oe5Var.G = this.q;
        oe5Var.H = this.r;
        return oe5Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        gt3 gt3Var = this.o;
        ((oe5) kq3Var).j1(this.r, this.p, this.n, gt3Var, this.l, this.k, this.q, this.m);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || me5.class != obj.getClass()) {
            return false;
        }
        me5 me5Var = (me5) obj;
        return this.k.equals(me5Var.k) && this.l == me5Var.l && this.m == me5Var.m && qp2.o(this.n, me5Var.n) && qp2.o(this.o, me5Var.o) && qp2.o(this.p, me5Var.p) && this.q == me5Var.q && qp2.o(this.r, me5Var.r);
    }

    public final int hashCode() {
        int iF = gt2.f(gt2.f((this.l.hashCode() + (this.k.hashCode() * 31)) * 31, 31, this.m), 31, false);
        la1 la1Var = this.n;
        int iHashCode = (iF + (la1Var != null ? la1Var.hashCode() : 0)) * 31;
        gt3 gt3Var = this.o;
        int iHashCode2 = (iHashCode + (gt3Var != null ? gt3Var.hashCode() : 0)) * 31;
        a80 a80Var = this.p;
        int iF2 = gt2.f((iHashCode2 + (a80Var != null ? a80Var.hashCode() : 0)) * 31, 31, this.q);
        mf mfVar = this.r;
        return iF2 + (mfVar != null ? mfVar.hashCode() : 0);
    }
}
