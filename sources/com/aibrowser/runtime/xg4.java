package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xg4 extends ah4 {
    public final Exception k;

    public xg4(Exception exc) {
        this.k = exc;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xg4) && this.k.equals(((xg4) obj).k);
    }

    public final int hashCode() {
        return this.k.hashCode();
    }

    public final String toString() {
        return k06.O("LoadResult.Error(\n                    |   throwable: " + this.k + "\n                    |) ");
    }
}
