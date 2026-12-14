package com.aibrowser.runtime;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class oz4 implements wd0 {
    public final ow5 k;
    public final id0 l;
    public boolean m;

    public oz4(ow5 ow5Var) {
        ow5Var.getClass();
        this.k = ow5Var;
        this.l = new id0();
    }

    @Override // com.aibrowser.runtime.wd0
    public final String C(Charset charset) {
        charset.getClass();
        ow5 ow5Var = this.k;
        id0 id0Var = this.l;
        id0Var.E(ow5Var);
        return id0Var.f0(id0Var.l, charset);
    }

    public final short D() {
        J(2L);
        return this.l.c0();
    }

    public final String G(long j) {
        J(j);
        return this.l.f0(j, ho0.a);
    }

    public final String H(long j) {
        if (j < 0) {
            lw.e(gt2.j("limit < 0: ", j));
            return null;
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jB = b((byte) 10, 0L, j2);
        id0 id0Var = this.l;
        if (jB != -1) {
            return b.b(id0Var, jB);
        }
        if (j2 < Long.MAX_VALUE && I(j2) && id0Var.x(j2 - 1) == 13 && I(j2 + 1) && id0Var.x(j2) == 10) {
            return b.b(id0Var, j2);
        }
        id0 id0Var2 = new id0();
        id0Var.t(id0Var2, 0L, Math.min(32L, id0Var.l));
        throw new EOFException("\\n not found: limit=" + Math.min(id0Var.l, j) + " content=" + id0Var2.P(id0Var2.l).e() + (char) 8230);
    }

    @Override // com.aibrowser.runtime.wd0
    public final boolean I(long j) {
        id0 id0Var;
        if (j < 0) {
            lw.e(gt2.j("byteCount < 0: ", j));
            return false;
        }
        if (this.m) {
            lw.r("closed");
            return false;
        }
        do {
            id0Var = this.l;
            if (id0Var.l >= j) {
                return true;
            }
        } while (this.k.l(id0Var, 8192L) != -1);
        return false;
    }

    public final void J(long j) {
        if (I(j)) {
            return;
        }
        bv1.b();
    }

    public final void L(long j) throws EOFException {
        if (this.m) {
            lw.r("closed");
            return;
        }
        while (j > 0) {
            id0 id0Var = this.l;
            if (id0Var.l == 0 && this.k.l(id0Var, 8192L) == -1) {
                bv1.b();
                return;
            } else {
                long jMin = Math.min(j, id0Var.l);
                id0Var.g0(jMin);
                j -= jMin;
            }
        }
    }

    @Override // com.aibrowser.runtime.wd0
    public final String O() {
        ow5 ow5Var = this.k;
        id0 id0Var = this.l;
        id0Var.E(ow5Var);
        return id0Var.O();
    }

    @Override // com.aibrowser.runtime.wd0
    public final int R(z64 z64Var) throws EOFException {
        id0 id0Var;
        z64Var.getClass();
        if (this.m) {
            lw.r("closed");
            return 0;
        }
        do {
            id0Var = this.l;
            int iC = b.c(id0Var, z64Var, true);
            if (iC != -2) {
                if (iC == -1) {
                    break;
                }
                id0Var.g0(z64Var.k[iC].d());
                return iC;
            }
        } while (this.k.l(id0Var, 8192L) != -1);
        return -1;
    }

    public final boolean a() {
        if (this.m) {
            lw.r("closed");
            return false;
        }
        id0 id0Var = this.l;
        return id0Var.w() && this.k.l(id0Var, 8192L) == -1;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ef A[SYNTHETIC] */
    public final long b(byte b, long j, long j2) {
        xj5 xj5Var;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7 = 0;
        if (this.m) {
            lw.r("closed");
            return 0L;
        }
        if (0 > j2) {
            lw.e(gt2.j("fromIndex=0 toIndex=", j2));
            return 0L;
        }
        long jMax = 0;
        while (jMax < j2) {
            id0 id0Var = this.l;
            if (j7 > jMax || jMax > j2) {
                throw new IllegalArgumentException(("size=" + id0Var.l + " fromIndex=" + jMax + " toIndex=" + j2).toString());
            }
            long j8 = id0Var.l;
            long j9 = j2 > j8 ? j8 : j2;
            if (jMax == j9 || (xj5Var = id0Var.k) == null) {
                j3 = j7;
            } else {
                if (j8 - jMax >= jMax) {
                    j3 = j7;
                    j4 = -1;
                    while (true) {
                        long j10 = ((long) (xj5Var.c - xj5Var.b)) + j7;
                        if (j10 > jMax) {
                            break;
                        }
                        xj5Var = xj5Var.f;
                        xj5Var.getClass();
                        j7 = j10;
                    }
                    long j11 = jMax;
                    while (true) {
                        if (j7 >= j9) {
                            j5 = j4;
                            break;
                        }
                        byte[] bArr = xj5Var.a;
                        long j12 = j7;
                        int iMin = (int) Math.min(xj5Var.c, (((long) xj5Var.b) + j9) - j12);
                        for (int i = (int) ((((long) xj5Var.b) + j11) - j12); i < iMin; i++) {
                            if (bArr[i] == b) {
                                j5 = ((long) (i - xj5Var.b)) + j12;
                                break;
                            }
                        }
                        j11 = j12 + ((long) (xj5Var.c - xj5Var.b));
                        xj5Var = xj5Var.f;
                        xj5Var.getClass();
                        j7 = j11;
                    }
                } else {
                    while (j8 > jMax) {
                        xj5Var = xj5Var.g;
                        xj5Var.getClass();
                        j8 -= (long) (xj5Var.c - xj5Var.b);
                        j7 = j7;
                    }
                    j3 = j7;
                    long j13 = jMax;
                    while (true) {
                        if (j8 < j9) {
                            j4 = -1;
                            byte[] bArr2 = xj5Var.a;
                            long j14 = j13;
                            int iMin2 = (int) Math.min(xj5Var.c, (((long) xj5Var.b) + j9) - j8);
                            int i2 = (int) ((((long) xj5Var.b) + j14) - j8);
                            while (true) {
                                if (i2 >= iMin2) {
                                    j13 = ((long) (xj5Var.c - xj5Var.b)) + j8;
                                    xj5Var = xj5Var.f;
                                    xj5Var.getClass();
                                    j8 = j13;
                                } else if (bArr2[i2] == b) {
                                    j5 = ((long) (i2 - xj5Var.b)) + j8;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    }
                }
                if (j5 != j4) {
                    return j5;
                }
                j6 = id0Var.l;
                if (j6 >= j2 && this.k.l(id0Var, 8192L) != j4) {
                    jMax = Math.max(jMax, j6);
                    j7 = j3;
                }
            }
            j4 = -1;
            j5 = j4;
            if (j5 != j4) {
                return j5;
            }
            j6 = id0Var.l;
            return j6 >= j2 ? j4 : j4;
        }
        return -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.m) {
            return;
        }
        this.m = true;
        this.k.close();
        this.l.a();
    }

    public final byte d() {
        J(1L);
        return this.l.H();
    }

    @Override // com.aibrowser.runtime.ow5
    public final be6 e() {
        return this.k.e();
    }

    @Override // com.aibrowser.runtime.wd0
    public final InputStream e0() {
        return new hd0(this, (byte) 1);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.m;
    }

    public final xf0 j(long j) {
        J(j);
        return this.l.P(j);
    }

    @Override // com.aibrowser.runtime.ow5
    public final long l(id0 id0Var, long j) {
        id0Var.getClass();
        if (j < 0) {
            lw.e(gt2.j("byteCount < 0: ", j));
            return 0L;
        }
        if (this.m) {
            lw.r("closed");
            return 0L;
        }
        id0 id0Var2 = this.l;
        if (id0Var2.l == 0) {
            if (j == 0) {
                return 0L;
            }
            if (this.k.l(id0Var2, 8192L) == -1) {
                return -1L;
            }
        }
        return id0Var2.l(id0Var, Math.min(j, id0Var2.l));
    }

    public final int m() {
        J(4L);
        return this.l.X();
    }

    @Override // com.aibrowser.runtime.wd0
    public final id0 q() {
        return this.l;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        id0 id0Var = this.l;
        if (id0Var.l == 0 && this.k.l(id0Var, 8192L) == -1) {
            return -1;
        }
        return id0Var.read(byteBuffer);
    }

    public final int t() throws EOFException {
        J(4L);
        int iX = this.l.X();
        return ((iX & 255) << 24) | (((-16777216) & iX) >>> 24) | ((16711680 & iX) >>> 8) | ((65280 & iX) << 8);
    }

    public final String toString() {
        return "buffer(" + this.k + ')';
    }

    public final long w() throws EOFException {
        char c;
        char c2;
        long jX;
        J(8L);
        id0 id0Var = this.l;
        if (id0Var.l < 8) {
            bv1.b();
            return 0L;
        }
        xj5 xj5Var = id0Var.k;
        xj5Var.getClass();
        int i = xj5Var.b;
        int i2 = xj5Var.c;
        if (i2 - i < 8) {
            jX = ((((long) id0Var.X()) & 4294967295L) << 32) | (4294967295L & ((long) id0Var.X()));
            c = 24;
            c2 = '(';
        } else {
            byte[] bArr = xj5Var.a;
            c = 24;
            c2 = '(';
            int i3 = i + 7;
            long j = ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8);
            int i4 = i + 8;
            long j2 = j | (((long) bArr[i3]) & 255);
            id0Var.l -= 8;
            if (i4 == i2) {
                id0Var.k = xj5Var.a();
                ak5.a(xj5Var);
            } else {
                xj5Var.b = i4;
            }
            jX = j2;
        }
        return ((jX & 255) << 56) | (((-72057594037927936L) & jX) >>> 56) | ((71776119061217280L & jX) >>> c2) | ((280375465082880L & jX) >>> c) | ((1095216660480L & jX) >>> 8) | ((4278190080L & jX) << 8) | ((16711680 & jX) << c) | ((65280 & jX) << c2);
    }

    public final short x() {
        J(2L);
        return this.l.b0();
    }

    @Override // com.aibrowser.runtime.wd0
    public final long z(vd0 vd0Var) {
        id0 id0Var;
        long j = 0;
        while (true) {
            ow5 ow5Var = this.k;
            id0Var = this.l;
            if (ow5Var.l(id0Var, 8192L) == -1) {
                break;
            }
            long jD = id0Var.d();
            if (jD > 0) {
                j += jD;
                vd0Var.N(id0Var, jD);
            }
        }
        long j2 = id0Var.l;
        if (j2 <= 0) {
            return j;
        }
        long j3 = j + j2;
        vd0Var.N(id0Var, j2);
        return j3;
    }
}
