package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public enum pv4 implements ro2 {
    CONCLUSION_CONDITION(0),
    RETURNS_CONDITION(1),
    HOLDSIN_CONDITION(2);

    public final byte k;

    /* JADX WARN: Multi-variable type inference failed */
    pv4(int i) {
        this.k = i;
    }

    @Override // com.aibrowser.runtime.ro2
    public final int a() {
        return this.k;
    }
}
