package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/r70;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/u70;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class r70 extends sq3 {
    public final t70 k;

    public r70(t70 t70Var) {
        this.k = t70Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new u70(this.k);
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        ((u70) kq3Var).e1(this.k);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r70) {
            return qp2.o(this.k, ((r70) obj).k);
        }
        return false;
    }

    public final int hashCode() {
        return this.k.hashCode();
    }
}
