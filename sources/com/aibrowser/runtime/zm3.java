package com.aibrowser.runtime;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zm3 extends qi2 {
    public final InputStream q;
    public final sm0 r = new sm0();

    public zm3(InputStream inputStream) {
        this.q = inputStream;
    }

    @Override // com.aibrowser.runtime.qi2
    public final void close() throws IOException {
        a();
        this.o = true;
        sm0 sm0Var = this.r;
        ((ArrayList) sm0Var.c).clear();
        sm0Var.a = 0L;
    }

    @Override // com.aibrowser.runtime.qi2
    public final int read() {
        this.n = 0;
        long j = this.l;
        sm0 sm0Var = this.r;
        long j2 = sm0Var.a;
        if (j >= j2) {
            int i = (int) ((j - j2) + 1);
            if (sm0Var.a(this.q, i) < i) {
                return -1;
            }
        }
        int iB = sm0Var.b(this.l);
        if (iB >= 0) {
            this.l++;
        }
        return iB;
    }

    @Override // com.aibrowser.runtime.qi2
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        this.n = 0;
        long j = this.l;
        sm0 sm0Var = this.r;
        long j2 = sm0Var.a;
        if (j >= j2) {
            sm0Var.a(this.q, (int) ((j - j2) + ((long) i2)));
        }
        int iC = this.r.c(this.l, bArr, i, i2);
        if (iC > 0) {
            this.l += (long) iC;
        }
        return iC;
    }
}
