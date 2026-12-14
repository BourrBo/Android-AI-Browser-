package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/z32;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/b42;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class z32 extends sq3 {
    public final gt3 k;

    public z32(gt3 gt3Var) {
        this.k = gt3Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new b42(this.k, (x76) null, 6);
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        ((b42) kq3Var).j1(this.k);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof z32) {
            return qp2.o(this.k, ((z32) obj).k);
        }
        return false;
    }

    public final int hashCode() {
        gt3 gt3Var = this.k;
        if (gt3Var != null) {
            return gt3Var.hashCode();
        }
        return 0;
    }
}
