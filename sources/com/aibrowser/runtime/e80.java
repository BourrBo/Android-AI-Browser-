package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class e80 extends r00 {
    public jl0 a;
    public k82 b;

    @Override // com.aibrowser.runtime.r00
    public final void a() {
        this.b = null;
        this.a = null;
    }

    @Override // com.aibrowser.runtime.r00
    public final void b(Throwable th) throws ni1 {
        jl0 jl0Var = this.a;
        if (jl0Var != null) {
            jl0Var.resumeWith(et2.r(th));
        }
    }
}
