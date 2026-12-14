package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class c50 extends b50 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c50(byte b) {
        super((byte) 0);
        this.b = b;
    }

    @Override // com.aibrowser.runtime.b50
    public final boolean b(boolean z, boolean z2) {
        switch (this.b) {
            case 0:
                return z && z2;
            case 1:
                return z || z2;
            default:
                return z ^ z2;
        }
    }

    @Override // com.aibrowser.runtime.b50
    public final int c(int i, int i2) {
        switch (this.b) {
            case 0:
                return i & i2;
            case 1:
                return i | i2;
            default:
                return i ^ i2;
        }
    }
}
