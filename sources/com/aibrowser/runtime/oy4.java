package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class oy4 implements ny4, Cloneable {
    public int k;
    public ArrayList l;
    public byte[] m;
    public long n;
    public int o;
    public long p;
    public int q;
    public int r;

    public final void a() throws IOException {
        if (this.m != null) {
            return;
        }
        lw.u("RandomAccessBuffer already closed");
    }

    public final Object clone() {
        int i = this.k;
        oy4 oy4Var = new oy4();
        oy4Var.k = 1024;
        oy4Var.l = null;
        ArrayList arrayList = new ArrayList();
        oy4Var.l = arrayList;
        oy4Var.k = i;
        byte[] bArr = new byte[i];
        oy4Var.m = bArr;
        arrayList.add(bArr);
        oy4Var.n = 0L;
        oy4Var.o = 0;
        oy4Var.p = 0L;
        oy4Var.q = 0;
        oy4Var.r = 0;
        oy4Var.l = new ArrayList(this.l.size());
        for (byte[] bArr2 : this.l) {
            byte[] bArr3 = new byte[bArr2.length];
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
            oy4Var.l.add(bArr3);
        }
        if (this.m != null) {
            oy4Var.m = (byte[]) ps4.e(1, oy4Var.l);
        } else {
            oy4Var.m = null;
        }
        oy4Var.n = this.n;
        oy4Var.o = this.o;
        oy4Var.p = this.p;
        oy4Var.q = this.q;
        oy4Var.r = this.r;
        return oy4Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.m = null;
        this.l.clear();
        this.n = 0L;
        this.o = 0;
        this.p = 0L;
        this.q = 0;
    }

    public final void d() throws IOException {
        if (this.r > this.q) {
            t();
            return;
        }
        byte[] bArr = new byte[this.k];
        this.m = bArr;
        this.l.add(bArr);
        this.o = 0;
        this.r++;
        this.q++;
    }

    @Override // com.aibrowser.runtime.ty4
    public final long getPosition() throws IOException {
        a();
        return this.n;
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
        a();
        return this.n >= this.p;
    }

    @Override // com.aibrowser.runtime.ty4
    public final long length() throws IOException {
        a();
        return this.p;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    @Override // com.aibrowser.runtime.ty4
    public final int peek() throws IOException {
        int i;
        a();
        if (this.n < this.p) {
            int i2 = this.o;
            if (i2 >= this.k) {
                int i3 = this.q;
                if (i3 >= this.r) {
                    i = -1;
                } else {
                    ArrayList arrayList = this.l;
                    int i4 = i3 + 1;
                    this.q = i4;
                    this.m = (byte[]) arrayList.get(i4);
                    i2 = 0;
                    this.o = 0;
                }
            }
            this.n++;
            byte[] bArr = this.m;
            this.o = i2 + 1;
            i = bArr[i2] & 255;
        } else {
            i = -1;
        }
        if (i != -1) {
            y(1);
        }
        return i;
    }

    @Override // com.aibrowser.runtime.ty4
    public final int read() throws IOException {
        a();
        if (this.n >= this.p) {
            return -1;
        }
        int i = this.o;
        if (i >= this.k) {
            int i2 = this.q;
            if (i2 >= this.r) {
                return -1;
            }
            ArrayList arrayList = this.l;
            int i3 = i2 + 1;
            this.q = i3;
            this.m = (byte[]) arrayList.get(i3);
            i = 0;
            this.o = 0;
        }
        this.n++;
        byte[] bArr = this.m;
        this.o = i + 1;
        return bArr[i] & 255;
    }

    @Override // com.aibrowser.runtime.ty4
    public final void seek(long j) throws IOException {
        int i = this.k;
        a();
        if (j < 0) {
            lw.u(gt2.j("Invalid position ", j));
            return;
        }
        this.n = j;
        if (j >= this.p) {
            int i2 = this.r;
            this.q = i2;
            this.m = (byte[]) this.l.get(i2);
            this.o = (int) (this.p % ((long) i));
            return;
        }
        long j2 = i;
        int i3 = (int) (j / j2);
        this.q = i3;
        this.o = (int) (j % j2);
        this.m = (byte[]) this.l.get(i3);
    }

    public final void t() throws IOException {
        int i = this.q;
        if (i == this.r) {
            lw.u("No more chunks available, end of buffer reached");
            return;
        }
        this.o = 0;
        ArrayList arrayList = this.l;
        int i2 = i + 1;
        this.q = i2;
        this.m = (byte[]) arrayList.get(i2);
    }

    public final int w(byte[] bArr, int i, int i2) {
        int iMin = (int) Math.min(i2, this.p - this.n);
        int i3 = this.k;
        int i4 = this.o;
        int i5 = i3 - i4;
        if (i5 == 0) {
            return 0;
        }
        byte[] bArr2 = this.m;
        if (iMin >= i5) {
            System.arraycopy(bArr2, i4, bArr, i, i5);
            this.o += i5;
            this.n += (long) i5;
            return i5;
        }
        System.arraycopy(bArr2, i4, bArr, i, iMin);
        this.o += iMin;
        this.n += (long) iMin;
        return iMin;
    }

    @Override // com.aibrowser.runtime.ny4
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        a();
        long j = i2;
        long j2 = this.n + j;
        int i3 = this.k;
        int i4 = this.o;
        int i5 = i3 - i4;
        if (i2 < i5) {
            System.arraycopy(bArr, i, this.m, i4, i2);
            this.o += i2;
        } else {
            if (j2 > 2147483647L) {
                lw.u("RandomAccessBuffer overflow");
                return;
            }
            System.arraycopy(bArr, i, this.m, i4, i5);
            int i6 = i + i5;
            long j3 = i2 - i5;
            int i7 = ((int) j3) / i3;
            for (int i8 = 0; i8 < i7; i8++) {
                d();
                System.arraycopy(bArr, i6, this.m, this.o, i3);
                i6 += i3;
            }
            long j4 = j3 - (((long) i7) * ((long) i3));
            if (j4 >= 0) {
                d();
                if (j4 > 0) {
                    System.arraycopy(bArr, i6, this.m, this.o, (int) j4);
                }
                this.o = (int) j4;
            }
        }
        long j5 = this.n + j;
        this.n = j5;
        if (j5 > this.p) {
            this.p = j5;
        }
    }

    @Override // com.aibrowser.runtime.ty4
    public final void y(int i) throws IOException {
        a();
        a();
        seek(this.n - ((long) i));
    }

    @Override // com.aibrowser.runtime.ty4
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        a();
        if (this.n >= this.p) {
            return -1;
        }
        int iW = w(bArr, i, i2);
        while (iW < i2) {
            a();
            long j = this.p;
            a();
            if (((int) Math.min(j - this.n, 2147483647L)) <= 0) {
                break;
            }
            iW += w(bArr, i + iW, i2 - iW);
            if (this.o == this.k) {
                t();
            }
        }
        return iW;
    }

    @Override // com.aibrowser.runtime.ty4
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // com.aibrowser.runtime.ny4
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // com.aibrowser.runtime.ny4
    public final void write(int i) throws IOException {
        a();
        int i2 = this.o;
        int i3 = this.k;
        if (i2 >= i3) {
            if (this.n + ((long) i3) < 2147483647L) {
                d();
            } else {
                lw.u("RandomAccessBuffer overflow");
                return;
            }
        }
        byte[] bArr = this.m;
        int i4 = this.o;
        int i5 = i4 + 1;
        this.o = i5;
        bArr[i4] = (byte) i;
        long j = this.n + 1;
        this.n = j;
        if (j > this.p) {
            this.p = j;
        }
        if (i5 >= i3) {
            if (j + ((long) i3) < 2147483647L) {
                d();
            } else {
                lw.u("RandomAccessBuffer overflow");
            }
        }
    }
}
