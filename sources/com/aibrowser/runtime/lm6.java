package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/lm6;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/mm6;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class lm6 extends sq3 {
    public final oz1 k;

    public lm6(oz1 oz1Var) {
        this.k = oz1Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        mm6 mm6Var = new mm6();
        mm6Var.A = this.k;
        return mm6Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        mm6 mm6Var = (mm6) kq3Var;
        oz1 oz1Var = mm6Var.A;
        oz1 oz1Var2 = this.k;
        if (oz1Var2.equals(oz1Var)) {
            return;
        }
        mm6Var.A = oz1Var2;
        mm6Var.f1();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof lm6) {
            return ((lm6) obj).k.equals(this.k);
        }
        return false;
    }

    public final int hashCode() {
        return this.k.hashCode();
    }
}
