package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class uq5 {
    public static final fi6 a = b91.T(300, 2, ho1.a);

    public static final void a(mv0 mv0Var, z92 z92Var, int i) {
        z92Var.X(1033612924);
        if (z92Var.N(i & 1, (i & 19) != 18)) {
            String strS = ip2.s(R.string.m3c_bottom_sheet_drag_handle_description, z92Var);
            dg2 dg2Var = new dg2(lr0.y);
            am3 am3VarC = g70.c(lr0.l, false);
            int iB = y75.B(z92Var);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, dg2Var);
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, am3VarC);
            qu2.M(wz7.o, z92Var, zl4VarL);
            tv0 tv0Var = wz7.q;
            if (z92Var.S || !qp2.o(z92Var.K(), Integer.valueOf(iB))) {
                ps4.s(iB, z92Var, iB, tv0Var);
            }
            qu2.M(wz7.n, z92Var, lq3VarD0);
            float f = ze6.a;
            ue4 ue4Var = cf6.a;
            int iB0 = ((wc1) z92Var.j(ay0.h)).B0(4.0f);
            boolean zD = z92Var.d(iB0);
            Object objK = z92Var.K();
            Object obj = dx0.a;
            if (zD || objK == obj) {
                objK = new df6(iB0);
                z92Var.g0(objK);
            }
            df6 df6Var = (df6) objK;
            mv0 mv0VarE0 = ds3.e0(2059851063, new o8(strS, (byte) 5), z92Var);
            wu3 wu3Var = d30.a;
            boolean zG = z92Var.g(false) | z92Var.f(wu3Var);
            Object objK2 = z92Var.K();
            if (zG || objK2 == obj) {
                objK2 = new ff6(wu3Var);
                z92Var.g0(objK2);
            }
            cf6.b(df6Var, mv0VarE0, (ff6) objK2, null, false, mv0Var, z92Var, 100663344);
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new ta(mv0Var, i, (byte) 4);
        }
    }
}
