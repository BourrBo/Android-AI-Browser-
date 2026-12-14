package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/vm2;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/xm2;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class vm2 extends sq3 {
    public final jv6 k;

    public vm2(jv6 jv6Var) {
        this.k = jv6Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new xm2(this.k);
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        xm2 xm2Var = (xm2) kq3Var;
        jv6 jv6Var = xm2Var.A;
        jv6 jv6Var2 = this.k;
        if (qp2.o(jv6Var2, jv6Var)) {
            return;
        }
        xm2Var.A = jv6Var2;
        xm2Var.f1();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vm2) {
            return qp2.o(((vm2) obj).k, this.k);
        }
        return false;
    }

    public final int hashCode() {
        return this.k.hashCode();
    }
}
