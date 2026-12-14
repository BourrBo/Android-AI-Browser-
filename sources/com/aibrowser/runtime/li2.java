package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class li2 {
    public static final lq3 a = qt5.h(iq3.k, he.Q);

    public static final void a(final hj2 hj2Var, String str, lq3 lq3Var, long j, z92 z92Var, final int i, final int i2) {
        String str2;
        z92 z92Var2;
        final long j2;
        final lq3 lq3Var2;
        z92Var.X(-126890956);
        int i3 = (z92Var.f(hj2Var) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i3 |= z92Var.f(str) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= z92Var.f(lq3Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= ((i2 & 8) == 0 && z92Var.e(j)) ? 2048 : 1024;
        }
        if (z92Var.N(i3 & 1, (i3 & 1171) != 1170)) {
            z92Var.S();
            if ((i & 1) == 0 || z92Var.x()) {
                if (i4 != 0) {
                    lq3Var = iq3.k;
                }
                if ((i2 & 8) != 0) {
                    j = ((ps0) z92Var.j(e01.a)).a;
                    i3 &= -7169;
                }
            } else {
                z92Var.Q();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
            }
            lq3 lq3Var3 = lq3Var;
            long j3 = j;
            z92Var.q();
            str2 = str;
            z92Var2 = z92Var;
            b(ya8.c(hj2Var, z92Var), str2, lq3Var3, j3, z92Var2, (i3 & 112) | 8 | (i3 & 896) | (i3 & 7168));
            lq3Var2 = lq3Var3;
            j2 = j3;
        } else {
            str2 = str;
            z92Var2 = z92Var;
            z92Var2.Q();
            j2 = j;
            lq3Var2 = lq3Var;
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            final String str3 = str2;
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.ji2
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    li2.a(hj2Var, str3, lq3Var2, j2, (z92) obj, hw2.z(i | 1), i2);
                    return nm6.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0118  */
    public static final void b(final dh4 dh4Var, final String str, final lq3 lq3Var, final long j, z92 z92Var, final int i) {
        int i2;
        lq3 lq3VarA;
        z92Var.X(-2142239481);
        if ((i & 6) == 0) {
            i2 = (z92Var.h(dh4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.f(lq3Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var.e(j) ? 2048 : 1024;
        }
        if (z92Var.N(i2 & 1, (i2 & 1171) != 1170)) {
            z92Var.S();
            if ((i & 1) != 0 && !z92Var.x()) {
                z92Var.Q();
            }
            z92Var.q();
            boolean z = (((i2 & 7168) ^ 3072) > 2048 && z92Var.e(j)) || (i2 & 3072) == 2048;
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (z || objK == wz7Var) {
                objK = pl6.a(j, ps0.g) ? null : new g50(j, 5);
                z92Var.g0(objK);
            }
            g50 g50Var = (g50) objK;
            lq3 lq3Var2 = iq3.k;
            if (str != null) {
                z92Var.W(-536990979);
                boolean z2 = (i2 & 112) == 32;
                Object objK2 = z92Var.K();
                if (z2 || objK2 == wz7Var) {
                    objK2 = new h30(str, (byte) 8);
                    z92Var.g0(objK2);
                }
                lq3VarA = jm5.a(lq3Var2, false, (k82) objK2);
                z92Var.p(false);
            } else {
                z92Var.W(-536832197);
                z92Var.p(false);
                lq3VarA = lq3Var2;
            }
            if (kt5.a(dh4Var.h(), 9205357640488583168L)) {
                lq3Var2 = a;
            } else {
                long jH = dh4Var.h();
                if (Float.isInfinite(Float.intBitsToFloat((int) (jH >> 32))) && Float.isInfinite(Float.intBitsToFloat((int) (jH & 4294967295L)))) {
                    lq3Var2 = a;
                }
            }
            g70.a(fr7.d(lq3Var.y0(lq3Var2), dh4Var, r01.b, g50Var, 22).y0(lq3VarA), z92Var, 0);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.ki2
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    li2.b(dh4Var, str, lq3Var, j, (z92) obj, hw2.z(i | 1));
                    return nm6.a;
                }
            };
        }
    }
}
