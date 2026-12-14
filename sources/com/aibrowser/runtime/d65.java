package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class d65 extends ft2 {
    public final jl0 o;

    public d65(jl0 jl0Var) {
        this.o = jl0Var;
    }

    @Override // com.aibrowser.runtime.ft2
    public final boolean m() {
        return false;
    }

    @Override // com.aibrowser.runtime.ft2
    public final void n(Throwable th) throws ni1 {
        this.o.resumeWith(nm6.a);
    }
}
