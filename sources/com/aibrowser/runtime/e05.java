package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class e05 {
    public final pt a;
    public final oa b;
    public final Object c = new Object();

    public e05(pt ptVar, oa oaVar) {
        this.a = ptVar;
        this.b = oaVar;
    }

    public final void a(long j) {
        synchronized (this.c) {
            j05 j05Var = (j05) this.a.c;
            j05Var.b = j;
            j05Var.d(j);
        }
    }
}
