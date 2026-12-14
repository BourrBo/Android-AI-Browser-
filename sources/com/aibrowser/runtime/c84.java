package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/c84;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/d84;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class c84 extends sq3 {
    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        d84 d84Var = new d84();
        d84Var.A = null;
        return d84Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        d84 d84Var = (d84) kq3Var;
        hc1 hc1Var = d84Var.A;
        if (hc1Var != null) {
            d84Var.f1(hc1Var);
        }
        d84Var.A = null;
        d84Var.A = null;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof c84);
    }

    public final int hashCode() {
        return 0;
    }
}
