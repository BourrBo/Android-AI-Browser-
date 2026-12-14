package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class j01 extends kq3 implements ux0, dm3 {
    public boolean A;
    public a80 B;
    public final xe5 C;
    public boolean E;
    public boolean G;
    public c74 y;
    public final hf5 z;
    public final q70 D = new q70((byte) 0);
    public long F = -1;

    public j01(c74 c74Var, hf5 hf5Var, boolean z, a80 a80Var, xe5 xe5Var) {
        this.y = c74Var;
        this.z = hf5Var;
        this.A = z;
        this.B = a80Var;
        this.C = xe5Var;
    }

    public static boolean g1(j01 j01Var, c15 c15Var, long j, long j2, int i) {
        if ((i & 1) != 0) {
            j = j01Var.f1();
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = 0;
        }
        long jI1 = j01Var.i1(c15Var, j3, j2);
        return Math.abs(Float.intBitsToFloat((int) (jI1 >> 32))) <= 0.5f && Math.abs(Float.intBitsToFloat((int) (jI1 & 4294967295L))) <= 0.5f;
    }

    @Override // com.aibrowser.runtime.kq3
    public final boolean T0() {
        return false;
    }

    @Override // com.aibrowser.runtime.dm3
    public final void b(long j) {
        int iA;
        long j2;
        long jF1 = f1();
        this.F = j;
        int iOrdinal = this.y.ordinal();
        if (iOrdinal == 0) {
            iA = qp2.A((int) (j & 4294967295L), (int) (jF1 & 4294967295L));
        } else {
            if (iOrdinal != 1) {
                lw.q();
                return;
            }
            iA = qp2.A((int) (j >> 32), (int) (jF1 >> 32));
        }
        if (iA >= 0) {
            return;
        }
        if (this.A) {
            j2 = 0;
        } else {
            j2 = this.y == c74.k ? ((long) (((int) (jF1 & 4294967295L)) - ((int) (j & 4294967295L)))) & 4294967295L : ((long) (((int) (jF1 >> 32)) - ((int) (j >> 32)))) << 32;
        }
        long j3 = j2;
        c15 c15Var = (c15) this.C.a();
        if (c15Var == null || this.G || this.E || !g1(this, c15Var, jF1, 0L, 2) || g1(this, c15Var, 0L, j3, 1)) {
            return;
        }
        this.E = true;
        h1(j3);
    }

    public final float e1(a80 a80Var, long j) {
        float f;
        c15 c15Var;
        int iCompare;
        long j2 = this.F;
        nu3 nu3Var = this.D.a;
        int i = nu3Var.m - 1;
        Object[] objArr = nu3Var.k;
        if (i < objArr.length) {
            c15Var = null;
            while (true) {
                if (i < 0) {
                    f = 0.0f;
                    break;
                }
                c15 c15Var2 = (c15) ((g01) objArr[i]).a.a();
                if (c15Var2 != null) {
                    long jE = c15Var2.e();
                    long jD = fo2.D(f1());
                    f = 0.0f;
                    int iOrdinal = this.y.ordinal();
                    if (iOrdinal == 0) {
                        iCompare = Float.compare(Float.intBitsToFloat((int) (jE & 4294967295L)), Float.intBitsToFloat((int) (jD & 4294967295L)));
                    } else {
                        if (iOrdinal != 1) {
                            lw.q();
                            return 0.0f;
                        }
                        iCompare = Float.compare(Float.intBitsToFloat((int) (jE >> 32)), Float.intBitsToFloat((int) (jD >> 32)));
                    }
                    if (iCompare > 0) {
                        if (c15Var != null) {
                            break;
                        }
                        c15Var = c15Var2;
                        break;
                    }
                    c15Var = c15Var2;
                }
                i--;
            }
        } else {
            f = 0.0f;
            c15Var = null;
        }
        if (c15Var == null) {
            c15 c15Var3 = this.E ? (c15) this.C.a() : null;
            if (c15Var3 == null) {
                return f;
            }
            c15Var = c15Var3;
        }
        long jD2 = fo2.D(j2);
        int iOrdinal2 = this.y.ordinal();
        if (iOrdinal2 == 0) {
            float f2 = c15Var.b;
            return a80Var.a(f2 - ((int) (j & 4294967295L)), c15Var.d - f2, Float.intBitsToFloat((int) (jD2 & 4294967295L)));
        }
        if (iOrdinal2 == 1) {
            float f3 = c15Var.a;
            return a80Var.a(f3 - ((int) (j >> 32)), c15Var.c - f3, Float.intBitsToFloat((int) (jD2 >> 32)));
        }
        lw.q();
        return f;
    }

    public final long f1() {
        long j = this.F;
        if (eo2.a(j, -1L)) {
            return 0L;
        }
        return j;
    }

    public final void h1(long j) {
        a80 a80VarJ1 = j1();
        if (this.G) {
            ul2.c("launchAnimation called when previous animation was running");
        }
        j1().getClass();
        rn6 rn6Var = new rn6(a80.b());
        qp2.U(S0(), null, g31.n, new i01(this, rn6Var, a80VarJ1, j, null), 1);
    }

    public final long i1(c15 c15Var, long j, long j2) {
        long jD = fo2.D(j);
        int iOrdinal = this.y.ordinal();
        if (iOrdinal == 0) {
            a80 a80VarJ1 = j1();
            float f = c15Var.b;
            return (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(a80VarJ1.a(f - ((int) (j2 & 4294967295L)), c15Var.d - f, Float.intBitsToFloat((int) (jD & 4294967295L))))) & 4294967295L);
        }
        if (iOrdinal != 1) {
            lw.q();
            return 0L;
        }
        a80 a80VarJ2 = j1();
        float f2 = c15Var.a;
        return (((long) Float.floatToRawIntBits(a80VarJ2.a(f2 - ((int) (j2 >> 32)), c15Var.c - f2, Float.intBitsToFloat((int) (jD >> 32))))) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
    }

    public final a80 j1() {
        a80 a80Var = this.B;
        return a80Var == null ? (a80) t60.s(this, c80.a()) : a80Var;
    }
}
