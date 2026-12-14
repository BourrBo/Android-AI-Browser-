package com.aibrowser.runtime;

import java.net.ProtocolException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kd1 {
    public static final id1 h = new id1(0, 0, false, -1);
    public final jd1 a;
    public final oz4 b;
    public long c;
    public final ArrayList d;
    public final ArrayList e;
    public boolean f;
    public id1 g;

    public kd1(id0 id0Var) {
        jd1 jd1Var = new jd1(id0Var);
        this.a = jd1Var;
        this.b = new oz4(jd1Var);
        this.c = -1L;
        this.d = new ArrayList();
        this.e = new ArrayList();
    }

    public final long a() {
        return this.a.l - this.b.l.l;
    }

    public final long b() {
        long j = this.c;
        if (j == -1) {
            return -1L;
        }
        return j - a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final id1 c() {
        long j;
        id1 id1Var;
        long jD;
        id1 id1Var2 = this.g;
        long j2 = 0;
        if (id1Var2 != null) {
            j = 0;
            id1Var = null;
        } else {
            if (id1Var2 != null) {
                lw.n("Failed requirement.");
                return null;
            }
            long jA = a();
            long j3 = this.c;
            id1 id1Var3 = h;
            if (jA == j3) {
                j = 0;
                id1Var2 = id1Var3;
                id1Var = null;
            } else {
                oz4 oz4Var = this.b;
                if (j3 == -1 && oz4Var.a()) {
                    j = 0;
                    id1Var2 = id1Var3;
                    id1Var = null;
                } else {
                    byte bD = oz4Var.d();
                    int i = bD & 192;
                    int i2 = 1;
                    boolean z = (bD & 32) == 32;
                    int i3 = bD & 31;
                    long jE = i3 == 31 ? e() : i3;
                    byte bD2 = oz4Var.d();
                    if ((bD2 & 255) == 128) {
                        throw new ProtocolException("indefinite length not permitted for DER");
                    }
                    if ((bD2 & 128) == 128) {
                        int i4 = bD2 & 127;
                        if (i4 > 8) {
                            throw new ProtocolException("length encoded with more than 8 bytes is not supported");
                        }
                        long jD2 = oz4Var.d();
                        jD = jD2 & 255;
                        if (jD == 0 || (i4 == 1 && (jD2 & 128) == 0)) {
                            throw new ProtocolException("invalid encoding for length");
                        }
                        while (i2 < i4) {
                            jD = (jD << 8) + ((long) (oz4Var.d() & 255));
                            i2++;
                            j2 = j2;
                        }
                        j = j2;
                        id1Var = null;
                        if (jD < j) {
                            throw new ProtocolException("length > Long.MAX_VALUE");
                        }
                    } else {
                        j = 0;
                        id1Var = null;
                        jD = bD2 & 127;
                    }
                    id1Var2 = new id1(i, jE, z, jD);
                }
            }
            this.g = id1Var2;
        }
        return (id1Var2.a == 0 && id1Var2.b == j) ? id1Var : id1Var2;
    }

    public final String d() {
        if (b() == -1 || this.f) {
            throw new ProtocolException("constructed strings not supported for DER");
        }
        return this.b.G(b());
    }

    public final long e() {
        long j = 0;
        while (true) {
            long jD = this.b.d();
            long j2 = 255 & jD;
            if ((jD & 128) != 128) {
                return j + j2;
            }
            j = (j + (jD & 127)) << 7;
        }
    }

    public final String toString() {
        return is0.L0(this.e, " / ", null, null, null, 62);
    }
}
