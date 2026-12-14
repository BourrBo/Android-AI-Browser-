package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/yz0;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/zz0;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class yz0 extends sq3 {
    public final k82 k;

    public yz0(k82 k82Var) {
        this.k = k82Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        zz0 zz0Var = new zz0();
        zz0Var.A = this.k;
        return zz0Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        zz0 zz0Var = (zz0) kq3Var;
        k82 k82Var = zz0Var.A;
        k82 k82Var2 = this.k;
        if (k82Var2 != k82Var) {
            zz0Var.A = k82Var2;
            zz0Var.f1();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yz0) && ((yz0) obj).k == this.k;
    }

    public final int hashCode() {
        return this.k.hashCode();
    }
}
