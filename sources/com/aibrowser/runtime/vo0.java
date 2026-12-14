package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class vo0 extends ft2 implements uo0 {
    public final kt2 o;

    public vo0(kt2 kt2Var) {
        this.o = kt2Var;
    }

    @Override // com.aibrowser.runtime.uo0
    public final boolean c(Throwable th) {
        return l().z(th);
    }

    @Override // com.aibrowser.runtime.uo0
    public final bt2 getParent() {
        return l();
    }

    @Override // com.aibrowser.runtime.ft2
    public final boolean m() {
        return true;
    }

    @Override // com.aibrowser.runtime.ft2
    public final void n(Throwable th) {
        this.o.s(l());
    }
}
