package com.aibrowser.runtime;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ls5 extends CancellationException {
    public final ln3 k;

    public ls5(ln3 ln3Var) {
        super("Cancelled isolated runner");
        this.k = ln3Var;
    }
}
