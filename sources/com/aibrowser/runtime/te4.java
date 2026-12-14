package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/te4;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/ve4;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class te4 extends sq3 {
    public final se4 k;

    public te4(se4 se4Var) {
        this.k = se4Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        ve4 ve4Var = new ve4();
        ve4Var.y = this.k;
        return ve4Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        ((ve4) kq3Var).y = this.k;
    }

    public final boolean equals(Object obj) {
        te4 te4Var = obj instanceof te4 ? (te4) obj : null;
        if (te4Var == null) {
            return false;
        }
        return qp2.o(this.k, te4Var.k);
    }

    public final int hashCode() {
        return this.k.hashCode();
    }
}
