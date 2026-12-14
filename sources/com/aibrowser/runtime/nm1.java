package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002¨\u0006\u0004"}, d2 = {"Lcom/aibrowser/runtime/nm1;", "T", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/om1;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class nm1<T> extends sq3 {
    public final ac k;
    public final o82 l;

    public nm1(ac acVar, o82 o82Var) {
        this.k = acVar;
        this.l = o82Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        om1 om1Var = new om1();
        om1Var.y = this.k;
        om1Var.z = this.l;
        om1Var.A = c74.k;
        return om1Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        om1 om1Var = (om1) kq3Var;
        om1Var.y = this.k;
        om1Var.z = this.l;
        om1Var.A = c74.k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nm1)) {
            return false;
        }
        nm1 nm1Var = (nm1) obj;
        return qp2.o(this.k, nm1Var.k) && this.l == nm1Var.l;
    }

    public final int hashCode() {
        return c74.k.hashCode() + ((this.l.hashCode() + (this.k.hashCode() * 31)) * 31);
    }
}
