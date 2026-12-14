package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class nx3 extends et2 {
    public final gx3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nx3(gx3 gx3Var) {
        super((byte) 5);
        gx3Var.getClass();
        this.b = gx3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && nx3.class == obj.getClass() && qp2.o(this.b, ((nx3) obj).b);
    }

    @Override // com.aibrowser.runtime.et2
    public final int hashCode() {
        return this.b.hashCode() - 31;
    }

    @Override // com.aibrowser.runtime.et2
    public final String toString() {
        return "InProgress(latestEvent=" + this.b + ", direction=-1)";
    }
}
