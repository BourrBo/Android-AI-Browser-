package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class me4 implements pp0 {
    public final Class k;

    public me4(Class cls) {
        this.k = cls;
    }

    @Override // com.aibrowser.runtime.pp0
    public final Class a() {
        return this.k;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof me4) {
            return this.k.equals(((me4) obj).k);
        }
        return false;
    }

    public final int hashCode() {
        return this.k.hashCode();
    }

    public final String toString() {
        return this.k.toString() + " (Kotlin reflection is not available)";
    }
}
