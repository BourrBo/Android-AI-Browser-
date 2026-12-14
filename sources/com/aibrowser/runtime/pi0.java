package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pi0 extends z52 {
    public final /* synthetic */ qi0 l;
    public final /* synthetic */ ti m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi0(qi0 qi0Var, ti tiVar, xs5 xs5Var) {
        super(xs5Var);
        this.l = qi0Var;
        this.m = tiVar;
    }

    @Override // com.aibrowser.runtime.z52, com.aibrowser.runtime.xs5, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        qi0 qi0Var = this.l;
        ti tiVar = this.m;
        synchronized (qi0Var) {
            if (tiVar.a) {
                return;
            }
            tiVar.a = true;
            super.close();
            ((ld1) this.m.b).e();
        }
    }
}
