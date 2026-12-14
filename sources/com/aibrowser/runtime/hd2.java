package com.aibrowser.runtime;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hd2 implements ow5 {
    public byte k;
    public final oz4 l;
    public final Inflater m;
    public final jl2 n;
    public final CRC32 o;

    public hd2(wd0 wd0Var) {
        wd0Var.getClass();
        oz4 oz4Var = new oz4(wd0Var);
        this.l = oz4Var;
        Inflater inflater = new Inflater(true);
        this.m = inflater;
        this.n = new jl2(oz4Var, inflater);
        this.o = new CRC32();
    }

    public static void a(int i, String str, int i2) throws IOException {
        if (i2 == i) {
            return;
        }
        throw new IOException(str + ": actual 0x" + j06.u0(8, hw7.h(i2)) + " != expected 0x" + j06.u0(8, hw7.h(i)));
    }

    public final void b(id0 id0Var, long j, long j2) {
        xj5 xj5Var = id0Var.k;
        xj5Var.getClass();
        while (true) {
            long j3 = xj5Var.c - xj5Var.b;
            if (j < j3) {
                break;
            }
            j -= j3;
            xj5Var = xj5Var.f;
            xj5Var.getClass();
        }
        while (j2 > 0) {
            int i = (int) (((long) xj5Var.b) + j);
            int iMin = (int) Math.min(xj5Var.c - i, j2);
            this.o.update(xj5Var.a, i, iMin);
            j2 -= (long) iMin;
            xj5Var = xj5Var.f;
            xj5Var.getClass();
            j = 0;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.n.close();
    }

    @Override // com.aibrowser.runtime.ow5
    public final be6 e() {
        return this.l.k.e();
    }

    @Override // com.aibrowser.runtime.ow5
    public final long l(id0 id0Var, long j) throws IOException {
        byte b;
        hd2 hd2Var = this;
        oz4 oz4Var = hd2Var.l;
        id0 id0Var2 = oz4Var.l;
        id0Var.getClass();
        if (j < 0) {
            lw.e(gt2.j("byteCount < 0: ", j));
            return 0L;
        }
        if (j == 0) {
            return 0L;
        }
        byte b2 = hd2Var.k;
        CRC32 crc32 = hd2Var.o;
        if (b2 == 0) {
            oz4Var.J(10L);
            byte bX = id0Var2.x(3L);
            boolean z = ((bX >> 1) & 1) == 1;
            if (z) {
                hd2Var.b(id0Var2, 0L, 10L);
            }
            a(8075, "ID1ID2", oz4Var.x());
            oz4Var.L(8L);
            if (((bX >> 2) & 1) == 1) {
                oz4Var.J(2L);
                if (z) {
                    b(id0Var2, 0L, 2L);
                }
                long jC0 = id0Var2.c0() & 65535;
                oz4Var.J(jC0);
                if (z) {
                    b(id0Var2, 0L, jC0);
                }
                oz4Var.L(jC0);
            }
            if (((bX >> 3) & 1) == 1) {
                long jB = oz4Var.b((byte) 0, 0L, Long.MAX_VALUE);
                if (jB == -1) {
                    bv1.b();
                    return 0L;
                }
                if (z) {
                    b(id0Var2, 0L, jB + 1);
                }
                oz4Var.L(jB + 1);
            }
            if (((bX >> 4) & 1) == 1) {
                long jB2 = oz4Var.b((byte) 0, 0L, Long.MAX_VALUE);
                if (jB2 == -1) {
                    bv1.b();
                    return 0L;
                }
                if (z) {
                    hd2Var = this;
                    hd2Var.b(id0Var2, 0L, jB2 + 1);
                } else {
                    hd2Var = this;
                }
                oz4Var.L(jB2 + 1);
            } else {
                hd2Var = this;
            }
            if (z) {
                a(oz4Var.D(), "FHCRC", (short) crc32.getValue());
                crc32.reset();
            }
            hd2Var.k = (byte) 1;
            b2 = 1;
        }
        if (b2 == 1) {
            long j2 = id0Var.l;
            long jL = hd2Var.n.l(id0Var, j);
            if (jL != -1) {
                hd2Var.b(id0Var, j2, jL);
                return jL;
            }
            b = 2;
            hd2Var.k = (byte) 2;
            b2 = 2;
        } else {
            b = 2;
        }
        if (b2 == b) {
            a(oz4Var.t(), "CRC", (int) crc32.getValue());
            a(oz4Var.t(), "ISIZE", (int) hd2Var.m.getBytesWritten());
            hd2Var.k = (byte) 3;
            if (!oz4Var.a()) {
                lw.u("gzip finished without exhausting source");
                return 0L;
            }
        }
        return -1L;
    }
}
