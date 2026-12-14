package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/cf5;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/he5;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class cf5 extends sq3 {
    public final le5 k;
    public final boolean l;

    public cf5(le5 le5Var, boolean z) {
        this.k = le5Var;
        this.l = z;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        he5 he5Var = new he5();
        he5Var.y = this.k;
        he5Var.z = this.l;
        return he5Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        he5 he5Var = (he5) kq3Var;
        he5Var.y = this.k;
        he5Var.z = this.l;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cf5)) {
            return false;
        }
        cf5 cf5Var = (cf5) obj;
        return qp2.o(this.k, cf5Var.k) && this.l == cf5Var.l;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.l) + gt2.f(this.k.hashCode() * 31, 31, false);
    }
}
