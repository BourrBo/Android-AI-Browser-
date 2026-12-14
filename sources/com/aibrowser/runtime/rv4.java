package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public enum rv4 implements ro2 {
    AT_MOST_ONCE(0),
    EXACTLY_ONCE(1),
    AT_LEAST_ONCE(2);

    public final byte k;

    /* JADX WARN: Multi-variable type inference failed */
    rv4(int i) {
        this.k = i;
    }

    @Override // com.aibrowser.runtime.ro2
    public final int a() {
        return this.k;
    }
}
