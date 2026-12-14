package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tz5 extends IOException {
    public final ju1 k;

    public tz5(ju1 ju1Var) {
        super("stream was reset: " + ju1Var);
        this.k = ju1Var;
    }
}
