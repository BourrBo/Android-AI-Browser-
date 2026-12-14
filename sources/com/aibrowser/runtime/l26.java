package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l26 implements ab5 {
    public final o72 k;
    public final String l;
    public boolean m;

    public l26(o72 o72Var, String str) {
        this.k = o72Var;
        this.l = str;
    }

    public final void a() {
        if (this.m) {
            ir7.i(21, "statement is closed");
            throw null;
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public void k() {
        a();
    }

    @Override // com.aibrowser.runtime.ab5
    public void reset() {
        a();
    }
}
