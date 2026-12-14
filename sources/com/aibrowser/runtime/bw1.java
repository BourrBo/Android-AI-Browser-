package com.aibrowser.runtime;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bw1 extends xv1 {
    public bw1(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.k.mark(Integer.MAX_VALUE);
        } else {
            lw.n("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
            throw null;
        }
    }

    public final void seek(long j) throws IOException {
        int i = this.l;
        if (i > j) {
            this.l = 0;
            this.k.reset();
        } else {
            j -= (long) i;
        }
        a((int) j);
    }

    public bw1(byte[] bArr) {
        super(bArr);
        this.k.mark(Integer.MAX_VALUE);
    }
}
