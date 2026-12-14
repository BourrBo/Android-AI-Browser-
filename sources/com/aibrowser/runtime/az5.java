package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class az5 extends dz5 {
    public i1 c;
    public int d;
    public int e;

    public az5(long j, i1 i1Var) {
        super(j);
        this.c = i1Var;
    }

    @Override // com.aibrowser.runtime.dz5
    public final void a(dz5 dz5Var) {
        synchronized (t60.J) {
            dz5Var.getClass();
            this.c = ((az5) dz5Var).c;
            this.d = ((az5) dz5Var).d;
            this.e = ((az5) dz5Var).e;
        }
    }

    @Override // com.aibrowser.runtime.dz5
    public final dz5 b() {
        return c(sv5.h().g());
    }

    @Override // com.aibrowser.runtime.dz5
    public final dz5 c(long j) {
        return new az5(j, this.c);
    }
}
