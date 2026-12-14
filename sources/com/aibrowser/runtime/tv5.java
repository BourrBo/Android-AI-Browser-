package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class tv5 extends dz5 {
    public float c;

    public tv5(float f, long j) {
        super(j);
        this.c = f;
    }

    @Override // com.aibrowser.runtime.dz5
    public final void a(dz5 dz5Var) {
        dz5Var.getClass();
        this.c = ((tv5) dz5Var).c;
    }

    @Override // com.aibrowser.runtime.dz5
    public final dz5 b() {
        return c(sv5.h().g());
    }

    @Override // com.aibrowser.runtime.dz5
    public final dz5 c(long j) {
        return new tv5(this.c, j);
    }
}
