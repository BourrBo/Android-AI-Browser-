package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tz6 implements Runnable {
    public final /* synthetic */ int k;
    public final /* synthetic */ uz6 l;

    public tz6(uz6 uz6Var, int i) {
        this.l = uz6Var;
        this.k = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.l.i(this.k);
    }
}
