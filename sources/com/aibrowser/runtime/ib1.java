package com.aibrowser.runtime;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ib1 {
    public static final ib1 a = new ib1();

    public final void a(ks5 ks5Var, z92 z92Var, int i) {
        z92 z92Var2 = z92Var;
        float f = ks5Var.g;
        z92Var2.X(2137486921);
        int i2 = i | (z92Var2.f(ks5Var) ? 4 : 2);
        if (z92Var2.N(i2 & 1, (i2 & 3) != 2)) {
            gf6 gf6Var = ks5Var.i;
            if (Float.isNaN(f) || (Float.floatToRawIntBits(f) & Integer.MAX_VALUE) >= 2139095040) {
                lw.n("The expandedHeight is expected to be specified and finite");
                return;
            }
            boolean zF = z92Var2.f(gf6Var) | z92Var2.f(null);
            Object objK = z92Var2.K();
            wz7 wz7Var = dx0.a;
            if (zF || objK == wz7Var) {
                objK = zv5.b(new d2(ks5Var, (byte) 9));
                z92Var2.g0(objK);
            }
            uy5 uy5VarA = ss5.a(((ps0) ((uy5) objK).getValue()).a, vp2.A(qr3.m, z92Var2), z92Var2);
            mv0 mv0VarE0 = ds3.e0(-1658896622, new v8(ks5Var, (byte) 4), z92Var2);
            z92Var2.W(690108113);
            z92Var2.p(false);
            lq3 lq3Var = ks5Var.a;
            iq3 iq3Var = iq3.k;
            lq3 lq3VarY0 = lq3Var.y0(iq3Var);
            boolean zF2 = z92Var2.f(uy5VarA);
            Object objK2 = z92Var2.K();
            if (zF2 || objK2 == wz7Var) {
                objK2 = new fb1(uy5VarA, (byte) 0);
                z92Var2.g0(objK2);
            }
            lq3 lq3VarG = qp2.G(lq3VarY0, (k82) objK2);
            Object objK3 = z92Var2.K();
            if (objK3 == wz7Var) {
                objK3 = new vm0((byte) 10);
                z92Var2.g0(objK3);
            }
            lq3 lq3VarA = jm5.a(lq3VarG, false, (k82) objK3);
            Object objK4 = z92Var2.K();
            if (objK4 == wz7Var) {
                objK4 = hb1.a;
                z92Var2.g0(objK4);
            }
            lq3 lq3VarA2 = z26.a(lq3VarA, nm6.a, (PointerInputEventHandler) objK4);
            am3 am3VarC = g70.c(lr0.l, false);
            int iB = y75.B(z92Var2);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, lq3VarA2);
            xw0.c.getClass();
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(i63.c0);
            } else {
                z92Var2.j0();
            }
            qu2.M(wz7.p, z92Var2, am3VarC);
            qu2.M(wz7.o, z92Var2, zl4VarL);
            tv0 tv0Var = wz7.q;
            if (z92Var2.S || !qp2.o(z92Var2.K(), Integer.valueOf(iB))) {
                ps4.s(iB, z92Var2, iB, tv0Var);
            }
            qu2.M(wz7.n, z92Var2, lq3VarD0);
            lq3 lq3VarP = he.p(ds3.m0(iq3Var, ks5Var.h));
            zn1 zn1Var = xo.a;
            boolean z = (i2 & 14) == 4;
            Object objK5 = z92Var2.K();
            if (z || objK5 == wz7Var) {
                objK5 = new gb1();
                z92Var2.g0(objK5);
            }
            x02 x02Var = (x02) objK5;
            long j = gf6Var.c;
            long j2 = gf6Var.d;
            long j3 = gf6Var.e;
            long j4 = gf6Var.f;
            mv0 mv0Var = ks5Var.b;
            jc6 jc6Var = ks5Var.c;
            jc6 jc6Var2 = ks5Var.d;
            mv0 mv0Var2 = ks5Var.e;
            float f2 = ks5Var.g;
            Object objK6 = z92Var2.K();
            if (objK6 == wz7Var) {
                objK6 = new t6((byte) 23);
                z92Var2.g0(objK6);
            }
            xo.c(lq3VarP, x02Var, j, j2, j4, j3, mv0Var, jc6Var, jc6Var2, (z72) objK6, mv0Var2, mv0VarE0, f2, z92Var2, 0);
            z92Var2 = z92Var2;
            z92Var2.p(true);
        } else {
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new wa0((byte) 19, i, this, ks5Var);
        }
    }
}
