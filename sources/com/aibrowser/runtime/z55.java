package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z55 extends y55 implements y82 {
    public final byte k;

    /* JADX WARN: Multi-variable type inference failed */
    public z55(int i, g11 g11Var) {
        super(g11Var);
        this.k = i;
    }

    @Override // com.aibrowser.runtime.y82
    public final int getArity() {
        return this.k;
    }

    @Override // com.aibrowser.runtime.s10
    public final String toString() {
        return getCompletion() == null ? f35.a.i(this) : super.toString();
    }
}
