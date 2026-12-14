package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public enum en8 implements fq7 {
    /* JADX INFO: Fake field, exist only in values array */
    TYPE_UNKNOWN(0),
    TYPE_THIN(1),
    TYPE_THICK(2),
    /* JADX INFO: Fake field, exist only in values array */
    TYPE_GMV(3);

    public final byte k;

    /* JADX WARN: Multi-variable type inference failed */
    en8(int i) {
        this.k = i;
    }

    @Override // com.aibrowser.runtime.fq7
    public final int zza() {
        return this.k;
    }
}
