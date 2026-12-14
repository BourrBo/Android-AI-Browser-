package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class lb2 extends iu3 {
    @Override // com.aibrowser.runtime.iu3
    public final iu3 C(k82 k82Var, k82 k82Var2) {
        return (iu3) ((jv5) sv5.b(new rv5(new rj(k82Var, k82Var2, (byte) 2), (byte) 0)));
    }

    @Override // com.aibrowser.runtime.iu3, com.aibrowser.runtime.jv5
    public final void c() {
        synchronized (sv5.c) {
            o();
        }
    }

    @Override // com.aibrowser.runtime.iu3, com.aibrowser.runtime.jv5
    public final void k() {
        kv7.a();
        throw null;
    }

    @Override // com.aibrowser.runtime.iu3, com.aibrowser.runtime.jv5
    public final void l() {
        kv7.a();
        throw null;
    }

    @Override // com.aibrowser.runtime.iu3, com.aibrowser.runtime.jv5
    public final void m() {
        sv5.c();
    }

    @Override // com.aibrowser.runtime.iu3, com.aibrowser.runtime.jv5
    public final jv5 u(k82 k82Var) {
        return (lz4) ((jv5) sv5.b(new rv5(new f80(k82Var, (byte) 1), (byte) 0)));
    }

    @Override // com.aibrowser.runtime.iu3
    public final hw2 w() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }
}
