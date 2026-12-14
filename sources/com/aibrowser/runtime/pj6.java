package com.aibrowser.runtime;

import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.google.ai.edge.litertlm.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pj6 implements t91, kx0 {
    public static final xu6 A;
    public static final xu6 B;
    public static final xu6 C;
    public static final xu6 D;
    public static final float[] E;
    public static final StackTraceElement[] F;
    public static final gm2 G;
    public static final long[] H;
    public static final vs0 I;
    public static final float J;
    public static final vs0 K;
    public static final float L;
    public static final vs0 M;
    public static final float N;
    public static final vs0 O;
    public static final float P;
    public static final vs0 Q;
    public static final float R;
    public static final vs0 S;
    public static final vs0 T;
    public static final dq5 U;
    public static final float V;
    public static final vs0 W;
    public static final float X;
    public static final vs0 Y;
    public static final vs0 Z;
    public static final float a0;
    public static final float b0;
    public static final float c0;
    public static final dq5 d0;
    public static final float e0;
    public static final vs0 f0;
    public static final vs0 g0;
    public static final float h0;
    public static final vs0 i0;
    public static final vs0 j0;
    public static final /* synthetic */ int k0 = 0;
    public static final /* synthetic */ int l0 = 0;
    public static final /* synthetic */ int m0 = 0;
    public static final /* synthetic */ int n0 = 0;
    public static final vs0 u;
    public static final dq5 v;
    public static final vs0 w;
    public static final float x;
    public static final float y;
    public static final float z;
    public static final t4 a = new t4((byte) 8);
    public static final mv0 b = new mv0(-1079077730, false, new sv0(5));
    public static final mv0 c = new mv0(-1678251533, false, new tv0((byte) 11));
    public static final mv0 d = new mv0(1447057358, false, new tv0((byte) 8));
    public static final mv0 e = new mv0(1777107198, false, new sv0(6));
    public static final mv0 f = new mv0(-714745201, false, new sv0(7));
    public static final mv0 g = new mv0(-1379118709, false, new tv0((byte) 9));
    public static final mv0 h = new mv0(-1688742569, false, new tv0((byte) 10));
    public static final mv0 i = new mv0(-1817035939, false, new sv0(8));
    public static final mv0 j = new mv0(-1250550416, false, new sv0(9));
    public static final mv0 k = new mv0(-624592896, false, new sv0(10));
    public static final mv0 l = new mv0(-21579705, false, new sv0(11));
    public static final mv0 m = new mv0(-148629563, false, new sv0(12));
    public static final mv0 n = new mv0(1240930620, false, new sv0(13));
    public static final mv0 o = new mv0(-455092739, false, new sv0(14));
    public static final mv0 p = new mv0(2143851198, false, new sv0(15));
    public static final mv0 q = new mv0(-1763636900, false, new sv0(16));
    public static final mv0 r = new mv0(862661993, false, new sv0(17));
    public static final mv0 s = new mv0(447827839, false, new sv0(18));
    public static final s44 t = new s44((byte) 1);

    static {
        vs0 vs0Var = vs0.C;
        u = vs0Var;
        v = dq5.o;
        w = vs0.E;
        x = 0.38f;
        y = 6.0f;
        z = 1.0f;
        A = new xu6(0.31006f, 0.31616f);
        B = new xu6(0.34567f, 0.3585f);
        C = new xu6(0.32168f, 0.33767f);
        D = new xu6(0.31271f, 0.32902f);
        E = new float[]{0.964212f, 1.0f, 0.825188f};
        F = new StackTraceElement[0];
        G = new gm2(new tv0((byte) 29), new tc3((byte) 28));
        H = new long[0];
        I = vs0.z;
        J = 1.0f;
        vs0 vs0Var2 = vs0.r;
        K = vs0Var2;
        L = 0.38f;
        M = vs0Var2;
        N = 0.12f;
        O = vs0Var2;
        P = 0.38f;
        Q = vs0Var;
        R = 0.38f;
        S = vs0Var;
        T = vs0Var2;
        dq5 dq5Var = dq5.n;
        U = dq5Var;
        V = 28.0f;
        W = vs0.o;
        X = 24.0f;
        Y = vs0.p;
        Z = vs0.v;
        a0 = 40.0f;
        b0 = 32.0f;
        c0 = 2.0f;
        d0 = dq5Var;
        e0 = 52.0f;
        vs0 vs0Var3 = vs0.t;
        f0 = vs0Var3;
        g0 = vs0Var3;
        h0 = 16.0f;
        i0 = vs0Var;
        j0 = vs0Var;
    }

    public static final void F(tv tvVar, ga0 ga0Var, String str, z72 z72Var, z92 z92Var, int i2) {
        z72 z72Var2;
        String str2;
        ga0 ga0Var2;
        z92Var.X(-1420145276);
        int i3 = (z92Var.h(tvVar) ? 4 : 2) | i2 | (z92Var.f(ga0Var) ? 32 : 16) | (z92Var.f(str) ? 256 : 128) | (z92Var.h(z72Var) ? 2048 : 1024);
        byte b2 = 0;
        if (z92Var.N(i3 & 1, (i3 & 1171) != 1170)) {
            ku3 ku3VarK = fo2.k(tvVar.f, z92Var);
            boolean zF = z92Var.f(ku3VarK);
            Object objK = z92Var.K();
            Object obj = dx0.a;
            if (zF || objK == obj) {
                objK = new jk3(ku3VarK, b2);
                z92Var.g0(objK);
            }
            hq2.f((z72) objK, z92Var, 0);
            mr mrVar = ((lv) ku3VarK.getValue()).a.h;
            boolean zF2 = z92Var.f(ku3VarK);
            Object objK2 = z92Var.K();
            if (zF2 || objK2 == obj) {
                objK2 = new sk((byte) 5, null, ku3VarK);
                z92Var.g0(objK2);
            }
            rl3.i((o82) objK2, z92Var, mrVar);
            lv lvVar = (lv) ku3VarK.getValue();
            z72Var2 = z72Var;
            rk1 rk1Var = new rk1(ga0Var, ku3VarK, str, z72Var2, (byte) 5);
            ga0Var2 = ga0Var;
            str2 = str;
            M(lvVar, ds3.e0(-22358005, rk1Var, z92Var), z92Var, 56);
        } else {
            z72Var2 = z72Var;
            str2 = str;
            ga0Var2 = ga0Var;
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new rk1(tvVar, ga0Var2, str2, z72Var2, i2);
        }
    }

    public static final void G(lv lvVar, ga0 ga0Var, mv0 mv0Var, z92 z92Var, int i2) {
        mv0 mv0Var2;
        boolean z2;
        lq3 lq3Var;
        lvVar.getClass();
        z92Var.X(-284437875);
        int i3 = i2 | (z92Var.h(lvVar) ? 4 : 2) | (z92Var.f(ga0Var) ? 32 : 16);
        if (z92Var.N(i3 & 1, (i3 & 147) != 146)) {
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (objK == wz7Var) {
                objK = new ga0();
                z92Var.g0(objK);
            }
            ga0 ga0Var2 = (ga0) objK;
            ga0 ga0Var3 = ga0Var == null ? ga0Var2 : ga0Var;
            if (ga0Var == null) {
                z92Var.W(1533120687);
                boolean zH = z92Var.h(ga0Var2) | ((i3 & 14) == 4 || z92Var.h(lvVar));
                Object objK2 = z92Var.K();
                if (zH || objK2 == wz7Var) {
                    objK2 = new m73(ga0Var2, lvVar, (byte) 1);
                    z92Var.g0(objK2);
                }
                rl3.n((z72) objK2, z92Var);
            } else {
                z92Var.W(282164469);
            }
            z92Var.p(false);
            zy1 zy1Var = qt5.c;
            x30 x30Var = lr0.l;
            am3 am3VarC = g70.c(x30Var, false);
            int iHashCode = Long.hashCode(z92Var.T);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, zy1Var);
            xw0.c.getClass();
            z92Var.Z();
            boolean z3 = z92Var.S;
            xx0 xx0Var = i63.c0;
            if (z3) {
                z92Var.k(xx0Var);
            } else {
                z92Var.j0();
            }
            tv0 tv0Var = wz7.p;
            qu2.M(tv0Var, z92Var, am3VarC);
            tv0 tv0Var2 = wz7.o;
            qu2.M(tv0Var2, z92Var, zl4VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            tv0 tv0Var3 = wz7.q;
            qu2.M(tv0Var3, z92Var, numValueOf);
            qu2.F(z92Var);
            tv0 tv0Var4 = wz7.n;
            qu2.M(tv0Var4, z92Var, lq3VarD0);
            if (lvVar.b()) {
                z92Var.W(770328347);
                boolean z4 = (i3 & 14) == 4 || z92Var.h(lvVar);
                Object objK3 = z92Var.K();
                if (z4 || objK3 == wz7Var) {
                    objK3 = new rm1(lvVar, (byte) 9);
                    z92Var.g0(objK3);
                }
                lq3 lq3VarE = y75.E(zy1Var, (k82) objK3);
                if (lvVar.a()) {
                    z92Var.W(1687422479);
                    z92Var.p(false);
                    lq3Var = iq3.k;
                } else {
                    z92Var.W(1687423230);
                    Object objK4 = z92Var.K();
                    if (objK4 == wz7Var) {
                        objK4 = new hn2((byte) 22);
                        z92Var.g0(objK4);
                    }
                    AtomicInteger atomicInteger = jm5.a;
                    tq0 tq0Var = new tq0((k82) objK4);
                    z92Var.p(false);
                    lq3Var = tq0Var;
                }
                lq3 lq3VarY0 = lq3VarE.y0(lq3Var);
                am3 am3VarC2 = g70.c(x30Var, false);
                int iHashCode2 = Long.hashCode(z92Var.T);
                zl4 zl4VarL2 = z92Var.l();
                lq3 lq3VarD1 = he.d0(z92Var, lq3VarY0);
                z92Var.Z();
                if (z92Var.S) {
                    z92Var.k(xx0Var);
                } else {
                    z92Var.j0();
                }
                qu2.M(tv0Var, z92Var, am3VarC2);
                qu2.M(tv0Var2, z92Var, zl4VarL2);
                ps4.t(iHashCode2, z92Var, tv0Var3, z92Var);
                qu2.M(tv0Var4, z92Var, lq3VarD1);
                mv0Var2 = mv0Var;
                b91.f(ha0.a().a(ga0Var3), ds3.e0(937517702, new ta(mv0Var2, (byte) 3), z92Var), z92Var, 56);
                z92Var.p(true);
                z92Var.p(false);
            } else {
                mv0Var2 = mv0Var;
                z92Var.W(770666619);
                z92Var.p(false);
            }
            if (lvVar.a()) {
                z2 = false;
                z92Var.W(770727131);
            } else {
                z92Var.W(1687429376);
                H(lvVar, null, false, null, z92Var, 8 | (i3 & 14), 14);
                z2 = false;
            }
            z92Var.p(z2);
            z92Var.p(true);
        } else {
            mv0Var2 = mv0Var;
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new g8((byte) 13, i2, lvVar, ga0Var, mv0Var2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:183:0x0262  */
    /* JADX WARN: Code duplicated, block: B:186:0x026f  */
    /* JADX WARN: Code duplicated, block: B:188:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:46:0x007c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x0096  */
    /* JADX WARN: Code duplicated, block: B:60:0x009b  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00af  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b2  */
    public static final void H(lv lvVar, tv tvVar, boolean z2, z72 z72Var, z92 z92Var, int i2, int i3) {
        int i4;
        boolean z3;
        int i5;
        z72 z72Var2;
        int i6;
        boolean z4;
        lv lvVar2;
        tv tvVar2;
        boolean z5;
        z72 z72Var3;
        s05 s05VarR;
        hk3 hk3Var;
        wz7 wz7Var;
        z72 z72Var4;
        yt ytVar;
        Object objK;
        tv tvVar3 = tvVar;
        z92Var.X(-1754736776);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? z92Var.f(lvVar) : z92Var.h(lvVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i7 = i3 & 2;
        if (i7 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? z92Var.f(tvVar3) : z92Var.h(tvVar3) ? 32 : 16;
        }
        int i8 = i3 & 4;
        if (i8 == 0) {
            if ((i2 & 384) == 0) {
                z3 = z2;
                i4 |= z92Var.g(z3) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    z72Var2 = z72Var;
                    if (z92Var.h(z72Var2)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                if ((i4 & 1171) != 1170) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z92Var.N(i4 & 1, z4)) {
                    if (i7 != 0) {
                        tvVar3 = null;
                    }
                    if (i8 != 0) {
                        z3 = false;
                    }
                    wz7Var = dx0.a;
                    if (i5 != 0) {
                        objK = z92Var.K();
                        if (objK == wz7Var) {
                            objK = new si2((byte) 14);
                            z92Var.g0(objK);
                        }
                        z72Var4 = (z72) objK;
                    } else {
                        z72Var4 = z72Var2;
                    }
                    if (tvVar3 != null || lvVar.b()) {
                        lvVar2 = lvVar;
                        z92Var.W(-1315514806);
                        z92Var.p(false);
                        q26.a(qt5.c, null, 0L, 0L, 0.0f, 0.0f, ds3.e0(1049091517, new ik3(lvVar2, (byte) 0), z92Var), z92Var, 12582918, 126);
                        tvVar2 = tvVar3;
                        z5 = z3;
                        z72Var3 = z72Var4;
                    } else {
                        z92Var.W(-1316103899);
                        hv hvVar = lvVar.b ? lvVar.c : cv.a;
                        nr nrVar = lvVar.g;
                        int iOrdinal = lvVar.h.ordinal();
                        if (iOrdinal == 0) {
                            ytVar = yt.k;
                        } else if (iOrdinal == 1) {
                            ytVar = yt.l;
                        } else if (iOrdinal == 2) {
                            ytVar = yt.m;
                        } else {
                            if (iOrdinal != 3) {
                                lw.q();
                                return;
                            }
                            ytVar = yt.n;
                        }
                        int i9 = i4 & 112;
                        boolean z6 = i9 == 32 || ((i4 & 64) != 0 && z92Var.h(tvVar3));
                        Object objK2 = z92Var.K();
                        if (z6 || objK2 == wz7Var) {
                            objK2 = new uw1(tvVar3);
                            z92Var.g0(objK2);
                        }
                        o82 o82Var = (o82) ((zy2) objK2);
                        boolean z7 = i9 == 32 || ((i4 & 64) != 0 && z92Var.h(tvVar3));
                        Object objK3 = z92Var.K();
                        if (z7 || objK3 == wz7Var) {
                            objK3 = new m8(tvVar3);
                            z92Var.g0(objK3);
                        }
                        k82 k82Var = (k82) ((zy2) objK3);
                        boolean z8 = i9 == 32 || ((i4 & 64) != 0 && z92Var.h(tvVar3));
                        Object objK4 = z92Var.K();
                        if (z8 || objK4 == wz7Var) {
                            objK4 = new ce3(tvVar3);
                            z92Var.g0(objK4);
                        }
                        p82 p82Var = (p82) ((zy2) objK4);
                        boolean z9 = i9 == 32 || ((i4 & 64) != 0 && z92Var.h(tvVar3));
                        Object objK5 = z92Var.K();
                        if (z9 || objK5 == wz7Var) {
                            objK5 = new n8(tvVar3, (byte) 25);
                            z92Var.g0(objK5);
                        }
                        z72 z72Var5 = (z72) ((zy2) objK5);
                        boolean z10 = i9 == 32 || ((i4 & 64) != 0 && z92Var.h(tvVar3));
                        Object objK6 = z92Var.K();
                        if (z10 || objK6 == wz7Var) {
                            objK6 = new n8(tvVar3, (byte) 26);
                            z92Var.g0(objK6);
                        }
                        z72 z72Var6 = (z72) ((zy2) objK6);
                        boolean z11 = i9 == 32 || ((i4 & 64) != 0 && z92Var.h(tvVar3));
                        Object objK7 = z92Var.K();
                        if (z11 || objK7 == wz7Var) {
                            objK7 = new n8(tvVar3, (byte) 27);
                            z92Var.g0(objK7);
                        }
                        z72 z72Var7 = (z72) ((zy2) objK7);
                        boolean z12 = i9 == 32 || ((i4 & 64) != 0 && z92Var.h(tvVar3));
                        Object objK8 = z92Var.K();
                        if (z12 || objK8 == wz7Var) {
                            objK8 = new n8(tvVar3, (byte) 28);
                            z92Var.g0(objK8);
                        }
                        yt ytVar2 = ytVar;
                        boolean z13 = z3;
                        t75.c(hvVar, nrVar, z13, ytVar2, o82Var, k82Var, p82Var, z72Var5, z72Var6, z72Var7, (z72) ((zy2) objK8), z72Var4, z92Var, i4 & 896, (i4 >> 6) & 112);
                        z92Var.p(false);
                        s05VarR = z92Var.r();
                        if (s05VarR == null) {
                            return;
                        } else {
                            hk3Var = new hk3(lvVar, tvVar3, z13, z72Var4, i2, i3, (byte) 0);
                        }
                    }
                    s05VarR.d = hk3Var;
                }
                lvVar2 = lvVar;
                z92Var.Q();
                tvVar2 = tvVar3;
                z5 = z3;
                z72Var3 = z72Var2;
                s05VarR = z92Var.r();
                if (s05VarR != null) {
                    hk3Var = new hk3(lvVar2, tvVar2, z5, z72Var3, i2, i3, (byte) 1);
                    s05VarR.d = hk3Var;
                }
            }
            i4 |= 3072;
            z72Var2 = z72Var;
            if ((i4 & 1171) != 1170) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z92Var.N(i4 & 1, z4)) {
                if (i7 != 0) {
                    tvVar3 = null;
                }
                if (i8 != 0) {
                    z3 = false;
                }
                wz7Var = dx0.a;
                if (i5 != 0) {
                    objK = z92Var.K();
                    if (objK == wz7Var) {
                        objK = new si2((byte) 14);
                        z92Var.g0(objK);
                    }
                    z72Var4 = (z72) objK;
                } else {
                    z72Var4 = z72Var2;
                }
                if (tvVar3 != null) {
                }
                lvVar2 = lvVar;
                z92Var.W(-1315514806);
                z92Var.p(false);
                q26.a(qt5.c, null, 0L, 0L, 0.0f, 0.0f, ds3.e0(1049091517, new ik3(lvVar2, (byte) 0), z92Var), z92Var, 12582918, 126);
                tvVar2 = tvVar3;
                z5 = z3;
                z72Var3 = z72Var4;
            } else {
                lvVar2 = lvVar;
                z92Var.Q();
                tvVar2 = tvVar3;
                z5 = z3;
                z72Var3 = z72Var2;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                hk3Var = new hk3(lvVar2, tvVar2, z5, z72Var3, i2, i3, (byte) 1);
                s05VarR.d = hk3Var;
            }
        }
        i4 |= 384;
        z3 = z2;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                z72Var2 = z72Var;
                if (z92Var.h(z72Var2)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            if ((i4 & 1171) != 1170) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z92Var.N(i4 & 1, z4)) {
                if (i7 != 0) {
                    tvVar3 = null;
                }
                if (i8 != 0) {
                    z3 = false;
                }
                wz7Var = dx0.a;
                if (i5 != 0) {
                    objK = z92Var.K();
                    if (objK == wz7Var) {
                        objK = new si2((byte) 14);
                        z92Var.g0(objK);
                    }
                    z72Var4 = (z72) objK;
                } else {
                    z72Var4 = z72Var2;
                }
                if (tvVar3 != null) {
                }
                lvVar2 = lvVar;
                z92Var.W(-1315514806);
                z92Var.p(false);
                q26.a(qt5.c, null, 0L, 0L, 0.0f, 0.0f, ds3.e0(1049091517, new ik3(lvVar2, (byte) 0), z92Var), z92Var, 12582918, 126);
                tvVar2 = tvVar3;
                z5 = z3;
                z72Var3 = z72Var4;
            } else {
                lvVar2 = lvVar;
                z92Var.Q();
                tvVar2 = tvVar3;
                z5 = z3;
                z72Var3 = z72Var2;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                hk3Var = new hk3(lvVar2, tvVar2, z5, z72Var3, i2, i3, (byte) 1);
                s05VarR.d = hk3Var;
            }
        }
        i4 |= 3072;
        z72Var2 = z72Var;
        if ((i4 & 1171) != 1170) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z92Var.N(i4 & 1, z4)) {
            if (i7 != 0) {
                tvVar3 = null;
            }
            if (i8 != 0) {
                z3 = false;
            }
            wz7Var = dx0.a;
            if (i5 != 0) {
                objK = z92Var.K();
                if (objK == wz7Var) {
                    objK = new si2((byte) 14);
                    z92Var.g0(objK);
                }
                z72Var4 = (z72) objK;
            } else {
                z72Var4 = z72Var2;
            }
            if (tvVar3 != null) {
            }
            lvVar2 = lvVar;
            z92Var.W(-1315514806);
            z92Var.p(false);
            q26.a(qt5.c, null, 0L, 0L, 0.0f, 0.0f, ds3.e0(1049091517, new ik3(lvVar2, (byte) 0), z92Var), z92Var, 12582918, 126);
            tvVar2 = tvVar3;
            z5 = z3;
            z72Var3 = z72Var4;
        } else {
            lvVar2 = lvVar;
            z92Var.Q();
            tvVar2 = tvVar3;
            z5 = z3;
            z72Var3 = z72Var2;
        }
        s05VarR = z92Var.r();
        if (s05VarR != null) {
            hk3Var = new hk3(lvVar2, tvVar2, z5, z72Var3, i2, i3, (byte) 1);
            s05VarR.d = hk3Var;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 24701. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final void I(com.aibrowser.runtime.bb6 r62, com.aibrowser.runtime.k82 r63, com.aibrowser.runtime.lq3 r64, com.aibrowser.runtime.jc6 r65, com.aibrowser.runtime.st6 r66, com.aibrowser.runtime.k82 r67, com.aibrowser.runtime.gt3 r68, com.aibrowser.runtime.lw5 r69, boolean r70, int r71, int r72, com.aibrowser.runtime.rj2 r73, com.aibrowser.runtime.v03 r74, boolean r75, com.aibrowser.runtime.mv0 r76, com.aibrowser.runtime.z92 r77, int r78, int r79) {
        /*
            Method dump skipped, instruction units count: 2470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.pj6.I(com.aibrowser.runtime.bb6, com.aibrowser.runtime.k82, com.aibrowser.runtime.lq3, com.aibrowser.runtime.jc6, com.aibrowser.runtime.st6, com.aibrowser.runtime.k82, com.aibrowser.runtime.gt3, com.aibrowser.runtime.lw5, boolean, int, int, com.aibrowser.runtime.rj2, com.aibrowser.runtime.v03, boolean, com.aibrowser.runtime.mv0, com.aibrowser.runtime.z92, int, int):void");
    }

    public static final void J(lq3 lq3Var, y96 y96Var, mv0 mv0Var, z92 z92Var, int i2) {
        z92Var.X(2036174316);
        int i3 = (z92Var.f(lq3Var) ? 4 : 2) | i2 | (z92Var.h(y96Var) ? 32 : 16);
        if (z92Var.N(i3 & 1, (i3 & 147) != 146)) {
            am3 am3VarC = g70.c(lr0.l, true);
            int iHashCode = Long.hashCode(z92Var.T);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3Var);
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, am3VarC);
            qu2.M(wz7.o, z92Var, zl4VarL);
            qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
            qu2.F(z92Var);
            qu2.M(wz7.n, z92Var, lq3VarD0);
            ds3.f(y96Var, mv0Var, z92Var, (i3 >> 3) & 126);
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new yx0(lq3Var, y96Var, mv0Var, i2, (byte) 1);
        }
    }

    public static final zg K() {
        return new zg(new Paint(7));
    }

    public static final void L(final y96 y96Var, final boolean z2, z92 z92Var, final int i2) {
        qb6 qb6VarD;
        z92Var.X(626339208);
        int i3 = (z92Var.h(y96Var) ? 4 : 2) | i2 | (z92Var.g(z2) ? 32 : 16);
        if (!z92Var.N(i3 & 1, (i3 & 19) != 18)) {
            z92Var.Q();
        } else if (z2) {
            z92Var.W(1530097388);
            uc3 uc3Var = y96Var.d;
            pb6 pb6Var = null;
            if (uc3Var != null && (qb6VarD = uc3Var.d()) != null) {
                pb6 pb6Var2 = qb6VarD.a;
                uc3 uc3Var2 = y96Var.d;
                if (!(uc3Var2 != null ? uc3Var2.p : true)) {
                    pb6Var = pb6Var2;
                }
            }
            if (pb6Var == null) {
                z92Var.W(1530097387);
                z92Var.p(false);
            } else {
                z92Var.W(1530097388);
                if (zb6.d(y96Var.l().b)) {
                    z92Var.W(2110860558);
                    z92Var.p(false);
                } else {
                    z92Var.W(2109807302);
                    int i4 = y96Var.b.i((int) (y96Var.l().b >> 32));
                    int i5 = y96Var.b.i((int) (y96Var.l().b & 4294967295L));
                    i55 i55VarA = pb6Var.a(i4);
                    i55 i55VarA2 = pb6Var.a(Math.max(i5 - 1, 0));
                    uc3 uc3Var3 = y96Var.d;
                    if (uc3Var3 == null || !((Boolean) uc3Var3.m.getValue()).booleanValue()) {
                        z92Var.W(2110490542);
                        z92Var.p(false);
                    } else {
                        z92Var.W(2110225306);
                        t68.c(true, i55VarA, y96Var, z92Var, ((i3 << 6) & 896) | 6);
                        z92Var.p(false);
                    }
                    uc3 uc3Var4 = y96Var.d;
                    if (uc3Var4 == null || !((Boolean) uc3Var4.n.getValue()).booleanValue()) {
                        z92Var.W(2110838734);
                        z92Var.p(false);
                    } else {
                        z92Var.W(2110574459);
                        t68.c(false, i55VarA2, y96Var, z92Var, ((i3 << 6) & 896) | 6);
                        z92Var.p(false);
                    }
                    z92Var.p(false);
                }
                uc3 uc3Var5 = y96Var.d;
                if (uc3Var5 != null) {
                    hi4 hi4Var = uc3Var5.l;
                    if (!qp2.o(y96Var.u.a.l, y96Var.l().a.l)) {
                        hi4Var.setValue(Boolean.FALSE);
                    }
                    if (uc3Var5.b()) {
                        if (((Boolean) hi4Var.getValue()).booleanValue()) {
                            y96Var.s();
                        } else {
                            y96Var.m();
                        }
                    }
                }
                z92Var.p(false);
            }
            z92Var.p(false);
        } else {
            z92Var.W(1989076778);
            z92Var.p(false);
            y96Var.m();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82(z2, i2) { // from class: com.aibrowser.runtime.w11
                public final /* synthetic */ boolean l;

                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(1);
                    pj6.L(this.k, this.l, (z92) obj, iZ);
                    return nm6.a;
                }
            };
        }
    }

    public static final void M(lv lvVar, mv0 mv0Var, z92 z92Var, int i2) {
        mv0 mv0Var2;
        z92 z92Var2;
        vc6 vc6Var;
        z92Var.X(561769846);
        int i3 = (z92Var.h(lvVar) ? 4 : 2) | i2;
        if (z92Var.N(i3 & 1, (i3 & 19) != 18)) {
            int iOrdinal = lvVar.a.a.ordinal();
            if (iOrdinal == 0) {
                vc6Var = vc6.k;
            } else if (iOrdinal == 1) {
                vc6Var = vc6.l;
            } else {
                if (iOrdinal != 2) {
                    lw.q();
                    return;
                }
                vc6Var = vc6.m;
            }
            vc6 vc6Var2 = vc6Var;
            nj5 nj5Var = lvVar.a;
            mv0Var2 = mv0Var;
            z92Var2 = z92Var;
            uc6.a(vc6Var2, nj5Var.b, nj5Var.c, mv0Var2, z92Var2, 3072);
        } else {
            mv0Var2 = mv0Var;
            z92Var2 = z92Var;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new wa0((byte) 28, i2, lvVar, mv0Var2);
        }
    }

    public static final void N(y96 y96Var, z92 z92Var, int i2) {
        an anVarK;
        z92Var.X(-1436003720);
        int i3 = (z92Var.h(y96Var) ? 4 : 2) | i2;
        byte b2 = 0;
        if (z92Var.N(i3 & 1, (i3 & 3) != 2)) {
            uc3 uc3Var = y96Var.d;
            if (uc3Var == null || !((Boolean) uc3Var.o.getValue()).booleanValue() || (anVarK = y96Var.k()) == null || anVarK.l.length() <= 0) {
                z92Var.W(-2111042550);
                z92Var.p(false);
            } else {
                z92Var.W(-2112351432);
                boolean zF = z92Var.f(y96Var);
                Object objK = z92Var.K();
                wz7 wz7Var = dx0.a;
                if (zF || objK == wz7Var) {
                    objK = new t96(y96Var);
                    z92Var.g0(objK);
                }
                i76 i76Var = (i76) objK;
                wc1 wc1Var = (wc1) z92Var.j(ay0.h);
                k34 k34Var = y96Var.b;
                long j2 = y96Var.l().b;
                int i4 = zb6.c;
                int i5 = k34Var.i((int) (j2 >> 32));
                uc3 uc3Var2 = y96Var.d;
                qb6 qb6VarD = uc3Var2 != null ? uc3Var2.d() : null;
                qb6VarD.getClass();
                pb6 pb6Var = qb6VarD.a;
                c15 c15VarC = pb6Var.c(et2.o(i5, 0, pb6Var.a.a.l.length()));
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((wc1Var.m0(2.0f) / 2.0f) + c15VarC.a)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(c15VarC.d)));
                boolean zE = z92Var.e(jFloatToRawIntBits);
                Object objK2 = z92Var.K();
                if (zE || objK2 == wz7Var) {
                    objK2 = new j21(jFloatToRawIntBits);
                    z92Var.g0(objK2);
                }
                l34 l34Var = (l34) objK2;
                boolean zH = z92Var.h(i76Var) | z92Var.h(y96Var);
                Object objK3 = z92Var.K();
                if (zH || objK3 == wz7Var) {
                    objK3 = new m21(i76Var, y96Var, b2);
                    z92Var.g0(objK3);
                }
                lq3 lq3VarA = z26.a(iq3.k, i76Var, (PointerInputEventHandler) objK3);
                boolean zE2 = z92Var.e(jFloatToRawIntBits);
                Object objK4 = z92Var.K();
                if (zE2 || objK4 == wz7Var) {
                    objK4 = new te(jFloatToRawIntBits, (byte) 2);
                    z92Var.g0(objK4);
                }
                ve.a(l34Var, jm5.a(lq3VarA, false, (k82) objK4), 0L, z92Var, 0, 4);
                z92Var.p(false);
            }
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new ik3(y96Var, i2, (byte) 17);
        }
    }

    public static xs0 O(xs0 xs0Var) {
        d45 d45Var = d45.m;
        if (ds3.L(xs0Var.b, 12884901888L)) {
            a75 a75Var = (a75) xs0Var;
            xu6 xu6Var = a75Var.d;
            xu6 xu6Var2 = B;
            if (!V(xu6Var, xu6Var2)) {
                return new a75(a75Var.a, a75Var.h, xu6Var2, m0(T((float[]) d45Var.l, xu6Var.a(), xu6Var2.a()), a75Var.i), a75Var.k, a75Var.n, a75Var.e, a75Var.f, a75Var.g, -1);
            }
        }
        return xs0Var;
    }

    public static Collection P(ArrayList arrayList) {
        if (!(arrayList instanceof az2) || (arrayList instanceof bz2)) {
            return arrayList;
        }
        t0("kotlin.collections.MutableCollection", arrayList);
        throw null;
    }

    public static Map Q(Object obj) {
        if ((obj instanceof az2) && !(obj instanceof dz2)) {
            t0("kotlin.collections.MutableMap", obj);
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e2) {
            qp2.h0(e2, pj6.class.getName());
            throw e2;
        }
    }

    public static Set R(Object obj) {
        if ((obj instanceof az2) && !(obj instanceof kz2)) {
            t0("kotlin.collections.MutableSet", obj);
            throw null;
        }
        try {
            return (Set) obj;
        } catch (ClassCastException e2) {
            qp2.h0(e2, pj6.class.getName());
            throw e2;
        }
    }

    public static Object S(int i2, Object obj) {
        if (obj == null || j0(i2, obj)) {
            return obj;
        }
        t0("kotlin.jvm.functions.Function" + i2, obj);
        throw null;
    }

    public static final float[] T(float[] fArr, float[] fArr2, float[] fArr3) {
        n0(fArr, fArr2);
        n0(fArr, fArr3);
        float[] fArr4 = {fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]};
        float[] fArrH0 = h0(fArr);
        float f2 = fArr4[0];
        float f3 = fArr[0] * f2;
        float f4 = fArr4[1];
        float f5 = fArr[1] * f4;
        float f6 = fArr4[2];
        return m0(fArrH0, new float[]{f3, f5, fArr[2] * f6, fArr[3] * f2, fArr[4] * f4, fArr[5] * f6, f2 * fArr[6], f4 * fArr[7], f6 * fArr[8]});
    }

    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 int, still in use, count: 3, list:
  (r0v0 int) from 0x0007: SWITCH (r0v0 int)
 case -1811142716: goto B:118:0x0130
 case -1811142715: goto B:113:0x0123
 case -1811142714: goto B:108:0x0116
 case -1811142713: goto B:103:0x0109
 case -1811142712: goto B:98:0x00fc
 case -1811142711: goto B:93:0x00ef
 case -1811142710: goto B:88:0x00e2
 case -1811142709: goto B:83:0x00d5
 case -1811142708: goto B:78:0x00c8
 case -1811142707: goto B:73:0x00bb
 default: goto B:5:0x000a A[RegionRef:SW:4] (LINE:8)
  (r0v0 int) from 0x000a: SWITCH (r0v0 int)
 case -1811142685: goto B:68:0x00ae
 case -1811142684: goto B:63:0x00a1
 case -1811142683: goto B:58:0x0094
 default: goto B:6:0x000d A[RegionRef:SW:5] (LINE:11)
  (r0v0 int) from 0x000d: SWITCH (r0v0 int)
 case 80123371: goto B:53:0x0087
 case 80123372: goto B:48:0x007a
 case 80123373: goto B:43:0x006d
 case 80123374: goto B:38:0x0060
 case 80123375: goto B:33:0x0053
 case 80123376: goto B:28:0x0046
 case 80123377: goto B:23:0x0039
 case 80123378: goto B:18:0x002c
 case 80123379: goto B:13:0x001f
 case 80123380: goto B:8:0x0012
 default: goto B:331:? A[RegionRef:SW:6] (LINE:14)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    public static String U(String str) {
        switch (str) {
            case "kotlin.jvm.internal.DoubleCompanionObject":
                return "kotlin.Double.Companion";
            case "java.lang.Integer":
                return "kotlin.Int";
            case "java.lang.Cloneable":
                return "kotlin.Cloneable";
            case "java.lang.annotation.Annotation":
                return "kotlin.Annotation";
            case "java.lang.Comparable":
                return "kotlin.Comparable";
            case "java.util.Map":
                return "kotlin.collections.Map";
            case "java.util.Set":
                return "kotlin.collections.Set";
            case "double":
                return "kotlin.Double";
            case "kotlin.jvm.internal.ByteCompanionObject":
                return "kotlin.Byte.Companion";
            case "java.lang.CharSequence":
                return "kotlin.CharSequence";
            case "java.util.Collection":
                return "kotlin.collections.Collection";
            case "java.lang.Float":
                return "kotlin.Float";
            case "java.lang.Short":
                return "kotlin.Short";
            case "kotlin.jvm.internal.CharCompanionObject":
                return "kotlin.Char.Companion";
            case "kotlin.jvm.internal.LongCompanionObject":
                return "kotlin.Long.Companion";
            case "java.util.Map$Entry":
                return "kotlin.collections.Map.Entry";
            case "int":
                return "kotlin.Int";
            case "byte":
                return "kotlin.Byte";
            case "char":
                return "kotlin.Char";
            case "long":
                return "kotlin.Long";
            case "boolean":
                return "kotlin.Boolean";
            case "java.util.List":
                return "kotlin.collections.List";
            case "kotlin.jvm.internal.ShortCompanionObject":
                return "kotlin.Short.Companion";
            case "float":
                return "kotlin.Float";
            case "short":
                return "kotlin.Short";
            case "java.lang.Character":
                return "kotlin.Char";
            case "kotlin.jvm.internal.EnumCompanionObject":
                return "kotlin.Enum.Companion";
            case "java.lang.Boolean":
                return "kotlin.Boolean";
            case "java.lang.Byte":
                return "kotlin.Byte";
            case "java.lang.Enum":
                return "kotlin.Enum";
            case "java.lang.Long":
                return "kotlin.Long";
            case "kotlin.jvm.internal.FloatCompanionObject":
                return "kotlin.Float.Companion";
            case "java.util.Iterator":
                return "kotlin.collections.Iterator";
            case "java.util.ListIterator":
                return "kotlin.collections.ListIterator";
            case "kotlin.jvm.internal.StringCompanionObject":
                return "kotlin.String.Companion";
            case "java.lang.Double":
                return "kotlin.Double";
            case "java.lang.Number":
                return "kotlin.Number";
            case "java.lang.Object":
                return "kotlin.Any";
            case "java.lang.String":
                return "kotlin.String";
            case "java.lang.Iterable":
                return "kotlin.collections.Iterable";
            case "kotlin.jvm.internal.BooleanCompanionObject":
                return "kotlin.Boolean.Companion";
            case "java.lang.Throwable":
                return "kotlin.Throwable";
            case "kotlin.jvm.internal.IntCompanionObject":
                return "kotlin.Int.Companion";
            default:
                switch (iHashCode) {
                    case -1811142716:
                        if (str.equals("com.aibrowser.runtime.a82")) {
                            return "kotlin.Function10";
                        }
                        return null;
                    case -1811142715:
                        if (str.equals("com.aibrowser.runtime.b82")) {
                            return "kotlin.Function11";
                        }
                        return null;
                    case -1811142714:
                        if (str.equals("com.aibrowser.runtime.c82")) {
                            return "kotlin.Function12";
                        }
                        return null;
                    case -1811142713:
                        if (str.equals("com.aibrowser.runtime.d82")) {
                            return "kotlin.Function13";
                        }
                        return null;
                    case -1811142712:
                        if (str.equals("com.aibrowser.runtime.e82")) {
                            return "kotlin.Function14";
                        }
                        return null;
                    case -1811142711:
                        if (str.equals("com.aibrowser.runtime.f82")) {
                            return "kotlin.Function15";
                        }
                        return null;
                    case -1811142710:
                        if (str.equals("com.aibrowser.runtime.g82")) {
                            return "kotlin.Function16";
                        }
                        return null;
                    case -1811142709:
                        if (str.equals("com.aibrowser.runtime.h82")) {
                            return "kotlin.Function17";
                        }
                        return null;
                    case -1811142708:
                        if (str.equals("com.aibrowser.runtime.i82")) {
                            return "kotlin.Function18";
                        }
                        return null;
                    case -1811142707:
                        if (str.equals("com.aibrowser.runtime.j82")) {
                            return "kotlin.Function19";
                        }
                        return null;
                    default:
                        switch (iHashCode) {
                            case -1811142685:
                                if (str.equals("com.aibrowser.runtime.l82")) {
                                    return "kotlin.Function20";
                                }
                                return null;
                            case -1811142684:
                                if (str.equals("com.aibrowser.runtime.m82")) {
                                    return "kotlin.Function21";
                                }
                                return null;
                            case -1811142683:
                                if (str.equals("com.aibrowser.runtime.n82")) {
                                    return "kotlin.Function22";
                                }
                                return null;
                            default:
                                switch (iHashCode) {
                                    case 80123371:
                                        if (str.equals("com.aibrowser.runtime.z72")) {
                                            return "kotlin.Function0";
                                        }
                                        return null;
                                    case 80123372:
                                        if (str.equals("com.aibrowser.runtime.k82")) {
                                            return "kotlin.Function1";
                                        }
                                        return null;
                                    case 80123373:
                                        if (str.equals("com.aibrowser.runtime.o82")) {
                                            return "kotlin.Function2";
                                        }
                                        return null;
                                    case 80123374:
                                        if (str.equals("com.aibrowser.runtime.p82")) {
                                            return "kotlin.Function3";
                                        }
                                        return null;
                                    case 80123375:
                                        if (str.equals("com.aibrowser.runtime.q82")) {
                                            return "kotlin.Function4";
                                        }
                                        return null;
                                    case 80123376:
                                        if (str.equals("com.aibrowser.runtime.r82")) {
                                            return "kotlin.Function5";
                                        }
                                        return null;
                                    case 80123377:
                                        if (str.equals("com.aibrowser.runtime.s82")) {
                                            return "kotlin.Function6";
                                        }
                                        return null;
                                    case 80123378:
                                        if (str.equals("com.aibrowser.runtime.t82")) {
                                            return "kotlin.Function7";
                                        }
                                        return null;
                                    case 80123379:
                                        if (str.equals("com.aibrowser.runtime.u82")) {
                                            return "kotlin.Function8";
                                        }
                                        return null;
                                    case 80123380:
                                        if (str.equals("com.aibrowser.runtime.v82")) {
                                            return "kotlin.Function9";
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    public static final boolean V(xu6 xu6Var, xu6 xu6Var2) {
        if (xu6Var == xu6Var2) {
            return true;
        }
        return Math.abs(xu6Var.a - xu6Var2.a) < 0.001f && Math.abs(xu6Var.b - xu6Var2.b) < 0.001f;
    }

    public static final gz0 W(xs0 xs0Var, xs0 xs0Var2) {
        if (xs0Var == xs0Var2) {
            return new ez0(xs0Var, xs0Var, 1);
        }
        return (ds3.L(xs0Var.b, 12884901888L) && ds3.L(xs0Var2.b, 12884901888L)) ? new fz0((a75) xs0Var, (a75) xs0Var2) : new gz0(xs0Var, xs0Var2, 0);
    }

    public static final void Y(uc3 uc3Var) {
        kb6 kb6Var = uc3Var.e;
        if (kb6Var != null) {
            uc3Var.v.A(bb6.a((bb6) uc3Var.d.k, null, 0L, 3));
            kb6Var.a();
        }
        uc3Var.e = null;
    }

    public static final int Z(View view, int i2) {
        int i3 = 0;
        int i4 = Integer.MAX_VALUE;
        Object obj = null;
        while (view != null) {
            Object tag = view.getTag(i2);
            if (tag != null) {
                if (obj != null) {
                    if (!tag.equals(obj)) {
                        break;
                    }
                } else {
                    obj = tag;
                }
                i4 = i3;
            }
            i3++;
            Object objX = et2.x(view);
            view = objX instanceof View ? (View) objX : null;
        }
        return i4;
    }

    public static final View a0(View view) {
        if (!view.isAttachedToWindow()) {
            return view;
        }
        int iMin = Math.min(Z(view, R.id.view_tree_lifecycle_owner), Z(view, R.id.view_tree_saved_state_registry_owner));
        View view2 = view;
        int i2 = 0;
        View view3 = view2;
        while (view != null) {
            if (i2 == iMin) {
                if (!(view.getParent() instanceof ViewGroup)) {
                    return view2;
                }
            } else if (d0(view) == null) {
                i2++;
                Object objX = et2.x(view);
                View view4 = view2;
                view2 = view;
                view = objX instanceof View ? (View) objX : null;
                view3 = view4;
            }
            return view;
        }
        return view3;
    }

    public static Object b0(Object obj, Class cls) {
        if (obj instanceof ga2) {
            return cls.cast(obj);
        }
        if (obj instanceof ha2) {
            return b0(((ha2) obj).c(), cls);
        }
        throw new IllegalStateException("Given component holder " + obj.getClass() + " does not implement " + ga2.class + " or " + ha2.class);
    }

    public static qe2 c0(o62 o62Var, ks6 ks6Var) {
        u41 u41Var = (u41) ((tb1) b0(o62Var, tb1.class));
        d73 d73VarA = u41Var.a();
        gm2 gm2Var = new gm2(u41Var.a, u41Var.b);
        ks6Var.getClass();
        return new qe2(d73VarA, ks6Var, gm2Var);
    }

    public static final bx0 d0(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_compose_view_context);
        WeakReference weakReference = tag instanceof WeakReference ? (WeakReference) tag : null;
        if (weakReference != null) {
            return (bx0) weakReference.get();
        }
        return null;
    }

    public static final Paint e0(zg zgVar) {
        if (zgVar == null) {
            ql2.a("Extracting native reference is only supported from androidx.compose.ui.graphics.AndroidPaint instances but received " + f35.a.b(zgVar.getClass()).q());
        }
        return (Paint) zgVar.c;
    }

    public static final jl0 f0(g11 g11Var) {
        Unsafe unsafe;
        jl0 jl0Var;
        jl0 jl0Var2;
        if (!(g11Var instanceof oi1)) {
            return new jl0(1, g11Var);
        }
        oi1 oi1Var = (oi1) g11Var;
        nv5 nv5Var = he.d;
        long j2 = oi1.r;
        loop0: while (true) {
            unsafe = mx.a;
            Object objectVolatile = unsafe.getObjectVolatile(oi1Var, j2);
            jl0Var = null;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(oi1Var, j2, nv5Var);
                jl0Var2 = null;
                break;
            }
            if (objectVolatile instanceof jl0) {
                do {
                    unsafe = mx.a;
                    if (unsafe.compareAndSwapObject(oi1Var, oi1.r, objectVolatile, nv5Var)) {
                        jl0Var2 = (jl0) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(oi1Var, j2) == objectVolatile);
            } else if (objectVolatile != nv5Var && !(objectVolatile instanceof Throwable)) {
                lw.i("Inconsistent state ", objectVolatile);
                return null;
            }
        }
        if (jl0Var2 != null) {
            long j3 = jl0.r;
            Object objectVolatile2 = unsafe.getObjectVolatile(jl0Var2, j3);
            if (!(objectVolatile2 instanceof iu0) || ((iu0) objectVolatile2).d == null) {
                unsafe.putIntVolatile(jl0Var2, jl0.p, 536870911);
                unsafe.putObjectVolatile(jl0Var2, j3, q4.k);
                jl0Var = jl0Var2;
            } else {
                jl0Var2.m();
            }
            if (jl0Var != null) {
                return jl0Var;
            }
        }
        return new jl0(2, g11Var);
    }

    public static final int g0(gx gxVar, Object obj, int i2) {
        int i3 = gxVar.m;
        if (i3 == 0) {
            return -1;
        }
        try {
            int iR = rl3.r(i3, i2, gxVar.k);
            if (iR < 0 || qp2.o(obj, gxVar.l[iR])) {
                return iR;
            }
            int i4 = iR + 1;
            while (i4 < i3 && gxVar.k[i4] == i2) {
                if (qp2.o(obj, gxVar.l[i4])) {
                    return i4;
                }
                i4++;
            }
            for (int i5 = iR - 1; i5 >= 0 && gxVar.k[i5] == i2; i5--) {
                if (qp2.o(obj, gxVar.l[i5])) {
                    return i5;
                }
            }
            return ~i4;
        } catch (IndexOutOfBoundsException unused) {
            lw.c();
            return 0;
        }
    }

    public static final float[] h0(float[] fArr) {
        float f2 = fArr[0];
        float f3 = fArr[3];
        float f4 = fArr[6];
        float f5 = fArr[1];
        float f6 = fArr[4];
        float f7 = fArr[7];
        float f8 = fArr[2];
        float f9 = fArr[5];
        float f10 = fArr[8];
        float f11 = (f6 * f10) - (f7 * f9);
        float f12 = (f7 * f8) - (f5 * f10);
        float f13 = (f5 * f9) - (f6 * f8);
        float f14 = (f4 * f13) + (f3 * f12) + (f2 * f11);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f11 / f14;
        fArr2[1] = f12 / f14;
        fArr2[2] = f13 / f14;
        fArr2[3] = ((f4 * f9) - (f3 * f10)) / f14;
        fArr2[4] = ((f10 * f2) - (f4 * f8)) / f14;
        fArr2[5] = ((f8 * f3) - (f9 * f2)) / f14;
        fArr2[6] = ((f3 * f7) - (f4 * f6)) / f14;
        fArr2[7] = ((f4 * f5) - (f7 * f2)) / f14;
        fArr2[8] = ((f2 * f6) - (f3 * f5)) / f14;
        return fArr2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object i0(kd6 kd6Var, p82 p82Var, Throwable th, h11 h11Var) {
        t12 t12Var;
        if (h11Var instanceof t12) {
            t12Var = (t12) h11Var;
            int i2 = t12Var.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                t12Var.m = i2 - Integer.MIN_VALUE;
            } else {
                t12Var = new t12(h11Var);
            }
        } else {
            t12Var = new t12(h11Var);
        }
        Object obj = t12Var.l;
        int i3 = t12Var.m;
        try {
            if (i3 == 0) {
                et2.M(obj);
                t12Var.k = th;
                t12Var.m = 1;
                Object objF = p82Var.f(kd6Var, th, t12Var);
                Object obj2 = e31.k;
                if (objF == obj2) {
                    return obj2;
                }
            } else {
                if (i3 != 1) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = t12Var.k;
                et2.M(obj);
            }
            return nm6.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                oh8.a(th2, th);
            }
            throw th2;
        }
    }

    public static boolean j0(int i2, Object obj) {
        int arity;
        if (obj instanceof w82) {
            if (obj instanceof y82) {
                arity = ((y82) obj).getArity();
            } else if (obj instanceof z72) {
                arity = 0;
            } else if (obj instanceof k82) {
                arity = 1;
            } else if (obj instanceof o82) {
                arity = 2;
            } else if (obj instanceof p82) {
                arity = 3;
            } else if (obj instanceof q82) {
                arity = 4;
            } else if (obj instanceof r82) {
                arity = 5;
            } else if (obj instanceof s82) {
                arity = 6;
            } else if (obj instanceof t82) {
                arity = 7;
            } else if (obj instanceof u82) {
                arity = 8;
            } else if (obj instanceof v82) {
                arity = 9;
            } else if (obj instanceof a82) {
                arity = 10;
            } else if (obj instanceof b82) {
                arity = 11;
            } else if (obj instanceof c82) {
                arity = 12;
            } else if (obj instanceof d82) {
                arity = 13;
            } else if (obj instanceof e82) {
                arity = 14;
            } else if (obj instanceof f82) {
                arity = 15;
            } else if (obj instanceof g82) {
                arity = 16;
            } else if (obj instanceof h82) {
                arity = 17;
            } else if (obj instanceof i82) {
                arity = 18;
            } else if (obj instanceof j82) {
                arity = 19;
            } else if (obj instanceof l82) {
                arity = 20;
            } else if (obj instanceof m82) {
                arity = 21;
            } else {
                arity = obj instanceof n82 ? 22 : -1;
            }
            if (arity == i2) {
                return true;
            }
        }
        return false;
    }

    public static final lq3 k0(lq3 lq3Var, p82 p82Var) {
        return lq3Var.y0(new q53(p82Var));
    }

    public static float l0(float f2, float[] fArr, float[] fArr2) {
        float f3;
        float f4;
        float f5;
        float fAbs = Math.abs(f2);
        float fSignum = Math.signum(f2);
        int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
        if (iBinarySearch >= 0) {
            return fSignum * fArr2[iBinarySearch];
        }
        int i2 = -(iBinarySearch + 1);
        int i3 = i2 - 1;
        float f6 = 0.0f;
        if (i3 >= fArr.length - 1) {
            float f7 = fArr[fArr.length - 1];
            float f8 = fArr2[fArr.length - 1];
            if (f7 == 0.0f) {
                return 0.0f;
            }
            return (f8 / f7) * f2;
        }
        if (i3 == -1) {
            f3 = fArr[0];
            f4 = fArr2[0];
            f5 = 0.0f;
        } else {
            float f9 = fArr[i3];
            f3 = fArr[i2];
            f6 = fArr2[i3];
            f4 = fArr2[i2];
            f5 = f9;
        }
        return kq8.a(f6, f4, f5, f3, fAbs) * fSignum;
    }

    public static final float[] m0(float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[9];
        if (fArr.length < 9 || fArr2.length < 9) {
            return fArr3;
        }
        float f2 = fArr[0] * fArr2[0];
        float f3 = fArr[3];
        float f4 = fArr2[1];
        float f5 = fArr[6];
        float f6 = fArr2[2];
        fArr3[0] = (f5 * f6) + (f3 * f4) + f2;
        float f7 = fArr[1];
        float f8 = fArr2[0];
        float f9 = fArr[4];
        float f10 = fArr[7];
        float f11 = f10 * f6;
        fArr3[1] = f11 + (f4 * f9) + (f7 * f8);
        float f12 = fArr[2] * f8;
        float f13 = fArr[5];
        float f14 = (fArr2[1] * f13) + f12;
        float f15 = fArr[8];
        fArr3[2] = (f6 * f15) + f14;
        float f16 = fArr[0];
        float f17 = fArr2[3] * f16;
        float f18 = fArr2[4];
        float f19 = (f3 * f18) + f17;
        float f20 = fArr2[5];
        fArr3[3] = (f5 * f20) + f19;
        float f21 = fArr[1];
        float f22 = fArr2[3];
        float f23 = f9 * f18;
        fArr3[4] = (f10 * f20) + f23 + (f21 * f22);
        float f24 = fArr[2];
        float f25 = f20 * f15;
        fArr3[5] = f25 + (f13 * fArr2[4]) + (f22 * f24);
        float f26 = f16 * fArr2[6];
        float f27 = fArr[3];
        float f28 = fArr2[7];
        float f29 = (f27 * f28) + f26;
        float f30 = fArr2[8];
        fArr3[6] = (f5 * f30) + f29;
        float f31 = fArr2[6];
        float f32 = f10 * f30;
        fArr3[7] = f32 + (fArr[4] * f28) + (f21 * f31);
        float f33 = f15 * f30;
        fArr3[8] = f33 + (fArr[5] * fArr2[7]) + (f24 * f31);
        return fArr3;
    }

    public static final float[] n0(float[] fArr, float[] fArr2) {
        if (fArr.length < 9 || fArr2.length < 3) {
            return fArr2;
        }
        float f2 = fArr2[0];
        float f3 = fArr2[1];
        float f4 = fArr2[2];
        fArr2[0] = (fArr[6] * f4) + (fArr[3] * f3) + (fArr[0] * f2);
        fArr2[1] = (fArr[7] * f4) + (fArr[4] * f3) + (fArr[1] * f2);
        fArr2[2] = (fArr[8] * f4) + (fArr[5] * f3) + (fArr[2] * f2);
        return fArr2;
    }

    public static final void o0(uc3 uc3Var, bb6 bb6Var, k34 k34Var) {
        jv5 jv5VarS = qu2.s();
        k82 k82VarE = jv5VarS != null ? jv5VarS.e() : null;
        jv5 jv5VarZ = qu2.z(jv5VarS);
        try {
            qb6 qb6VarD = uc3Var.d();
            if (qb6VarD == null) {
                return;
            }
            kb6 kb6Var = uc3Var.e;
            if (kb6Var == null) {
                return;
            }
            o53 o53VarC = uc3Var.c();
            if (o53VarC == null) {
                return;
            }
            vp2.s(bb6Var, uc3Var.a, qb6VarD.a, o53VarC, kb6Var, uc3Var.b(), k34Var);
        } finally {
            qu2.G(jv5VarS, jv5VarZ, k82VarE);
        }
    }

    public static final long p0(long j2, long j3) {
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 >> 32)) + ((int) (j3 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)) + ((int) (j3 & 4294967295L)))) & 4294967295L);
    }

    public static final long q0(long j2) {
        int iRound = Math.round(Float.intBitsToFloat((int) (j2 >> 32)));
        return (((long) Math.round(Float.intBitsToFloat((int) (j2 & 4294967295L)))) & 4294967295L) | (((long) iRound) << 32);
    }

    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 int, still in use, count: 3, list:
  (r0v0 int) from 0x0007: SWITCH (r0v0 int)
 case -1811142716: goto B:118:0x0130
 case -1811142715: goto B:113:0x0123
 case -1811142714: goto B:108:0x0116
 case -1811142713: goto B:103:0x0109
 case -1811142712: goto B:98:0x00fc
 case -1811142711: goto B:93:0x00ef
 case -1811142710: goto B:88:0x00e2
 case -1811142709: goto B:83:0x00d5
 case -1811142708: goto B:78:0x00c8
 case -1811142707: goto B:73:0x00bb
 default: goto B:5:0x000a A[RegionRef:SW:4] (LINE:8)
  (r0v0 int) from 0x000a: SWITCH (r0v0 int)
 case -1811142685: goto B:68:0x00ae
 case -1811142684: goto B:63:0x00a1
 case -1811142683: goto B:58:0x0094
 default: goto B:6:0x000d A[RegionRef:SW:5] (LINE:11)
  (r0v0 int) from 0x000d: SWITCH (r0v0 int)
 case 80123371: goto B:53:0x0087
 case 80123372: goto B:48:0x007a
 case 80123373: goto B:43:0x006d
 case 80123374: goto B:38:0x0060
 case 80123375: goto B:33:0x0053
 case 80123376: goto B:28:0x0046
 case 80123377: goto B:23:0x0039
 case 80123378: goto B:18:0x002c
 case 80123379: goto B:13:0x001f
 case 80123380: goto B:8:0x0012
 default: goto B:313:? A[RegionRef:SW:6] (LINE:14)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    public static String r0(String str) {
        switch (str) {
            case "kotlin.jvm.internal.DoubleCompanionObject":
                return "Companion";
            case "java.lang.Integer":
                return "Int";
            case "java.lang.Cloneable":
                return "Cloneable";
            case "java.lang.annotation.Annotation":
                return "Annotation";
            case "java.lang.Comparable":
                return "Comparable";
            case "java.util.Map":
                return "Map";
            case "java.util.Set":
                return "Set";
            case "double":
                return sb4.h0;
            case "kotlin.jvm.internal.ByteCompanionObject":
                return "Companion";
            case "java.lang.CharSequence":
                return "CharSequence";
            case "java.util.Collection":
                return "Collection";
            case "java.lang.Float":
                return "Float";
            case "java.lang.Short":
                return "Short";
            case "kotlin.jvm.internal.CharCompanionObject":
                return "Companion";
            case "kotlin.jvm.internal.LongCompanionObject":
                return "Companion";
            case "java.util.Map$Entry":
                return "Entry";
            case "int":
                return "Int";
            case "byte":
                return "Byte";
            case "char":
                return "Char";
            case "long":
                return "Long";
            case "boolean":
                return "Boolean";
            case "java.util.List":
                return wb4.n;
            case "kotlin.jvm.internal.ShortCompanionObject":
                return "Companion";
            case "float":
                return "Float";
            case "short":
                return "Short";
            case "java.lang.Character":
                return "Char";
            case "kotlin.jvm.internal.EnumCompanionObject":
                return "Companion";
            case "java.lang.Boolean":
                return "Boolean";
            case "java.lang.Byte":
                return "Byte";
            case "java.lang.Enum":
                return "Enum";
            case "java.lang.Long":
                return "Long";
            case "kotlin.jvm.internal.FloatCompanionObject":
                return "Companion";
            case "java.util.Iterator":
                return "Iterator";
            case "java.util.ListIterator":
                return "ListIterator";
            case "kotlin.jvm.internal.StringCompanionObject":
                return "Companion";
            case "java.lang.Double":
                return sb4.h0;
            case "java.lang.Number":
                return "Number";
            case "java.lang.Object":
                return "Any";
            case "java.lang.String":
                return "String";
            case "java.lang.Iterable":
                return "Iterable";
            case "kotlin.jvm.internal.BooleanCompanionObject":
                return "Companion";
            case "java.lang.Throwable":
                return "Throwable";
            case "kotlin.jvm.internal.IntCompanionObject":
                return "Companion";
            default:
                switch (iHashCode) {
                    case -1811142716:
                        if (str.equals("com.aibrowser.runtime.a82")) {
                            return "Function10";
                        }
                        return null;
                    case -1811142715:
                        if (str.equals("com.aibrowser.runtime.b82")) {
                            return "Function11";
                        }
                        return null;
                    case -1811142714:
                        if (str.equals("com.aibrowser.runtime.c82")) {
                            return "Function12";
                        }
                        return null;
                    case -1811142713:
                        if (str.equals("com.aibrowser.runtime.d82")) {
                            return "Function13";
                        }
                        return null;
                    case -1811142712:
                        if (str.equals("com.aibrowser.runtime.e82")) {
                            return "Function14";
                        }
                        return null;
                    case -1811142711:
                        if (str.equals("com.aibrowser.runtime.f82")) {
                            return "Function15";
                        }
                        return null;
                    case -1811142710:
                        if (str.equals("com.aibrowser.runtime.g82")) {
                            return "Function16";
                        }
                        return null;
                    case -1811142709:
                        if (str.equals("com.aibrowser.runtime.h82")) {
                            return "Function17";
                        }
                        return null;
                    case -1811142708:
                        if (str.equals("com.aibrowser.runtime.i82")) {
                            return "Function18";
                        }
                        return null;
                    case -1811142707:
                        if (str.equals("com.aibrowser.runtime.j82")) {
                            return "Function19";
                        }
                        return null;
                    default:
                        switch (iHashCode) {
                            case -1811142685:
                                if (str.equals("com.aibrowser.runtime.l82")) {
                                    return "Function20";
                                }
                                return null;
                            case -1811142684:
                                if (str.equals("com.aibrowser.runtime.m82")) {
                                    return "Function21";
                                }
                                return null;
                            case -1811142683:
                                if (str.equals("com.aibrowser.runtime.n82")) {
                                    return "Function22";
                                }
                                return null;
                            default:
                                switch (iHashCode) {
                                    case 80123371:
                                        if (str.equals("com.aibrowser.runtime.z72")) {
                                            return "Function0";
                                        }
                                        return null;
                                    case 80123372:
                                        if (str.equals("com.aibrowser.runtime.k82")) {
                                            return "Function1";
                                        }
                                        return null;
                                    case 80123373:
                                        if (str.equals("com.aibrowser.runtime.o82")) {
                                            return "Function2";
                                        }
                                        return null;
                                    case 80123374:
                                        if (str.equals("com.aibrowser.runtime.p82")) {
                                            return "Function3";
                                        }
                                        return null;
                                    case 80123375:
                                        if (str.equals("com.aibrowser.runtime.q82")) {
                                            return "Function4";
                                        }
                                        return null;
                                    case 80123376:
                                        if (str.equals("com.aibrowser.runtime.r82")) {
                                            return "Function5";
                                        }
                                        return null;
                                    case 80123377:
                                        if (str.equals("com.aibrowser.runtime.s82")) {
                                            return "Function6";
                                        }
                                        return null;
                                    case 80123378:
                                        if (str.equals("com.aibrowser.runtime.t82")) {
                                            return "Function7";
                                        }
                                        return null;
                                    case 80123379:
                                        if (str.equals("com.aibrowser.runtime.u82")) {
                                            return "Function8";
                                        }
                                        return null;
                                    case 80123380:
                                        if (str.equals("com.aibrowser.runtime.v82")) {
                                            return "Function9";
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    public static final void s0(hb6 hb6Var, uc3 uc3Var, bb6 bb6Var, rj2 rj2Var, k34 k34Var) {
        gm2 gm2Var = uc3Var.d;
        x11 x11Var = uc3Var.v;
        x11 x11Var2 = uc3Var.w;
        m15 m15Var = new m15();
        vq5 vq5Var = new vq5((Object) gm2Var, (k82) x11Var, (Object) m15Var, (byte) 2);
        oo4 oo4Var = hb6Var.a;
        oo4Var.g(bb6Var, rj2Var, vq5Var, x11Var2);
        kb6 kb6Var = new kb6(hb6Var, oo4Var);
        hb6Var.b.set(kb6Var);
        m15Var.k = kb6Var;
        uc3Var.e = kb6Var;
        o0(uc3Var, bb6Var, k34Var);
    }

    public static void t0(String str, Object obj) {
        ClassCastException classCastException = new ClassCastException(ps4.l(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        qp2.h0(classCastException, pj6.class.getName());
        throw classCastException;
    }

    public static final lq3 u0(boolean z2, gt3 gt3Var, boolean z3, l75 l75Var, k82 k82Var) {
        return ap3.k.y0(new he6(z2, gt3Var, false, z3, l75Var, k82Var));
    }

    public static lq3 v0(lq3 lq3Var, boolean z2, boolean z3, l75 l75Var, k82 k82Var, int i2) {
        if ((i2 & 2) != 0) {
            z3 = true;
        }
        return lq3Var.y0(new he6(z2, null, true, z3, l75Var, k82Var));
    }

    public static final lq3 w0(ke6 ke6Var, k75 k75Var, boolean z2, l75 l75Var, z72 z72Var) {
        if (k75Var != null) {
            return new gh6(ke6Var, null, k75Var, z2, l75Var, z72Var);
        }
        if (k75Var == null) {
            return new gh6(ke6Var, null, null, z2, l75Var, z72Var);
        }
        return he.s(iq3.k, new ie6(k75Var, ke6Var, z2, l75Var, z72Var));
    }

    @Override // com.aibrowser.runtime.kx0
    public byte A(et4 et4Var, int i2) {
        return z();
    }

    @Override // com.aibrowser.runtime.t91
    public short B() {
        Object objX = X();
        objX.getClass();
        return ((Short) objX).shortValue();
    }

    @Override // com.aibrowser.runtime.t91
    public float C() {
        Object objX = X();
        objX.getClass();
        return ((Float) objX).floatValue();
    }

    @Override // com.aibrowser.runtime.t91
    public double D() {
        Object objX = X();
        objX.getClass();
        return ((Double) objX).doubleValue();
    }

    @Override // com.aibrowser.runtime.kx0
    public t91 E(et4 et4Var, int i2) {
        return f(et4Var.i(i2));
    }

    public Object X() {
        throw new un5(f35.a.b(getClass()) + " can't retrieve untyped values");
    }

    @Override // com.aibrowser.runtime.t91
    public kx0 a(nn5 nn5Var) {
        nn5Var.getClass();
        return this;
    }

    @Override // com.aibrowser.runtime.kx0
    public int b(nn5 nn5Var, int i2) {
        nn5Var.getClass();
        return h();
    }

    @Override // com.aibrowser.runtime.t91
    public boolean c() {
        Object objX = X();
        objX.getClass();
        return ((Boolean) objX).booleanValue();
    }

    @Override // com.aibrowser.runtime.t91
    public char d() {
        Object objX = X();
        objX.getClass();
        return ((Character) objX).charValue();
    }

    @Override // com.aibrowser.runtime.kx0
    public double e(et4 et4Var, int i2) {
        return D();
    }

    @Override // com.aibrowser.runtime.t91
    public t91 f(nn5 nn5Var) {
        nn5Var.getClass();
        return this;
    }

    @Override // com.aibrowser.runtime.t91
    public int h() {
        Object objX = X();
        objX.getClass();
        return ((Integer) objX).intValue();
    }

    @Override // com.aibrowser.runtime.kx0
    public String j(nn5 nn5Var, int i2) {
        nn5Var.getClass();
        return m();
    }

    @Override // com.aibrowser.runtime.kx0
    public Object k(nn5 nn5Var, int i2, zz2 zz2Var, Object obj) {
        nn5Var.getClass();
        if (zz2Var.d().c() || q()) {
            return n(zz2Var);
        }
        return null;
    }

    @Override // com.aibrowser.runtime.t91
    public String m() {
        Object objX = X();
        objX.getClass();
        return (String) objX;
    }

    @Override // com.aibrowser.runtime.kx0
    public Object o(nn5 nn5Var, int i2, zz2 zz2Var, Object obj) {
        nn5Var.getClass();
        zz2Var.getClass();
        return n(zz2Var);
    }

    @Override // com.aibrowser.runtime.t91
    public long p() {
        Object objX = X();
        objX.getClass();
        return ((Long) objX).longValue();
    }

    @Override // com.aibrowser.runtime.t91
    public boolean q() {
        return true;
    }

    @Override // com.aibrowser.runtime.kx0
    public void r(nn5 nn5Var) {
        nn5Var.getClass();
    }

    @Override // com.aibrowser.runtime.kx0
    public float s(et4 et4Var, int i2) {
        return C();
    }

    @Override // com.aibrowser.runtime.kx0
    public char t(et4 et4Var, int i2) {
        return d();
    }

    @Override // com.aibrowser.runtime.kx0
    public short u(et4 et4Var, int i2) {
        return B();
    }

    @Override // com.aibrowser.runtime.t91
    public int v(nn5 nn5Var) {
        nn5Var.getClass();
        Object objX = X();
        objX.getClass();
        return ((Integer) objX).intValue();
    }

    @Override // com.aibrowser.runtime.kx0
    public long x(nn5 nn5Var, int i2) {
        nn5Var.getClass();
        return p();
    }

    @Override // com.aibrowser.runtime.kx0
    public boolean y(nn5 nn5Var, int i2) {
        nn5Var.getClass();
        return c();
    }

    @Override // com.aibrowser.runtime.t91
    public byte z() {
        Object objX = X();
        objX.getClass();
        return ((Byte) objX).byteValue();
    }
}
