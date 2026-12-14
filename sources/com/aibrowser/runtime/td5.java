package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class td5 implements ny4 {
    public final short k;
    public sd5 l;
    public int n;
    public long o;
    public byte[] p;
    public int q;
    public long m = 0;
    public boolean r = false;
    public int[] s = new int[16];
    public int t = 0;

    public td5(sd5 sd5Var) throws IOException {
        sd5Var.a();
        this.l = sd5Var;
        this.k = (short) 4096;
        a();
    }

    public final void a() throws IOException {
        int iNextSetBit;
        int i = this.t;
        int i2 = i + 1;
        int[] iArr = this.s;
        if (i2 >= iArr.length) {
            int length = iArr.length * 2;
            if (length < iArr.length) {
                if (iArr.length == Integer.MAX_VALUE) {
                    lw.u("Maximum buffer size reached.");
                    return;
                }
                length = Integer.MAX_VALUE;
            }
            int[] iArr2 = new int[length];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            this.s = iArr2;
        }
        sd5 sd5Var = this.l;
        synchronized (sd5Var.o) {
            try {
                iNextSetBit = sd5Var.o.nextSetBit(0);
                if (iNextSetBit < 0) {
                    sd5Var.b();
                    iNextSetBit = sd5Var.o.nextSetBit(0);
                    if (iNextSetBit < 0) {
                        throw new IOException("Maximum allowed scratch file memory exceeded.");
                    }
                }
                sd5Var.o.clear(iNextSetBit);
                if (iNextSetBit >= sd5Var.n) {
                    sd5Var.n = iNextSetBit + 1;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int[] iArr3 = this.s;
        int i3 = this.t;
        iArr3[i3] = iNextSetBit;
        this.n = i3;
        int i4 = this.k;
        this.o = ((long) i3) * ((long) i4);
        this.t = i3 + 1;
        this.p = new byte[i4];
        this.q = 0;
    }

    public final void b() throws IOException {
        sd5 sd5Var = this.l;
        if (sd5Var != null) {
            sd5Var.a();
        } else {
            lw.u("Buffer already closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        sd5 sd5Var = this.l;
        if (sd5Var != null) {
            int[] iArr = this.s;
            int i = this.t;
            synchronized (sd5Var.o) {
                for (int i2 = 0; i2 < i; i2++) {
                    try {
                        int i3 = iArr[i2];
                        if (i3 >= 0 && i3 < sd5Var.n && !sd5Var.o.get(i3)) {
                            sd5Var.o.set(i3);
                            if (i3 < sd5Var.q) {
                                sd5Var.p[i3] = null;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.l = null;
            this.s = null;
            this.p = null;
            this.o = 0L;
            this.n = -1;
            this.q = 0;
            this.m = 0L;
        }
    }

    public final boolean d(boolean z) throws IOException {
        int i = this.q;
        short s = this.k;
        if (i < s) {
            return true;
        }
        if (this.r) {
            this.l.m(this.s[this.n], this.p);
            this.r = false;
        }
        int i2 = this.n + 1;
        if (i2 >= this.t) {
            if (!z) {
                return false;
            }
            a();
            return true;
        }
        sd5 sd5Var = this.l;
        int[] iArr = this.s;
        this.n = i2;
        this.p = sd5Var.j(iArr[i2]);
        this.o = ((long) this.n) * ((long) s);
        this.q = 0;
        return true;
    }

    public final void finalize() throws Throwable {
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // com.aibrowser.runtime.ty4
    public final long getPosition() throws IOException {
        b();
        return this.o + ((long) this.q);
    }

    @Override // com.aibrowser.runtime.ty4
    public final byte[] h(int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = 0;
        do {
            int i3 = read(bArr, i2, i - i2);
            if (i3 < 0) {
                bv1.b();
                return null;
            }
            i2 += i3;
        } while (i2 < i);
        return bArr;
    }

    @Override // com.aibrowser.runtime.ty4
    public final boolean i() throws IOException {
        b();
        return this.o + ((long) this.q) >= this.m;
    }

    @Override // com.aibrowser.runtime.ty4
    public final long length() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.ty4
    public final int peek() throws IOException {
        int i;
        b();
        if (this.o + ((long) this.q) >= this.m) {
            i = -1;
        } else {
            if (!d(false)) {
                lw.u("Unexpectedly no bytes available for read in buffer.");
                return 0;
            }
            byte[] bArr = this.p;
            int i2 = this.q;
            this.q = i2 + 1;
            i = bArr[i2] & 255;
        }
        if (i != -1) {
            y(1);
        }
        return i;
    }

    @Override // com.aibrowser.runtime.ty4
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        b();
        long j = this.o + ((long) this.q);
        long j2 = this.m;
        if (j >= j2) {
            return -1;
        }
        int iMin = (int) Math.min(i2, j2 - j);
        int i3 = 0;
        while (iMin > 0) {
            if (!d(false)) {
                lw.u("Unexpectedly no bytes available for read in buffer.");
                return 0;
            }
            int iMin2 = Math.min(iMin, this.k - this.q);
            System.arraycopy(this.p, this.q, bArr, i, iMin2);
            this.q += iMin2;
            i3 += iMin2;
            i += iMin2;
            iMin -= iMin2;
        }
        return i3;
    }

    @Override // com.aibrowser.runtime.ty4
    public final void seek(long j) throws IOException {
        b();
        if (j > this.m) {
            bv1.b();
            return;
        }
        if (j < 0) {
            lw.u(gt2.j("Negative seek offset: ", j));
            return;
        }
        long j2 = this.o;
        short s = this.k;
        if (j >= j2 && j <= ((long) s) + j2) {
            this.q = (int) (j - j2);
            return;
        }
        if (this.r) {
            this.l.m(this.s[this.n], this.p);
            this.r = false;
        }
        long j3 = s;
        int i = (int) (j / j3);
        if (j % j3 == 0 && j == this.m) {
            i--;
        }
        this.p = this.l.j(this.s[i]);
        this.n = i;
        long j4 = ((long) i) * j3;
        this.o = j4;
        this.q = (int) (j - j4);
    }

    @Override // com.aibrowser.runtime.ny4
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        b();
        while (i2 > 0) {
            d(true);
            int iMin = Math.min(i2, this.k - this.q);
            System.arraycopy(bArr, i, this.p, this.q, iMin);
            this.q += iMin;
            this.r = true;
            i += iMin;
            i2 -= iMin;
        }
        long j = this.o + ((long) this.q);
        if (j > this.m) {
            this.m = j;
        }
    }

    @Override // com.aibrowser.runtime.ty4
    public final void y(int i) throws IOException {
        seek((this.o + ((long) this.q)) - ((long) i));
    }

    @Override // com.aibrowser.runtime.ny4
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // com.aibrowser.runtime.ny4
    public final void write(int i) throws IOException {
        b();
        d(true);
        byte[] bArr = this.p;
        int i2 = this.q;
        int i3 = i2 + 1;
        this.q = i3;
        bArr[i2] = (byte) i;
        this.r = true;
        long j = this.o;
        if (((long) i3) + j > this.m) {
            this.m = j + ((long) i3);
        }
    }

    @Override // com.aibrowser.runtime.ty4
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // com.aibrowser.runtime.ty4
    public final int read() throws IOException {
        b();
        if (this.o + ((long) this.q) >= this.m) {
            return -1;
        }
        if (d(false)) {
            byte[] bArr = this.p;
            int i = this.q;
            this.q = i + 1;
            return bArr[i] & 255;
        }
        lw.u("Unexpectedly no bytes available for read in buffer.");
        return 0;
    }
}
