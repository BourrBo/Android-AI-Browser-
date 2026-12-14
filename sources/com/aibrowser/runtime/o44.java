package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/o44;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/q44;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class o44 extends sq3 {
    public final k82 k;

    public o44(k82 k82Var) {
        this.k = k82Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        q44 q44Var = new q44();
        q44Var.y = this.k;
        return q44Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        ((q44) kq3Var).y = this.k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o44) {
            return this.k == ((o44) obj).k;
        }
        return false;
    }

    public final int hashCode() {
        return this.k.hashCode();
    }
}
