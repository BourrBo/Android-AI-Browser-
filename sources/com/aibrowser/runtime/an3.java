package com.aibrowser.runtime;

import java.io.ByteArrayOutputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class an3 extends qi2 implements DataOutput {
    public final OutputStream r;
    public final byte[] q = new byte[8];
    public final sm0 s = new sm0();

    public an3(OutputStream outputStream) {
        if (outputStream != null) {
            this.r = outputStream;
        } else {
            lw.n("stream == null!");
            throw null;
        }
    }

    @Override // com.aibrowser.runtime.qi2
    public final void b(long j) throws IOException {
        OutputStream outputStream;
        long j2 = this.m;
        super.b(j);
        long j3 = this.m;
        int i = (int) (j3 - j2);
        long j4 = ((long) i) + j2;
        sm0 sm0Var = this.s;
        long j5 = sm0Var.a;
        ArrayList arrayList = (ArrayList) sm0Var.c;
        if (j4 > j5) {
            lw.f("Argument out of cache");
            return;
        }
        int i2 = (int) (j2 >> 9);
        int i3 = (int) (j2 & 511);
        if (i2 < sm0Var.b) {
            lw.f("The requested data are already disposed");
            return;
        }
        while (true) {
            outputStream = this.r;
            if (i <= 0) {
                break;
            }
            byte[] bArr = (byte[]) arrayList.get(i2);
            int iMin = Math.min(512 - i3, i);
            outputStream.write(bArr, i3, iMin);
            i2++;
            i -= iMin;
            i3 = 0;
        }
        int i4 = (int) (j3 >> 9);
        int i5 = sm0Var.b;
        if (i4 > i5) {
            while (i5 < i4) {
                arrayList.set(i5, null);
                i5++;
            }
            sm0Var.b = i4;
        }
        outputStream.flush();
    }

    @Override // com.aibrowser.runtime.qi2
    public final void close() throws IOException {
        sm0 sm0Var = this.s;
        long j = sm0Var.a;
        d(j);
        b(j);
        a();
        this.o = true;
        ((ArrayList) sm0Var.c).clear();
        sm0Var.a = 0L;
    }

    public final void e() throws IOException {
        int i;
        a();
        int i2 = this.n;
        if (i2 == 0) {
            return;
        }
        int i3 = read();
        if (i3 == -1) {
            i = 0;
            this.n = 0;
        } else {
            a();
            d(this.l - 1);
            i = ((-1) << (8 - i2)) & i3;
        }
        write(i);
    }

    public final void f(long j, int i) throws IOException {
        a();
        int i2 = this.n;
        if (i2 > 0) {
            int i3 = read();
            if (i3 == -1) {
                i3 = 0;
            } else {
                a();
                d(this.l - 1);
            }
            int i4 = 8 - i2;
            if (i >= i4) {
                int i5 = (-1) >>> (32 - i4);
                i -= i4;
                write((int) (((long) (i3 & (~i5))) | ((j >> i) & ((long) i5))));
            } else {
                int i6 = i2 + i;
                int i7 = (-1) >>> i;
                int i8 = 8 - i6;
                write((int) (((long) (i3 & (~(i7 << i8)))) | ((((long) i7) & j) << i8)));
                a();
                d(this.l - 1);
                this.n = i6;
                i = 0;
            }
        }
        while (i > 7) {
            write((int) (255 & (j >> (i - 8))));
            i -= 8;
        }
        if (i > 0) {
            write((int) ((j << (8 - i)) & 255));
            a();
            d(this.l - 1);
            this.n = i;
        }
    }

    @Override // com.aibrowser.runtime.qi2
    public final int read(byte[] bArr, int i, int i2) {
        this.n = 0;
        int iC = this.s.c(this.l, bArr, i, i2);
        if (iC > 0) {
            this.l += (long) iC;
        }
        return iC;
    }

    @Override // java.io.DataOutput
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        e();
        long j = this.l;
        sm0 sm0Var = this.s;
        sm0Var.getClass();
        if (i2 > bArr.length - i || i2 < 0 || i < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 != 0) {
            long j2 = (((long) i2) + j) - 1;
            if (j2 >= sm0Var.a) {
                sm0Var.d(j2);
            }
            int i3 = i2;
            while (i3 > 0) {
                byte[] bArr2 = (byte[]) ((ArrayList) sm0Var.c).get((int) (j >> 9));
                int i4 = (int) (511 & j);
                int iMin = Math.min(512 - i4, i3);
                System.arraycopy(bArr, i, bArr2, i4, iMin);
                j += (long) iMin;
                i3 -= iMin;
                i += iMin;
            }
        }
        this.l += (long) i2;
    }

    @Override // java.io.DataOutput
    public final void writeBoolean(boolean z) throws IOException {
        write(z ? 1 : 0);
    }

    @Override // java.io.DataOutput
    public final void writeByte(int i) throws IOException {
        write(i);
    }

    @Override // java.io.DataOutput
    public final void writeBytes(String str) throws IOException {
        write(str.getBytes());
    }

    @Override // java.io.DataOutput
    public final void writeChar(int i) throws IOException {
        writeShort(i);
    }

    @Override // java.io.DataOutput
    public final void writeChars(String str) throws IOException {
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        if (length < 0 || length > charArray.length) {
            throw new IndexOutOfBoundsException();
        }
        for (char c : charArray) {
            writeShort(c);
        }
    }

    @Override // java.io.DataOutput
    public final void writeDouble(double d) throws IOException {
        writeLong(Double.doubleToLongBits(d));
    }

    @Override // java.io.DataOutput
    public final void writeFloat(float f) throws IOException {
        writeInt(Float.floatToIntBits(f));
    }

    @Override // java.io.DataOutput
    public final void writeInt(int i) throws IOException {
        ByteOrder byteOrder = this.k;
        ByteOrder byteOrder2 = ByteOrder.BIG_ENDIAN;
        byte[] bArr = this.q;
        if (byteOrder == byteOrder2) {
            bArr[0] = (byte) (i >> 24);
            bArr[1] = (byte) (i >> 16);
            bArr[2] = (byte) (i >> 8);
            bArr[3] = (byte) i;
        } else {
            bArr[3] = (byte) (i >> 24);
            bArr[2] = (byte) (i >> 16);
            bArr[1] = (byte) (i >> 8);
            bArr[0] = (byte) i;
        }
        write(bArr, 0, 4);
    }

    @Override // java.io.DataOutput
    public final void writeLong(long j) throws IOException {
        ByteOrder byteOrder = this.k;
        ByteOrder byteOrder2 = ByteOrder.BIG_ENDIAN;
        byte[] bArr = this.q;
        if (byteOrder == byteOrder2) {
            bArr[0] = (byte) (j >> 56);
            bArr[1] = (byte) (j >> 48);
            bArr[2] = (byte) (j >> 40);
            bArr[3] = (byte) (j >> 32);
            bArr[4] = (byte) (j >> 24);
            bArr[5] = (byte) (j >> 16);
            bArr[6] = (byte) (j >> 8);
            bArr[7] = (byte) j;
        } else {
            bArr[7] = (byte) (j >> 56);
            bArr[6] = (byte) (j >> 48);
            bArr[5] = (byte) (j >> 40);
            bArr[4] = (byte) (j >> 32);
            bArr[3] = (byte) (j >> 24);
            bArr[2] = (byte) (j >> 16);
            bArr[1] = (byte) (j >> 8);
            bArr[0] = (byte) j;
        }
        write(bArr, 0, 8);
    }

    @Override // java.io.DataOutput
    public final void writeShort(int i) throws IOException {
        ByteOrder byteOrder = this.k;
        ByteOrder byteOrder2 = ByteOrder.BIG_ENDIAN;
        byte[] bArr = this.q;
        if (byteOrder == byteOrder2) {
            bArr[0] = (byte) (i >> 8);
            bArr[1] = (byte) i;
        } else {
            bArr[1] = (byte) (i >> 8);
            bArr[0] = (byte) i;
        }
        write(bArr, 0, 2);
    }

    @Override // java.io.DataOutput
    public final void writeUTF(String str) throws IOException {
        ByteOrder byteOrder = this.k;
        this.k = ByteOrder.BIG_ENDIAN;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        new DataOutputStream(byteArrayOutputStream).writeUTF(str);
        write(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size());
        this.k = byteOrder;
    }

    @Override // com.aibrowser.runtime.qi2
    public final int read() {
        this.n = 0;
        int iB = this.s.b(this.l);
        if (iB >= 0) {
            this.l++;
        }
        return iB;
    }

    @Override // java.io.DataOutput
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.DataOutput
    public final void write(int i) throws IOException {
        e();
        long j = this.l;
        sm0 sm0Var = this.s;
        if (j >= sm0Var.a) {
            sm0Var.d(j);
        }
        ((byte[]) ((ArrayList) sm0Var.c).get((int) (j >> 9)))[(int) (j & 511)] = (byte) i;
        this.l++;
    }
}
