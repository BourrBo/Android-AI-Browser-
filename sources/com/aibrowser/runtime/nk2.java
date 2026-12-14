package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/nk2;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/ok2;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class nk2 extends sq3 {
    public final gt3 k;
    public final pk2 l;

    public nk2(gt3 gt3Var, pk2 pk2Var) {
        this.k = gt3Var;
        this.l = pk2Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        hc1 hc1VarA = this.l.a(this.k);
        ok2 ok2Var = new ok2();
        ok2Var.A = hc1VarA;
        ok2Var.e1(hc1VarA);
        return ok2Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        ok2 ok2Var = (ok2) kq3Var;
        hc1 hc1VarA = this.l.a(this.k);
        ok2Var.f1(ok2Var.A);
        ok2Var.A = hc1VarA;
        ok2Var.e1(hc1VarA);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nk2)) {
            return false;
        }
        nk2 nk2Var = (nk2) obj;
        return qp2.o(this.k, nk2Var.k) && qp2.o(this.l, nk2Var.l);
    }

    public final int hashCode() {
        return this.l.hashCode() + (this.k.hashCode() * 31);
    }
}
