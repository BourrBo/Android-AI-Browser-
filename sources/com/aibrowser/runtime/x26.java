package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x26 extends h11 implements y82 {
    private final int arity;

    public x26(int i, g11 g11Var) {
        super(g11Var);
        this.arity = i;
    }

    @Override // com.aibrowser.runtime.y82
    public int getArity() {
        return this.arity;
    }

    @Override // com.aibrowser.runtime.s10
    public String toString() {
        return getCompletion() == null ? f35.a.i(this) : super.toString();
    }
}
