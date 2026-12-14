package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ya {
    public static final ue4 a = new ue4(24.0f, 24.0f, 24.0f, 24.0f);
    public static final ue4 b;
    public static final ue4 c;
    public static final zn1 d;

    static {
        ds3.l(16.0f);
        b = ds3.l(16.0f);
        c = ds3.l(24.0f);
        d = new zn1(new t6((byte) 1), (byte) 0);
    }

    public static final void a(final mv0 mv0Var, lq3 lq3Var, final o82 o82Var, final o82 o82Var2, final bq5 bq5Var, final long j, final long j2, final long j3, final long j4, final long j5, z92 z92Var, final int i) {
        final lq3 lq3Var2;
        z92Var.X(1378716401);
        int i2 = i | 48 | (z92Var.h(null) ? 256 : 128) | (z92Var.h(o82Var) ? 2048 : 1024) | (z92Var.h(o82Var2) ? 16384 : 8192) | (z92Var.f(bq5Var) ? 131072 : 65536) | (z92Var.e(j) ? 1048576 : 524288) | (z92Var.c(0.0f) ? 8388608 : 4194304) | (z92Var.e(j2) ? 67108864 : 33554432) | (z92Var.e(j3) ? 536870912 : 268435456);
        if (z92Var.N(i2 & 1, ((306783379 & i2) == 306783378 && (((z92Var.e(j5) ? ' ' : (char) 16) | (z92Var.e(j4) ? (char) 4 : (char) 2)) & 19) == 18) ? false : true)) {
            mv0 mv0VarE0 = ds3.e0(-652798794, new va(o82Var, o82Var2, j3, j4, j5, j2, mv0Var), z92Var);
            int i3 = i2 >> 12;
            int i4 = (i3 & 896) | (i3 & 112) | 12582918 | ((i2 >> 9) & 57344);
            iq3 iq3Var = iq3.k;
            q26.a(iq3Var, bq5Var, j, 0L, 0.0f, 0.0f, mv0VarE0, z92Var, i4, 104);
            lq3Var2 = iq3Var;
        } else {
            z92Var.Q();
            lq3Var2 = lq3Var;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82(lq3Var2, o82Var, o82Var2, bq5Var, j, j2, j3, j4, j5, i) { // from class: com.aibrowser.runtime.ra
                public final /* synthetic */ lq3 l;
                public final /* synthetic */ o82 m;
                public final /* synthetic */ o82 n;
                public final /* synthetic */ bq5 o;
                public final /* synthetic */ long p;
                public final /* synthetic */ long q;
                public final /* synthetic */ long r;
                public final /* synthetic */ long s;
                public final /* synthetic */ long t;

                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(7);
                    ya.a(this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, (z92) obj, iZ);
                    return nm6.a;
                }
            };
        }
    }

    public static final void b(mv0 mv0Var, z92 z92Var, int i) {
        z92Var.X(-917637668);
        if (z92Var.N(i & 1, (i & 147) != 146)) {
            Object objK = z92Var.K();
            if (objK == dx0.a) {
                objK = new af((byte) 4);
                z92Var.g0(objK);
            }
            am3 am3Var = (am3) objK;
            int iB = y75.B(z92Var);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, iq3.k);
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, am3Var);
            qu2.M(wz7.o, z92Var, zl4VarL);
            tv0 tv0Var = wz7.q;
            if (z92Var.S || !qp2.o(z92Var.K(), Integer.valueOf(iB))) {
                ps4.s(iB, z92Var, iB, tv0Var);
            }
            qu2.M(wz7.n, z92Var, lq3VarD0);
            mv0Var.invoke(z92Var, 6);
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new ta(mv0Var, i, (byte) 0);
        }
    }

    public static final void c(final z72 z72Var, final mv0 mv0Var, final o82 o82Var, final o82 o82Var2, final o82 o82Var3, final bq5 bq5Var, final long j, final long j2, final long j3, final long j4, final nh1 nh1Var, z92 z92Var, final int i, final int i2) {
        int i3;
        mv0 mv0Var2;
        int i4;
        z92Var.X(-867616355);
        if ((i & 6) == 0) {
            i3 = (z92Var.h(z72Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            mv0Var2 = mv0Var;
            i3 |= z92Var.h(mv0Var2) ? 32 : 16;
        } else {
            mv0Var2 = mv0Var;
        }
        if ((i & 384) == 0) {
            i3 |= z92Var.f(iq3.k) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= z92Var.h(o82Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= z92Var.h(null) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= z92Var.h(o82Var2) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= z92Var.h(o82Var3) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= z92Var.f(bq5Var) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= z92Var.e(j) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= z92Var.e(j2) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (z92Var.e(j3) ? 4 : 2);
        } else {
            i4 = i2;
        }
        int i5 = i3;
        if ((i2 & 48) == 0) {
            i4 |= z92Var.e(j4) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= z92Var.c(0.0f) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= z92Var.f(nh1Var) ? 2048 : 1024;
        }
        int i6 = i4;
        if (z92Var.N(i5 & 1, ((i5 & 306783379) == 306783378 && (i6 & 1171) == 1170) ? false : true)) {
            d(z72Var, nh1Var, ds3.e0(527420759, new xa(o82Var2, o82Var3, bq5Var, j, j2, j3, j4, o82Var, mv0Var2), z92Var), z92Var, ((i6 >> 3) & 896) | (i5 & 14) | 3072 | ((i5 >> 3) & 112));
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.qa
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(i | 1);
                    int iZ2 = hw2.z(i2);
                    ya.c(z72Var, mv0Var, o82Var, o82Var2, o82Var3, bq5Var, j, j2, j3, j4, nh1Var, (z92) obj, iZ, iZ2);
                    return nm6.a;
                }
            };
        }
    }

    public static final void d(z72 z72Var, nh1 nh1Var, mv0 mv0Var, z92 z92Var, int i) {
        int i2;
        z92Var.X(24925658);
        if ((i & 6) == 0) {
            i2 = (z92Var.h(z72Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.f(iq3.k) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.f(nh1Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var.h(mv0Var) ? 2048 : 1024;
        }
        if (z92Var.N(i2 & 1, (i2 & 1171) != 1170)) {
            ((y91) z92Var.j(d)).a(new oz5(z72Var, nh1Var, mv0Var), z92Var, 0);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new sa(z72Var, nh1Var, mv0Var, i);
        }
    }
}
