package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class aa2 implements qx0 {
    public final nx0 k;

    public aa2(nx0 nx0Var) {
        this.k = nx0Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof aa2) {
            return this.k.equals(((aa2) obj).k);
        }
        return false;
    }

    public final int hashCode() {
        return this.k.hashCode() * 31;
    }
}
