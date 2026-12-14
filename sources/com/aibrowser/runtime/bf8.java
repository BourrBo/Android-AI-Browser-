package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bf8 {
    public static final long a(int i, int i2, jt5 jt5Var, dd5 dd5Var, jt5 jt5Var2) {
        int i3;
        int i4;
        if (!qp2.o(jt5Var, jt5.c)) {
            i = c(jt5Var.a, dd5Var);
            i2 = c(jt5Var.b, dd5Var);
        }
        wh1 wh1Var = jt5Var2.a;
        wh1 wh1Var2 = jt5Var2.b;
        if ((wh1Var instanceof uh1) && i != Integer.MIN_VALUE && i != Integer.MAX_VALUE && i > (i4 = ((uh1) wh1Var).a)) {
            i = i4;
        }
        if ((wh1Var2 instanceof uh1) && i2 != Integer.MIN_VALUE && i2 != Integer.MAX_VALUE && i2 > (i3 = ((uh1) wh1Var2).a)) {
            i2 = i3;
        }
        return (((long) i2) & 4294967295L) | (((long) i) << 32);
    }

    public static final double b(int i, int i2, int i3, int i4, dd5 dd5Var, jt5 jt5Var) {
        double dMax;
        double d = i;
        double d2 = ((double) i3) / d;
        double d3 = i2;
        double d4 = ((double) i4) / d3;
        int iOrdinal = dd5Var.ordinal();
        if (iOrdinal == 0) {
            dMax = Math.max(d2, d4);
        } else {
            if (iOrdinal != 1) {
                bv1.p();
                return 0.0d;
            }
            dMax = Math.min(d2, d4);
        }
        wh1 wh1Var = jt5Var.a;
        if (wh1Var instanceof uh1) {
            double d5 = ((double) ((uh1) wh1Var).a) / d;
            if (dMax > d5) {
                dMax = d5;
            }
        }
        wh1 wh1Var2 = jt5Var.b;
        if (wh1Var2 instanceof uh1) {
            double d6 = ((double) ((uh1) wh1Var2).a) / d3;
            if (dMax > d6) {
                return d6;
            }
        }
        return dMax;
    }

    public static int c(wh1 wh1Var, dd5 dd5Var) {
        if (wh1Var instanceof uh1) {
            return ((uh1) wh1Var).a;
        }
        int iOrdinal = dd5Var.ordinal();
        if (iOrdinal == 0) {
            return Integer.MIN_VALUE;
        }
        if (iOrdinal == 1) {
            return Integer.MAX_VALUE;
        }
        bv1.p();
        return 0;
    }
}
