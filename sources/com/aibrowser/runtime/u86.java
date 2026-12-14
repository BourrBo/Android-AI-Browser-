package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u86 implements x02, x82 {
    public final /* synthetic */ wu4 k;

    public u86(wu4 wu4Var) {
        this.k = wu4Var;
    }

    @Override // com.aibrowser.runtime.x02
    public final float a() {
        return ((Number) this.k.get()).floatValue();
    }

    @Override // com.aibrowser.runtime.x82
    public final w82 b() {
        return this.k;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x02) || !(obj instanceof x82)) {
            return false;
        }
        return this.k.equals(((x82) obj).b());
    }

    public final int hashCode() {
        return this.k.hashCode();
    }
}
