package com.aibrowser.runtime;

import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class qi2 implements DataInput {
    public ByteOrder k = ByteOrder.BIG_ENDIAN;
    public long l = 0;
    public long m = 0;
    public int n = 0;
    public boolean o = false;
    public final byte[] p = new byte[8];

    public final void a() throws IOException {
        if (this.o) {
            lw.u("stream is closed");
        }
    }

    public void b(long j) throws IOException {
        a();
        if (j > this.l) {
            lw.f("Trying to flush outside of current position");
        } else if (j >= this.m) {
            this.m = j;
        } else {
            lw.f("Trying to flush within already flushed portion");
        }
    }

    public final long c(int i) throws IOException {
        a();
        if (i < 0 || i > 64) {
            zu3.m();
            return 0L;
        }
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            long j2 = j << 1;
            a();
            int i3 = this.n;
            int i4 = read();
            if (i4 == -1) {
                bv1.b();
                return 0L;
            }
            int i5 = (i3 + 1) & 7;
            if (i5 != 0) {
                i4 >>= 8 - i5;
                a();
                d(this.l - 1);
            }
            this.n = i5;
            j = j2 | ((long) (1 & i4));
        }
        return j;
    }

    public abstract void close();

    public final void d(long j) throws IOException {
        a();
        if (j < this.m) {
            lw.n("trying to seek before flushed pos");
        } else {
            this.n = 0;
            this.l = j;
        }
    }

    public final void finalize() throws Throwable {
        if (this.o) {
            return;
        }
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    public abstract int read();

    public abstract int read(byte[] bArr, int i, int i2);

    @Override // java.io.DataInput
    public final boolean readBoolean() throws EOFException {
        int i = read();
        if (i >= 0) {
            return i != 0;
        }
        throw new EOFException("EOF reached");
    }

    @Override // java.io.DataInput
    public final byte readByte() throws EOFException {
        int i = read();
        if (i >= 0) {
            return (byte) i;
        }
        throw new EOFException("EOF reached");
    }

    @Override // java.io.DataInput
    public final char readChar() {
        return (char) readShort();
    }

    @Override // java.io.DataInput
    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i, int i2) throws EOFException {
        if (i < 0 || i2 < 0 || i + i2 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        while (i2 > 0) {
            int i3 = read(bArr, i, i2);
            if (i3 == -1) {
                bv1.b();
                return;
            } else {
                i += i3;
                i2 -= i3;
            }
        }
    }

    @Override // java.io.DataInput
    public final int readInt() throws EOFException {
        int i;
        byte b;
        byte[] bArr = this.p;
        if (read(bArr, 0, 4) < 0) {
            bv1.b();
            return 0;
        }
        if (this.k == ByteOrder.BIG_ENDIAN) {
            i = ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
            b = bArr[3];
        } else {
            i = ((bArr[3] & 255) << 24) | ((bArr[2] & 255) << 16) | ((bArr[1] & 255) << 8);
            b = bArr[0];
        }
        return i | (b & 255);
    }

    @Override // java.io.DataInput
    public final String readLine() throws IOException {
        StringBuilder sb = new StringBuilder(80);
        boolean z = true;
        while (true) {
            int i = read();
            if (i != -1) {
                if (i != 10) {
                    if (i == 13) {
                        int i2 = read();
                        if (i2 != 10 && i2 != -1) {
                            a();
                            d(this.l - 1);
                        }
                    } else {
                        sb.append((char) i);
                        z = false;
                    }
                }
                z = false;
                break;
            }
            break;
        }
        if (z) {
            return null;
        }
        return sb.toString();
    }

    @Override // java.io.DataInput
    public final long readLong() throws EOFException {
        byte[] bArr = this.p;
        if (read(bArr, 0, 8) < 0) {
            bv1.b();
            return 0L;
        }
        if (this.k != ByteOrder.BIG_ENDIAN) {
            int i = ((bArr[3] & 255) << 24) | ((bArr[2] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[0] & 255);
            return ((((long) ((bArr[4] & 255) | ((((bArr[7] & 255) << 24) | ((bArr[6] & 255) << 16)) | ((bArr[5] & 255) << 8)))) & 4294967295L) << 32) | (((long) i) & 4294967295L);
        }
        return ((((long) (((((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16)) | ((bArr[2] & 255) << 8)) | (bArr[3] & 255))) & 4294967295L) << 32) | (((long) ((bArr[7] & 255) | ((bArr[4] & 255) << 24) | ((bArr[5] & 255) << 16) | ((bArr[6] & 255) << 8))) & 4294967295L);
    }

    @Override // java.io.DataInput
    public final short readShort() throws EOFException {
        int i;
        byte b;
        byte[] bArr = this.p;
        if (read(bArr, 0, 2) < 0) {
            bv1.b();
            return (short) 0;
        }
        if (this.k == ByteOrder.BIG_ENDIAN) {
            i = bArr[0] << 8;
            b = bArr[1];
        } else {
            i = bArr[1] << 8;
            b = bArr[0];
        }
        return (short) (i | (b & 255));
    }

    @Override // java.io.DataInput
    public final String readUTF() throws EOFException {
        ByteOrder byteOrder = this.k;
        this.k = ByteOrder.BIG_ENDIAN;
        int unsignedShort = readUnsignedShort();
        char[] cArr = new char[unsignedShort];
        readFully(new byte[unsignedShort], 0, unsignedShort);
        this.k = byteOrder;
        return new DataInputStream(new ByteArrayInputStream(this.p)).readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() throws EOFException {
        int i = read();
        if (i >= 0) {
            return i;
        }
        throw new EOFException("EOF reached");
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() {
        return readShort() & 65535;
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i) throws IOException {
        long j = i;
        a();
        d(this.l + j);
        return (int) j;
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) throws EOFException {
        readFully(bArr, 0, bArr.length);
    }
}
