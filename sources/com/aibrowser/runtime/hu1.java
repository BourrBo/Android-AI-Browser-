package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hu1 implements ax1 {
    @Override // com.aibrowser.runtime.ax1
    public final int a() {
        return 2;
    }

    @Override // com.aibrowser.runtime.ax1
    public final int b(ak0 ak0Var, ak0 ak0Var2, uq3 uq3Var) {
        ak0Var.getClass();
        ak0Var2.getClass();
        if (ak0Var2 instanceof es2) {
            es2 es2Var = (es2) ak0Var2;
            if (es2Var.getTypeParameters().isEmpty()) {
                x74 x74VarI = y74.i(ak0Var, ak0Var2);
                if ((x74VarI != null ? x74VarI.b() : 0) == 0) {
                    List listK = es2Var.K();
                    listK.getClass();
                    eg6 eg6Var = new eg6(new os0(listK, (byte) 0), lf1.p);
                    s43 s43Var = es2Var.q;
                    s43Var.getClass();
                    i02 i02VarJ = hn5.J(ix.r0(new fn5[]{eg6Var, new lx(s43Var, (byte) 3)}));
                    e73 e73Var = es2Var.s;
                    h02 h02Var = new h02(hn5.J(ix.r0(new fn5[]{i02VarJ, new os0(qp2.X(e73Var != null ? e73Var.getType() : null), (byte) 0)})));
                    while (h02Var.hasNext()) {
                        s43 s43Var2 = (s43) h02Var.next();
                        if (s43Var2.m0().isEmpty() || (s43Var2.r0() instanceof yy4)) {
                        }
                    }
                    ak0 ak0VarBuild = (ak0) ak0Var.g(new gk6(new xy4()));
                    if (ak0VarBuild != null) {
                        if (ak0VarBuild instanceof ur5) {
                            ur5 ur5Var = (ur5) ak0VarBuild;
                            if (!ur5Var.getTypeParameters().isEmpty()) {
                                ak0VarBuild = ur5Var.i0().G().build();
                                ak0VarBuild.getClass();
                            }
                        }
                        int iB = y74.c.n(ak0VarBuild, ak0Var2, false).b();
                        if (iB == 0) {
                            throw null;
                        }
                        if (gu1.a[ps4.x(iB)] == 1) {
                            return 1;
                        }
                    }
                }
            }
        }
        return 3;
    }
}
