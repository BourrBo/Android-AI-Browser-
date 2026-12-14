package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/ki4;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/ji4;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ki4 extends sq3 {
    public final p6 k;

    public ki4(p6 p6Var) {
        this.k = p6Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        ji4 ji4Var = new ji4();
        ji4Var.y = this.k;
        return ji4Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        ji4 ji4Var = (ji4) kq3Var;
        ji4Var.y = this.k;
        hw2.q(ji4Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ki4) {
            return this.k == ((ki4) obj).k;
        }
        return false;
    }

    public final int hashCode() {
        return this.k.hashCode();
    }
}
