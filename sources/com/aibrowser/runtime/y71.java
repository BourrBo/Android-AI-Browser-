package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y71 implements p0, n2, m2, o2, c81, d81, e81 {
    public final zv a;

    public y71(zv zvVar) {
        this.a = zvVar;
    }

    @Override // com.aibrowser.runtime.p0
    public final zv c() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.o2
    public final void e(c20 c20Var) {
        this.a.a(c20Var);
    }

    @Override // com.aibrowser.runtime.m2
    public final void g(c20 c20Var) {
        this.a.a(c20Var);
    }

    @Override // com.aibrowser.runtime.n2
    public final void k(u52 u52Var) {
        this.a.a(u52Var);
    }

    @Override // com.aibrowser.runtime.p0
    public final p0 o() {
        return new y71(new zv((byte) 0));
    }
}
