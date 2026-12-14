package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ws0 {
    public static final zn1 a = new zn1(new i5((byte) 14), (byte) 1);
    public static final zn1 b = new zn1(new i5((byte) 15), (byte) 1);

    public static final long a(us0 us0Var, long j) {
        long j2 = us0Var.a;
        long j3 = us0Var.U;
        long j4 = us0Var.Q;
        long j5 = us0Var.M;
        long j6 = us0Var.q;
        int i = ps0.h;
        if (pl6.a(j, j2)) {
            return us0Var.b;
        }
        if (pl6.a(j, us0Var.f)) {
            return us0Var.g;
        }
        if (pl6.a(j, us0Var.j)) {
            return us0Var.k;
        }
        if (pl6.a(j, us0Var.n)) {
            return us0Var.o;
        }
        if (pl6.a(j, us0Var.w)) {
            return us0Var.x;
        }
        if (pl6.a(j, us0Var.c)) {
            return us0Var.d;
        }
        if (pl6.a(j, us0Var.h)) {
            return us0Var.i;
        }
        if (pl6.a(j, us0Var.l)) {
            return us0Var.m;
        }
        if (pl6.a(j, us0Var.y)) {
            return us0Var.z;
        }
        if (pl6.a(j, us0Var.u)) {
            return us0Var.v;
        }
        if (!pl6.a(j, us0Var.p)) {
            if (pl6.a(j, us0Var.r)) {
                return us0Var.s;
            }
            if (!pl6.a(j, us0Var.D) && !pl6.a(j, us0Var.F) && !pl6.a(j, us0Var.G) && !pl6.a(j, us0Var.H) && !pl6.a(j, us0Var.I) && !pl6.a(j, us0Var.J) && !pl6.a(j, us0Var.E)) {
                if (pl6.a(j, us0Var.K) || pl6.a(j, us0Var.L)) {
                    return j5;
                }
                if (pl6.a(j, us0Var.O) || pl6.a(j, us0Var.P)) {
                    return j4;
                }
                return (pl6.a(j, us0Var.S) || pl6.a(j, us0Var.T)) ? j3 : ps0.g;
            }
        }
        return j6;
    }

    public static final long b(long j, z92 z92Var) {
        z92Var.W(89374938);
        long jA = a((us0) z92Var.j(a), j);
        if (jA == 16) {
            jA = ((ps0) z92Var.j(e01.a)).a;
        }
        z92Var.p(false);
        return jA;
    }

    public static us0 c(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, int i, int i2) {
        return new us0(j, j2, j3, j4, (i & 16) != 0 ? qs0.d : j5, j6, (i & 64) != 0 ? qs0.k : j7, j8, (i & 256) != 0 ? qs0.l : j9, j10, (i & 1024) != 0 ? qs0.q : j11, (i & 2048) != 0 ? qs0.H : j12, (i & 4096) != 0 ? qs0.r : j13, j14, (i & 16384) != 0 ? qs0.f : j15, j16, (65536 & i) != 0 ? qs0.o : j17, j18, (262144 & i) != 0 ? qs0.p : j19, (524288 & i) != 0 ? j : j20, (1048576 & i) != 0 ? qs0.e : j21, (2097152 & i) != 0 ? qs0.c : j22, qs0.a, qs0.g, qs0.b, qs0.h, j23, (134217728 & i) != 0 ? qs0.u : j24, (268435456 & i) != 0 ? qs0.x : j25, (536870912 & i) != 0 ? qs0.A : j26, (i2 & 8) != 0 ? qs0.G : j32, (1073741824 & i) != 0 ? qs0.B : j27, (i & Integer.MIN_VALUE) != 0 ? qs0.C : j28, (i2 & 1) != 0 ? qs0.D : j29, (i2 & 2) != 0 ? qs0.E : j30, (i2 & 4) != 0 ? qs0.F : j31, (i2 & 16) != 0 ? qs0.v : j33, (i2 & 32) != 0 ? qs0.w : j34, (i2 & 64) != 0 ? qs0.i : j35, (i2 & 128) != 0 ? qs0.j : j36, (i2 & 256) != 0 ? qs0.y : j37, (i2 & 512) != 0 ? qs0.z : j38, (i2 & 1024) != 0 ? qs0.m : j39, (i2 & 2048) != 0 ? qs0.n : j40, (i2 & 4096) != 0 ? qs0.I : j41, (i2 & 8192) != 0 ? qs0.J : j42, (i2 & 16384) != 0 ? qs0.s : j43, (32768 & i2) != 0 ? qs0.t : j44);
    }

    public static final long d(us0 us0Var, vs0 vs0Var) {
        switch (vs0Var.ordinal()) {
            case 0:
                return us0Var.n;
            case 1:
                return us0Var.w;
            case 2:
                return us0Var.y;
            case 3:
                return us0Var.v;
            case 4:
                return us0Var.e;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return us0Var.u;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return us0Var.o;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return us0Var.x;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return us0Var.z;
            case lo8.a /* 9 */:
                return us0Var.b;
            case lo8.b /* 10 */:
                return us0Var.d;
            case 11:
                return us0Var.M;
            case lo8.c /* 12 */:
                return us0Var.N;
            case 13:
                return us0Var.g;
            case 14:
                return us0Var.i;
            case xb8.e /* 15 */:
                return us0Var.Q;
            case 16:
                return us0Var.R;
            case 17:
                return us0Var.q;
            case 18:
                return us0Var.s;
            case 19:
                return us0Var.k;
            case 20:
                return us0Var.m;
            case 21:
                return us0Var.U;
            case 22:
                return us0Var.V;
            case 23:
                return us0Var.A;
            case 24:
                return us0Var.B;
            case 25:
                return us0Var.a;
            case 26:
                return us0Var.c;
            case 27:
                return us0Var.K;
            case 28:
                return us0Var.L;
            case 29:
                return us0Var.C;
            case 30:
                return us0Var.f;
            case 31:
                return us0Var.h;
            case 32:
                return us0Var.O;
            case 33:
                return us0Var.P;
            case 34:
                return us0Var.p;
            case 35:
                return us0Var.D;
            case 36:
                return us0Var.F;
            case 37:
                return us0Var.G;
            case 38:
                return us0Var.H;
            case 39:
                return us0Var.I;
            case 40:
                return us0Var.J;
            case 41:
                return us0Var.E;
            case 42:
                return us0Var.t;
            case 43:
                return us0Var.r;
            case 44:
                return us0Var.j;
            case 45:
                return us0Var.l;
            case 46:
                return us0Var.S;
            case 47:
                return us0Var.T;
            default:
                lw.q();
                return 0L;
        }
    }

    public static final long e(vs0 vs0Var, z92 z92Var) {
        return d((us0) z92Var.j(a), vs0Var);
    }

    public static us0 f(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, int i, int i2) {
        long j45 = (i & 1) != 0 ? rs0.z : j;
        return new us0(j45, (i & 2) != 0 ? rs0.j : j2, (i & 4) != 0 ? rs0.A : j3, (i & 8) != 0 ? rs0.k : j4, (i & 16) != 0 ? rs0.e : j5, (i & 32) != 0 ? rs0.E : j6, (i & 64) != 0 ? rs0.n : j7, (i & 128) != 0 ? rs0.F : j8, (i & 256) != 0 ? rs0.o : j9, (i & 512) != 0 ? rs0.R : j10, (i & 1024) != 0 ? rs0.t : j11, (i & 2048) != 0 ? rs0.S : j12, (i & 4096) != 0 ? rs0.u : j13, (i & 8192) != 0 ? rs0.a : j14, (i & 16384) != 0 ? rs0.g : j15, (i & 32768) != 0 ? rs0.I : j16, (65536 & i) != 0 ? rs0.r : j17, (131072 & i) != 0 ? rs0.Q : j18, (262144 & i) != 0 ? rs0.s : j19, (524288 & i) != 0 ? j45 : j20, (1048576 & i) != 0 ? rs0.f : j21, (2097152 & i) != 0 ? rs0.d : j22, rs0.b, rs0.h, rs0.c, rs0.i, (67108864 & i) != 0 ? rs0.x : j23, (134217728 & i) != 0 ? rs0.y : j24, (268435456 & i) != 0 ? rs0.D : j25, (536870912 & i) != 0 ? rs0.J : j26, (i2 & 8) != 0 ? rs0.P : j32, (1073741824 & i) != 0 ? rs0.K : j27, (i & Integer.MIN_VALUE) != 0 ? rs0.L : j28, (i2 & 1) != 0 ? rs0.M : j29, (i2 & 2) != 0 ? rs0.N : j30, (i2 & 4) != 0 ? rs0.O : j31, (i2 & 16) != 0 ? rs0.B : j33, (i2 & 32) != 0 ? rs0.C : j34, (i2 & 64) != 0 ? rs0.l : j35, (i2 & 128) != 0 ? rs0.m : j36, (i2 & 256) != 0 ? rs0.G : j37, (i2 & 512) != 0 ? rs0.H : j38, (i2 & 1024) != 0 ? rs0.p : j39, (i2 & 2048) != 0 ? rs0.q : j40, (i2 & 4096) != 0 ? rs0.T : j41, (i2 & 8192) != 0 ? rs0.U : j42, (i2 & 16384) != 0 ? rs0.v : j43, (i2 & 32768) != 0 ? rs0.w : j44);
    }
}
