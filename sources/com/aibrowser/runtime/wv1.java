package com.aibrowser.runtime;

import android.media.MediaDataSource;
import java.io.DataInputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wv1 extends MediaDataSource {
    public long k;
    public final /* synthetic */ bw1 l;

    public wv1(bw1 bw1Var) {
        this.l = bw1Var;
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j, byte[] bArr, int i, int i2) {
        bw1 bw1Var = this.l;
        DataInputStream dataInputStream = bw1Var.k;
        if (i2 == 0) {
            return 0;
        }
        if (j >= 0) {
            try {
                long j2 = this.k;
                if (j2 != j) {
                    if (j2 < 0 || j < j2 + ((long) dataInputStream.available())) {
                        bw1Var.seek(j);
                        this.k = j;
                    }
                }
                if (i2 > dataInputStream.available()) {
                    i2 = dataInputStream.available();
                }
                int i3 = bw1Var.read(bArr, i, i2);
                if (i3 >= 0) {
                    this.k += (long) i3;
                    return i3;
                }
            } catch (IOException unused) {
            }
            this.k = -1L;
            return -1;
        }
        return -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
