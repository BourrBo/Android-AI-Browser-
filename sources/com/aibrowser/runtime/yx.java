package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yx implements ay {
    public final dh4 a;

    public yx(dh4 dh4Var) {
        this.a = dh4Var;
    }

    @Override // com.aibrowser.runtime.ay
    public final dh4 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yx) && qp2.o(this.a, ((yx) obj).a);
    }

    public final int hashCode() {
        dh4 dh4Var = this.a;
        if (dh4Var == null) {
            return 0;
        }
        return dh4Var.hashCode();
    }

    public final String toString() {
        return "Loading(painter=" + this.a + ")";
    }
}
