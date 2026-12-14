package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fs5 implements cs0 {
    public static final fs5 a = new fs5();

    @Override // com.aibrowser.runtime.cs0
    public final int a(int i, int i2) {
        if (i2 == 10) {
            return 32;
        }
        if (i2 == 13) {
            return 65279;
        }
        return i2;
    }

    public final String toString() {
        return "SingleLineCodepointTransformation";
    }
}
