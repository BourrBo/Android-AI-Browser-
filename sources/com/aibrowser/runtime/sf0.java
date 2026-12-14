package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sf0 extends uf0 {
    public final int o;
    public final int p;

    public sf0(byte[] bArr, int i, int i2) {
        super(bArr);
        uf0.b(i, i + i2, bArr.length);
        this.o = i;
        this.p = i2;
    }

    @Override // com.aibrowser.runtime.uf0
    public final byte a(int i) {
        int i2 = this.p;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.l[this.o + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ps4.h(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(ps4.g(i, i2, "Index > length: ", ", "));
    }

    @Override // com.aibrowser.runtime.uf0
    public final void e(int i, byte[] bArr) {
        System.arraycopy(this.l, this.o, bArr, 0, i);
    }

    @Override // com.aibrowser.runtime.uf0
    public final int f() {
        return this.o;
    }

    @Override // com.aibrowser.runtime.uf0
    public final byte g(int i) {
        return this.l[this.o + i];
    }

    @Override // com.aibrowser.runtime.uf0
    public final int size() {
        return this.p;
    }
}
