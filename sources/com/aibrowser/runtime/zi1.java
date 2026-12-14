package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/zi1;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/aj1;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class zi1 extends sq3 {
    public final v93 k;

    public zi1(v93 v93Var) {
        this.k = v93Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        aj1 aj1Var = new aj1();
        aj1Var.y = this.k;
        return aj1Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        aj1 aj1Var = (aj1) kq3Var;
        v93 v93Var = aj1Var.y;
        v93 v93Var2 = this.k;
        if (qp2.o(v93Var, v93Var2) || !aj1Var.k.x) {
            return;
        }
        v93 v93Var3 = aj1Var.y;
        v93Var3.d();
        v93Var3.b = null;
        v93Var2.getClass();
        aj1Var.y = v93Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zi1) && qp2.o(this.k, ((zi1) obj).k);
    }

    public final int hashCode() {
        return this.k.hashCode();
    }

    public final String toString() {
        return "DisplayingDisappearingItemsElement(animator=" + this.k + ")";
    }
}
