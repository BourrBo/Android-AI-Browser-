package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class go6 implements p0, n2 {
    public final zv a;

    public go6(zv zvVar) {
        this.a = zvVar;
    }

    @Override // com.aibrowser.runtime.p0
    public final zv c() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.n2
    public final void k(u52 u52Var) {
        this.a.a(u52Var);
    }

    @Override // com.aibrowser.runtime.p0
    public final p0 o() {
        return new go6(new zv((byte) 0));
    }
}
