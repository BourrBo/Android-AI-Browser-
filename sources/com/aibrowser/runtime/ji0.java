package com.aibrowser.runtime;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ji0 extends FilterOutputStream {
    public final /* synthetic */ byte k;
    public final /* synthetic */ ki0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ji0(ki0 ki0Var, OutputStream outputStream, byte b) {
        super(outputStream);
        this.k = b;
        this.l = ki0Var;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        byte b = this.k;
        ki0 ki0Var = this.l;
        switch (b) {
            case 0:
                super.close();
                ki0Var.y0(ci0.M2, (int) ki0Var.l.m);
                ki0Var.n = false;
                break;
            default:
                super.close();
                ki0Var.y0(ci0.M2, (int) ki0Var.l.m);
                ki0Var.n = false;
                break;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        switch (this.k) {
            case 0:
                ((FilterOutputStream) this).out.write(bArr, i, i2);
                break;
            default:
                ((FilterOutputStream) this).out.write(bArr, i, i2);
                break;
        }
    }
}
