package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sf7 extends uf7 {
    public final int n;

    public sf7(int i, byte[] bArr) {
        super(bArr);
        vf7.e(0, i, bArr.length);
        this.n = i;
    }

    @Override // com.aibrowser.runtime.uf7, com.aibrowser.runtime.vf7
    public final byte a(int i) {
        int i2 = this.n;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.m[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ps4.h(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(ps4.g(i, i2, "Index > length: ", ", "));
    }

    @Override // com.aibrowser.runtime.uf7, com.aibrowser.runtime.vf7
    public final byte b(int i) {
        return this.m[i];
    }

    @Override // com.aibrowser.runtime.uf7, com.aibrowser.runtime.vf7
    public final int c() {
        return this.n;
    }
}
