package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vs7 {
    public static final vs0 a = vs0.w;

    public static final void a(nm5 nm5Var, int i, xd5 xd5Var) {
        nu3 nu3Var = new nu3(0, new nm5[16]);
        List listI = nm5Var.i(false, false);
        while (true) {
            nu3Var.d(nu3Var.m, listI);
            while (true) {
                int i2 = nu3Var.m;
                if (i2 == 0) {
                    return;
                }
                nm5 nm5Var2 = (nm5) nu3Var.k(i2 - 1);
                boolean zF = b91.F(nm5Var2);
                hm5 hm5Var = nm5Var2.d;
                du3 du3Var = hm5Var.k;
                if (!zF && !du3Var.c(rm5.j)) {
                    qz3 qz3VarD = nm5Var2.d();
                    if (qz3VarD == null) {
                        rl2.c("Expected semantics node to have a coordinator.");
                        bv1.t();
                        return;
                    }
                    zn2 zn2VarA = ao2.A(fo2.h(qz3VarD, true));
                    if (zn2VarA.a < zn2VarA.c && zn2VarA.b < zn2VarA.d) {
                        Object objG = hm5Var.k.g(gm5.e);
                        if (objG == null) {
                            objG = null;
                        }
                        o82 o82Var = (o82) objG;
                        Object objG2 = du3Var.g(rm5.w);
                        vd5 vd5Var = (vd5) (objG2 != null ? objG2 : null);
                        if (o82Var == null || vd5Var == null || ((Number) vd5Var.b.a()).floatValue() <= 0.0f) {
                            listI = nm5Var2.i(false, false);
                        } else {
                            int i3 = 1 + i;
                            xd5Var.A(new yd5(nm5Var2, i3, zn2VarA, qz3VarD));
                            a(nm5Var2, i3, xd5Var);
                        }
                    }
                }
            }
        }
    }
}
