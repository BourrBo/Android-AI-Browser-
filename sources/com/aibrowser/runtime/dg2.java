package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/dg2;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/eg2;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class dg2 extends sq3 {
    public final v30 k;

    public dg2(v30 v30Var) {
        this.k = v30Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        eg2 eg2Var = new eg2();
        eg2Var.y = this.k;
        return eg2Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        ((eg2) kq3Var).y = this.k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        dg2 dg2Var = obj instanceof dg2 ? (dg2) obj : null;
        if (dg2Var == null) {
            return false;
        }
        return this.k.equals(dg2Var.k);
    }

    public final int hashCode() {
        return Float.hashCode(this.k.a);
    }
}
