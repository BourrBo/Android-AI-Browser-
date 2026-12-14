package com.aibrowser.runtime;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class id0 implements wd0, vd0, Cloneable, ByteChannel {
    public xj5 k;
    public long l;

    @Override // com.aibrowser.runtime.vd0
    public final /* bridge */ /* synthetic */ vd0 A(String str) {
        q0(str);
        return this;
    }

    @Override // com.aibrowser.runtime.wd0
    public final String C(Charset charset) {
        charset.getClass();
        return f0(this.l, charset);
    }

    public final long D(xf0 xf0Var) {
        int i;
        int i2;
        xf0Var.getClass();
        xj5 xj5Var = this.k;
        if (xj5Var == null) {
            return -1L;
        }
        long j = this.l;
        long j2 = 0;
        if (j < 0) {
            while (j > 0) {
                xj5Var = xj5Var.g;
                xj5Var.getClass();
                j -= (long) (xj5Var.c - xj5Var.b);
            }
            if (xf0Var.d() == 2) {
                byte bI = xf0Var.i(0);
                byte bI2 = xf0Var.i(1);
                while (j < this.l) {
                    byte[] bArr = xj5Var.a;
                    i = (int) ((((long) xj5Var.b) + j2) - j);
                    int i3 = xj5Var.c;
                    while (true) {
                        if (i >= i3) {
                            j2 = ((long) (xj5Var.c - xj5Var.b)) + j;
                            xj5Var = xj5Var.f;
                            xj5Var.getClass();
                            j = j2;
                        } else {
                            byte b = bArr[i];
                            if (b == bI || b == bI2) {
                                i2 = xj5Var.b;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                return -1L;
            }
            byte[] bArrH = xf0Var.h();
            while (j < this.l) {
                byte[] bArr2 = xj5Var.a;
                i = (int) ((((long) xj5Var.b) + j2) - j);
                int i4 = xj5Var.c;
                while (true) {
                    if (i < i4) {
                        byte b2 = bArr2[i];
                        int length = bArrH.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length) {
                                i++;
                            } else if (b2 == bArrH[i5]) {
                                i2 = xj5Var.b;
                            } else {
                                i5++;
                            }
                        }
                    } else {
                        j2 = ((long) (xj5Var.c - xj5Var.b)) + j;
                        xj5Var = xj5Var.f;
                        xj5Var.getClass();
                        j = j2;
                    }
                }
            }
            return -1L;
        }
        j = 0;
        while (true) {
            long j3 = ((long) (xj5Var.c - xj5Var.b)) + j;
            if (j3 > 0) {
                break;
            }
            xj5Var = xj5Var.f;
            xj5Var.getClass();
            j = j3;
        }
        if (xf0Var.d() == 2) {
            byte bI3 = xf0Var.i(0);
            byte bI4 = xf0Var.i(1);
            while (j < this.l) {
                byte[] bArr3 = xj5Var.a;
                i = (int) ((((long) xj5Var.b) + j2) - j);
                int i6 = xj5Var.c;
                while (true) {
                    if (i >= i6) {
                        j2 = ((long) (xj5Var.c - xj5Var.b)) + j;
                        xj5Var = xj5Var.f;
                        xj5Var.getClass();
                        j = j2;
                    } else {
                        byte b3 = bArr3[i];
                        if (b3 == bI3 || b3 == bI4) {
                            i2 = xj5Var.b;
                        } else {
                            i++;
                        }
                    }
                }
            }
            return -1L;
        }
        byte[] bArrH2 = xf0Var.h();
        while (j < this.l) {
            byte[] bArr4 = xj5Var.a;
            i = (int) ((((long) xj5Var.b) + j2) - j);
            int i7 = xj5Var.c;
            while (true) {
                if (i < i7) {
                    byte b4 = bArr4[i];
                    int length2 = bArrH2.length;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= length2) {
                            i++;
                        } else if (b4 == bArrH2[i8]) {
                            i2 = xj5Var.b;
                        } else {
                            i8++;
                        }
                    }
                } else {
                    j2 = ((long) (xj5Var.c - xj5Var.b)) + j;
                    xj5Var = xj5Var.f;
                    xj5Var.getClass();
                    j = j2;
                }
            }
        }
        return -1L;
        return ((long) (i - i2)) + j;
    }

    @Override // com.aibrowser.runtime.vd0
    public final long E(ow5 ow5Var) {
        ow5Var.getClass();
        long j = 0;
        while (true) {
            long jL = ow5Var.l(this, 8192L);
            if (jL == -1) {
                return j;
            }
            j += jL;
        }
    }

    public final boolean G(xf0 xf0Var) {
        xj5 xj5Var;
        boolean z;
        long j;
        long j2;
        long j3;
        xf0Var.getClass();
        int iD = xf0Var.d();
        if (iD >= 0) {
            long j4 = iD;
            if (j4 <= this.l && iD <= xf0Var.d()) {
                if (iD != 0) {
                    byte[] bArr = b.a;
                    hw7.b(xf0Var.d(), 0L, j4);
                    if (iD <= 0) {
                        lw.n("byteCount == 0");
                        return false;
                    }
                    long j5 = this.l;
                    long j6 = 1;
                    long j7 = 1 > j5 ? j5 : 1L;
                    if (0 == j7 || (xj5Var = this.k) == null) {
                        j3 = -1;
                        z = false;
                    } else if (j5 < 0) {
                        while (j5 > 0) {
                            xj5Var = xj5Var.g;
                            xj5Var.getClass();
                            j5 -= (long) (xj5Var.c - xj5Var.b);
                            j6 = j6;
                        }
                        long j8 = j6;
                        z = false;
                        byte[] bArrH = xf0Var.h();
                        byte b = bArrH[0];
                        long jMin = Math.min(j7, (this.l - j4) + j8);
                        long j9 = 0;
                        while (true) {
                            if (j5 < jMin) {
                                byte[] bArr2 = xj5Var.a;
                                j = j5;
                                int iMin = (int) Math.min(xj5Var.c, (((long) xj5Var.b) + jMin) - j5);
                                int i = (int) ((((long) xj5Var.b) + j9) - j);
                                while (true) {
                                    if (i >= iMin) {
                                        j9 = j + ((long) (xj5Var.c - xj5Var.b));
                                        xj5Var = xj5Var.f;
                                        xj5Var.getClass();
                                        j5 = j9;
                                    } else if (bArr2[i] == b && b.a(xj5Var, i + 1, bArrH, 1, iD)) {
                                        j2 = i - xj5Var.b;
                                        j3 = j2 + j;
                                    } else {
                                        i++;
                                    }
                                }
                            } else {
                                j3 = -1;
                            }
                        }
                    } else {
                        z = false;
                        long j10 = 0;
                        while (true) {
                            long j11 = ((long) (xj5Var.c - xj5Var.b)) + j10;
                            if (j11 > 0) {
                                break;
                            }
                            xj5Var = xj5Var.f;
                            xj5Var.getClass();
                            j10 = j11;
                        }
                        byte[] bArrH2 = xf0Var.h();
                        byte b2 = bArrH2[0];
                        long jMin2 = Math.min(j7, (this.l - j4) + 1);
                        long j12 = 0;
                        while (true) {
                            if (j10 < jMin2) {
                                byte[] bArr3 = xj5Var.a;
                                j = j10;
                                int iMin2 = (int) Math.min(xj5Var.c, (((long) xj5Var.b) + jMin2) - j10);
                                int i2 = (int) ((((long) xj5Var.b) + j12) - j);
                                while (true) {
                                    if (i2 >= iMin2) {
                                        j12 = j + ((long) (xj5Var.c - xj5Var.b));
                                        xj5Var = xj5Var.f;
                                        xj5Var.getClass();
                                        j10 = j12;
                                    } else if (bArr3[i2] == b2 && b.a(xj5Var, i2 + 1, bArrH2, 1, iD)) {
                                        j2 = i2 - xj5Var.b;
                                        j3 = j2 + j;
                                    } else {
                                        i2++;
                                    }
                                }
                            } else {
                                j3 = -1;
                            }
                        }
                    }
                    if (j3 == -1) {
                        return z;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final byte H() throws EOFException {
        if (this.l == 0) {
            bv1.b();
            return (byte) 0;
        }
        xj5 xj5Var = this.k;
        xj5Var.getClass();
        int i = xj5Var.b;
        int i2 = xj5Var.c;
        int i3 = i + 1;
        byte b = xj5Var.a[i];
        this.l--;
        if (i3 != i2) {
            xj5Var.b = i3;
            return b;
        }
        this.k = xj5Var.a();
        ak5.a(xj5Var);
        return b;
    }

    @Override // com.aibrowser.runtime.wd0
    public final boolean I(long j) {
        return this.l >= j;
    }

    public final byte[] J() {
        return L(this.l);
    }

    public final byte[] L(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            lw.e(gt2.j("byteCount: ", j));
            return null;
        }
        if (this.l < j) {
            bv1.b();
            return null;
        }
        int i = (int) j;
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = read(bArr, i2, i - i2);
            if (i3 == -1) {
                bv1.b();
                return null;
            }
            i2 += i3;
        }
        return bArr;
    }

    @Override // com.aibrowser.runtime.xs5
    public final void N(id0 id0Var, long j) {
        xj5 xj5VarB;
        id0Var.getClass();
        if (id0Var == this) {
            lw.n("source == this");
            return;
        }
        hw7.b(id0Var.l, 0L, j);
        while (j > 0) {
            xj5 xj5Var = id0Var.k;
            xj5Var.getClass();
            int i = xj5Var.c;
            xj5 xj5Var2 = id0Var.k;
            xj5Var2.getClass();
            long j2 = i - xj5Var2.b;
            int i2 = 0;
            if (j < j2) {
                xj5 xj5Var3 = this.k;
                xj5 xj5Var4 = xj5Var3 != null ? xj5Var3.g : null;
                if (xj5Var4 != null && xj5Var4.e) {
                    if ((((long) xj5Var4.c) + j) - ((long) (xj5Var4.d ? 0 : xj5Var4.b)) <= 8192) {
                        xj5 xj5Var5 = id0Var.k;
                        xj5Var5.getClass();
                        xj5Var5.d(xj5Var4, (int) j);
                        id0Var.l -= j;
                        this.l += j;
                        return;
                    }
                }
                xj5 xj5Var6 = id0Var.k;
                xj5Var6.getClass();
                int i3 = (int) j;
                if (i3 <= 0 || i3 > xj5Var6.c - xj5Var6.b) {
                    lw.n("byteCount out of range");
                    return;
                }
                if (i3 >= 1024) {
                    xj5VarB = xj5Var6.c();
                } else {
                    xj5VarB = ak5.b();
                    byte[] bArr = xj5Var6.a;
                    byte[] bArr2 = xj5VarB.a;
                    int i4 = xj5Var6.b;
                    ix.u0(0, i4, i4 + i3, bArr, bArr2);
                }
                xj5VarB.c = xj5VarB.b + i3;
                xj5Var6.b += i3;
                xj5 xj5Var7 = xj5Var6.g;
                xj5Var7.getClass();
                xj5Var7.b(xj5VarB);
                id0Var.k = xj5VarB;
            }
            xj5 xj5Var8 = id0Var.k;
            xj5Var8.getClass();
            long j3 = xj5Var8.c - xj5Var8.b;
            id0Var.k = xj5Var8.a();
            xj5 xj5Var9 = this.k;
            if (xj5Var9 == null) {
                this.k = xj5Var8;
                xj5Var8.g = xj5Var8;
                xj5Var8.f = xj5Var8;
            } else {
                xj5 xj5Var10 = xj5Var9.g;
                xj5Var10.getClass();
                xj5Var10.b(xj5Var8);
                xj5 xj5Var11 = xj5Var8.g;
                if (xj5Var11 == xj5Var8) {
                    lw.r("cannot compact");
                    return;
                }
                xj5Var11.getClass();
                if (xj5Var11.e) {
                    int i5 = xj5Var8.c - xj5Var8.b;
                    xj5 xj5Var12 = xj5Var8.g;
                    xj5Var12.getClass();
                    int i6 = 8192 - xj5Var12.c;
                    xj5 xj5Var13 = xj5Var8.g;
                    xj5Var13.getClass();
                    if (!xj5Var13.d) {
                        xj5 xj5Var14 = xj5Var8.g;
                        xj5Var14.getClass();
                        i2 = xj5Var14.b;
                    }
                    if (i5 <= i6 + i2) {
                        xj5 xj5Var15 = xj5Var8.g;
                        xj5Var15.getClass();
                        xj5Var8.d(xj5Var15, i5);
                        xj5Var8.a();
                        ak5.a(xj5Var8);
                    }
                }
            }
            id0Var.l -= j3;
            this.l += j3;
            j -= j3;
        }
    }

    @Override // com.aibrowser.runtime.wd0
    public final String O() {
        return f0(this.l, ho0.a);
    }

    public final xf0 P(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            lw.e(gt2.j("byteCount: ", j));
            return null;
        }
        if (this.l < j) {
            bv1.b();
            return null;
        }
        if (j < 4096) {
            return new xf0(L(j));
        }
        xf0 xf0VarH0 = h0((int) j);
        g0(j);
        return xf0VarH0;
    }

    @Override // com.aibrowser.runtime.wd0
    public final int R(z64 z64Var) throws EOFException {
        z64Var.getClass();
        int iC = b.c(this, z64Var, false);
        if (iC == -1) {
            return -1;
        }
        g0(z64Var.k[iC].d());
        return iC;
    }

    public final long S() throws EOFException {
        long j;
        byte b;
        long j2 = 0;
        if (this.l == 0) {
            bv1.b();
            return 0L;
        }
        int i = 0;
        boolean z = false;
        long j3 = 0;
        long j4 = -7;
        boolean z2 = false;
        loop0: while (true) {
            xj5 xj5Var = this.k;
            xj5Var.getClass();
            byte[] bArr = xj5Var.a;
            int i2 = xj5Var.b;
            int i3 = xj5Var.c;
            while (true) {
                if (i2 >= i3) {
                    j = j2;
                    break;
                }
                b = bArr[i2];
                if (b >= 48 && b <= 57) {
                    int i4 = 48 - b;
                    if (j3 < -922337203685477580L) {
                        break loop0;
                    }
                    j = j2;
                    if (j3 == -922337203685477580L && i4 < j4) {
                        break loop0;
                    }
                    j3 = (j3 * 10) + ((long) i4);
                } else {
                    j = j2;
                    if (b != 45 || i != 0) {
                        z2 = true;
                        break;
                    }
                    j4--;
                    z = true;
                }
                i2++;
                i++;
                j2 = j;
            }
            if (i2 == i3) {
                this.k = xj5Var.a();
                ak5.a(xj5Var);
            } else {
                xj5Var.b = i2;
            }
            if (z2 || this.k == null) {
                long j5 = this.l - ((long) i);
                this.l = j5;
                if (i >= (z ? 2 : 1)) {
                    return z ? j3 : -j3;
                }
                if (j5 == j) {
                    long j6 = j;
                    bv1.b();
                    return j6;
                }
                throw new NumberFormatException((z ? "Expected a digit" : "Expected a digit or '-'") + " but was 0x" + hw7.g(x(j)));
            }
            j2 = j;
        }
        id0 id0Var = new id0();
        id0Var.m0(j3);
        id0Var.l0(b);
        if (!z) {
            id0Var.H();
        }
        throw new NumberFormatException("Number too large: ".concat(id0Var.O()));
    }

    public final long T() throws EOFException {
        int i;
        if (this.l == 0) {
            bv1.b();
            return 0L;
        }
        int i2 = 0;
        boolean z = false;
        long j = 0;
        do {
            xj5 xj5Var = this.k;
            xj5Var.getClass();
            byte[] bArr = xj5Var.a;
            int i3 = xj5Var.b;
            int i4 = xj5Var.c;
            while (i3 < i4) {
                byte b = bArr[i3];
                if (b >= 48 && b <= 57) {
                    i = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i = b - 87;
                } else {
                    if (b < 65 || b > 70) {
                        if (i2 == 0) {
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(hw7.g(b)));
                        }
                        z = true;
                        break;
                    }
                    i = b - 55;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    id0 id0Var = new id0();
                    id0Var.n0(j);
                    id0Var.l0(b);
                    throw new NumberFormatException("Number too large: ".concat(id0Var.O()));
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.k = xj5Var.a();
                ak5.a(xj5Var);
            } else {
                xj5Var.b = i3;
            }
            if (z) {
                break;
            }
        } while (this.k != null);
        this.l -= (long) i2;
        return j;
    }

    public final int X() throws EOFException {
        if (this.l < 4) {
            bv1.b();
            return 0;
        }
        xj5 xj5Var = this.k;
        xj5Var.getClass();
        int i = xj5Var.b;
        int i2 = xj5Var.c;
        if (i2 - i < 4) {
            return (H() & 255) | ((H() & 255) << 24) | ((H() & 255) << 16) | ((H() & 255) << 8);
        }
        byte[] bArr = xj5Var.a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        this.l -= 4;
        if (i5 != i2) {
            xj5Var.b = i5;
            return i6;
        }
        this.k = xj5Var.a();
        ak5.a(xj5Var);
        return i6;
    }

    @Override // com.aibrowser.runtime.vd0
    public final /* bridge */ /* synthetic */ vd0 Z(long j) {
        m0(j);
        return this;
    }

    public final void a() throws EOFException {
        g0(this.l);
    }

    @Override // com.aibrowser.runtime.vd0
    public final /* bridge */ /* synthetic */ vd0 a0(xf0 xf0Var) {
        k0(xf0Var);
        return this;
    }

    public final short b0() throws EOFException {
        if (this.l < 2) {
            bv1.b();
            return (short) 0;
        }
        xj5 xj5Var = this.k;
        xj5Var.getClass();
        int i = xj5Var.b;
        int i2 = xj5Var.c;
        if (i2 - i < 2) {
            return (short) ((H() & 255) | ((H() & 255) << 8));
        }
        byte[] bArr = xj5Var.a;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.l -= 2;
        if (i5 == i2) {
            this.k = xj5Var.a();
            ak5.a(xj5Var);
        } else {
            xj5Var.b = i5;
        }
        return (short) i6;
    }

    public final short c0() throws EOFException {
        short sB0 = b0();
        return (short) (((sB0 & 255) << 8) | ((65280 & sB0) >>> 8));
    }

    public final Object clone() {
        id0 id0Var = new id0();
        if (this.l == 0) {
            return id0Var;
        }
        xj5 xj5Var = this.k;
        xj5Var.getClass();
        xj5 xj5VarC = xj5Var.c();
        id0Var.k = xj5VarC;
        xj5VarC.g = xj5VarC;
        xj5VarC.f = xj5VarC;
        for (xj5 xj5Var2 = xj5Var.f; xj5Var2 != xj5Var; xj5Var2 = xj5Var2.f) {
            xj5 xj5Var3 = xj5VarC.g;
            xj5Var3.getClass();
            xj5Var2.getClass();
            xj5Var3.b(xj5Var2.c());
        }
        id0Var.l = this.l;
        return id0Var;
    }

    public final long d() {
        long j = this.l;
        if (j == 0) {
            return 0L;
        }
        xj5 xj5Var = this.k;
        xj5Var.getClass();
        xj5 xj5Var2 = xj5Var.g;
        xj5Var2.getClass();
        int i = xj5Var2.c;
        return (i >= 8192 || !xj5Var2.e) ? j : j - ((long) (i - xj5Var2.b));
    }

    @Override // com.aibrowser.runtime.ow5
    public final be6 e() {
        return be6.d;
    }

    @Override // com.aibrowser.runtime.wd0
    public final InputStream e0() {
        return new hd0(this, (byte) 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof id0)) {
            return false;
        }
        long j = this.l;
        id0 id0Var = (id0) obj;
        if (j != id0Var.l) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        xj5 xj5Var = this.k;
        xj5Var.getClass();
        xj5 xj5Var2 = id0Var.k;
        xj5Var2.getClass();
        int i = xj5Var.b;
        int i2 = xj5Var2.b;
        long j2 = 0;
        while (j2 < this.l) {
            long jMin = Math.min(xj5Var.c - i, xj5Var2.c - i2);
            long j3 = 0;
            while (j3 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (xj5Var.a[i] != xj5Var2.a[i2]) {
                    return false;
                }
                j3++;
                i = i3;
                i2 = i4;
            }
            if (i == xj5Var.c) {
                xj5Var = xj5Var.f;
                xj5Var.getClass();
                i = xj5Var.b;
            }
            if (i2 == xj5Var2.c) {
                xj5Var2 = xj5Var2.f;
                xj5Var2.getClass();
                i2 = xj5Var2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    public final String f0(long j, Charset charset) throws EOFException {
        charset.getClass();
        if (j < 0 || j > 2147483647L) {
            lw.e(gt2.j("byteCount: ", j));
            return null;
        }
        if (this.l < j) {
            bv1.b();
            return null;
        }
        if (j == 0) {
            return "";
        }
        xj5 xj5Var = this.k;
        xj5Var.getClass();
        int i = xj5Var.b;
        if (((long) i) + j > xj5Var.c) {
            return new String(L(j), charset);
        }
        int i2 = (int) j;
        String str = new String(xj5Var.a, i, i2, charset);
        int i3 = xj5Var.b + i2;
        xj5Var.b = i3;
        this.l -= j;
        if (i3 == xj5Var.c) {
            this.k = xj5Var.a();
            ak5.a(xj5Var);
        }
        return str;
    }

    public final void g0(long j) throws EOFException {
        while (j > 0) {
            xj5 xj5Var = this.k;
            if (xj5Var == null) {
                bv1.b();
                return;
            }
            int iMin = (int) Math.min(j, xj5Var.c - xj5Var.b);
            long j2 = iMin;
            this.l -= j2;
            j -= j2;
            int i = xj5Var.b + iMin;
            xj5Var.b = i;
            if (i == xj5Var.c) {
                this.k = xj5Var.a();
                ak5.a(xj5Var);
            }
        }
    }

    public final xf0 h0(int i) {
        if (i == 0) {
            return xf0.n;
        }
        hw7.b(this.l, 0L, i);
        xj5 xj5Var = this.k;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            xj5Var.getClass();
            int i5 = xj5Var.c;
            int i6 = xj5Var.b;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            xj5Var = xj5Var.f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        xj5 xj5Var2 = this.k;
        int i7 = 0;
        while (i2 < i) {
            xj5Var2.getClass();
            bArr[i7] = xj5Var2.a;
            i2 += xj5Var2.c - xj5Var2.b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = xj5Var2.b;
            xj5Var2.d = true;
            i7++;
            xj5Var2 = xj5Var2.f;
        }
        return new bk5(bArr, iArr);
    }

    public final int hashCode() {
        xj5 xj5Var = this.k;
        if (xj5Var == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = xj5Var.c;
            for (int i3 = xj5Var.b; i3 < i2; i3++) {
                i = (i * 31) + xj5Var.a[i3];
            }
            xj5Var = xj5Var.f;
            xj5Var.getClass();
        } while (xj5Var != this.k);
        return i;
    }

    public final xj5 i0(int i) {
        if (i < 1 || i > 8192) {
            lw.n("unexpected capacity");
            return null;
        }
        xj5 xj5Var = this.k;
        if (xj5Var == null) {
            xj5 xj5VarB = ak5.b();
            this.k = xj5VarB;
            xj5VarB.g = xj5VarB;
            xj5VarB.f = xj5VarB;
            return xj5VarB;
        }
        xj5 xj5Var2 = xj5Var.g;
        xj5Var2.getClass();
        if (xj5Var2.c + i <= 8192 && xj5Var2.e) {
            return xj5Var2;
        }
        xj5 xj5VarB2 = ak5.b();
        xj5Var2.b(xj5VarB2);
        return xj5VarB2;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final void j0(int i, byte[] bArr) {
        bArr.getClass();
        long j = i;
        hw7.b(bArr.length, 0L, j);
        int i2 = 0;
        while (i2 < i) {
            xj5 xj5VarI0 = i0(1);
            int iMin = Math.min(i - i2, 8192 - xj5VarI0.c);
            int i3 = i2 + iMin;
            ix.u0(xj5VarI0.c, i2, i3, bArr, xj5VarI0.a);
            xj5VarI0.c += iMin;
            i2 = i3;
        }
        this.l += j;
    }

    public final void k0(xf0 xf0Var) {
        xf0Var.getClass();
        xf0Var.t(this, xf0Var.d());
    }

    @Override // com.aibrowser.runtime.ow5
    public final long l(id0 id0Var, long j) {
        id0Var.getClass();
        if (j < 0) {
            lw.e(gt2.j("byteCount < 0: ", j));
            return 0L;
        }
        long j2 = this.l;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        id0Var.N(this, j);
        return j;
    }

    public final void l0(int i) {
        xj5 xj5VarI0 = i0(1);
        byte[] bArr = xj5VarI0.a;
        int i2 = xj5VarI0.c;
        xj5VarI0.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.l++;
    }

    public final void m0(long j) {
        boolean z;
        if (j == 0) {
            l0(48);
            return;
        }
        if (j < 0) {
            j = -j;
            if (j < 0) {
                q0("-9223372036854775808");
                return;
            }
            z = true;
        } else {
            z = false;
        }
        byte[] bArr = b.a;
        int iNumberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j)) * 10) >>> 5;
        int i = iNumberOfLeadingZeros + (j > b.b[iNumberOfLeadingZeros] ? 1 : 0);
        if (z) {
            i++;
        }
        xj5 xj5VarI0 = i0(i);
        byte[] bArr2 = xj5VarI0.a;
        int i2 = xj5VarI0.c + i;
        while (j != 0) {
            i2--;
            bArr2[i2] = b.a[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr2[i2 - 1] = 45;
        }
        xj5VarI0.c += i;
        this.l += (long) i;
    }

    public final void n0(long j) {
        if (j == 0) {
            l0(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        xj5 xj5VarI0 = i0(i);
        byte[] bArr = xj5VarI0.a;
        int i2 = xj5VarI0.c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = b.a[(int) (15 & j)];
            j >>>= 4;
        }
        xj5VarI0.c += i;
        this.l += (long) i;
    }

    public final void o0(int i) {
        xj5 xj5VarI0 = i0(4);
        byte[] bArr = xj5VarI0.a;
        int i2 = xj5VarI0.c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        xj5VarI0.c = i2 + 4;
        this.l += 4;
    }

    public final void p0(int i, String str, int i2) {
        char cCharAt;
        str.getClass();
        if (i < 0) {
            lw.e(ps4.h(i, "beginIndex < 0: "));
            return;
        }
        if (i2 < i) {
            lw.e(ps4.g(i2, i, "endIndex < beginIndex: ", " < "));
            return;
        }
        if (i2 > str.length()) {
            StringBuilder sbP = ps4.p("endIndex > string.length: ", i2, " > ");
            sbP.append(str.length());
            throw new IllegalArgumentException(sbP.toString().toString());
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                xj5 xj5VarI0 = i0(1);
                byte[] bArr = xj5VarI0.a;
                int i3 = xj5VarI0.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = xj5VarI0.c;
                int i6 = (i3 + i) - i5;
                xj5VarI0.c = i5 + i6;
                this.l += (long) i6;
            } else {
                if (cCharAt2 < 2048) {
                    xj5 xj5VarI1 = i0(2);
                    byte[] bArr2 = xj5VarI1.a;
                    int i7 = xj5VarI1.c;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    xj5VarI1.c = i7 + 2;
                    this.l += 2;
                } else if (55296 <= cCharAt2 && cCharAt2 < 56320) {
                    int i8 = i + 1;
                    char cCharAt3 = i8 < i2 ? str.charAt(i8) : (char) 0;
                    if (56320 > cCharAt3 || cCharAt3 >= 57344) {
                        l0(63);
                        i = i8;
                    } else {
                        int i9 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        xj5 xj5VarI2 = i0(4);
                        byte[] bArr3 = xj5VarI2.a;
                        int i10 = xj5VarI2.c;
                        bArr3[i10] = (byte) ((i9 >> 18) | 240);
                        bArr3[i10 + 1] = (byte) (((i9 >> 12) & 63) | 128);
                        bArr3[i10 + 2] = (byte) (((i9 >> 6) & 63) | 128);
                        bArr3[i10 + 3] = (byte) ((i9 & 63) | 128);
                        xj5VarI2.c = i10 + 4;
                        this.l += 4;
                        i += 2;
                    }
                } else if (56320 > cCharAt2 || cCharAt2 >= 57344) {
                    xj5 xj5VarI3 = i0(3);
                    byte[] bArr4 = xj5VarI3.a;
                    int i11 = xj5VarI3.c;
                    bArr4[i11] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr4[i11 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr4[i11 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    xj5VarI3.c = i11 + 3;
                    this.l += 3;
                } else {
                    l0(63);
                }
                i++;
            }
        }
    }

    public final void q0(String str) {
        str.getClass();
        p0(0, str, str.length());
    }

    public final void r0(int i) {
        if (i < 128) {
            l0(i);
            return;
        }
        if (i < 2048) {
            xj5 xj5VarI0 = i0(2);
            byte[] bArr = xj5VarI0.a;
            int i2 = xj5VarI0.c;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            xj5VarI0.c = i2 + 2;
            this.l += 2;
            return;
        }
        if (55296 <= i && i < 57344) {
            l0(63);
            return;
        }
        if (i < 65536) {
            xj5 xj5VarI1 = i0(3);
            byte[] bArr2 = xj5VarI1.a;
            int i3 = xj5VarI1.c;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i3 + 2] = (byte) ((i & 63) | 128);
            xj5VarI1.c = i3 + 3;
            this.l += 3;
            return;
        }
        if (i > 1114111) {
            lw.n("Unexpected code point: 0x".concat(hw7.h(i)));
            return;
        }
        xj5 xj5VarI2 = i0(4);
        byte[] bArr3 = xj5VarI2.a;
        int i4 = xj5VarI2.c;
        bArr3[i4] = (byte) ((i >> 18) | 240);
        bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
        bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
        bArr3[i4 + 3] = (byte) ((i & 63) | 128);
        xj5VarI2.c = i4 + 4;
        this.l += 4;
    }

    public final int read(byte[] bArr, int i, int i2) {
        hw7.b(bArr.length, i, i2);
        xj5 xj5Var = this.k;
        if (xj5Var == null) {
            return -1;
        }
        int iMin = Math.min(i2, xj5Var.c - xj5Var.b);
        byte[] bArr2 = xj5Var.a;
        int i3 = xj5Var.b;
        ix.u0(i, i3, i3 + iMin, bArr2, bArr);
        int i4 = xj5Var.b + iMin;
        xj5Var.b = i4;
        this.l -= (long) iMin;
        if (i4 == xj5Var.c) {
            this.k = xj5Var.a();
            ak5.a(xj5Var);
        }
        return iMin;
    }

    public final void t(id0 id0Var, long j, long j2) {
        id0Var.getClass();
        long j3 = j;
        hw7.b(this.l, j3, j2);
        if (j2 == 0) {
            return;
        }
        id0Var.l += j2;
        xj5 xj5Var = this.k;
        while (true) {
            xj5Var.getClass();
            long j4 = xj5Var.c - xj5Var.b;
            if (j3 < j4) {
                break;
            }
            j3 -= j4;
            xj5Var = xj5Var.f;
        }
        long j5 = j2;
        while (j5 > 0) {
            xj5Var.getClass();
            xj5 xj5VarC = xj5Var.c();
            int i = xj5VarC.b + ((int) j3);
            xj5VarC.b = i;
            xj5VarC.c = Math.min(i + ((int) j5), xj5VarC.c);
            xj5 xj5Var2 = id0Var.k;
            if (xj5Var2 == null) {
                xj5VarC.g = xj5VarC;
                xj5VarC.f = xj5VarC;
                id0Var.k = xj5VarC;
            } else {
                xj5 xj5Var3 = xj5Var2.g;
                xj5Var3.getClass();
                xj5Var3.b(xj5VarC);
            }
            j5 -= (long) (xj5VarC.c - xj5VarC.b);
            xj5Var = xj5Var.f;
            j3 = 0;
        }
    }

    public final String toString() {
        long j = this.l;
        if (j <= 2147483647L) {
            return h0((int) j).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.l).toString());
    }

    public final boolean w() {
        return this.l == 0;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            xj5 xj5VarI0 = i0(1);
            int iMin = Math.min(i, 8192 - xj5VarI0.c);
            byteBuffer.get(xj5VarI0.a, xj5VarI0.c, iMin);
            i -= iMin;
            xj5VarI0.c += iMin;
        }
        this.l += (long) iRemaining;
        return iRemaining;
    }

    @Override // com.aibrowser.runtime.vd0
    public final /* bridge */ /* synthetic */ vd0 writeByte(int i) {
        l0(i);
        return this;
    }

    public final byte x(long j) {
        hw7.b(this.l, j, 1L);
        xj5 xj5Var = this.k;
        xj5Var.getClass();
        long j2 = this.l;
        if (j2 - j < j) {
            while (j2 > j) {
                xj5Var = xj5Var.g;
                xj5Var.getClass();
                j2 -= (long) (xj5Var.c - xj5Var.b);
            }
            return xj5Var.a[(int) ((((long) xj5Var.b) + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = xj5Var.c;
            int i2 = xj5Var.b;
            long j4 = ((long) (i - i2)) + j3;
            if (j4 > j) {
                return xj5Var.a[(int) ((((long) i2) + j) - j3)];
            }
            xj5Var = xj5Var.f;
            xj5Var.getClass();
            j3 = j4;
        }
    }

    @Override // com.aibrowser.runtime.wd0
    public final long z(vd0 vd0Var) {
        long j = this.l;
        if (j > 0) {
            vd0Var.N(this, j);
        }
        return j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, com.aibrowser.runtime.xs5
    public final void close() {
    }

    @Override // com.aibrowser.runtime.xs5, java.io.Flushable
    public final void flush() {
    }

    @Override // com.aibrowser.runtime.wd0
    public final id0 q() {
        return this;
    }

    @Override // com.aibrowser.runtime.vd0
    public final vd0 write(byte[] bArr) {
        bArr.getClass();
        j0(bArr.length, bArr);
        return this;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        xj5 xj5Var = this.k;
        if (xj5Var == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), xj5Var.c - xj5Var.b);
        byteBuffer.put(xj5Var.a, xj5Var.b, iMin);
        int i = xj5Var.b + iMin;
        xj5Var.b = i;
        this.l -= (long) iMin;
        if (i == xj5Var.c) {
            this.k = xj5Var.a();
            ak5.a(xj5Var);
        }
        return iMin;
    }
}
