package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class wr0 extends vn0 {
    public final byte[] m;
    public int n;
    public int o;
    public int p;
    public final int q;
    public int r;
    public int s;

    public wr0(byte[] bArr, int i, int i2, boolean z) {
        super((byte) 1);
        this.s = Integer.MAX_VALUE;
        this.m = bArr;
        this.n = i2 + i;
        this.p = i;
        this.q = i;
    }

    @Override // com.aibrowser.runtime.vn0
    public final int A() {
        return I();
    }

    @Override // com.aibrowser.runtime.vn0
    public final long B() {
        return J();
    }

    @Override // com.aibrowser.runtime.vn0
    public final boolean D(int i) throws aq2 {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                M(8);
                return true;
            }
            if (i2 == 2) {
                M(I());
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
            M(4);
            return true;
        }
        int i4 = this.n - this.p;
        byte[] bArr = this.m;
        if (i4 >= 10) {
            while (i3 < 10) {
                int i5 = this.p;
                this.p = i5 + 1;
                if (bArr[i5] < 0) {
                    i3++;
                }
            }
            throw aq2.c();
        }
        while (i3 < 10) {
            int i6 = this.p;
            if (i6 == this.n) {
                throw aq2.e();
            }
            this.p = i6 + 1;
            if (bArr[i6] < 0) {
                i3++;
            }
        }
        throw aq2.c();
        return true;
    }

    public final int G() throws aq2 {
        int i = this.p;
        if (this.n - i < 4) {
            throw aq2.e();
        }
        this.p = i + 4;
        byte[] bArr = this.m;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public final long H() throws aq2 {
        int i = this.p;
        if (this.n - i < 8) {
            throw aq2.e();
        }
        this.p = i + 8;
        byte[] bArr = this.m;
        return ((((long) bArr[i + 1]) & 255) << 8) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    public final int I() {
        int i;
        int i2 = this.p;
        int i3 = this.n;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.m;
            byte b = bArr[i2];
            if (b >= 0) {
                this.p = i4;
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
                this.p = i5;
                return i;
            }
        }
        return (int) K();
    }

    public final long J() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.p;
        int i2 = this.n;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.m;
            byte b = bArr[i];
            if (b >= 0) {
                this.p = i3;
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
                this.p = i4;
                return j;
            }
        }
        return K();
    }

    public final long K() throws aq2 {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            int i2 = this.p;
            if (i2 == this.n) {
                throw aq2.e();
            }
            this.p = i2 + 1;
            byte b = this.m[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        throw aq2.c();
    }

    public final void L() {
        int i = this.n + this.o;
        this.n = i;
        int i2 = i - this.q;
        int i3 = this.s;
        if (i2 <= i3) {
            this.o = 0;
            return;
        }
        int i4 = i2 - i3;
        this.o = i4;
        this.n = i - i4;
    }

    public final void M(int i) throws aq2 {
        if (i >= 0) {
            int i2 = this.n;
            int i3 = this.p;
            if (i <= i2 - i3) {
                this.p = i3 + i;
                return;
            }
        }
        if (i >= 0) {
            throw aq2.e();
        }
        throw aq2.d();
    }

    @Override // com.aibrowser.runtime.vn0
    public final void a(int i) throws aq2 {
        if (this.r != i) {
            throw new aq2("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.aibrowser.runtime.vn0
    public final int c() {
        return this.p - this.q;
    }

    @Override // com.aibrowser.runtime.vn0
    public final boolean d() {
        return this.p == this.n;
    }

    @Override // com.aibrowser.runtime.vn0
    public final void i(int i) {
        this.s = i;
        L();
    }

    @Override // com.aibrowser.runtime.vn0
    public final int j(int i) {
        if (i < 0) {
            throw aq2.d();
        }
        int iC = c() + i;
        if (iC < 0) {
            throw new aq2("Failed to parse the message.");
        }
        int i2 = this.s;
        if (iC > i2) {
            throw aq2.e();
        }
        this.s = iC;
        L();
        return i2;
    }

    @Override // com.aibrowser.runtime.vn0
    public final boolean k() {
        return J() != 0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    @Override // com.aibrowser.runtime.vn0
    public final uf0 l() throws aq2 {
        byte[] bArrCopyOfRange;
        int I = I();
        byte[] bArr = this.m;
        if (I > 0) {
            int i = this.n;
            int i2 = this.p;
            if (I <= i - i2) {
                uf0 uf0VarC = uf0.c(bArr, i2, I);
                this.p += I;
                return uf0VarC;
            }
        }
        if (I == 0) {
            return uf0.m;
        }
        if (I > 0) {
            int i3 = this.n;
            int i4 = this.p;
            if (I <= i3 - i4) {
                int i5 = I + i4;
                this.p = i5;
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i4, i5);
            } else {
                if (I <= 0) {
                    throw aq2.e();
                }
                if (I == 0) {
                    throw aq2.d();
                }
                bArrCopyOfRange = uo2.b;
            }
        } else {
            if (I <= 0) {
                throw aq2.e();
            }
            if (I == 0) {
                throw aq2.d();
            }
            bArrCopyOfRange = uo2.b;
        }
        uf0 uf0Var = uf0.m;
        return new uf0(bArrCopyOfRange);
    }

    @Override // com.aibrowser.runtime.vn0
    public final double m() {
        return Double.longBitsToDouble(H());
    }

    @Override // com.aibrowser.runtime.vn0
    public final int n() {
        return I();
    }

    @Override // com.aibrowser.runtime.vn0
    public final int o() {
        return G();
    }

    @Override // com.aibrowser.runtime.vn0
    public final long p() {
        return H();
    }

    @Override // com.aibrowser.runtime.vn0
    public final float q() {
        return Float.intBitsToFloat(G());
    }

    @Override // com.aibrowser.runtime.vn0
    public final int r() {
        return I();
    }

    @Override // com.aibrowser.runtime.vn0
    public final long s() {
        return J();
    }

    @Override // com.aibrowser.runtime.vn0
    public final int t() {
        return G();
    }

    @Override // com.aibrowser.runtime.vn0
    public final long u() {
        return H();
    }

    @Override // com.aibrowser.runtime.vn0
    public final int v() {
        int I = I();
        return (-(I & 1)) ^ (I >>> 1);
    }

    @Override // com.aibrowser.runtime.vn0
    public final long w() {
        long J = J();
        return (-(J & 1)) ^ (J >>> 1);
    }

    @Override // com.aibrowser.runtime.vn0
    public final String x() throws aq2 {
        int I = I();
        if (I > 0) {
            int i = this.n;
            int i2 = this.p;
            if (I <= i - i2) {
                String str = new String(this.m, i2, I, uo2.a);
                this.p += I;
                return str;
            }
        }
        if (I == 0) {
            return "";
        }
        if (I < 0) {
            throw aq2.d();
        }
        throw aq2.e();
    }

    @Override // com.aibrowser.runtime.vn0
    public final String y() throws aq2 {
        int I = I();
        if (I > 0) {
            int i = this.n;
            int i2 = this.p;
            if (I <= i - i2) {
                String strP = so6.a.p(this.m, i2, I);
                this.p += I;
                return strP;
            }
        }
        if (I == 0) {
            return "";
        }
        if (I <= 0) {
            throw aq2.d();
        }
        throw aq2.e();
    }

    @Override // com.aibrowser.runtime.vn0
    public final int z() throws aq2 {
        if (d()) {
            this.r = 0;
            return 0;
        }
        int I = I();
        this.r = I;
        if ((I >>> 3) != 0) {
            return I;
        }
        throw new aq2("Protocol message contained an invalid tag (zero).");
    }
}
