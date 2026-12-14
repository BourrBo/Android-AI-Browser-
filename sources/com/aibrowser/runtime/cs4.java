package com.aibrowser.runtime;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cs4 extends FilterOutputStream {
    public int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final boolean p;
    public byte[] q;
    public byte[] r;
    public int s;
    public boolean t;

    public cs4(OutputStream outputStream, int i, int i2, int i3, int i4) {
        super(outputStream);
        this.s = 0;
        this.t = false;
        this.k = i;
        this.l = i2;
        this.m = i3;
        this.n = i4;
        int i5 = (((i2 * i3) * i4) + 7) / 8;
        this.o = i5;
        this.p = i >= 10;
        this.q = new byte[i5];
        this.r = new byte[i5];
    }

    public final void a() throws IOException {
        int i = this.k;
        byte[] bArr = this.q;
        byte[] bArr2 = this.r;
        if (i != 1) {
            int i2 = this.l;
            int i3 = this.m;
            int i4 = ((i2 * i3) + 7) / 8;
            int length = bArr.length;
            if (i != 2) {
                switch (i) {
                    case 11:
                        for (int i5 = i4; i5 < length; i5++) {
                            bArr[i5] = (byte) (bArr[i5] + bArr[i5 - i4]);
                        }
                        break;
                    case lo8.c /* 12 */:
                        for (int i6 = 0; i6 < length; i6++) {
                            bArr[i6] = (byte) (((bArr[i6] & 255) + (bArr2[i6] & 255)) & 255);
                        }
                        break;
                    case 13:
                        for (int i7 = 0; i7 < length; i7++) {
                            int i8 = i7 - i4;
                            bArr[i7] = (byte) (((((i8 >= 0 ? bArr[i8] & 255 : 0) + (bArr2[i7] & 255)) / 2) + (bArr[i7] & 255)) & 255);
                        }
                        break;
                    case 14:
                        for (int i9 = 0; i9 < length; i9++) {
                            int i10 = bArr[i9] & 255;
                            int i11 = i9 - i4;
                            int i12 = i11 >= 0 ? bArr[i11] & 255 : 0;
                            int i13 = bArr2[i9] & 255;
                            int i14 = i11 >= 0 ? bArr2[i11] & 255 : 0;
                            int i15 = (i12 + i13) - i14;
                            int iAbs = Math.abs(i15 - i12);
                            int iAbs2 = Math.abs(i15 - i13);
                            int iAbs3 = Math.abs(i15 - i14);
                            if (iAbs <= iAbs2 && iAbs <= iAbs3) {
                                bArr[i9] = (byte) ((i10 + i12) & 255);
                            } else if (iAbs2 <= iAbs3) {
                                bArr[i9] = (byte) ((i10 + i13) & 255);
                            } else {
                                bArr[i9] = (byte) ((i10 + i14) & 255);
                            }
                        }
                        break;
                }
            } else if (i3 == 8) {
                for (int i16 = i4; i16 < length; i16++) {
                    bArr[i16] = (byte) ((bArr[i16] & 255) + (bArr[i16 - i4] & 255));
                }
            } else if (i3 == 16) {
                for (int i17 = i4; i17 < length - 1; i17 += 2) {
                    int i18 = i17 + 1;
                    int i19 = i17 - i4;
                    int i20 = ((bArr[i19] & 255) << 8) + (bArr[i19 + 1] & 255) + ((bArr[i17] & 255) << 8) + (bArr[i18] & 255);
                    bArr[i17] = (byte) ((i20 >> 8) & 255);
                    bArr[i18] = (byte) (i20 & 255);
                }
            } else if (i3 == 1 && i2 == 1) {
                for (int i21 = 0; i21 < length; i21++) {
                    int i22 = 7;
                    while (i22 >= 0) {
                        int i23 = bArr[i21];
                        int i24 = (i23 >> i22) & 1;
                        if (i21 != 0 || i22 != 7) {
                            if (((i24 + ((i22 == 7 ? bArr[i21 - 1] : i23 >> (i22 + 1)) & 1)) & 1) == 0) {
                                bArr[i21] = (byte) (i23 & (~(1 << i22)));
                            } else {
                                bArr[i21] = (byte) (i23 | (1 << i22));
                            }
                        }
                        i22--;
                    }
                }
            } else {
                int i25 = this.n * i2;
                for (int i26 = i2; i26 < i25; i26++) {
                    int i27 = i26 * i3;
                    int i28 = i27 / 8;
                    int i29 = (8 - (i27 % 8)) - i3;
                    int i30 = (i26 - i2) * i3;
                    int i31 = bArr[i28];
                    int i32 = (1 << i3) - 1;
                    bArr[i28] = (byte) ((((((i31 >>> i29) & i32) + ((bArr[i30 / 8] >>> ((8 - (i30 % 8)) - i3)) & i32)) & i32) << i29) | (((~(i32 << i29)) & i31) == true ? 1 : 0));
                }
            }
        }
        ((FilterOutputStream) this).out.write(this.q);
        byte[] bArr3 = this.r;
        this.r = this.q;
        this.q = bArr3;
        this.s = 0;
        this.t = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        int i = this.s;
        if (i > 0) {
            Arrays.fill(this.q, i, this.o, (byte) 0);
            a();
        }
        super.flush();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        int i3 = i2 + i;
        while (i < i3) {
            if (this.p && this.s == 0 && !this.t) {
                this.k = bArr[i] + 10;
                i++;
                this.t = true;
            } else {
                int iMin = Math.min(this.o - this.s, i3 - i);
                System.arraycopy(bArr, i, this.q, this.s, iMin);
                int i4 = this.s + iMin;
                this.s = i4;
                i += iMin;
                if (i4 == this.q.length) {
                    a();
                }
            }
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) {
        throw new UnsupportedOperationException("Not supported");
    }
}
