package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/h50;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/j50;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class h50 extends sq3 {
    public final k82 k;

    public h50(k82 k82Var) {
        this.k = k82Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new j50(this.k);
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        qz3 qz3Var;
        j50 j50Var = (j50) kq3Var;
        k82 k82Var = this.k;
        j50Var.y = k82Var;
        if (j50Var.k.x && (qz3Var = t60.O(j50Var, 2).F) != null) {
            qz3Var.y1(k82Var, true);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h50) {
            return this.k == ((h50) obj).k;
        }
        return false;
    }

    public final int hashCode() {
        return this.k.hashCode();
    }
}
