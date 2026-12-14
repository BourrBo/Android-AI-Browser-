package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class i80 implements g44, hx3 {
    public final rd3 k;
    public final f44 l;
    public final u51 m;

    public i80(j80 j80Var, g44 g44Var, hx3 hx3Var) {
        this.k = j80Var.m;
        this.l = g44Var.a();
        this.m = hx3Var.b();
    }

    @Override // com.aibrowser.runtime.g44
    public final f44 a() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.hx3
    public final u51 b() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.od3
    public final rd3 m() {
        return this.k;
    }
}
