package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class xv5 extends dz5 {
    public Object c;

    public xv5(long j, Object obj) {
        super(j);
        this.c = obj;
    }

    @Override // com.aibrowser.runtime.dz5
    public final void a(dz5 dz5Var) {
        dz5Var.getClass();
        this.c = ((xv5) dz5Var).c;
    }

    @Override // com.aibrowser.runtime.dz5
    public final dz5 b() {
        return new xv5(sv5.h().g(), this.c);
    }

    @Override // com.aibrowser.runtime.dz5
    public final dz5 c(long j) {
        return new xv5(j, this.c);
    }
}
