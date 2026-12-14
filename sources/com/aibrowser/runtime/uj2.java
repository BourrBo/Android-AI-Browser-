package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uj2 implements n05 {
    public final uq3 k;

    public uj2(uq3 uq3Var) {
        this.k = uq3Var;
    }

    public final boolean equals(Object obj) {
        uj2 uj2Var = obj instanceof uj2 ? (uj2) obj : null;
        return this.k.equals(uj2Var != null ? uj2Var.k : null);
    }

    @Override // com.aibrowser.runtime.n05, com.aibrowser.runtime.mp6
    public final s43 getType() {
        zr5 zr5VarZ = this.k.Z();
        zr5VarZ.getClass();
        return zr5VarZ;
    }

    public final int hashCode() {
        return this.k.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Class{");
        zr5 zr5VarZ = this.k.Z();
        zr5VarZ.getClass();
        sb.append(zr5VarZ);
        sb.append('}');
        return sb.toString();
    }
}
