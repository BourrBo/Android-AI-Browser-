package com.aibrowser.runtime;

import java.util.concurrent.CompletableFuture;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gu0 extends CompletableFuture {
    public final p34 k;

    public gu0(p34 p34Var) {
        this.k = p34Var;
    }

    @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        if (z) {
            this.k.cancel();
        }
        return super.cancel(z);
    }
}
