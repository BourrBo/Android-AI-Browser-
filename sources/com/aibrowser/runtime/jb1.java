package com.aibrowser.runtime;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jb1 implements xs5 {
    public final OutputStream k;
    public final hw5 l;
    public final /* synthetic */ o m;

    public jb1(o oVar) {
        this.m = oVar;
        Socket socket = (Socket) oVar.l;
        this.k = socket.getOutputStream();
        this.l = new hw5(socket);
    }

    @Override // com.aibrowser.runtime.xs5
    public final void N(id0 id0Var, long j) throws IOException {
        hw7.b(id0Var.l, 0L, j);
        while (j > 0) {
            hw5 hw5Var = this.l;
            hw5Var.f();
            xj5 xj5Var = id0Var.k;
            xj5Var.getClass();
            int iMin = (int) Math.min(j, xj5Var.c - xj5Var.b);
            hw5Var.h();
            try {
                try {
                    this.k.write(xj5Var.a, xj5Var.b, iMin);
                    if (hw5Var.i()) {
                        throw hw5Var.k(null);
                    }
                    int i = xj5Var.b + iMin;
                    xj5Var.b = i;
                    long j2 = iMin;
                    j -= j2;
                    id0Var.l -= j2;
                    if (i == xj5Var.c) {
                        id0Var.k = xj5Var.a();
                        ak5.a(xj5Var);
                    }
                } catch (IOException e) {
                    if (!hw5Var.i()) {
                        throw e;
                    }
                    throw hw5Var.k(e);
                }
            } catch (Throwable th) {
                hw5Var.i();
                throw th;
            }
        }
    }

    @Override // com.aibrowser.runtime.xs5, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i;
        OutputStream outputStream = this.k;
        o oVar = this.m;
        hw5 hw5Var = this.l;
        hw5Var.h();
        try {
            try {
                AtomicInteger atomicInteger = (AtomicInteger) oVar.m;
                Socket socket = (Socket) oVar.l;
                atomicInteger.getClass();
                while (true) {
                    int i2 = atomicInteger.get();
                    if ((i2 & 1) != 0) {
                        i = 0;
                        break;
                    }
                    int i3 = i2 | 1;
                    if (atomicInteger.compareAndSet(i2, i3)) {
                        i = i3;
                        break;
                    }
                }
                if (i == 0) {
                    hw5Var.i();
                    return;
                }
                if (i != 3) {
                    if (!socket.isClosed() && !socket.isOutputShutdown()) {
                        outputStream.flush();
                        try {
                            socket.shutdownOutput();
                        } catch (UnsupportedOperationException unused) {
                            outputStream.close();
                        }
                    }
                    hw5Var.i();
                    return;
                }
                socket.close();
                if (hw5Var.i()) {
                    throw hw5Var.k(null);
                }
            } catch (Throwable th) {
                hw5Var.i();
                throw th;
            }
        } catch (IOException e) {
            if (!hw5Var.i()) {
                throw e;
            }
            throw hw5Var.k(e);
        }
    }

    @Override // com.aibrowser.runtime.xs5
    public final be6 e() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.xs5, java.io.Flushable
    public final void flush() throws IOException {
        hw5 hw5Var = this.l;
        hw5Var.h();
        try {
            try {
                this.k.flush();
                if (hw5Var.i()) {
                    throw hw5Var.k(null);
                }
            } catch (IOException e) {
                if (!hw5Var.i()) {
                    throw e;
                }
                throw hw5Var.k(e);
            }
        } catch (Throwable th) {
            hw5Var.i();
            throw th;
        }
    }

    public final String toString() {
        return "sink(" + ((Socket) this.m.l) + ')';
    }
}
