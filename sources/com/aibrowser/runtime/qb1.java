package com.aibrowser.runtime;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qb1 {
    public static final fq4 a;

    static {
        a = new fq4((30 & 1) == 0, gj5.k, true, true, 0);
    }

    public static final void a(z66 z66Var, m66 m66Var, z92 z92Var, int i) {
        z92 z92Var2;
        z92Var.X(1904307118);
        int i2 = (z92Var.f(z66Var) ? 4 : 2) | i | (z92Var.h(m66Var) ? 32 : 16);
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            z92Var.W(-1009482584);
            Context context = (Context) z92Var.j(ie.b);
            z92Var.p(false);
            boolean zH = z92Var.h(m66Var) | ((i2 & 14) == 4) | z92Var.h(context);
            Object objK = z92Var.K();
            if (zH || objK == dx0.a) {
                objK = new p6(m66Var, context, z66Var, (byte) 12);
                z92Var.g0(objK);
            }
            z92Var2 = z92Var;
            d11.b(null, null, (k82) objK, z92Var2, 0, 3);
        } else {
            z92Var2 = z92Var;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new wa0((byte) 21, i, z66Var, m66Var);
        }
    }

    public static final void b(final int i, final long j, z92 z92Var, final int i2) {
        int i3;
        final long j2;
        z92Var.X(-1240244237);
        if ((i2 & 6) == 0) {
            i3 = (z92Var.d(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= z92Var.e(j) ? 32 : 16;
        }
        if (z92Var.N(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) z92Var.j(ie.b);
            boolean zF = ((i3 & 14) == 4) | z92Var.f(context);
            Object objK = z92Var.K();
            Object obj = dx0.a;
            if (zF || objK == obj) {
                objK = Integer.valueOf(context.obtainStyledAttributes(new int[]{i}).getResourceId(0, -1));
                z92Var.g0(objK);
            }
            int iIntValue = ((Number) objK).intValue();
            if (iIntValue == -1) {
                s05 s05VarR = z92Var.r();
                if (s05VarR != null) {
                    final byte b = 1;
                    s05VarR.d = new o82() { // from class: com.aibrowser.runtime.pb1
                        @Override // com.aibrowser.runtime.o82
                        public final Object invoke(Object obj2, Object obj3) {
                            byte b2 = b;
                            nm6 nm6Var = nm6.a;
                            int i4 = i2;
                            long j3 = j;
                            int i5 = i;
                            z92 z92Var2 = (z92) obj2;
                            ((Integer) obj3).intValue();
                            switch (b2) {
                                case 0:
                                    qb1.b(i5, j3, z92Var2, hw2.z(i4 | 1));
                                    break;
                                default:
                                    qb1.b(i5, j3, z92Var2, hw2.z(i4 | 1));
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    return;
                }
                return;
            }
            j2 = j;
            boolean z = true;
            dh4 dh4VarE = qk7.e(iIntValue, z92Var);
            if ((i3 & 112) != 32) {
                z = false;
            }
            Object objK2 = z92Var.K();
            if (z || objK2 == obj) {
                objK2 = j2 == 16 ? null : zs8.U0(j2);
                z92Var.g0(objK2);
            }
            g70.a(fr7.d(qt5.h(iq3.k, c11.a()), dh4VarE, r01.b, (g50) objK2, 22), z92Var, 0);
        } else {
            j2 = j;
            z92Var.Q();
        }
        s05 s05VarR2 = z92Var.r();
        if (s05VarR2 != null) {
            final byte b2 = 0;
            s05VarR2.d = new o82() { // from class: com.aibrowser.runtime.pb1
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj2, Object obj3) {
                    byte b3 = b2;
                    nm6 nm6Var = nm6.a;
                    int i4 = i2;
                    long j3 = j2;
                    int i5 = i;
                    z92 z92Var2 = (z92) obj2;
                    ((Integer) obj3).intValue();
                    switch (b3) {
                        case 0:
                            qb1.b(i5, j3, z92Var2, hw2.z(i4 | 1));
                            break;
                        default:
                            qb1.b(i5, j3, z92Var2, hw2.z(i4 | 1));
                            break;
                    }
                    return nm6Var;
                }
            };
        }
    }

    public static final void c(z66 z66Var, n66 n66Var, z72 z72Var, z92 z92Var, int i) {
        int i2;
        z92Var.X(-2040393164);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? z92Var.f(z66Var) : z92Var.h(z66Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? z92Var.f(n66Var) : z92Var.h(n66Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.h(z72Var) ? 256 : 128;
        }
        boolean z = false;
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            boolean z2 = (i2 & 112) == 32 || ((i2 & 64) != 0 && z92Var.f(n66Var));
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (z2 || objK == wz7Var) {
                objK = new nk3(new u95(new f8(n66Var, z72Var, (byte) 21), (byte) 15));
                z92Var.g0(objK);
            }
            nk3 nk3Var = (nk3) objK;
            if ((i2 & 14) == 4 || ((i2 & 8) != 0 && z92Var.h(z66Var))) {
                z = true;
            }
            Object objK2 = z92Var.K();
            if (z || objK2 == wz7Var) {
                objK2 = new s6(z66Var, (byte) 21);
                z92Var.g0(objK2);
            }
            uh.a(nk3Var, (z72) objK2, a, ds3.e0(1315155414, new wa0(n66Var, z66Var, (byte) 20), z92Var), z92Var, 3456, 0);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new sa(z66Var, n66Var, z72Var, i);
        }
    }

    public static final void d(lq3 lq3Var, mv0 mv0Var, z92 z92Var, int i) {
        int i2;
        z92Var.X(1392105195);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = (z92Var.f(lq3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.h(mv0Var) ? 32 : 16;
        }
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            b91.k(lq3Var, x66.a, mv0Var, z92Var, ((i2 << 6) & 7168) | (i2 & 14) | 432);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new cj(lq3Var, mv0Var, i, b);
        }
    }
}
