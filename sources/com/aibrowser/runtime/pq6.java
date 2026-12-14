package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/pq6;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/rq6;", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class pq6 extends sq3 {
    public final rg6 k;
    public final ig6 l;
    public final pt1 m;
    public final gw1 n;
    public final nq5 o;

    public pq6(rg6 rg6Var, ig6 ig6Var, pt1 pt1Var, gw1 gw1Var, nq5 nq5Var) {
        this.k = rg6Var;
        this.l = ig6Var;
        this.m = pt1Var;
        this.n = gw1Var;
        this.o = nq5Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        rq6 rq6Var = new rq6();
        rq6Var.y = this.l;
        rq6Var.z = this.m;
        rq6Var.A = this.n;
        rq6Var.B = this.o;
        return rq6Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        rq6 rq6Var = (rq6) kq3Var;
        rq6Var.getClass();
        rq6Var.y = this.l;
        rq6Var.z = this.m;
        rq6Var.A = this.n;
        rq6Var.B = this.o;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pq6) {
            pq6 pq6Var = (pq6) obj;
            return this.k == pq6Var.k && qp2.o(this.l, pq6Var.l) && this.m.equals(pq6Var.m) && qp2.o(this.n, pq6Var.n) && this.o == pq6Var.o;
        }
        return false;
    }

    public final int hashCode() {
        return this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((this.l.hashCode() + (this.k.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "VeilModifierElement(transition=" + this.k + ", veilAnimation=" + this.l + ", enter=" + this.m + ", exit=" + this.n + ", mutableTransformState=" + this.o + ")";
    }
}
