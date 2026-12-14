package com.aibrowser.runtime;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sv5 {
    public static final so5 a = new so5(2);
    public static final kr b = new kr((byte) 16);
    public static final Object c = new Object();
    public static pv5 d;
    public static long e;
    public static final mv5 f;
    public static final ht3 g;
    public static List h;
    public static List i;
    public static final lb2 j;
    public static final ky k;

    static {
        pv5 pv5Var = pv5.o;
        d = pv5Var;
        e = 2L;
        mv5 mv5Var = new mv5();
        mv5Var.b = new long[16];
        mv5Var.c = new int[16];
        int[] iArr = new int[16];
        int i2 = 0;
        while (i2 < 16) {
            int i3 = i2 + 1;
            iArr[i2] = i3;
            i2 = i3;
        }
        mv5Var.d = iArr;
        f = mv5Var;
        ht3 ht3Var = new ht3();
        ht3Var.b = new int[16];
        ht3Var.c = new zt6[16];
        g = ht3Var;
        lq1 lq1Var = lq1.k;
        h = lq1Var;
        i = lq1Var;
        long j2 = e;
        e = 1 + j2;
        lb2 lb2Var = new lb2(j2, pv5Var, null, new t4((byte) 25));
        d = d.f(lb2Var.b);
        j = lb2Var;
        k = new ky(0);
    }

    public static final pv5 a(pv5 pv5Var, long j2, long j3) {
        while (qp2.B(j2, j3) < 0) {
            pv5Var = pv5Var.f(j2);
            j2++;
        }
        return pv5Var;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0090 A[LOOP:1: B:30:0x0056->B:43:0x0090, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x0093 A[EDGE_INSN: B:58:0x0093->B:44:0x0093 BREAK  A[LOOP:1: B:30:0x0056->B:43:0x0090], SYNTHETIC] */
    public static final Object b(k82 k82Var) {
        eu3 eu3Var;
        Object objU;
        lb2 lb2Var = j;
        synchronized (c) {
            try {
                eu3Var = lb2Var.h;
                if (eu3Var != null) {
                    k.addAndGet(1);
                }
                objU = u(lb2Var, k82Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (eu3Var != null) {
            try {
                List list = h;
                id5 id5Var = new id5(eu3Var);
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((o82) list.get(i2)).invoke(id5Var, lb2Var);
                }
                k.addAndGet(-1);
            } catch (Throwable th2) {
                k.addAndGet(-1);
                throw th2;
            }
        }
        synchronized (c) {
            d();
            if (eu3Var != null) {
                Object[] objArr = eu3Var.b;
                long[] jArr = eu3Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j2 = jArr[i3];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((255 & j2) < 128) {
                                    p((bz5) objArr[(i3 << 3) + i5]);
                                }
                                j2 >>= 8;
                            }
                            if (i4 != 8) {
                                break;
                            }
                            if (i3 != length) {
                                break;
                            }
                            i3++;
                        }
                    }
                }
            }
        }
        return objU;
    }

    public static final void c() {
        b(a);
    }

    public static final void d() {
        ht3 ht3Var = g;
        int i2 = ht3Var.a;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            zt6 zt6Var = ((zt6[]) ht3Var.c)[i3];
            Object obj = zt6Var != null ? zt6Var.get() : null;
            if (obj != null && o((bz5) obj)) {
                if (i4 != i3) {
                    ((zt6[]) ht3Var.c)[i4] = zt6Var;
                    int[] iArr = (int[]) ht3Var.b;
                    iArr[i4] = iArr[i3];
                }
                i4++;
            }
            i3++;
        }
        for (int i5 = i4; i5 < i2; i5++) {
            ((zt6[]) ht3Var.c)[i5] = null;
            ((int[]) ht3Var.b)[i5] = 0;
        }
        if (i4 != i2) {
            ht3Var.a = i4;
        }
    }

    public static final jv5 e(jv5 jv5Var, k82 k82Var, boolean z) {
        boolean z2 = jv5Var instanceof iu3;
        if (z2 || jv5Var == null) {
            return new xg6(z2 ? (iu3) jv5Var : null, k82Var, null, false, z);
        }
        return new yg6(jv5Var, k82Var, false, z);
    }

    public static final dz5 f(dz5 dz5Var) {
        dz5 dz5VarR;
        jv5 jv5VarH = h();
        dz5 dz5VarR2 = r(dz5Var, jv5VarH.g(), jv5VarH.d());
        if (dz5VarR2 != null) {
            return dz5VarR2;
        }
        synchronized (c) {
            jv5 jv5VarH2 = h();
            dz5VarR = r(dz5Var, jv5VarH2.g(), jv5VarH2.d());
        }
        if (dz5VarR != null) {
            return dz5VarR;
        }
        q();
        throw null;
    }

    public static final dz5 g(dz5 dz5Var, jv5 jv5Var) {
        dz5 dz5VarR;
        dz5 dz5VarR2 = r(dz5Var, jv5Var.g(), jv5Var.d());
        if (dz5VarR2 != null) {
            return dz5VarR2;
        }
        synchronized (c) {
            dz5VarR = r(dz5Var, jv5Var.g(), jv5Var.d());
        }
        if (dz5VarR != null) {
            return dz5VarR;
        }
        q();
        throw null;
    }

    public static final jv5 h() {
        jv5 jv5Var = (jv5) b.u();
        return jv5Var == null ? j : jv5Var;
    }

    public static final k82 i(k82 k82Var, k82 k82Var2, boolean z) {
        if (!z) {
            k82Var2 = null;
        }
        if (k82Var == null || k82Var2 == null || k82Var == k82Var2) {
            return k82Var == null ? k82Var2 : k82Var;
        }
        return new qv5(k82Var, k82Var2, (byte) 0);
    }

    public static final k82 j(k82 k82Var, k82 k82Var2) {
        if (k82Var == null || k82Var2 == null || k82Var == k82Var2) {
            return k82Var == null ? k82Var2 : k82Var;
        }
        return new qv5(k82Var, k82Var2, (byte) 1);
    }

    public static final dz5 k(dz5 dz5Var, bz5 bz5Var) {
        long j2 = e;
        mv5 mv5Var = f;
        if (mv5Var.a > 0) {
            j2 = mv5Var.b[0];
        }
        long j3 = j2 - 1;
        dz5 dz5Var2 = null;
        dz5 dz5Var3 = null;
        for (dz5 dz5VarA = bz5Var.a(); dz5VarA != null; dz5VarA = dz5VarA.b) {
            long j4 = dz5VarA.a;
            if (j4 != 0) {
                if (j4 != 0 && qp2.B(j4, j3) <= 0 && !pv5.o.c(j4)) {
                    if (dz5Var3 != null) {
                        if (qp2.B(dz5VarA.a, dz5Var3.a) >= 0) {
                            dz5Var2 = dz5Var3;
                            break;
                        }
                        break;
                    }
                    dz5Var3 = dz5VarA;
                }
            }
            dz5Var2 = dz5VarA;
            break;
        }
        if (dz5Var2 != null) {
            dz5Var2.a = Long.MAX_VALUE;
            return dz5Var2;
        }
        dz5 dz5VarC = dz5Var.c(Long.MAX_VALUE);
        dz5VarC.b = bz5Var.a();
        bz5Var.b(dz5VarC);
        return dz5VarC;
    }

    public static final void l(jv5 jv5Var, bz5 bz5Var) {
        jv5Var.t(jv5Var.h() + 1);
        k82 k82VarI = jv5Var.i();
        if (k82VarI != null) {
            k82VarI.A(bz5Var);
        }
    }

    public static final HashMap m(long j2, iu3 iu3Var, pv5 pv5Var) {
        long[] jArr;
        pv5 pv5Var2;
        long[] jArr2;
        int i2;
        int i3;
        dz5 dz5VarR;
        eu3 eu3VarX = iu3Var.x();
        if (eu3VarX != null) {
            long jG = iu3Var.g();
            pv5 pv5VarE = iu3Var.d().f(jG).e(iu3Var.j);
            Object[] objArr = eu3VarX.b;
            long[] jArr3 = eu3VarX.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i4 = 0;
                HashMap map = null;
                while (true) {
                    long j3 = jArr3[i4];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((j3 & 255) < 128) {
                                bz5 bz5Var = (bz5) objArr[(i4 << 3) + i7];
                                dz5 dz5VarA = bz5Var.a();
                                jArr2 = jArr3;
                                i2 = i5;
                                i3 = i7;
                                dz5 dz5VarR2 = r(dz5VarA, j2, pv5Var);
                                if (dz5VarR2 != null && (dz5VarR = r(dz5VarA, jG, pv5VarE)) != null && !dz5VarR2.equals(dz5VarR)) {
                                    dz5 dz5VarR3 = r(dz5VarA, jG, iu3Var.d());
                                    if (dz5VarR3 == null) {
                                        q();
                                        throw null;
                                    }
                                    dz5 dz5VarE = bz5Var.e(dz5VarR, dz5VarR2, dz5VarR3);
                                    if (dz5VarE == null) {
                                        return null;
                                    }
                                    if (map == null) {
                                        map = new HashMap();
                                    }
                                    map.put(dz5VarR2, dz5VarE);
                                    map = map;
                                }
                            } else {
                                jArr2 = jArr3;
                                i2 = i5;
                                i3 = i7;
                            }
                            j3 >>= i2;
                            i7 = i3 + 1;
                            i5 = i2;
                            jArr3 = jArr2;
                            pv5VarE = pv5VarE;
                        }
                        jArr = jArr3;
                        pv5Var2 = pv5VarE;
                        if (i6 != i5) {
                            return map;
                        }
                    } else {
                        jArr = jArr3;
                        pv5Var2 = pv5VarE;
                    }
                    if (i4 == length) {
                        return map;
                    }
                    i4++;
                    jArr3 = jArr;
                    pv5VarE = pv5Var2;
                }
            }
        }
        return null;
    }

    public static final dz5 n(dz5 dz5Var, cz5 cz5Var, jv5 jv5Var, dz5 dz5Var2) {
        dz5 dz5VarK;
        if (jv5Var.f()) {
            jv5Var.n(cz5Var);
        }
        long jG = jv5Var.g();
        if (dz5Var2.a == jG) {
            return dz5Var2;
        }
        synchronized (c) {
            dz5VarK = k(dz5Var, cz5Var);
        }
        dz5VarK.a = jG;
        jv5Var.n(cz5Var);
        return dz5VarK;
    }

    public static final boolean o(bz5 bz5Var) {
        dz5 dz5Var;
        long j2 = e;
        mv5 mv5Var = f;
        if (mv5Var.a > 0) {
            j2 = mv5Var.b[0];
        }
        dz5 dz5Var2 = null;
        dz5 dz5VarA = null;
        int i2 = 0;
        for (dz5 dz5VarA2 = bz5Var.a(); dz5VarA2 != null; dz5VarA2 = dz5VarA2.b) {
            long j3 = dz5VarA2.a;
            if (j3 != 0) {
                if (qp2.B(j3, j2) >= 0) {
                    i2++;
                } else if (dz5Var2 == null) {
                    i2++;
                    dz5Var2 = dz5VarA2;
                } else {
                    if (qp2.B(dz5VarA2.a, dz5Var2.a) < 0) {
                        dz5Var = dz5Var2;
                        dz5Var2 = dz5VarA2;
                    } else {
                        dz5Var = dz5VarA2;
                    }
                    if (dz5VarA == null) {
                        dz5VarA = bz5Var.a();
                        dz5 dz5Var3 = dz5VarA;
                        while (true) {
                            if (dz5VarA == null) {
                                dz5VarA = dz5Var3;
                                break;
                            }
                            if (qp2.B(dz5VarA.a, j2) >= 0) {
                                break;
                            }
                            if (qp2.B(dz5Var3.a, dz5VarA.a) < 0) {
                                dz5Var3 = dz5VarA;
                            }
                            dz5VarA = dz5VarA.b;
                        }
                    }
                    dz5Var2.a = 0L;
                    dz5Var2.a(dz5VarA);
                    dz5Var2 = dz5Var;
                }
            }
        }
        return i2 > 1;
    }

    public static final void p(bz5 bz5Var) {
        if (o(bz5Var)) {
            ht3 ht3Var = g;
            int i2 = ht3Var.a;
            int iIdentityHashCode = System.identityHashCode(bz5Var);
            int i3 = -1;
            if (i2 > 0) {
                int i4 = ht3Var.a - 1;
                int i5 = 0;
                while (true) {
                    if (i5 > i4) {
                        i3 = -(i5 + 1);
                        break;
                    }
                    int i6 = (i5 + i4) >>> 1;
                    int i7 = ((int[]) ht3Var.b)[i6];
                    if (i7 < iIdentityHashCode) {
                        i5 = i6 + 1;
                    } else if (i7 > iIdentityHashCode) {
                        i4 = i6 - 1;
                    } else {
                        zt6 zt6Var = ((zt6[]) ht3Var.c)[i6];
                        if (bz5Var == (zt6Var != null ? zt6Var.get() : null)) {
                            i3 = i6;
                            break;
                        }
                        int i8 = i6 - 1;
                        while (true) {
                            if (-1 >= i8 || ((int[]) ht3Var.b)[i8] != iIdentityHashCode) {
                                i6++;
                                int i9 = ht3Var.a;
                                while (true) {
                                    if (i6 >= i9) {
                                        i3 = -(ht3Var.a + 1);
                                        break;
                                    }
                                    if (((int[]) ht3Var.b)[i6] != iIdentityHashCode) {
                                        i3 = -(i6 + 1);
                                        break;
                                    }
                                    zt6 zt6Var2 = ((zt6[]) ht3Var.c)[i6];
                                    if ((zt6Var2 != null ? zt6Var2.get() : null) == bz5Var) {
                                        i3 = i6;
                                        break;
                                    }
                                    i6++;
                                }
                            } else {
                                zt6 zt6Var3 = ((zt6[]) ht3Var.c)[i8];
                                if ((zt6Var3 != null ? zt6Var3.get() : null) == bz5Var) {
                                    i3 = i8;
                                    break;
                                }
                                i8--;
                            }
                        }
                    }
                }
                if (i3 >= 0) {
                    return;
                }
            }
            int i10 = -(i3 + 1);
            zt6[] zt6VarArr = (zt6[]) ht3Var.c;
            int length = zt6VarArr.length;
            if (i2 == length) {
                int i11 = length * 2;
                zt6[] zt6VarArr2 = new zt6[i11];
                int[] iArr = new int[i11];
                int i12 = i10 + 1;
                System.arraycopy(zt6VarArr, i10, zt6VarArr2, i12, i2 - i10);
                System.arraycopy((zt6[]) ht3Var.c, 0, zt6VarArr2, 0, i10);
                ix.v0(i12, i10, i2, (int[]) ht3Var.b, iArr);
                ix.z0(0, i10, 6, (int[]) ht3Var.b, iArr);
                ht3Var.c = zt6VarArr2;
                ht3Var.b = iArr;
            } else {
                int i13 = i10 + 1;
                System.arraycopy(zt6VarArr, i10, zt6VarArr, i13, i2 - i10);
                int[] iArr2 = (int[]) ht3Var.b;
                ix.v0(i13, i10, i2, iArr2, iArr2);
            }
            ((zt6[]) ht3Var.c)[i10] = new zt6(bz5Var);
            ((int[]) ht3Var.b)[i10] = iIdentityHashCode;
            ht3Var.a++;
        }
    }

    public static final void q() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final dz5 r(dz5 dz5Var, long j2, pv5 pv5Var) {
        dz5 dz5Var2 = null;
        while (dz5Var != null) {
            long j3 = dz5Var.a;
            if (j3 != 0 && qp2.B(j3, j2) <= 0 && !pv5Var.c(j3) && (dz5Var2 == null || qp2.B(dz5Var2.a, dz5Var.a) < 0)) {
                dz5Var2 = dz5Var;
            }
            dz5Var = dz5Var.b;
        }
        if (dz5Var2 != null) {
            return dz5Var2;
        }
        return null;
    }

    public static final dz5 s(dz5 dz5Var, bz5 bz5Var) {
        dz5 dz5VarR;
        jv5 jv5VarH = h();
        k82 k82VarE = jv5VarH.e();
        if (k82VarE != null) {
            k82VarE.A(bz5Var);
        }
        dz5 dz5VarR2 = r(dz5Var, jv5VarH.g(), jv5VarH.d());
        if (dz5VarR2 != null) {
            return dz5VarR2;
        }
        synchronized (c) {
            jv5 jv5VarH2 = h();
            dz5 dz5VarA = bz5Var.a();
            dz5VarA.getClass();
            dz5VarR = r(dz5VarA, jv5VarH2.g(), jv5VarH2.d());
            if (dz5VarR == null) {
                q();
                throw null;
            }
        }
        return dz5VarR;
    }

    public static final void t(int i2) {
        mv5 mv5Var = f;
        int i3 = mv5Var.d[i2];
        mv5Var.b(i3, mv5Var.a - 1);
        mv5Var.a--;
        long[] jArr = mv5Var.b;
        long j2 = jArr[i3];
        int i4 = i3;
        while (i4 > 0) {
            int i5 = ((i4 + 1) >> 1) - 1;
            if (qp2.B(jArr[i5], j2) <= 0) {
                break;
            }
            mv5Var.b(i5, i4);
            i4 = i5;
        }
        long[] jArr2 = mv5Var.b;
        int i6 = mv5Var.a >> 1;
        while (i3 < i6) {
            int i7 = (i3 + 1) << 1;
            int i8 = i7 - 1;
            if (i7 < mv5Var.a && qp2.B(jArr2[i7], jArr2[i8]) < 0) {
                if (qp2.B(jArr2[i7], jArr2[i3]) >= 0) {
                    break;
                }
                mv5Var.b(i7, i3);
                i3 = i7;
            } else {
                if (qp2.B(jArr2[i8], jArr2[i3]) >= 0) {
                    break;
                }
                mv5Var.b(i8, i3);
                i3 = i8;
            }
        }
        mv5Var.d[i2] = mv5Var.e;
        mv5Var.e = i2;
    }

    public static final Object u(lb2 lb2Var, k82 k82Var) {
        long j2 = lb2Var.b;
        Object objA = k82Var.A(d.b(j2));
        long j3 = e;
        e = 1 + j3;
        pv5 pv5VarB = d.b(j2);
        d = pv5VarB;
        lb2Var.b = j3;
        lb2Var.a = pv5VarB;
        lb2Var.g = 0;
        lb2Var.h = null;
        lb2Var.o();
        d = d.f(j3);
        return objA;
    }

    public static final void v(jv5 jv5Var) {
        Long lValueOf;
        if (d.c(jv5Var.g())) {
            return;
        }
        long jG = jv5Var.g();
        boolean z = jv5Var.c;
        iu3 iu3Var = jv5Var instanceof iu3 ? (iu3) jv5Var : null;
        Object objValueOf = iu3Var != null ? Boolean.valueOf(iu3Var.m) : "read-only";
        synchronized (c) {
            mv5 mv5Var = f;
            lValueOf = Long.valueOf(mv5Var.a > 0 ? mv5Var.b[0] : -1L);
        }
        throw new IllegalStateException(("Snapshot is not open: snapshotId=" + jG + ", disposed=" + z + ", applied=" + objValueOf + ", lowestPin=" + lValueOf).toString());
    }

    public static final dz5 w(dz5 dz5Var, bz5 bz5Var, jv5 jv5Var) {
        dz5 dz5VarR;
        dz5 dz5VarR2;
        if (jv5Var.f()) {
            jv5Var.n(bz5Var);
        }
        long jG = jv5Var.g();
        dz5 dz5VarR3 = r(dz5Var, jG, jv5Var.d());
        if (dz5VarR3 == null) {
            synchronized (c) {
                jv5 jv5VarH = h();
                dz5 dz5VarA = bz5Var.a();
                dz5VarA.getClass();
                dz5VarR2 = r(dz5VarA, jv5VarH.g(), jv5VarH.d());
                if (dz5VarR2 == null) {
                    q();
                    throw null;
                }
            }
            dz5VarR3 = dz5VarR2;
        }
        if (dz5VarR3.a == jv5Var.g()) {
            return dz5VarR3;
        }
        synchronized (c) {
            dz5VarR = r(bz5Var.a(), jG, jv5Var.d());
            if (dz5VarR == null) {
                q();
                throw null;
            }
            if (dz5VarR.a != jG) {
                dz5 dz5VarK = k(dz5VarR, bz5Var);
                dz5VarK.a(dz5VarR);
                dz5VarK.a = jv5Var.g();
                dz5VarR = dz5VarK;
            }
        }
        jv5Var.n(bz5Var);
        return dz5VarR;
    }
}
