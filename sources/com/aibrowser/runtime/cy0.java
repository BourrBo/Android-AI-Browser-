package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class cy0 implements pp6 {
    public final k82 a;

    public cy0(k82 k82Var) {
        this.a = k82Var;
    }

    @Override // com.aibrowser.runtime.pp6
    public final Object a(zl4 zl4Var) {
        return this.a.A(zl4Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cy0) && qp2.o(this.a, ((cy0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + this.a + ")";
    }
}
