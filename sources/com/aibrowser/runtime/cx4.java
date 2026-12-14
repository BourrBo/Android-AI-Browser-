package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public enum cx4 implements ro2 {
    LANGUAGE_VERSION(0),
    COMPILER_VERSION(1),
    API_VERSION(2);

    public final byte k;

    /* JADX WARN: Multi-variable type inference failed */
    cx4(int i) {
        this.k = i;
    }

    @Override // com.aibrowser.runtime.ro2
    public final int a() {
        return this.k;
    }
}
