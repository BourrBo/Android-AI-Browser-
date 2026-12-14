package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xp0 {
    public final aq0 a;
    public final rp0 b;

    public xp0(aq0 aq0Var, rp0 rp0Var) {
        aq0Var.getClass();
        this.a = aq0Var;
        this.b = rp0Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xp0) {
            return qp2.o(this.a, ((xp0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
