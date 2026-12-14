package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class vv5 extends dz5 {
    public long c;

    public vv5(long j, long j2) {
        super(j);
        this.c = j2;
    }

    @Override // com.aibrowser.runtime.dz5
    public final void a(dz5 dz5Var) {
        dz5Var.getClass();
        this.c = ((vv5) dz5Var).c;
    }

    @Override // com.aibrowser.runtime.dz5
    public final dz5 b() {
        return c(sv5.h().g());
    }

    @Override // com.aibrowser.runtime.dz5
    public final dz5 c(long j) {
        return new vv5(j, this.c);
    }
}
