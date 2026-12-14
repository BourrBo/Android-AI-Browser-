package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class au7 {
    public static final dq5 a = dq5.q;
    public static final vs0 b;
    public static final float c;
    public static final float d;
    public static final vs0 e;
    public static final float f;
    public static final vs0 g;
    public static final float h;
    public static final vs0 i;
    public static final al6 j;
    public static final vs0 k;
    public static final float l;
    public static final vs0 m;

    static {
        vs0 vs0Var = vs0.r;
        b = vs0Var;
        c = 0.38f;
        d = 8.0f;
        e = vs0Var;
        f = 0.12f;
        g = vs0.u;
        h = 1.0f;
        i = vs0.s;
        j = al6.o;
        k = vs0Var;
        l = 0.38f;
        m = vs0.v;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d6 A[LOOP:2: B:31:0x007f->B:42:0x00d6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x00dd A[EDGE_INSN: B:50:0x00dd->B:43:0x00dd BREAK  A[LOOP:2: B:31:0x007f->B:42:0x00d6], SYNTHETIC] */
    public static final lt3 a(qk5 qk5Var, ArrayList arrayList, k82 k82Var, o82 o82Var, q82 q82Var) {
        long j2;
        qk5 qk5Var2;
        k82 k82Var2 = k82Var;
        long j3 = qk5Var.a.c;
        pk5 pk5Var = qk5Var.b;
        long j4 = pk5Var.c;
        if (j3 == j4) {
            lt3 lt3Var = pi3.a;
            lt3 lt3Var2 = new lt3();
            lt3Var2.i(j3, qk5Var);
            return lt3Var2;
        }
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (((Number) k82Var2.A(it.next())).longValue() == j3) {
                break;
            }
            i2++;
        }
        Iterator it2 = arrayList.iterator();
        int i3 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i3 = -1;
                break;
            }
            if (((Number) k82Var2.A(it2.next())).longValue() == j4) {
                break;
            }
            i3++;
        }
        if (i2 == -1 || i3 == -1) {
            lt3 lt3Var3 = pi3.a;
            lt3Var3.getClass();
            return lt3Var3;
        }
        int iMin = Math.min(i2, i3);
        int iMax = Math.max(i2, i3);
        boolean z = i2 > i3;
        lt3 lt3Var4 = pi3.a;
        lt3 lt3Var5 = new lt3();
        if (iMin <= iMax) {
            while (true) {
                Object obj = arrayList.get(iMin);
                long jLongValue = ((Number) k82Var2.A(obj)).longValue();
                if (jLongValue != j3) {
                    j2 = j3;
                    if (jLongValue == j4) {
                        qk5Var2 = (qk5) q82Var.F(obj, Boolean.FALSE, Integer.valueOf(pk5Var.b), Boolean.valueOf(z));
                    } else {
                        qk5Var2 = (qk5) o82Var.invoke(obj, Boolean.valueOf(z));
                    }
                    if (qk5Var2 != null) {
                        lt3Var5.i(jLongValue, qk5Var2);
                    }
                    if (iMin != iMax) {
                        break;
                    }
                    iMin++;
                    k82Var2 = k82Var;
                    j3 = j2;
                } else {
                    j2 = j3;
                    qk5Var2 = (qk5) q82Var.F(obj, Boolean.TRUE, Integer.valueOf(qk5Var.a.b), Boolean.valueOf(z));
                }
                if (qk5Var2 != null) {
                    lt3Var5.i(jLongValue, qk5Var2);
                }
                if (iMin != iMax) {
                    break;
                    break;
                }
                iMin++;
                k82Var2 = k82Var;
                j3 = j2;
            }
        }
        return lt3Var5;
    }

    public static al6 b() {
        return j;
    }

    public static final qs5 c(pb6 pb6Var, int i2, int i3, int i4, long j2, boolean z, boolean z2) {
        qk5 qk5Var;
        if (z) {
            qk5Var = null;
        } else {
            int i5 = zb6.c;
            int i6 = (int) (j2 >> 32);
            int i7 = (int) (4294967295L & j2);
            qk5Var = new qk5(new pk5(xt7.a(pb6Var, i6), i6, 1L), new pk5(xt7.a(pb6Var, i7), i7, 1L), zb6.h(j2));
        }
        return new qs5(z2, 1, 1, qk5Var, new jk5(1L, 1, i2, i3, i4, pb6Var));
    }

    public static final zh1 d(zh1 zh1Var, zh1 zh1Var2) {
        int iOrdinal = zh1Var2.ordinal();
        zh1 zh1Var3 = zh1.k;
        if (iOrdinal != 0) {
            zh1 zh1Var4 = zh1.m;
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    return zh1Var4;
                }
                bv1.p();
                return null;
            }
            int iOrdinal2 = zh1Var.ordinal();
            if (iOrdinal2 != 0) {
                if (iOrdinal2 == 1) {
                    return zh1.l;
                }
                if (iOrdinal2 == 2) {
                    return zh1Var4;
                }
                bv1.p();
                return null;
            }
        }
        return zh1Var3;
    }
}
