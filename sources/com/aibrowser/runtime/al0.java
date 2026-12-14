package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class al0 implements gk0, fk0, n44 {
    public final /* synthetic */ jl0 k;

    public /* synthetic */ al0(jl0 jl0Var) {
        this.k = jl0Var;
    }

    @Override // com.aibrowser.runtime.n44
    public void B0(Exception exc) throws ni1 {
        jl0 jl0Var = this.k;
        if (jl0Var.s() instanceof j04) {
            jl0Var.resumeWith(new a65(exc));
        }
    }

    @Override // com.aibrowser.runtime.gk0
    public void b(t55 t55Var) {
        this.k.g(t55Var, zk0.l);
    }

    @Override // com.aibrowser.runtime.gk0
    public void c(IOException iOException) throws ni1 {
        this.k.resumeWith(new a65(iOException));
    }

    @Override // com.aibrowser.runtime.fk0
    public void g(tj0 tj0Var, Throwable th) throws ni1 {
        this.k.resumeWith(new a65(th));
    }

    @Override // com.aibrowser.runtime.fk0
    public void l(tj0 tj0Var, s55 s55Var) throws ni1 {
        boolean z = s55Var.a.A;
        jl0 jl0Var = this.k;
        if (z) {
            jl0Var.resumeWith(s55Var.b);
        } else {
            jl0Var.resumeWith(new a65(new lu0(s55Var)));
        }
    }
}
