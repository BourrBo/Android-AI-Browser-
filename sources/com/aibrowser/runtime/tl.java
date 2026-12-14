package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00030\u0002¨\u0006\u0004"}, d2 = {"Lcom/aibrowser/runtime/tl;", o94.l, "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/wl;", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class tl<S> extends sq3 {
    public final ig6 k;
    public final ku3 l;
    public final xl m;

    public tl(ig6 ig6Var, ku3 ku3Var, xl xlVar) {
        this.k = ig6Var;
        this.l = ku3Var;
        this.m = xlVar;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new wl(this.k, this.l, this.m);
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        wl wlVar = (wl) kq3Var;
        wlVar.y = this.k;
        wlVar.z = this.l;
        wlVar.A = this.m;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof tl)) {
            return false;
        }
        tl tlVar = (tl) obj;
        return qp2.o(tlVar.k, this.k) && tlVar.l.equals(this.l);
    }

    public final int hashCode() {
        int iHashCode = this.m.hashCode() * 31;
        ig6 ig6Var = this.k;
        return this.l.hashCode() + ((iHashCode + (ig6Var != null ? ig6Var.hashCode() : 0)) * 31);
    }
}
