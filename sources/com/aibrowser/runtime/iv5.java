package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class iv5 implements vn1 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public iv5(int i) {
        this.a = i;
    }

    @Override // com.aibrowser.runtime.nm
    public final jq6 a(ji6 ji6Var) {
        return new oq6(this.a);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof iv5) && ((iv5) obj).a == this.a;
    }

    public final int hashCode() {
        return this.a;
    }
}
