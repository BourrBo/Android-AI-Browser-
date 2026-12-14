package com.aibrowser.runtime;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nz4 implements vd0 {
    public final xs5 k;
    public final id0 l;
    public boolean m;

    public nz4(xs5 xs5Var) {
        xs5Var.getClass();
        this.k = xs5Var;
        this.l = new id0();
    }

    @Override // com.aibrowser.runtime.vd0
    public final vd0 A(String str) {
        str.getClass();
        if (this.m) {
            lw.r("closed");
            return null;
        }
        this.l.q0(str);
        a();
        return this;
    }

    @Override // com.aibrowser.runtime.vd0
    public final long E(ow5 ow5Var) {
        long j = 0;
        while (true) {
            long jL = ((id0) ow5Var).l(this.l, 8192L);
            if (jL == -1) {
                return j;
            }
            j += jL;
            a();
        }
    }

    @Override // com.aibrowser.runtime.xs5
    public final void N(id0 id0Var, long j) {
        id0Var.getClass();
        if (this.m) {
            lw.r("closed");
        } else {
            this.l.N(id0Var, j);
            a();
        }
    }

    @Override // com.aibrowser.runtime.vd0
    public final vd0 Z(long j) {
        if (this.m) {
            lw.r("closed");
            return null;
        }
        this.l.m0(j);
        a();
        return this;
    }

    public final vd0 a() {
        if (this.m) {
            lw.r("closed");
            return null;
        }
        id0 id0Var = this.l;
        long jD = id0Var.d();
        if (jD > 0) {
            this.k.N(id0Var, jD);
        }
        return this;
    }

    @Override // com.aibrowser.runtime.vd0
    public final vd0 a0(xf0 xf0Var) {
        xf0Var.getClass();
        if (this.m) {
            lw.r("closed");
            return null;
        }
        this.l.k0(xf0Var);
        a();
        return this;
    }

    public final vd0 b(int i) {
        if (this.m) {
            lw.r("closed");
            return null;
        }
        this.l.o0(i);
        a();
        return this;
    }

    @Override // com.aibrowser.runtime.xs5, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        xs5 xs5Var = this.k;
        if (this.m) {
            return;
        }
        id0 id0Var = this.l;
        long j = id0Var.l;
        if (j > 0) {
            xs5Var.N(id0Var, j);
        }
        th = null;
        try {
            xs5Var.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.m = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.xs5
    public final be6 e() {
        return this.k.e();
    }

    @Override // com.aibrowser.runtime.xs5, java.io.Flushable
    public final void flush() {
        if (this.m) {
            lw.r("closed");
            return;
        }
        id0 id0Var = this.l;
        long j = id0Var.l;
        xs5 xs5Var = this.k;
        if (j > 0) {
            xs5Var.N(id0Var, j);
        }
        xs5Var.flush();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.m;
    }

    public final String toString() {
        return "buffer(" + this.k + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (this.m) {
            lw.r("closed");
            return 0;
        }
        int iWrite = this.l.write(byteBuffer);
        a();
        return iWrite;
    }

    @Override // com.aibrowser.runtime.vd0
    public final vd0 writeByte(int i) {
        if (this.m) {
            lw.r("closed");
            return null;
        }
        this.l.l0(i);
        a();
        return this;
    }

    @Override // com.aibrowser.runtime.vd0
    public final vd0 write(byte[] bArr) {
        bArr.getClass();
        if (!this.m) {
            this.l.j0(bArr.length, bArr);
            a();
            return this;
        }
        lw.r("closed");
        return null;
    }
}
