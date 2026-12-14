package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/zo0;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/yo0;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class zo0 extends sq3 {
    public final t4 k;

    public zo0(t4 t4Var) {
        this.k = t4Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        yo0 yo0Var = new yo0();
        yo0Var.y = this.k;
        return yo0Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        yo0 yo0Var = (yo0) kq3Var;
        yo0Var.y = this.k;
        hw2.q(yo0Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zo0) {
            return this.k == ((zo0) obj).k;
        }
        return false;
    }

    public final int hashCode() {
        return this.k.hashCode();
    }
}
