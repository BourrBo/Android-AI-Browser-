package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/mp2;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/op2;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class mp2 extends sq3 {
    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        op2 op2Var = new op2();
        op2Var.y = lp2.l;
        op2Var.z = true;
        return op2Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        op2 op2Var = (op2) kq3Var;
        op2Var.y = lp2.l;
        op2Var.z = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mp2 ? (mp2) obj : null) != null;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (lp2.l.hashCode() * 31);
    }
}
