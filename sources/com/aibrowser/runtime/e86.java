package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e86 implements ss0, x82 {
    public final /* synthetic */ bb3 k;

    public e86(bb3 bb3Var) {
        this.k = bb3Var;
    }

    @Override // com.aibrowser.runtime.x82
    public final w82 b() {
        return this.k;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ss0) || !(obj instanceof x82)) {
            return false;
        }
        return this.k.equals(((x82) obj).b());
    }

    public final int hashCode() {
        return this.k.hashCode();
    }
}
