package com.aibrowser.runtime;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w88 {
    public static hj2 a;

    public static final void a(final gy gyVar, final String str, final lq3 lq3Var, final k82 k82Var, final bb bbVar, final s01 s01Var, z92 z92Var, final int i, final int i2) {
        int i3;
        yi2 yi2Var;
        fy fyVar;
        z92Var.X(1236588022);
        int i4 = (z92Var.f(gyVar) ? 4 : 2) | i | (z92Var.f(str) ? 32 : 16);
        if ((i & 384) == 0) {
            i4 |= z92Var.f(lq3Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= z92Var.h(k82Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= z92Var.h(null) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= z92Var.f(bbVar) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i4 |= z92Var.f(s01Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i4 |= z92Var.c(1.0f) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i4 |= z92Var.f(null) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i4 |= z92Var.d(1) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i3 = i2 | (z92Var.g(true) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (z92Var.N(i4 & 1, ((306783379 & i4) == 306783378 && (i3 & 3) == 2) ? false : true)) {
            Object obj = gyVar.a;
            int i5 = zo6.b;
            z92Var.W(-329318062);
            boolean z = obj instanceof yi2;
            Object obj2 = dx0.a;
            if (z) {
                z92Var.W(-1008942344);
                yi2Var = (yi2) obj;
                if (yi2Var.s.d != null) {
                    z92Var.W(-1008902292);
                    z92Var.p(false);
                    z92Var.p(false);
                } else {
                    z92Var.W(-1008854118);
                    st5 st5VarA = zo6.a(s01Var, z92Var);
                    boolean zF = z92Var.f(obj) | z92Var.f(st5VarA);
                    Object objK = z92Var.K();
                    if (zF || objK == obj2) {
                        vi2 vi2VarA = yi2.a(yi2Var);
                        vi2VarA.i = st5VarA;
                        objK = vi2VarA.a();
                        z92Var.g0(objK);
                    }
                    yi2Var = (yi2) objK;
                    z92Var.p(false);
                    z92Var.p(false);
                }
                z92Var.p(false);
            } else {
                z92Var.W(-1008595950);
                Context context = (Context) z92Var.j(ie.b);
                st5 st5VarA2 = zo6.a(s01Var, z92Var);
                boolean zF2 = z92Var.f(context) | z92Var.f(obj) | z92Var.f(st5VarA2);
                Object objK2 = z92Var.K();
                if (zF2 || objK2 == obj2) {
                    vi2 vi2Var = new vi2(context);
                    vi2Var.c = obj;
                    vi2Var.i = st5VarA2;
                    objK2 = vi2Var.a();
                    z92Var.g0(objK2);
                }
                yi2Var = (yi2) objK2;
                z92Var.p(false);
                z92Var.p(false);
            }
            yi2 yi2Var2 = yi2Var;
            Object obj3 = yi2Var2.b;
            if (obj3 instanceof vi2) {
                lw.n("Unsupported type: ImageRequest.Builder. Did you forget to call ImageRequest.Builder.build()?");
                return;
            }
            if (obj3 instanceof xf) {
                zo6.c("ImageBitmap");
                throw r9;
            }
            if (obj3 instanceof hj2) {
                zo6.c("ImageVector");
                throw r9;
            }
            if (obj3 instanceof dh4) {
                zo6.c("Painter");
                throw r9;
            }
            if (yi2Var2.c != null) {
                lw.n("request.target must be null.");
                return;
            }
            if (((rd3) ji8.a(yi2Var2, bj2.e)) != null) {
                lw.n("request.lifecycle must be null.");
                return;
            }
            zz4 zz4Var = gyVar.c;
            ux uxVar = gyVar.b;
            if (((Boolean) z92Var.j(an2.a)).booleanValue()) {
                z92Var.W(2019030948);
                fy fyVar2 = (fy) z92Var.j(sg3.a);
                z92Var.p(false);
                fyVar = fyVar2;
            } else {
                z92Var.W(2019088453);
                z92Var.p(false);
                fyVar = null;
            }
            lq3 lq3VarY0 = lq3Var.y0(new p01(yi2Var2, zz4Var, uxVar, k82Var, bbVar, s01Var, fyVar, str));
            af afVar = af.e;
            int iHashCode = Long.hashCode(z92Var.T);
            lq3 lq3VarD0 = he.d0(z92Var, lq3VarY0);
            zl4 zl4VarL = z92Var.l();
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, afVar);
            qu2.M(wz7.o, z92Var, zl4VarL);
            qu2.F(z92Var);
            qu2.M(wz7.n, z92Var, lq3VarD0);
            qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.tx
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    w88.a(gyVar, str, lq3Var, k82Var, bbVar, s01Var, (z92) obj4, hw2.z(i | 1), hw2.z(i2));
                    return nm6.a;
                }
            };
        }
    }

    public static final hj2 b() {
        hj2 hj2Var = a;
        if (hj2Var != null) {
            return hj2Var;
        }
        gj2 gj2Var = new gj2("Outlined.Translate", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = dq6.a;
        lw5 lw5Var = new lw5(ps0.b);
        zv zvVar = new zv((byte) 2);
        zvVar.i(12.87f, 15.07f);
        zvVar.h(-2.54f, -2.51f);
        zvVar.h(0.03f, -0.03f);
        zvVar.d(1.74f, -1.94f, 2.98f, -4.17f, 3.71f, -6.53f);
        zvVar.g(17.0f, 6.0f);
        zvVar.g(17.0f, 4.0f);
        zvVar.f(-7.0f);
        zvVar.g(10.0f, 2.0f);
        zvVar.g(8.0f, 2.0f);
        zvVar.m(2.0f);
        zvVar.g(1.0f, 4.0f);
        zvVar.m(1.99f);
        zvVar.f(11.17f);
        zvVar.c(11.5f, 7.92f, 10.44f, 9.75f, 9.0f, 11.35f);
        zvVar.c(8.07f, 10.32f, 7.3f, 9.19f, 6.69f, 8.0f);
        zvVar.f(-2.0f);
        zvVar.d(0.73f, 1.63f, 1.73f, 3.17f, 2.98f, 4.56f);
        zvVar.h(-5.09f, 5.02f);
        zvVar.g(4.0f, 19.0f);
        zvVar.h(5.0f, -5.0f);
        zvVar.h(3.11f, 3.11f);
        zvVar.h(0.76f, -2.04f);
        zvVar.b();
        zvVar.i(18.5f, 10.0f);
        zvVar.f(-2.0f);
        zvVar.g(12.0f, 22.0f);
        zvVar.f(2.0f);
        zvVar.h(1.12f, -3.0f);
        zvVar.f(4.75f);
        zvVar.g(21.0f, 22.0f);
        zvVar.f(2.0f);
        zvVar.h(-4.5f, -12.0f);
        zvVar.b();
        zvVar.i(15.88f, 17.0f);
        zvVar.h(1.62f, -4.33f);
        zvVar.g(19.12f, 17.0f);
        zvVar.f(-3.24f);
        zvVar.b();
        gj2.a(gj2Var, zvVar.a, lw5Var);
        hj2 hj2VarB = gj2Var.b();
        a = hj2VarB;
        return hj2VarB;
    }
}
