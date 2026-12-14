package com.aibrowser.runtime;

import java.io.IOException;
import java.io.OutputStream;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bg0 extends OutputStream {
    public static final pg0[] A;
    public static final pg0[] x = new pg0[64];
    public static final pg0[] y = new pg0[40];
    public static final pg0[] z;
    public final byte[] l;
    public final int m;
    public final int n;
    public final int o;
    public int[] p;
    public int[] q;
    public final OutputStream w;
    public int k = 0;
    public int r = 0;
    public int s = 0;
    public int t = 0;
    public byte u = 0;
    public byte v = 0;

    static {
        int i = 0;
        while (true) {
            short[][] sArr = ag0.y;
            if (i >= 9) {
                break;
            }
            int i2 = i + 4;
            int i3 = 0;
            while (true) {
                short[] sArr2 = ag0.A[i];
                if (i3 < sArr2.length) {
                    short s = ag0.B[i][i3];
                    short s2 = sArr2[i3];
                    if (s < 64) {
                        x[s] = new pg0(s2, i2);
                    } else {
                        y[(s / 64) - 1] = new pg0(s2, i2);
                    }
                    i3++;
                }
            }
            i++;
        }
        z = new pg0[64];
        A = new pg0[40];
        int i4 = 0;
        while (true) {
            short[][] sArr3 = ag0.y;
            if (i4 >= 12) {
                return;
            }
            int i5 = i4 + 2;
            int i6 = 0;
            while (true) {
                short[] sArr4 = ag0.y[i4];
                if (i6 < sArr4.length) {
                    short s3 = ag0.z[i4][i6];
                    short s4 = sArr4[i6];
                    if (s3 < 64) {
                        z[s3] = new pg0(s4, i5);
                    } else {
                        A[(s3 / 64) - 1] = new pg0(s4, i5);
                    }
                    i6++;
                }
            }
            i4++;
        }
    }

    public bg0(OutputStream outputStream, int i, int i2) {
        this.w = outputStream;
        this.n = i;
        this.o = i2;
        this.q = new int[i];
        this.p = new int[i];
        int i3 = (i + 7) / 8;
        this.m = i3;
        this.l = new byte[i3];
    }

    public final void a(int i, int i2) throws IOException {
        for (int i3 = 0; i3 < i2; i3++) {
            byte b = (byte) ((((i >> ((i2 - i3) - 1)) & 1) == 1 ? 1 << (7 - (this.v % 8)) : 0) | this.u);
            this.u = b;
            byte b2 = (byte) (this.v + 1);
            this.v = b2;
            if (b2 == 8) {
                this.w.write(b);
                this.u = (byte) 0;
                this.v = (byte) 0;
            }
        }
    }

    public final void b(int i, boolean z2) throws IOException {
        int length = i / 64;
        pg0[] pg0VarArr = z2 ? y : A;
        while (length > 0) {
            if (length >= pg0VarArr.length) {
                a(pg0VarArr[pg0VarArr.length - 1].b, pg0VarArr[pg0VarArr.length - 1].c);
                length -= pg0VarArr.length;
            } else {
                pg0 pg0Var = pg0VarArr[length - 1];
                a(pg0Var.b, pg0Var.c);
                length = 0;
            }
        }
        pg0 pg0Var2 = z2 ? x[i % 64] : z[i % 64];
        a(pg0Var2.b, pg0Var2.c);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.w.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        this.w.flush();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        int i2;
        int i3 = this.k;
        byte[] bArr = this.l;
        bArr[i3] = (byte) i;
        int i4 = i3 + 1;
        this.k = i4;
        if (i4 == this.m) {
            this.r++;
            int[] iArr = this.q;
            this.q = this.p;
            this.p = iArr;
            this.t = this.s;
            this.s = 0;
            boolean z2 = true;
            int i5 = 0;
            while (true) {
                i2 = this.n;
                if (i5 >= i2) {
                    break;
                }
                if ((((bArr[i5 / 8] >> (7 - (i5 % 8))) & 1) == 1) == z2) {
                    int[] iArr2 = this.p;
                    int i6 = this.s;
                    iArr2[i6] = i5;
                    this.s = i6 + 1;
                    z2 = !z2;
                }
                i5++;
            }
            boolean z3 = true;
            int i7 = 0;
            while (i7 < i2) {
                int[] iArr3 = {i2, i2};
                int i8 = 0;
                while (true) {
                    int i9 = this.s;
                    if (i8 < i9) {
                        int[] iArr4 = this.p;
                        int i10 = iArr4[i8];
                        if (i7 < i10 || (i7 == 0 && z3)) {
                            iArr3[0] = i10;
                            int i11 = i8 + 1;
                            if (i11 < i9) {
                                iArr3[1] = iArr4[i11];
                            }
                        } else {
                            i8++;
                        }
                    }
                }
                int[] iArr5 = {i2, i2};
                boolean z4 = !z3;
                ?? r9 = z4;
                while (true) {
                    int i12 = this.t;
                    if (r9 < i12) {
                        int[] iArr6 = this.q;
                        int i13 = iArr6[r9];
                        if (i13 > i7 || (i7 == 0 && r9 == 0)) {
                            iArr5[0] = i13;
                            int i14 = r9 + 1;
                            if (i14 < i12) {
                                iArr5[1] = iArr6[i14];
                            }
                        } else {
                            r9 += 2;
                        }
                    }
                }
                int i15 = iArr3[0];
                int i16 = i15 - iArr5[0];
                if (i15 > iArr5[1]) {
                    a(1, 4);
                    i7 = iArr5[1];
                } else if (i16 > 3 || i16 < -3) {
                    a(1, 3);
                    b(iArr3[0] - i7, z3);
                    b(iArr3[1] - iArr3[0], z4);
                    i7 = iArr3[1];
                } else {
                    switch (i16) {
                        case -3:
                            a(2, 7);
                            break;
                        case -2:
                            a(2, 6);
                            break;
                        case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                            a(2, 3);
                            break;
                        case 0:
                            a(1, 1);
                            break;
                        case 1:
                            a(3, 3);
                            break;
                        case 2:
                            a(3, 6);
                            break;
                        case 3:
                            a(3, 7);
                            break;
                    }
                    i7 = iArr5[0] + i16;
                    z3 = z4;
                }
            }
            if (this.r == this.o) {
                a(1, 12);
                a(1, 12);
                if (this.v != 0) {
                    this.w.write(this.u);
                }
                this.u = (byte) 0;
                this.v = (byte) 0;
            }
            this.k = 0;
        }
    }
}
