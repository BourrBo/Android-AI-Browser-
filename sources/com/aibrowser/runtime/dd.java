package com.aibrowser.runtime;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dd implements Executor {
    public final /* synthetic */ sd k;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.k.postOnAnimation(runnable);
    }
}
