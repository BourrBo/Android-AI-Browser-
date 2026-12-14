package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class v10 implements z45 {
    public final bt2 k;

    public /* synthetic */ v10(bt2 bt2Var) {
        this.k = bt2Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v10) {
            return this.k.equals(((v10) obj).k);
        }
        return false;
    }

    public final int hashCode() {
        return this.k.hashCode();
    }

    public final String toString() {
        return "BaseRequestDelegate(job=" + this.k + ")";
    }
}
