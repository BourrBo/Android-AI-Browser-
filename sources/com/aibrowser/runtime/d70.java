package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/d70;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/e70;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class d70 extends sq3 {
    public final x30 k;

    public d70(x30 x30Var) {
        this.k = x30Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        e70 e70Var = new e70();
        e70Var.y = this.k;
        return e70Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        ((e70) kq3Var).y = this.k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        d70 d70Var = obj instanceof d70 ? (d70) obj : null;
        return d70Var != null && this.k.equals(d70Var.k);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.k.hashCode() * 31);
    }
}
