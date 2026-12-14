package com.aibrowser.runtime;

import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sy4 extends OutputStream {
    public final ny4 k;

    public sy4(td5 td5Var) {
        this.k = td5Var;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        this.k.write(bArr, i, i2);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.k.write(bArr);
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        this.k.write(i);
    }
}
