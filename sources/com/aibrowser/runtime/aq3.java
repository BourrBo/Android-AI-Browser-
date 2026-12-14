package com.aibrowser.runtime;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class aq3 {
    public static final long a = qu2.f(0.5f, 0.0f);

    public static final void a(final z72 z72Var, lq3 lq3Var, xq5 xq5Var, float f, boolean z, bq5 bq5Var, long j, long j2, long j3, o82 o82Var, o82 o82Var2, final bq3 bq3Var, final mv0 mv0Var, z92 z92Var, final int i) {
        final lq3 lq3Var2;
        final xq5 xq5Var2;
        final float f2;
        final boolean z2;
        final bq5 bq5Var2;
        final long j4;
        final long j5;
        final long j6;
        final o82 o82Var3;
        final o82 o82Var4;
        xq5 xq5Var3;
        int i2;
        float f3;
        long j7;
        o82 o82Var5;
        bq5 bq5Var3;
        long j8;
        long j9;
        o82 o82Var6;
        lq3 lq3Var3;
        boolean z3;
        d31 d31Var;
        al alVar;
        z92Var.X(1904798512);
        int i3 = i | (z92Var.h(z72Var) ? 4 : 2) | 373910704;
        final byte b = 0;
        final byte b2 = 1;
        if (z92Var.N(i3 & 1, (306783379 & i3) != 306783378)) {
            z92Var.S();
            int i4 = i & 1;
            Object obj = dx0.a;
            if (i4 == 0 || z92Var.x()) {
                Object objK = z92Var.K();
                if (objK == obj) {
                    objK = new hn2((byte) 23);
                    z92Var.g0(objK);
                }
                k82 k82Var = (k82) objK;
                fi6 fi6Var = uq5.a;
                final float f4 = q60.c;
                final float f5 = q60.d;
                final wc1 wc1Var = (wc1) z92Var.j(ay0.h);
                boolean zF = z92Var.f(wc1Var) | z92Var.c(f4);
                Object objK2 = z92Var.K();
                if (zF || objK2 == obj) {
                    objK2 = new z72() { // from class: com.aibrowser.runtime.sq5
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            float fM0;
                            byte b3 = b;
                            float f6 = f4;
                            wc1 wc1Var2 = wc1Var;
                            switch (b3) {
                                case 0:
                                    fM0 = wc1Var2.m0(f6);
                                    break;
                                default:
                                    fM0 = wc1Var2.m0(f6);
                                    break;
                            }
                            return Float.valueOf(fM0);
                        }
                    };
                    z92Var.g0(objK2);
                }
                z72 z72Var2 = (z72) objK2;
                boolean zF2 = z92Var.f(wc1Var) | z92Var.c(f5);
                Object objK3 = z92Var.K();
                if (zF2 || objK3 == obj) {
                    objK3 = new z72() { // from class: com.aibrowser.runtime.sq5
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            float fM0;
                            byte b3 = b2;
                            float f6 = f5;
                            wc1 wc1Var2 = wc1Var;
                            switch (b3) {
                                case 0:
                                    fM0 = wc1Var2.m0(f6);
                                    break;
                                default:
                                    fM0 = wc1Var2.m0(f6);
                                    break;
                            }
                            return Float.valueOf(fM0);
                        }
                    };
                    z92Var.g0(objK3);
                }
                z72 z72Var3 = (z72) objK3;
                Object[] objArr = {false, k82Var, Boolean.FALSE};
                gm2 gm2Var = new gm2(new tc5((byte) 11), new vq5(z72Var2, z72Var3, k82Var, (byte) 0));
                boolean zG = z92Var.g(false) | z92Var.f(z72Var2) | z92Var.f(z72Var3) | z92Var.f(k82Var) | z92Var.g(false);
                Object objK4 = z92Var.K();
                if (zG || objK4 == obj) {
                    objK4 = new ye(z72Var2, z72Var3, yq5.k, k82Var);
                    z92Var.g0(objK4);
                }
                xq5Var3 = (xq5) ip2.D(objArr, gm2Var, (z72) objK4, z92Var, 0);
                float f6 = q60.b;
                q60 q60Var = q60.a;
                bq5 bq5VarA = hq5.a(kt7.b, z92Var);
                long jE = ws0.e(kt7.a, z92Var);
                long jB = ws0.b(jE, z92Var);
                long jB2 = ps0.b(0.32f, ws0.e(vs7.a, z92Var));
                i2 = i3 & (-1912537985);
                f3 = f6;
                j7 = jB2;
                o82Var5 = vv0.a;
                bq5Var3 = bq5VarA;
                j8 = jE;
                j9 = jB;
                o82Var6 = n.x;
                lq3Var3 = iq3.k;
                z3 = true;
            } else {
                z92Var.Q();
                i2 = i3 & (-1912537985);
                lq3Var3 = lq3Var;
                xq5Var3 = xq5Var;
                f3 = f;
                z3 = z;
                bq5Var3 = bq5Var;
                j8 = j;
                j9 = j2;
                j7 = j3;
                o82Var5 = o82Var;
                o82Var6 = o82Var2;
            }
            z92Var.q();
            qr3 qr3Var = qr3.k;
            Object objA = vp2.A(qr3Var, z92Var);
            Object objA2 = vp2.A(qr3Var, z92Var);
            Object objA3 = vp2.A(qr3.n, z92Var);
            boolean zF3 = z92Var.f(xq5Var3) | z92Var.h(objA2) | z92Var.h(objA3) | z92Var.h(objA);
            Object objK5 = z92Var.K();
            if (zF3 || objK5 == obj) {
                objK5 = new ye(xq5Var3, objA2, objA3, objA, (byte) 3);
                z92Var.g0(objK5);
            }
            rl3.n((z72) objK5, z92Var);
            Object objK6 = z92Var.K();
            if (objK6 == obj) {
                objK6 = rl3.A(z92Var);
                z92Var.g0(objK6);
            }
            d31 d31Var2 = (d31) objK6;
            int i5 = i2 & 14;
            boolean zF4 = z92Var.f(xq5Var3) | z92Var.h(d31Var2) | (i5 == 4);
            Object objK7 = z92Var.K();
            if (zF4 || objK7 == obj) {
                objK7 = new tp3(xq5Var3, d31Var2, z72Var);
                z92Var.g0(objK7);
            }
            z72 z72Var4 = (z72) objK7;
            boolean zH = z92Var.h(d31Var2) | z92Var.f(xq5Var3) | (i5 == 4);
            Object objK8 = z92Var.K();
            if (zH || objK8 == obj) {
                objK8 = new p6(d31Var2, xq5Var3, z72Var, (byte) 20);
                z92Var.g0(objK8);
            }
            k82 k82Var2 = (k82) objK8;
            Object objK9 = z92Var.K();
            if (objK9 == obj) {
                objK9 = t60.c(0.0f);
                z92Var.g0(objK9);
            }
            al alVar2 = (al) objK9;
            boolean zF5 = z92Var.f(xq5Var3) | z92Var.h(d31Var2) | z92Var.h(alVar2) | (i5 == 4);
            Object objK10 = z92Var.K();
            if (zF5 || objK10 == obj) {
                objK10 = new ye((Object) xq5Var3, (Object) d31Var2, (Object) alVar2, z72Var, (byte) 4);
                d31Var = d31Var2;
                alVar = alVar2;
                z92Var.g0(objK10);
            } else {
                d31Var = d31Var2;
                alVar = alVar2;
            }
            cr8.a((z72) objK10, j9, bq3Var, alVar, ds3.e0(1010026864, new xp3(j7, z72Var4, xq5Var3, bq3Var, alVar, d31Var, k82Var2, lq3Var3, f3, z3, bq5Var3, j8, j9, o82Var5, o82Var6, mv0Var), z92Var), z92Var, 29056);
            if (xq5Var3.c.d().a.containsKey(yq5.l)) {
                z92Var.W(748459762);
                boolean zF6 = z92Var.f(xq5Var3);
                Object objK11 = z92Var.K();
                if (zF6 || objK11 == obj) {
                    objK11 = new wp3(xq5Var3, null, (byte) 2);
                    z92Var.g0(objK11);
                }
                rl3.i((o82) objK11, z92Var, xq5Var3);
                z92Var.p(false);
            } else {
                z92Var.W(748521266);
                z92Var.p(false);
            }
            xq5Var2 = xq5Var3;
            j6 = j7;
            lq3Var2 = lq3Var3;
            f2 = f3;
            z2 = z3;
            bq5Var2 = bq5Var3;
            j4 = j8;
            j5 = j9;
            o82Var3 = o82Var5;
            o82Var4 = o82Var6;
        } else {
            z92Var.Q();
            lq3Var2 = lq3Var;
            xq5Var2 = xq5Var;
            f2 = f;
            z2 = z;
            bq5Var2 = bq5Var;
            j4 = j;
            j5 = j2;
            j6 = j3;
            o82Var3 = o82Var;
            o82Var4 = o82Var2;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82(lq3Var2, xq5Var2, f2, z2, bq5Var2, j4, j5, j6, o82Var3, o82Var4, bq3Var, mv0Var, i) { // from class: com.aibrowser.runtime.up3
                public final /* synthetic */ lq3 l;
                public final /* synthetic */ xq5 m;
                public final /* synthetic */ float n;
                public final /* synthetic */ boolean o;
                public final /* synthetic */ bq5 p;
                public final /* synthetic */ long q;
                public final /* synthetic */ long r;
                public final /* synthetic */ long s;
                public final /* synthetic */ o82 t;
                public final /* synthetic */ o82 u;
                public final /* synthetic */ bq3 v;
                public final /* synthetic */ mv0 w;

                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iZ = hw2.z(1);
                    aq3.a(this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, (z92) obj2, iZ);
                    return nm6.a;
                }
            };
        }
    }

    public static final void b(final al alVar, final d31 d31Var, final z72 z72Var, final k82 k82Var, final lq3 lq3Var, final xq5 xq5Var, final float f, final boolean z, final bq5 bq5Var, final long j, final long j2, final float f2, final o82 o82Var, final o82 o82Var2, final mv0 mv0Var, z92 z92Var, final int i) {
        lq3 lq3VarB;
        es3 es3Var = es3.l;
        z92Var.X(-37400432);
        int i2 = i | (z92Var.h(alVar) ? 32 : 16) | (z92Var.h(d31Var) ? 256 : 128) | (z92Var.h(z72Var) ? 2048 : 1024) | (z92Var.h(k82Var) ? 16384 : 8192) | (z92Var.f(lq3Var) ? 131072 : 65536) | (z92Var.f(xq5Var) ? 1048576 : 524288) | (z92Var.c(f) ? 8388608 : 4194304) | (z92Var.g(z) ? 67108864 : 33554432) | (z92Var.f(bq5Var) ? 536870912 : 268435456);
        int i3 = (z92Var.e(j) ? 4 : 2) | (z92Var.e(j2) ? 32 : 16) | (z92Var.c(f2) ? 256 : 128) | (z92Var.h(o82Var) ? 2048 : 1024) | (z92Var.h(o82Var2) ? 16384 : 8192) | (z92Var.h(mv0Var) ? 131072 : 65536);
        if (z92Var.N(i2 & 1, ((i2 & 306783379) == 306783378 && (i3 & 74899) == 74898) ? false : true)) {
            z92Var.S();
            if ((i & 1) != 0 && !z92Var.x()) {
                z92Var.Q();
            }
            z92Var.q();
            String strS = ip2.s(R.string.m3c_bottom_sheet_pane_title, z92Var);
            lq3 lq3VarY0 = qt5.m(es3Var.m(lq3Var, lr0.m), f, 1).y0(qt5.a);
            Object obj = dx0.a;
            if (z) {
                z92Var.W(-1582035383);
                boolean z2 = (((i2 & 3670016) ^ 1572864) > 1048576 && z92Var.f(xq5Var)) || (i2 & 1572864) == 1048576;
                Object objK = z92Var.K();
                if (z2 || objK == obj) {
                    fi6 fi6Var = uq5.a;
                    objK = new tq5(xq5Var, k82Var);
                    z92Var.g0(objK);
                }
                lq3VarB = tn7.b((ux3) objK, null);
                z92Var.p(false);
            } else {
                z92Var.W(-1582020872);
                z92Var.p(false);
                lq3VarB = iq3.k;
            }
            lq3 lq3VarY1 = lq3VarY0.y0(lq3VarB);
            ac acVar = xq5Var.c;
            ac acVar2 = xq5Var.c;
            int i4 = (i2 & 3670016) ^ 1572864;
            boolean z3 = (i4 > 1048576 && z92Var.f(xq5Var)) || (i2 & 1572864) == 1048576;
            Object objK2 = z92Var.K();
            if (z3 || objK2 == obj) {
                objK2 = new ik3(xq5Var, (byte) 25);
                z92Var.g0(objK2);
            }
            lq3 lq3VarY2 = lq3VarY1.y0(new nm1(acVar, (o82) objK2));
            eh0 eh0Var = acVar2.f;
            boolean z4 = z && xq5Var.d();
            boolean z5 = acVar2.k.getValue() != null;
            boolean z6 = (i2 & 57344) == 16384;
            Object objK3 = z92Var.K();
            if (z6 || objK3 == obj) {
                objK3 = new yp3(null, k82Var);
                z92Var.g0(objK3);
            }
            lq3 lq3VarY3 = lq3VarY2.y0(new pm1(eh0Var, z4, z5, sm1.a, (p82) objK3));
            boolean zF = z92Var.f(strS);
            Object objK4 = z92Var.K();
            if (zF || objK4 == obj) {
                objK4 = new h30(strS, (byte) 10);
                z92Var.g0(objK4);
            }
            lq3 lq3VarA = jm5.a(lq3VarY3, false, (k82) objK4);
            int iG = (int) acVar2.i.g();
            if (iG < 0) {
                iG = 0;
            }
            lq3 lq3VarJ = ds3.J(lq3VarA, new oz1(iG));
            boolean z7 = ((i4 > 1048576 && z92Var.f(xq5Var)) || (i2 & 1572864) == 1048576) | ((i2 & 112) == 32 || z92Var.h(alVar));
            Object objK5 = z92Var.K();
            if (z7 || objK5 == obj) {
                objK5 = new gl1(xq5Var, alVar, (byte) 8);
                z92Var.g0(objK5);
            }
            int i5 = i3 << 6;
            q26.a(y75.E(y75.E(lq3VarJ, (k82) objK5), new r60(xq5Var, (byte) 0)), bq5Var, j, j2, f2, 0.0f, ds3.e0(728743275, new zp3(o82Var2, alVar, xq5Var, o82Var, mv0Var, z72Var, d31Var, z), z92Var), z92Var, ((i2 >> 24) & 112) | 12582912 | (i5 & 896) | (i5 & 7168) | (i5 & 57344), 96);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82(d31Var, z72Var, k82Var, lq3Var, xq5Var, f, z, bq5Var, j, j2, f2, o82Var, o82Var2, mv0Var, i) { // from class: com.aibrowser.runtime.sp3
                public final /* synthetic */ d31 l;
                public final /* synthetic */ z72 m;
                public final /* synthetic */ k82 n;
                public final /* synthetic */ lq3 o;
                public final /* synthetic */ xq5 p;
                public final /* synthetic */ float q;
                public final /* synthetic */ boolean r;
                public final /* synthetic */ bq5 s;
                public final /* synthetic */ long t;
                public final /* synthetic */ long u;
                public final /* synthetic */ float v;
                public final /* synthetic */ o82 w;
                public final /* synthetic */ o82 x;
                public final /* synthetic */ mv0 y;

                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iZ = hw2.z(71);
                    aq3.b(this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, (z92) obj2, iZ);
                    return nm6.a;
                }
            };
        }
    }

    public static final void c(final long j, final z72 z72Var, final boolean z, z92 z92Var, final int i) {
        z92Var.X(-391613911);
        int i2 = i | (z92Var.e(j) ? 4 : 2) | (z92Var.h(z72Var) ? 32 : 16) | (z92Var.g(z) ? 256 : 128) | (z92Var.g(true) ? 2048 : 1024);
        if (!z92Var.N(i2 & 1, (i2 & 1171) != 1170)) {
            z92Var.Q();
        } else if (j != 16) {
            z92Var.W(-1438582326);
            float f = z ? 1.0f : 0.0f;
            qx5 qx5VarA = vp2.A(qr3.m, z92Var);
            qx5 qx5Var = el.a;
            wz7 wz7Var = dx0.a;
            if (qx5VarA == qx5Var) {
                z92Var.W(1144115775);
                boolean zC = z92Var.c(0.01f);
                Object objK = z92Var.K();
                if (zC || objK == wz7Var) {
                    objK = b91.R(0.0f, 0.0f, Float.valueOf(0.01f), 3);
                    z92Var.g0(objK);
                }
                qx5VarA = (qx5) objK;
                z92Var.p(false);
            } else {
                z92Var.W(1144225701);
                z92Var.p(false);
            }
            uy5 uy5VarA = el.a(Float.valueOf(f), t60.M, qx5VarA, null, "FloatAnimation", z92Var, 0, 0);
            String strS = ip2.s(R.string.close_sheet, z92Var);
            z92Var.W(-1438283579);
            int i3 = i2 & 112;
            boolean z2 = i3 == 32;
            Object objK2 = z92Var.K();
            if (z2 || objK2 == wz7Var) {
                objK2 = new tc0(z72Var, (byte) 1);
                z92Var.g0(objK2);
            }
            lq3 lq3VarA = z26.a(iq3.k, z72Var, (PointerInputEventHandler) objK2);
            boolean zF = (i3 == 32) | z92Var.f(strS);
            Object objK3 = z92Var.K();
            if (zF || objK3 == wz7Var) {
                objK3 = new gl1(strS, z72Var, (byte) 9);
                z92Var.g0(objK3);
            }
            lq3 lq3VarA2 = jm5.a(lq3VarA, true, (k82) objK3);
            z92Var.p(false);
            lq3 lq3VarY0 = qt5.c.y0(lq3VarA2);
            boolean zF2 = z92Var.f(uy5VarA) | ((i2 & 14) == 4);
            Object objK4 = z92Var.K();
            if (zF2 || objK4 == wz7Var) {
                objK4 = new f9((byte) 2, j, uy5VarA);
                z92Var.g0(objK4);
            }
            he.a(0, (k82) objK4, z92Var, lq3VarY0);
            z92Var.p(false);
        } else {
            z92Var.W(-1437676103);
            z92Var.p(false);
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82(j, z72Var, z, i) { // from class: com.aibrowser.runtime.rp3
                public final /* synthetic */ long k;
                public final /* synthetic */ z72 l;
                public final /* synthetic */ boolean m;

                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(1);
                    aq3.c(this.k, this.l, this.m, (z92) obj, iZ);
                    return nm6.a;
                }
            };
        }
    }

    public static final float d(p65 p65Var, float f) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (p65Var.B >> 32));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (qu2.x(0.0f, Math.min(p65Var.D.a() * 48.0f, fIntBitsToFloat), f) / fIntBitsToFloat);
    }

    public static final float e(p65 p65Var, float f) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (p65Var.B & 4294967295L));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (qu2.x(0.0f, Math.min(p65Var.D.a() * 24.0f, fIntBitsToFloat), f) / fIntBitsToFloat);
    }
}
