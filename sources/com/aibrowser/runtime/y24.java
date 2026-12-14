package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y24 {
    public static final DateTimeFormatter a;

    static {
        DateTimeFormatter dateTimeFormatterWithZone = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm").withZone(ZoneId.systemDefault());
        dateTimeFormatterWithZone.getClass();
        a = dateTimeFormatterWithZone;
    }

    public static final void a(int i, z72 z72Var, z92 z92Var, String str) {
        int i2;
        z92 z92Var2 = z92Var;
        z92Var2.X(1445307469);
        if ((i & 6) == 0) {
            i2 = i | (z92Var2.h(z72Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.f(str) ? 32 : 16;
        }
        int i3 = i2;
        if (z92Var2.N(i3 & 1, (i3 & 19) != 18)) {
            zy1 zy1Var = qt5.a;
            la5 la5VarA = ka5.a(ds3.a, lr0.v, z92Var2, 48);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, zy1Var);
            xw0.c.getClass();
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(i63.c0);
            } else {
                z92Var2.j0();
            }
            qu2.M(wz7.p, z92Var2, la5VarA);
            qu2.M(wz7.o, z92Var2, zl4VarL);
            qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
            qu2.F(z92Var2);
            qu2.M(wz7.n, z92Var2, lq3VarD0);
            y75.l(z72Var, null, false, null, null, null, ql7.b, z92Var2, (i3 & 14) | 805306368, 510);
            mb6.b(str, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((zk6) z92Var2.j(bl6.a)).f, z92Var, (i3 >> 3) & 14, 24960, 110590);
            z92Var2 = z92Var;
            z92Var2.p(true);
        } else {
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new eu((byte) 4, i, z72Var, str);
        }
    }

    public static final void b(String str, lq3 lq3Var, z92 z92Var, int i) {
        lq3 lq3Var2;
        z92 z92Var2;
        z92Var.X(668722839);
        int i2 = (z92Var.f(str) ? 4 : 2) | i;
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            m15 m15Var = new m15();
            lq3Var2 = lq3Var;
            z92Var2 = z92Var;
            fn2.b(new gl1(m15Var, str, (byte) 16), lq3Var2, null, z92Var2, 48, 4);
            rl3.f(nm6.a, new cd(m15Var, (byte) 3), z92Var2);
        } else {
            lq3Var2 = lq3Var;
            z92Var2 = z92Var;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new ow3((byte) 1, i, str, lq3Var2);
        }
    }

    public static final void c(l24 l24Var, k82 k82Var, k82 k82Var2, z92 z92Var, int i) {
        z92 z92Var2;
        z92Var.X(-1663609517);
        int i2 = (z92Var.h(l24Var) ? 4 : 2) | i | (z92Var.h(k82Var) ? 32 : 16) | (z92Var.h(k82Var2) ? 256 : 128);
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            z92Var2 = z92Var;
            b91.j(qt5.a, null, null, null, ds3.e0(1436001550, new d8(l24Var, k82Var2, k82Var, (byte) 2), z92Var), z92Var2, 24582, 14);
        } else {
            z92Var2 = z92Var;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new g8((byte) 17, i, l24Var, k82Var, k82Var2);
        }
    }

    public static final void d(z72 z72Var, k82 k82Var, z24 z24Var, z92 z92Var, int i) {
        z24 z24Var2;
        z24 z24Var3;
        z72Var.getClass();
        k82Var.getClass();
        z92Var.X(-1005473783);
        int i2 = (z92Var.h(z72Var) ? 4 : 2) | i | (z92Var.h(k82Var) ? 32 : 16) | 128;
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            z92Var.S();
            if ((i & 1) == 0 || z92Var.x()) {
                ns6 ns6VarA = oh3.a(z92Var);
                if (ns6VarA == null) {
                    lw.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                z24Var3 = (z24) vp2.B(f35.a.b(z24.class), ns6VarA, ds3.f0(hq2.z(ns6VarA), z92Var), hq2.y(ns6VarA), z92Var);
            } else {
                z92Var.Q();
                z24Var3 = z24Var;
            }
            z92Var.q();
            qp2.a(qt5.c, ds3.e0(1234683171, new h24(z72Var, z24Var3, qp2.y(z24Var3.c, z92Var), k82Var, (byte) 1), z92Var), z92Var, 54);
            z24Var2 = z24Var3;
        } else {
            z92Var.Q();
            z24Var2 = z24Var;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new g8((byte) 16, i, z72Var, k82Var, z24Var2);
        }
    }

    public static final void e(String str, z72 z72Var, k82 k82Var, z24 z24Var, z92 z92Var, int i) {
        int i2;
        boolean z;
        nm6 nm6Var;
        z92 z92Var2 = z92Var;
        str.getClass();
        z72Var.getClass();
        k82Var.getClass();
        z92Var2.X(-1796008126);
        int i3 = i | (z92Var2.f(str) ? 4 : 2) | (z92Var2.h(z72Var) ? 32 : 16) | (z92Var2.h(k82Var) ? 256 : 128) | 1024;
        if (z92Var2.N(i3 & 1, (i3 & 1171) != 1170)) {
            z92Var2.S();
            if ((i & 1) == 0 || z92Var2.x()) {
                ns6 ns6VarA = oh3.a(z92Var2);
                if (ns6VarA == null) {
                    lw.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    z24 z24Var2 = (z24) vp2.B(f35.a.b(z24.class), ns6VarA, ds3.f0(hq2.z(ns6VarA), z92Var2), hq2.y(ns6VarA), z92Var2);
                    i2 = i3 & (-7169);
                    z24Var = z24Var2;
                }
            } else {
                z92Var2.Q();
                i2 = i3 & (-7169);
                z24Var = z24Var;
            }
            z92Var2.q();
            ku3 ku3VarY = qp2.y(z24Var.d, z92Var2);
            boolean zH = ((i2 & 14) == 4) | z92Var2.h(z24Var);
            Object objK = z92Var2.K();
            wz7 wz7Var = dx0.a;
            if (zH || objK == wz7Var) {
                objK = new tu(z24Var, str, null, (byte) 11);
                z92Var2.g0(objK);
            }
            rl3.i((o82) objK, z92Var2, str);
            zy1 zy1Var = qt5.c;
            gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var2, 0);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, zy1Var);
            xw0.c.getClass();
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(i63.c0);
            } else {
                z92Var2.j0();
            }
            qu2.M(wz7.p, z92Var2, gt0VarA);
            qu2.M(wz7.o, z92Var2, zl4VarL);
            qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
            qu2.F(z92Var2);
            qu2.M(wz7.n, z92Var2, lq3VarD0);
            l24 l24Var = ((a34) ku3VarY.getValue()).b;
            String strH = l24Var != null ? l24Var.c : null;
            if (strH == null) {
                strH = l8.h(z92Var2, 188961950, R.string.offline_title, z92Var2, false);
            } else {
                z92Var2.W(188961299);
                z92Var2.p(false);
            }
            a((i2 >> 3) & 14, z72Var, z92Var2, strH);
            l24 l24Var2 = ((a34) ku3VarY.getValue()).b;
            if (l24Var2 == null) {
                z92Var2.W(1562920487);
                z92Var2.p(false);
                z = false;
                nm6Var = null;
            } else {
                z92Var2.W(1562920488);
                boolean zH2 = ((i2 & 896) == 256) | z92Var2.h(l24Var2);
                Object objK2 = z92Var2.K();
                if (zH2 || objK2 == wz7Var) {
                    objK2 = new w24(k82Var, l24Var2, (byte) 1);
                    z92Var2.g0(objK2);
                }
                y75.l((z72) objK2, new dg2(lr0.z), false, null, null, null, ql7.a, z92Var2, 805306368, 508);
                b(l24Var2.d, zy1Var, z92Var2, 48);
                z = false;
                z92Var2.p(false);
                nm6Var = nm6.a;
            }
            if (nm6Var == null) {
                if (((a34) ku3VarY.getValue()).a) {
                    z92Var2.W(1563227729);
                    ou4.a(ds3.W(new dg2(lr0.y), 32.0f), 0L, 0.0f, 0L, 0, 0.0f, z92Var, 0, 62);
                    z92Var2 = z92Var;
                    z92Var2.p(z);
                } else {
                    z92Var2.W(1563353248);
                    mb6.b(ao2.B(R.string.offline_missing, z92Var2), ds3.W(iq3.k, 32.0f), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 48, 0, 262140);
                    z92Var2 = z92Var;
                    z92Var2.p(z);
                }
            }
            z92Var2.p(true);
        } else {
            z92Var2.Q();
        }
        z24 z24Var3 = z24Var;
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new rk1(str, z72Var, k82Var, z24Var3, i, (byte) 7);
        }
    }
}
