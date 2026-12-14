package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bc2 extends ac2 {
    public short c;

    @Override // com.aibrowser.runtime.ac2
    public final int a(int i, int i2) {
        return i2 < 0 ? i : i + this.c;
    }

    public final String toString() {
        return String.format("LookupTypeSingleSubstFormat1[substFormat=%d,deltaGlyphID=%d]", Integer.valueOf(this.a), Short.valueOf(this.c));
    }
}
