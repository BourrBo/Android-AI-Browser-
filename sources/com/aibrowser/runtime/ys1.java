package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/ys1;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/ot1;", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ys1 extends sq3 {
    public final rg6 k;
    public final ig6 l;
    public final ig6 m;
    public final ig6 n;
    public final pt1 o;
    public final gw1 p;
    public final nq5 q;
    public final z72 r;
    public final tc2 s;

    public ys1(rg6 rg6Var, ig6 ig6Var, ig6 ig6Var2, ig6 ig6Var3, pt1 pt1Var, gw1 gw1Var, nq5 nq5Var, z72 z72Var, tc2 tc2Var) {
        this.k = rg6Var;
        this.l = ig6Var;
        this.m = ig6Var2;
        this.n = ig6Var3;
        this.o = pt1Var;
        this.p = gw1Var;
        this.q = nq5Var;
        this.r = z72Var;
        this.s = tc2Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new ot1(this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s);
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        ot1 ot1Var = (ot1) kq3Var;
        ot1Var.y = this.k;
        ot1Var.z = this.l;
        ot1Var.A = this.m;
        ot1Var.B = this.n;
        ot1Var.C = this.o;
        ot1Var.D = this.p;
        ot1Var.E = this.q;
        ot1Var.F = this.r;
        ot1Var.G = this.s;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ys1)) {
            return false;
        }
        ys1 ys1Var = (ys1) obj;
        return ys1Var.k == this.k && qp2.o(ys1Var.l, this.l) && qp2.o(ys1Var.m, this.m) && qp2.o(ys1Var.n, this.n) && ys1Var.o.equals(this.o) && qp2.o(ys1Var.p, this.p) && ys1Var.q == this.q && ys1Var.r == this.r && qp2.o(ys1Var.s, this.s);
    }

    public final int hashCode() {
        int iHashCode = this.k.hashCode() * 31;
        ig6 ig6Var = this.l;
        int iHashCode2 = (iHashCode + (ig6Var != null ? ig6Var.hashCode() : 0)) * 31;
        ig6 ig6Var2 = this.m;
        int iHashCode3 = (iHashCode2 + (ig6Var2 != null ? ig6Var2.hashCode() : 0)) * 31;
        ig6 ig6Var3 = this.n;
        return this.q.hashCode() + (this.s.hashCode() * 31) + l8.d(this.r, (this.p.hashCode() + ((this.o.hashCode() + ((iHashCode3 + (ig6Var3 != null ? ig6Var3.hashCode() : 0)) * 31)) * 31)) * 31, 31);
    }
}
