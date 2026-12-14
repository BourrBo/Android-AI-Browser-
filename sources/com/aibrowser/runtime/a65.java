package com.aibrowser.runtime;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class a65 implements Serializable {
    public final Throwable k;

    public a65(Throwable th) {
        th.getClass();
        this.k = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a65) {
            return qp2.o(this.k, ((a65) obj).k);
        }
        return false;
    }

    public final int hashCode() {
        return this.k.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.k + ')';
    }
}
