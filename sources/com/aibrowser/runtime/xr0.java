package com.aibrowser.runtime;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class xr0 extends vn0 {
    public final FileInputStream m;
    public final byte[] n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;

    public xr0(FileInputStream fileInputStream) {
        super((byte) 1);
        this.t = Integer.MAX_VALUE;
        Charset charset = uo2.a;
        this.m = fileInputStream;
        this.n = new byte[4096];
        this.o = 0;
        this.q = 0;
        this.s = 0;
    }

    @Override // com.aibrowser.runtime.vn0
    public final int A() {
        return L();
    }

    @Override // com.aibrowser.runtime.vn0
    public final long B() {
        return M();
    }

    @Override // com.aibrowser.runtime.vn0
    public final boolean D(int i) throws aq2 {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                Q(8);
                return true;
            }
            if (i2 == 2) {
                Q(L());
                return true;
            }
            if (i2 == 3) {
                E();
                a(((i >>> 3) << 3) | 4);
                return true;
            }
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw aq2.b();
            }
            Q(4);
            return true;
        }
        int i4 = this.o - this.q;
        byte[] bArr = this.n;
        if (i4 >= 10) {
            while (i3 < 10) {
                int i5 = this.q;
                this.q = i5 + 1;
                if (bArr[i5] < 0) {
                    i3++;
                }
            }
            throw aq2.c();
        }
        while (i3 < 10) {
            if (this.q == this.o) {
                P(1);
            }
            int i6 = this.q;
            this.q = i6 + 1;
            if (bArr[i6] < 0) {
                i3++;
            }
        }
        throw aq2.c();
        return true;
    }

    public final byte[] G(int i) throws IOException {
        byte[] bArrH = H(i);
        if (bArrH != null) {
            return bArrH;
        }
        int i2 = this.q;
        int i3 = this.o;
        int length = i3 - i2;
        this.s += i3;
        this.q = 0;
        this.o = 0;
        ArrayList<byte[]> arrayListI = I(i - length);
        byte[] bArr = new byte[i];
        System.arraycopy(this.n, i2, bArr, 0, length);
        for (byte[] bArr2 : arrayListI) {
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    public final byte[] H(int i) throws IOException {
        if (i == 0) {
            return uo2.b;
        }
        if (i < 0) {
            throw aq2.d();
        }
        int i2 = this.s;
        int i3 = this.q;
        int i4 = i2 + i3 + i;
        if (i4 - Integer.MAX_VALUE > 0) {
            throw new aq2("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i5 = this.t;
        if (i4 > i5) {
            Q((i5 - i2) - i3);
            throw aq2.e();
        }
        int i6 = this.o - i3;
        int i7 = i - i6;
        FileInputStream fileInputStream = this.m;
        if (i7 >= 4096) {
            try {
                if (i7 > fileInputStream.available()) {
                    return null;
                }
            } catch (aq2 e) {
                e.k = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.n, this.q, bArr, 0, i6);
        this.s += this.o;
        this.q = 0;
        this.o = 0;
        while (i6 < i) {
            try {
                int i8 = fileInputStream.read(bArr, i6, i - i6);
                if (i8 == -1) {
                    throw aq2.e();
                }
                this.s += i8;
                i6 += i8;
            } catch (aq2 e2) {
                e2.k = true;
                throw e2;
            }
        }
        return bArr;
    }

    public final ArrayList I(int i) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int iMin = Math.min(i, 4096);
            byte[] bArr = new byte[iMin];
            int i2 = 0;
            while (i2 < iMin) {
                int i3 = this.m.read(bArr, i2, iMin - i2);
                if (i3 == -1) {
                    throw aq2.e();
                }
                this.s += i3;
                i2 += i3;
            }
            i -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int J() throws aq2 {
        int i = this.q;
        if (this.o - i < 4) {
            P(4);
            i = this.q;
        }
        this.q = i + 4;
        byte[] bArr = this.n;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public final long K() throws aq2 {
        int i = this.q;
        if (this.o - i < 8) {
            P(8);
            i = this.q;
        }
        this.q = i + 8;
        byte[] bArr = this.n;
        return ((((long) bArr[i + 1]) & 255) << 8) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    public final int L() {
        int i;
        int i2 = this.q;
        int i3 = this.o;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.n;
            byte b = bArr[i2];
            if (b >= 0) {
                this.q = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ b;
                if (i6 < 0) {
                    i = i6 ^ (-128);
                } else {
                    int i7 = i2 + 3;
                    int i8 = (bArr[i5] << 14) ^ i6;
                    if (i8 >= 0) {
                        i = i8 ^ 16256;
                    } else {
                        int i9 = i2 + 4;
                        int i10 = i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            i = (-2080896) ^ i10;
                        } else {
                            i7 = i2 + 5;
                            byte b2 = bArr[i9];
                            int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i9 = i2 + 6;
                                if (bArr[i7] < 0) {
                                    i7 = i2 + 7;
                                    if (bArr[i9] < 0) {
                                        i9 = i2 + 8;
                                        if (bArr[i7] < 0) {
                                            i7 = i2 + 9;
                                            if (bArr[i9] < 0) {
                                                int i12 = i2 + 10;
                                                if (bArr[i7] >= 0) {
                                                    i5 = i12;
                                                    i = i11;
                                                }
                                            }
                                        }
                                    }
                                }
                                i = i11;
                            }
                            i = i11;
                        }
                        i5 = i9;
                    }
                    i5 = i7;
                }
                this.q = i5;
                return i;
            }
        }
        return (int) N();
    }

    public final long M() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.q;
        int i2 = this.o;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.n;
            byte b = bArr[i];
            if (b >= 0) {
                this.q = i3;
                return b;
            }
            if (i2 - i3 >= 9) {
                int i4 = i + 2;
                int i5 = (bArr[i3] << 7) ^ b;
                if (i5 < 0) {
                    j = i5 ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = (bArr[i4] << 14) ^ i5;
                    if (i7 >= 0) {
                        j = i7 ^ 16256;
                        i4 = i6;
                    } else {
                        int i8 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            j4 = (-2080896) ^ i9;
                        } else {
                            long j5 = i9;
                            i4 = i + 5;
                            long j6 = j5 ^ (((long) bArr[i8]) << 28);
                            if (j6 >= 0) {
                                j3 = 266354560;
                            } else {
                                i8 = i + 6;
                                long j7 = j6 ^ (((long) bArr[i4]) << 35);
                                if (j7 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    i4 = i + 7;
                                    j6 = j7 ^ (((long) bArr[i8]) << 42);
                                    if (j6 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        i8 = i + 8;
                                        j7 = j6 ^ (((long) bArr[i4]) << 49);
                                        if (j7 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            i4 = i + 9;
                                            long j8 = (j7 ^ (((long) bArr[i8]) << 56)) ^ 71499008037633920L;
                                            if (j8 < 0) {
                                                int i10 = i + 10;
                                                if (bArr[i4] >= 0) {
                                                    i4 = i10;
                                                }
                                            }
                                            j = j8;
                                        }
                                    }
                                }
                                j4 = j2 ^ j7;
                            }
                            j = j3 ^ j6;
                        }
                        i4 = i8;
                        j = j4;
                    }
                }
                this.q = i4;
                return j;
            }
        }
        return N();
    }

    public final long N() throws aq2 {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.q == this.o) {
                P(1);
            }
            int i2 = this.q;
            this.q = i2 + 1;
            byte b = this.n[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        throw aq2.c();
    }

    public final void O() {
        int i = this.o + this.p;
        this.o = i;
        int i2 = this.s + i;
        int i3 = this.t;
        if (i2 <= i3) {
            this.p = 0;
            return;
        }
        int i4 = i2 - i3;
        this.p = i4;
        this.o = i - i4;
    }

    public final void P(int i) throws aq2 {
        if (R(i)) {
            return;
        }
        if (i <= (Integer.MAX_VALUE - this.s) - this.q) {
            throw aq2.e();
        }
        throw new aq2("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public final void Q(int i) throws aq2 {
        int i2 = this.o;
        int i3 = this.q;
        int i4 = i2 - i3;
        if (i <= i4 && i >= 0) {
            this.q = i3 + i;
            return;
        }
        FileInputStream fileInputStream = this.m;
        if (i < 0) {
            throw aq2.d();
        }
        int i5 = this.s;
        int i6 = i5 + i3;
        int i7 = i6 + i;
        int i8 = this.t;
        if (i7 > i8) {
            Q((i8 - i5) - i3);
            throw aq2.e();
        }
        this.s = i6;
        this.o = 0;
        this.q = 0;
        while (i4 < i) {
            long j = i - i4;
            try {
                try {
                    long jSkip = fileInputStream.skip(j);
                    if (jSkip < 0 || jSkip > j) {
                        throw new IllegalStateException(fileInputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i4 += (int) jSkip;
                    }
                } catch (aq2 e) {
                    e.k = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.s += i4;
                O();
                throw th;
            }
        }
        this.s += i4;
        O();
        if (i4 >= i) {
            return;
        }
        int i9 = this.o;
        int i10 = i9 - this.q;
        this.q = i9;
        P(1);
        while (true) {
            int i11 = i - i10;
            int i12 = this.o;
            if (i11 <= i12) {
                this.q = i11;
                return;
            } else {
                i10 += i12;
                this.q = i12;
                P(1);
            }
        }
    }

    public final boolean R(int i) throws IOException {
        FileInputStream fileInputStream = this.m;
        int i2 = this.q;
        int i3 = i2 + i;
        int i4 = this.o;
        if (i3 <= i4) {
            lw.r(ps4.i("refillBuffer() called when ", i, " bytes were already available in buffer"));
            return false;
        }
        int i5 = this.s;
        if (i <= (Integer.MAX_VALUE - i5) - i2 && i5 + i2 + i <= this.t) {
            byte[] bArr = this.n;
            if (i2 > 0) {
                if (i4 > i2) {
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                i5 = this.s + i2;
                this.s = i5;
                i4 = this.o - i2;
                this.o = i4;
                this.q = 0;
            }
            try {
                int i6 = fileInputStream.read(bArr, i4, Math.min(bArr.length - i4, (Integer.MAX_VALUE - i5) - i4));
                if (i6 == 0 || i6 < -1 || i6 > bArr.length) {
                    throw new IllegalStateException(fileInputStream.getClass() + "#read(byte[]) returned invalid result: " + i6 + "\nThe InputStream implementation is buggy.");
                }
                if (i6 > 0) {
                    this.o += i6;
                    O();
                    if (this.o >= i) {
                        return true;
                    }
                    return R(i);
                }
            } catch (aq2 e) {
                e.k = true;
                throw e;
            }
        }
        return false;
    }

    @Override // com.aibrowser.runtime.vn0
    public final void a(int i) throws aq2 {
        if (this.r != i) {
            throw new aq2("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.aibrowser.runtime.vn0
    public final int c() {
        return this.s + this.q;
    }

    @Override // com.aibrowser.runtime.vn0
    public final boolean d() {
        return this.q == this.o && !R(1);
    }

    @Override // com.aibrowser.runtime.vn0
    public final void i(int i) {
        this.t = i;
        O();
    }

    @Override // com.aibrowser.runtime.vn0
    public final int j(int i) throws aq2 {
        if (i < 0) {
            throw aq2.d();
        }
        int i2 = this.s + this.q + i;
        if (i2 < 0) {
            throw new aq2("Failed to parse the message.");
        }
        int i3 = this.t;
        if (i2 > i3) {
            throw aq2.e();
        }
        this.t = i2;
        O();
        return i3;
    }

    @Override // com.aibrowser.runtime.vn0
    public final boolean k() {
        return M() != 0;
    }

    @Override // com.aibrowser.runtime.vn0
    public final uf0 l() throws IOException {
        int iL = L();
        int i = this.o;
        int i2 = this.q;
        int i3 = i - i2;
        byte[] bArr = this.n;
        if (iL <= i3 && iL > 0) {
            uf0 uf0VarC = uf0.c(bArr, i2, iL);
            this.q += iL;
            return uf0VarC;
        }
        if (iL == 0) {
            return uf0.m;
        }
        if (iL < 0) {
            throw aq2.d();
        }
        byte[] bArrH = H(iL);
        if (bArrH != null) {
            return uf0.c(bArrH, 0, bArrH.length);
        }
        int i4 = this.q;
        int i5 = this.o;
        int length = i5 - i4;
        this.s += i5;
        this.q = 0;
        this.o = 0;
        ArrayList<byte[]> arrayListI = I(iL - length);
        byte[] bArr2 = new byte[iL];
        System.arraycopy(bArr, i4, bArr2, 0, length);
        for (byte[] bArr3 : arrayListI) {
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        uf0 uf0Var = uf0.m;
        return new uf0(bArr2);
    }

    @Override // com.aibrowser.runtime.vn0
    public final double m() {
        return Double.longBitsToDouble(K());
    }

    @Override // com.aibrowser.runtime.vn0
    public final int n() {
        return L();
    }

    @Override // com.aibrowser.runtime.vn0
    public final int o() {
        return J();
    }

    @Override // com.aibrowser.runtime.vn0
    public final long p() {
        return K();
    }

    @Override // com.aibrowser.runtime.vn0
    public final float q() {
        return Float.intBitsToFloat(J());
    }

    @Override // com.aibrowser.runtime.vn0
    public final int r() {
        return L();
    }

    @Override // com.aibrowser.runtime.vn0
    public final long s() {
        return M();
    }

    @Override // com.aibrowser.runtime.vn0
    public final int t() {
        return J();
    }

    @Override // com.aibrowser.runtime.vn0
    public final long u() {
        return K();
    }

    @Override // com.aibrowser.runtime.vn0
    public final int v() {
        int iL = L();
        return (-(iL & 1)) ^ (iL >>> 1);
    }

    @Override // com.aibrowser.runtime.vn0
    public final long w() {
        long jM = M();
        return (-(jM & 1)) ^ (jM >>> 1);
    }

    @Override // com.aibrowser.runtime.vn0
    public final String x() throws aq2 {
        int iL = L();
        byte[] bArr = this.n;
        if (iL > 0) {
            int i = this.o;
            int i2 = this.q;
            if (iL <= i - i2) {
                String str = new String(bArr, i2, iL, uo2.a);
                this.q += iL;
                return str;
            }
        }
        if (iL == 0) {
            return "";
        }
        if (iL < 0) {
            throw aq2.d();
        }
        if (iL > this.o) {
            return new String(G(iL), uo2.a);
        }
        P(iL);
        String str2 = new String(bArr, this.q, iL, uo2.a);
        this.q += iL;
        return str2;
    }

    @Override // com.aibrowser.runtime.vn0
    public final String y() throws IOException {
        int iL = L();
        int i = this.q;
        int i2 = this.o;
        int i3 = i2 - i;
        byte[] bArrG = this.n;
        if (iL <= i3 && iL > 0) {
            this.q = i + iL;
        } else {
            if (iL == 0) {
                return "";
            }
            if (iL < 0) {
                throw aq2.d();
            }
            i = 0;
            if (iL <= i2) {
                P(iL);
                this.q = iL;
            } else {
                bArrG = G(iL);
            }
        }
        return so6.a.p(bArrG, i, iL);
    }

    @Override // com.aibrowser.runtime.vn0
    public final int z() throws aq2 {
        if (d()) {
            this.r = 0;
            return 0;
        }
        int iL = L();
        this.r = iL;
        if ((iL >>> 3) != 0) {
            return iL;
        }
        throw new aq2("Protocol message contained an invalid tag (zero).");
    }
}
