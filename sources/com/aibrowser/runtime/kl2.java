package com.aibrowser.runtime;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kl2 implements b73, Serializable {
    public final Object k;

    public kl2(Object obj) {
        this.k = obj;
    }

    @Override // com.aibrowser.runtime.b73
    public final Object getValue() {
        return this.k;
    }

    public final String toString() {
        return String.valueOf(this.k);
    }
}
