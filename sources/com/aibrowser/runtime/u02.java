package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public interface u02 extends nm {
    @Override // com.aibrowser.runtime.nm
    default hq6 a(ji6 ji6Var) {
        return new u51(this);
    }

    long b(float f, float f2, float f3);

    float c(float f, float f2, float f3, long j);

    default float d(float f, float f2, float f3) {
        return c(f, f2, f3, b(f, f2, f3));
    }

    float e(float f, float f2, float f3, long j);
}
