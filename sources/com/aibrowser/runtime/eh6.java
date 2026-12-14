package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/eh6;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/fh6;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class eh6 extends sq3 {
    public final ka3 k;

    public eh6(ka3 ka3Var) {
        this.k = ka3Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        fh6 fh6Var = new fh6();
        fh6Var.y = this.k;
        return fh6Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        ((fh6) kq3Var).y = this.k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof eh6) && qp2.o(this.k, ((eh6) obj).k);
    }

    public final int hashCode() {
        return this.k.hashCode();
    }

    public final String toString() {
        return "TraversablePrefetchStateModifierElement(prefetchState=" + this.k + ")";
    }
}
