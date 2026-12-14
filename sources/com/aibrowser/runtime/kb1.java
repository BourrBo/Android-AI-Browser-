package com.aibrowser.runtime;

import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kb1 implements ow5 {
    public final InputStream k;
    public final hw5 l;
    public final /* synthetic */ o m;

    public kb1(o oVar) {
        this.m = oVar;
        Socket socket = (Socket) oVar.l;
        this.k = socket.getInputStream();
        this.l = new hw5(socket);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i;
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
                    if ((i2 & 2) != 0) {
                        i = 0;
                        break;
                    }
                    int i3 = i2 | 2;
                    if (atomicInteger.compareAndSet(i2, i3)) {
                        i = i3;
                        break;
                    }
                }
                if (i == 0) {
                    hw5Var.i();
                    return;
                }
                if (i == 3) {
                    socket.close();
                } else if (socket.isClosed() || socket.isInputShutdown()) {
                    hw5Var.i();
                    return;
                } else {
                    try {
                        socket.shutdownInput();
                    } catch (UnsupportedOperationException unused) {
                        this.k.close();
                    }
                }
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

    @Override // com.aibrowser.runtime.ow5
    public final be6 e() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.ow5
    public final long l(id0 id0Var, long j) throws IOException {
        id0Var.getClass();
        if (j == 0) {
            return 0L;
        }
        if (j < 0) {
            lw.e(gt2.j("byteCount < 0: ", j));
            return 0L;
        }
        hw5 hw5Var = this.l;
        hw5Var.f();
        xj5 xj5VarI0 = id0Var.i0(1);
        int iMin = (int) Math.min(j, 8192 - xj5VarI0.c);
        try {
            hw5Var.h();
            try {
                try {
                    int i = this.k.read(xj5VarI0.a, xj5VarI0.c, iMin);
                    if (hw5Var.i()) {
                        throw hw5Var.k(null);
                    }
                    if (i != -1) {
                        xj5VarI0.c += i;
                        long j2 = i;
                        id0Var.l += j2;
                        return j2;
                    }
                    if (xj5VarI0.b != xj5VarI0.c) {
                        return -1L;
                    }
                    id0Var.k = xj5VarI0.a();
                    ak5.a(xj5VarI0);
                    return -1L;
                } catch (IOException e) {
                    if (hw5Var.i()) {
                        throw hw5Var.k(e);
                    }
                    throw e;
                }
            } catch (Throwable th) {
                hw5Var.i();
                throw th;
            }
        } catch (AssertionError e2) {
            if (jz6.a(e2)) {
                throw new IOException(e2);
            }
            throw e2;
        }
    }

    public final String toString() {
        return "source(" + ((Socket) this.m.l) + ')';
    }
}
