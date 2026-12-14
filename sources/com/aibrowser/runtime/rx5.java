package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rx5 implements g11, f31 {
    public final in0 k;
    public final u21 l;

    public rx5(in0 in0Var, u21 u21Var) {
        this.k = in0Var;
        this.l = u21Var;
    }

    @Override // com.aibrowser.runtime.f31
    public final f31 getCallerFrame() {
        return this.k;
    }

    @Override // com.aibrowser.runtime.g11
    public final u21 getContext() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.g11
    public final void resumeWith(Object obj) {
        this.k.resumeWith(obj);
    }
}
