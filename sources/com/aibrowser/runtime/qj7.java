package com.aibrowser.runtime;

import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qj7 extends OutputStream {
    public final /* synthetic */ byte k;
    public long l;

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        int length;
        int i3;
        int length2;
        int i4;
        int length3;
        int i5;
        switch (this.k) {
            case 0:
                if (i < 0 || i > (length = bArr.length) || i2 < 0 || (i3 = i + i2) > length || i3 < 0) {
                    throw new IndexOutOfBoundsException();
                }
                this.l += (long) i2;
                return;
            case 1:
                if (i < 0 || i > (length2 = bArr.length) || i2 < 0 || (i4 = i + i2) > length2 || i4 < 0) {
                    throw new IndexOutOfBoundsException();
                }
                this.l += (long) i2;
                return;
            default:
                if (i < 0 || i > (length3 = bArr.length) || i2 < 0 || (i5 = i + i2) > length3 || i5 < 0) {
                    throw new IndexOutOfBoundsException();
                }
                this.l += (long) i2;
                return;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        switch (this.k) {
            case 0:
                this.l += (long) bArr.length;
                break;
            case 1:
                this.l += (long) bArr.length;
                break;
            default:
                this.l += (long) bArr.length;
                break;
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        switch (this.k) {
            case 0:
                this.l++;
                break;
            case 1:
                this.l++;
                break;
            default:
                this.l++;
                break;
        }
    }
}
