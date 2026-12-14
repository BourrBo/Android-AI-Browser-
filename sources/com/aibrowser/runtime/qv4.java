package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public enum qv4 implements ro2 {
    RETURNS_CONSTANT(0),
    CALLS(1),
    RETURNS_NOT_NULL(2),
    RETURNS_RESULT_OF(3);

    public final byte k;

    /* JADX WARN: Multi-variable type inference failed */
    qv4(int i) {
        this.k = i;
    }

    @Override // com.aibrowser.runtime.ro2
    public final int a() {
        return this.k;
    }
}
