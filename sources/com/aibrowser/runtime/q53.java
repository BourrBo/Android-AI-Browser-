package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/q53;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/x53;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class q53 extends sq3 {
    public final p82 k;

    public q53(p82 p82Var) {
        this.k = p82Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        x53 x53Var = new x53();
        x53Var.y = this.k;
        return x53Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        ((x53) kq3Var).y = this.k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q53) {
            return this.k == ((q53) obj).k;
        }
        return false;
    }

    public final int hashCode() {
        return this.k.hashCode();
    }
}
