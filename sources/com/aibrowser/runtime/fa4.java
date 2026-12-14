package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fa4 implements hi0 {
    private final vh0 k;

    public fa4() {
        this.k = new vh0();
    }

    @Override // com.aibrowser.runtime.hi0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public vh0 G() {
        return this.k;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof fa4) {
            return this.k.equals(((fa4) obj).k);
        }
        return false;
    }

    public int hashCode() {
        return this.k.hashCode();
    }

    public fa4(vh0 vh0Var) {
        this.k = vh0Var;
    }
}
