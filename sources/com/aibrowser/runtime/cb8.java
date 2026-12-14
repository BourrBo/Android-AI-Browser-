package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class cb8 {
    public static final kz4 a(e12 e12Var, nr0 nr0Var) {
        e12 e12VarE = yu7.e(new m12(e12Var, new nj0((byte) 0, null, nr0Var), null, (byte) 1));
        yb ybVar = new yb(3, null);
        e12VarE.getClass();
        zg zgVarC = qp2.C(new v12(new x12(new nj(2, null, (byte) 1), new sj3(new d45(new m12(e12VarE, ybVar, null, (byte) 0), (byte) 26), (byte) 8)), new oj0(3, null, (byte) 0), (byte) 0));
        lq5 lq5VarF = y75.f(1, zgVarC.b, (kd0) zgVarC.d);
        u21 u21Var = (u21) zgVarC.e;
        e12 e12Var2 = (e12) zgVarC.c;
        nv5 nv5Var = y75.M;
        hq3 hq3Var = qq5.a;
        es3 es3Var = qq5.b;
        return new kz4(lq5VarF, qp2.T(nr0Var, u21Var, es3Var != hq3Var ? g31.n : g31.k, new p22(es3Var, e12Var2, lq5VarF, nv5Var, null)));
    }

    public static cr6 b(ex4 ex4Var) {
        ex4Var.getClass();
        if (ex4Var.l.size() == 0) {
            return cr6.b;
        }
        List list = ex4Var.l;
        list.getClass();
        return new cr6(list);
    }
}
