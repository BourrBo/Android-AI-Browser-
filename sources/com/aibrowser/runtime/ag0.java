package com.aibrowser.runtime;

import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ag0 extends FilterInputStream {
    public static final zf0 C;
    public static final zf0 D;
    public static final sj3 E;
    public static final sj3 F;
    public static final sj3 G;
    public static final sj3 H;
    public final int k;
    public final byte[] l;
    public final boolean m;
    public final boolean n;
    public final int o;
    public int p;
    public int q;
    public int[] r;
    public int[] s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public static final short[][] y = {new short[]{2, 3}, new short[]{2, 3}, new short[]{2, 3}, new short[]{3}, new short[]{4, 5}, new short[]{4, 5, 7}, new short[]{4, 7}, new short[]{24}, new short[]{23, 24, 55, 8, 15}, new short[]{23, 24, 40, 55, 103, 104, 108, 8, 12, 13}, new short[]{18, 19, 20, 21, 22, 23, 28, 29, 30, 31, 36, 39, 40, 43, 44, 51, 52, 53, 55, 56, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 200, 201, 202, 203, 204, 205, 210, 211, 212, 213, 214, 215, 218, 219}, new short[]{74, 75, 76, 77, 82, 83, 84, 85, 90, 91, 100, 101, 108, 109, 114, 115, 116, 117, 118, 119}};
    public static final short[][] z = {new short[]{3, 2}, new short[]{1, 4}, new short[]{6, 5}, new short[]{7}, new short[]{9, 8}, new short[]{10, 11, 12}, new short[]{13, 14}, new short[]{15}, new short[]{16, 17, 0, 18, 64}, new short[]{24, 25, 23, 22, 19, 20, 21, 1792, 1856, 1920}, new short[]{1984, 2048, 2112, 2176, 2240, 2304, 2368, 2432, 2496, 2560, 52, 55, 56, 59, 60, 320, 384, 448, 53, 54, 50, 51, 44, 45, 46, 47, 57, 58, 61, 256, 48, 49, 62, 63, 30, 31, 32, 33, 40, 41, 128, 192, 26, 27, 28, 29, 34, 35, 36, 37, 38, 39, 42, 43}, new short[]{640, 704, 768, 832, 1280, 1344, 1408, 1472, 1536, 1600, 1664, 1728, 512, 576, 896, 960, 1024, 1088, 1152, 1216}};
    public static final short[][] A = {new short[]{7, 8, 11, 12, 14, 15}, new short[]{18, 19, 20, 27, 7, 8}, new short[]{23, 24, 42, 43, 3, 52, 53, 7, 8}, new short[]{19, 23, 24, 36, 39, 40, 43, 3, 55, 4, 8, 12}, new short[]{18, 19, 20, 21, 22, 23, 26, 27, 2, 36, 37, 40, 41, 42, 43, 44, 45, 3, 50, 51, 52, 53, 54, 55, 4, 74, 75, 5, 82, 83, 84, 85, 88, 89, 90, 91, 100, 101, 103, 104, 10, 11}, new short[]{152, 153, 154, 155, 204, 205, 210, 211, 212, 213, 214, 215, 216, 217, 218, 219}, new short[0], new short[]{8, 12, 13}, new short[]{18, 19, 20, 21, 22, 23, 28, 29, 30, 31}};
    public static final short[][] B = {new short[]{2, 3, 4, 5, 6, 7}, new short[]{128, 8, 9, 64, 10, 11}, new short[]{192, 1664, 16, 17, 13, 14, 15, 1, 12}, new short[]{26, 21, 28, 27, 18, 24, 25, 22, 256, 23, 20, 19}, new short[]{33, 34, 35, 36, 37, 38, 31, 32, 29, 53, 54, 39, 40, 41, 42, 43, 44, 30, 61, 62, 63, 0, 320, 384, 45, 59, 60, 46, 49, 50, 51, 52, 55, 56, 57, 58, 448, 512, 640, 576, 47, 48}, new short[]{1472, 1536, 1600, 1728, 704, 768, 832, 896, 960, 1024, 1088, 1152, 1216, 1280, 1344, 1408}, new short[0], new short[]{1792, 1856, 1920}, new short[]{1984, 2048, 2112, 2176, 2240, 2304, 2368, 2432, 2496, 2560}};

    static {
        zf0 zf0Var = new zf0();
        C = zf0Var;
        zf0Var.e = true;
        zf0Var.c = -2000;
        zf0 zf0Var2 = new zf0();
        D = zf0Var2;
        zf0Var2.c = -1000;
        zf0Var2.a = zf0Var2;
        zf0Var2.b = zf0Var;
        sj3 sj3Var = new sj3((byte) 6);
        G = sj3Var;
        try {
            sj3Var.q(0, zf0Var2);
            sj3Var.q(1, zf0Var);
            E = new sj3((byte) 6);
            for (int i = 0; i < 12; i++) {
                int i2 = 0;
                while (true) {
                    try {
                        short[] sArr = y[i];
                        if (i2 < sArr.length) {
                            E.p(i + 2, sArr[i2], z[i][i2]);
                            i2++;
                        }
                    } catch (IOException e) {
                        throw new AssertionError(e);
                    }
                }
            }
            sj3 sj3Var2 = E;
            sj3Var2.q(0, D);
            sj3Var2.q(1, C);
            F = new sj3((byte) 6);
            for (int i3 = 0; i3 < 9; i3++) {
                int i4 = 0;
                while (true) {
                    try {
                        short[] sArr2 = A[i3];
                        if (i4 < sArr2.length) {
                            F.p(i3 + 4, sArr2[i4], B[i3][i4]);
                            i4++;
                        }
                    } catch (IOException e2) {
                        throw new AssertionError(e2);
                    }
                }
            }
            sj3 sj3Var3 = F;
            sj3Var3.q(0, D);
            sj3Var3.q(1, C);
            sj3 sj3Var4 = new sj3((byte) 6);
            H = sj3Var4;
            try {
                sj3Var4.p(4, 1, -3000);
                sj3Var4.p(3, 1, -4000);
                sj3Var4.p(1, 1, 0);
                sj3Var4.p(3, 3, 1);
                sj3Var4.p(6, 3, 2);
                sj3Var4.p(7, 3, 3);
                sj3Var4.p(3, 2, -1);
                sj3Var4.p(6, 2, -2);
                sj3Var4.p(7, 2, -3);
            } catch (IOException e3) {
                throw new AssertionError(e3);
            }
        } catch (IOException e4) {
            throw new AssertionError(e4);
        }
    }

    public ag0(InputStream inputStream, int i, int i2, long j, boolean z2) {
        super(inputStream);
        this.v = 0;
        this.w = -1;
        this.x = -1;
        this.k = i;
        this.o = i2;
        this.l = new byte[(i + 7) / 8];
        int i3 = i + 2;
        this.r = new int[i3];
        this.s = new int[i3];
        if (i2 == 2) {
            this.n = z2;
            this.m = false;
        } else if (i2 == 3) {
            this.n = z2;
            this.m = (1 & j) != 0;
        } else {
            if (i2 != 4) {
                lw.n(ps4.h(i2, "Illegal parameter: "));
                throw null;
            }
            this.n = z2;
            this.m = false;
        }
    }

    public final void a() {
        int iJ = 0;
        this.u = 0;
        boolean z2 = true;
        do {
            iJ += z2 ? j(F) : j(E);
            int[] iArr = this.s;
            int i = this.u;
            this.u = i + 1;
            iArr[i] = iJ;
            z2 = !z2;
        } while (iJ < this.k);
    }

    public final void b() {
        int i;
        this.t = this.u;
        int[] iArr = this.s;
        this.s = this.r;
        this.r = iArr;
        int iJ = 0;
        this.u = 0;
        boolean z2 = true;
        while (true) {
            int i2 = this.k;
            if (iJ >= i2) {
                return;
            }
            zf0 zf0Var = (zf0) H.l;
            while (true) {
                zf0Var = w() ? zf0Var.b : zf0Var.a;
                if (zf0Var == null) {
                    break;
                }
                if (zf0Var.e) {
                    int i3 = zf0Var.c;
                    if (i3 == -4000) {
                        sj3 sj3Var = E;
                        sj3 sj3Var2 = F;
                        int iJ2 = j(z2 ? sj3Var2 : sj3Var) + iJ;
                        int[] iArr2 = this.s;
                        int i4 = this.u;
                        this.u = i4 + 1;
                        iArr2[i4] = iJ2;
                        if (!z2) {
                            sj3Var = sj3Var2;
                        }
                        iJ = j(sj3Var) + iJ2;
                        int[] iArr3 = this.s;
                        int i5 = this.u;
                        this.u = i5 + 1;
                        iArr3[i5] = iJ;
                        break;
                    }
                    if (i3 == -3000) {
                        int iT = t(iJ, z2) + 1;
                        if (iT < this.t) {
                            iJ = this.r[iT];
                            break;
                        } else {
                            iJ = i2;
                            break;
                        }
                    }
                    int iT2 = t(iJ, z2);
                    if (iT2 >= this.t || iT2 == -1) {
                        i = zf0Var.c;
                    } else {
                        i = this.r[iT2];
                        i2 = zf0Var.c;
                    }
                    iJ = i + i2;
                    int[] iArr4 = this.s;
                    int i6 = this.u;
                    iArr4[i6] = iJ;
                    this.u = i6 + 1;
                    z2 = !z2;
                    break;
                }
            }
        }
    }

    public final void d() throws IOException {
        int i;
        int i2;
        byte[] bArr;
        boolean z2 = this.n;
        int i3 = this.o;
        if (i3 == 2) {
            if (z2) {
                this.x = -1;
            }
            a();
        } else if (i3 == 3) {
            if (z2) {
                this.x = -1;
            }
            loop4: while (true) {
                zf0 zf0Var = (zf0) G.l;
                while (true) {
                    zf0Var = w() ? zf0Var.b : zf0Var.a;
                    if (zf0Var != null) {
                        if (zf0Var.e) {
                            break loop4;
                        }
                    }
                }
            }
            if (!this.m || w()) {
                a();
            } else {
                b();
            }
        } else if (i3 != 4) {
            lw.n(ps4.h(i3, "Illegal parameter: "));
            return;
        } else {
            if (z2) {
                this.x = -1;
            }
            b();
        }
        this.v = 0;
        int i4 = 0;
        int i5 = 0;
        boolean z3 = true;
        while (true) {
            int i6 = this.u;
            i = this.k;
            if (i4 > i6) {
                break;
            }
            int i7 = i4 != i6 ? this.s[i4] : i;
            if (i7 <= i) {
                i = i7;
            }
            int i8 = i5 / 8;
            while (true) {
                i2 = i5 % 8;
                bArr = this.l;
                if (i2 == 0 || i - i5 <= 0) {
                    break;
                }
                bArr[i8] = (byte) ((z3 ? 0 : 1 << (7 - i2)) | bArr[i8]);
                i5++;
            }
            if (i2 == 0) {
                i8 = i5 / 8;
                byte b = (byte) (z3 ? 0 : 255);
                while (i - i5 > 7) {
                    bArr[i8] = b;
                    i5 += 8;
                    i8++;
                }
            }
            while (i - i5 > 0) {
                int i9 = i5 % 8;
                if (i9 == 0) {
                    bArr[i8] = 0;
                }
                bArr[i8] = (byte) ((z3 ? 0 : 1 << (7 - i9)) | bArr[i8]);
                i5++;
            }
            z3 = !z3;
            i4++;
        }
        if (i5 == i) {
            this.p = (i5 + 7) / 8;
        } else {
            lw.u(ps4.g(i5, i, "Sum of run-lengths does not equal scan line width: ", " > "));
        }
    }

    public final int j(sj3 sj3Var) throws IOException {
        zf0 zf0Var = (zf0) sj3Var.l;
        int i = 0;
        while (true) {
            zf0Var = w() ? zf0Var.b : zf0Var.a;
            if (zf0Var == null) {
                lw.u("Unknown code in Huffman RLE stream");
                return 0;
            }
            if (zf0Var.e) {
                int i2 = zf0Var.c;
                i += i2;
                if (i2 < 64) {
                    return i2 >= 0 ? i : this.k;
                }
                zf0Var = (zf0) sj3Var.l;
            }
        }
    }

    public final void m() throws IOException {
        if (this.q >= this.p) {
            this.p = 0;
            try {
                d();
            } catch (EOFException e) {
                if (this.p != 0) {
                    throw e;
                }
                this.p = -1;
            } catch (ArrayIndexOutOfBoundsException e2) {
                throw new IOException("Malformed CCITT stream", e2);
            }
            this.q = 0;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.p;
        if (i3 < 0) {
            Arrays.fill(bArr, i, i + i2, (byte) 0);
            return i2;
        }
        if (this.q >= i3) {
            m();
            i3 = this.p;
            if (i3 < 0) {
                Arrays.fill(bArr, i, i + i2, (byte) 0);
                return i2;
            }
        }
        int iMin = Math.min(i3 - this.q, i2);
        System.arraycopy(this.l, this.q, bArr, i, iMin);
        this.q += iMin;
        return iMin;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        throw new IOException("mark/reset not supported");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        int i = this.p;
        if (i < 0) {
            return -1L;
        }
        if (this.q >= i) {
            m();
            i = this.p;
            if (i < 0) {
                return -1L;
            }
        }
        int iMin = (int) Math.min(i - this.q, j);
        this.q += iMin;
        return iMin;
    }

    public final int t(int i, boolean z2) {
        int i2 = (this.v & (-2)) + (!z2 ? 1 : 0);
        if (i2 > 2) {
            i2 -= 2;
        }
        if (i == 0) {
            return i2;
        }
        while (i2 < this.t) {
            if (i < this.r[i2]) {
                this.v = i2;
                return i2;
            }
            i2 += 2;
        }
        return -1;
    }

    public final boolean w() throws IOException {
        int i = this.x;
        if (i < 0 || i > 7) {
            int i2 = ((FilterInputStream) this).in.read();
            this.w = i2;
            if (i2 == -1) {
                throw new EOFException("Unexpected end of Huffman RLE stream");
            }
            this.x = 0;
            i = 0;
        }
        int i3 = this.w;
        boolean z2 = (i3 & 128) != 0;
        this.w = i3 << 1;
        this.x = i + 1;
        return z2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i = this.p;
        if (i < 0) {
            return 0;
        }
        if (this.q >= i) {
            m();
            if (this.p < 0) {
                return 0;
            }
        }
        int i2 = this.q;
        this.q = i2 + 1;
        return this.l[i2] & 255;
    }
}
