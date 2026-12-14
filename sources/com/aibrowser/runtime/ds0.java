package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ds0 {
    public final int[] a;
    public final int[] b;
    public final int c;

    public ds0(byte[] bArr, byte[] bArr2) {
        this.c = 0;
        if (bArr.length != bArr2.length && bArr.length == 1 && bArr[0] == 0) {
            bArr = new byte[bArr2.length];
        } else if (bArr.length != bArr2.length) {
            lw.n("The start and the end values must not have different lengths.");
            throw null;
        }
        this.a = new int[bArr.length];
        this.b = new int[bArr2.length];
        for (int i = 0; i < bArr.length; i++) {
            this.a[i] = bArr[i] & 255;
            this.b[i] = bArr2[i] & 255;
        }
        this.c = bArr2.length;
    }
}
