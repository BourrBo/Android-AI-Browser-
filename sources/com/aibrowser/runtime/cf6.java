package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class cf6 {
    public static final ue4 a = new ue4(8.0f, 4.0f, 8.0f, 4.0f);

    public static final void a(final ef6 ef6Var, lq3 lq3Var, float f, bq5 bq5Var, long j, long j2, final mv0 mv0Var, z92 z92Var, final int i) {
        int i2;
        lq3 lq3Var2;
        final float f2;
        final bq5 bq5Var2;
        final long j3;
        final long j4;
        float f3;
        long jE;
        int i3;
        bq5 bq5Var3;
        long j5;
        z92Var.X(-343758958);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? z92Var.f(ef6Var) : z92Var.h(ef6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 3504;
        if ((i & 24576) == 0) {
            i4 = i2 | 11696;
        }
        if ((196608 & i) == 0) {
            i4 |= 65536;
        }
        if ((1572864 & i) == 0) {
            i4 |= 524288;
        }
        int i5 = 113246208 | i4;
        if ((805306368 & i) == 0) {
            i5 |= z92Var.h(mv0Var) ? 536870912 : 268435456;
        }
        if (z92Var.N(i5 & 1, (306783379 & i5) != 306783378)) {
            z92Var.S();
            if ((i & 1) == 0 || z92Var.x()) {
                f3 = ze6.a;
                bq5 bq5VarA = hq5.a(or7.b, z92Var);
                long jE2 = ws0.e(or7.c, z92Var);
                jE = ws0.e(or7.a, z92Var);
                i3 = i5 & (-4186113);
                bq5Var3 = bq5VarA;
                j5 = jE2;
                lq3Var2 = iq3.k;
            } else {
                z92Var.Q();
                i3 = i5 & (-4186113);
                lq3Var2 = lq3Var;
                f3 = f;
                bq5Var3 = bq5Var;
                j5 = j;
                jE = j2;
            }
            z92Var.q();
            z92Var.W(-1719831991);
            z92Var.p(false);
            int i6 = i3 >> 9;
            q26.a(lq3Var2, bq5Var3, jE, 0L, 0.0f, 0.0f, ds3.e0(-1573998995, new bf6(f3, j5, mv0Var), z92Var), z92Var, (57344 & i6) | 12582912 | (i6 & 458752), 72);
            f2 = f3;
            j3 = j5;
            bq5Var2 = bq5Var3;
            j4 = jE;
        } else {
            z92Var.Q();
            lq3Var2 = lq3Var;
            f2 = f;
            bq5Var2 = bq5Var;
            j3 = j;
            j4 = j2;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            final lq3 lq3Var3 = lq3Var2;
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.af6
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    cf6.a(ef6Var, lq3Var3, f2, bq5Var2, j3, j4, mv0Var, (z92) obj, hw2.z(i | 1));
                    return nm6.a;
                }
            };
        }
    }

    public static final void b(eq4 eq4Var, mv0 mv0Var, ff6 ff6Var, lq3 lq3Var, boolean z, mv0 mv0Var2, z92 z92Var, int i) {
        int i2;
        lq3 lq3Var2;
        boolean z2;
        z92Var.X(-293753984);
        if ((i & 6) == 0) {
            i2 = (z92Var.f(eq4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.h(mv0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? z92Var.f(ff6Var) : z92Var.h(ff6Var) ? 256 : 128;
        }
        int i3 = i2 | 14380032;
        if ((100663296 & i) == 0) {
            i3 |= z92Var.h(mv0Var2) ? 67108864 : 33554432;
        }
        if (z92Var.N(i3 & 1, (38347923 & i3) != 38347922)) {
            pg6 pg6VarF0 = he.f0(ff6Var.b, "tooltip transition", z92Var, 48);
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (objK == wz7Var) {
                objK = ip2.A(null);
                z92Var.g0(objK);
            }
            ku3 ku3Var = (ku3) objK;
            Object objK2 = z92Var.K();
            if (objK2 == wz7Var) {
                new b8(ku3Var, (byte) 26);
                objK2 = new ef6();
                z92Var.g0(objK2);
            }
            i98.a(eq4Var, ds3.e0(-527401546, new tn3(pg6VarF0, mv0Var, (ef6) objK2), z92Var), ff6Var, ds3.e0(-23901870, new i30(ku3Var, mv0Var2, (byte) 3), z92Var), z92Var, (i3 & 14) | 100663344 | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (i3 & 29360128));
            lq3Var2 = iq3.k;
            z2 = true;
        } else {
            z92Var.Q();
            lq3Var2 = lq3Var;
            z2 = z;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new g30(eq4Var, mv0Var, ff6Var, lq3Var2, z2, mv0Var2, i);
        }
    }
}
