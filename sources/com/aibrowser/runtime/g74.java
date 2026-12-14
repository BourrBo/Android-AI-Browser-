package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class g74 extends qu2 {
    public final c15 b;

    public g74(c15 c15Var) {
        this.b = c15Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g74) {
            return this.b.equals(((g74) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // com.aibrowser.runtime.qu2
    public final c15 r() {
        return this.b;
    }
}
