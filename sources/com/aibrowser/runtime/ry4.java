package com.aibrowser.runtime;

import android.util.Log;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class ry4 extends InputStream {
    public final ty4 k;
    public long l = 0;

    public ry4(td5 td5Var) {
        this.k = td5Var;
    }

    @Override // java.io.InputStream
    public final int available() {
        long j = this.l;
        ty4 ty4Var = this.k;
        ty4Var.seek(j);
        long length = ty4Var.length() - ty4Var.getPosition();
        if (length > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) length;
    }

    @Override // java.io.InputStream
    public final int read() {
        long j = this.l;
        ty4 ty4Var = this.k;
        ty4Var.seek(j);
        if (ty4Var.i()) {
            return -1;
        }
        int i = ty4Var.read();
        long j2 = this.l;
        if (i != -1) {
            this.l = j2 + 1;
            return i;
        }
        Log.e("PdfBox-Android", "read() returns -1, assumed position: " + j2 + ", actual position: " + ty4Var.getPosition());
        return i;
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        long j2 = this.l;
        ty4 ty4Var = this.k;
        ty4Var.seek(j2);
        ty4Var.seek(this.l + j);
        this.l += j;
        return j;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        long j = this.l;
        ty4 ty4Var = this.k;
        ty4Var.seek(j);
        if (ty4Var.i()) {
            return -1;
        }
        int i3 = ty4Var.read(bArr, i, i2);
        long j2 = this.l;
        if (i3 != -1) {
            this.l = j2 + ((long) i3);
            return i3;
        }
        Log.e("PdfBox-Android", "read() returns -1, assumed position: " + j2 + ", actual position: " + ty4Var.getPosition());
        return i3;
    }
}
