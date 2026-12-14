package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vb3 {
    public static final mg3 a;

    static {
        lg3 lg3Var = new lg3(false);
        a = new mg3(kg3.b, lg3Var, lg3Var);
    }

    public static final tb3 a(e12 e12Var, z92 z92Var) {
        boolean zF = z92Var.f(e12Var);
        Object objK = z92Var.K();
        Object obj = dx0.a;
        if (zF || objK == obj) {
            objK = new tb3(e12Var);
            z92Var.g0(objK);
        }
        tb3 tb3Var = (tb3) objK;
        Object obj2 = iq1.k;
        boolean zH = z92Var.h(obj2) | z92Var.h(tb3Var);
        Object objK2 = z92Var.K();
        g11 g11Var = null;
        if (zH || objK2 == obj) {
            objK2 = new ub3(tb3Var, g11Var, (byte) 0);
            z92Var.g0(objK2);
        }
        rl3.i((o82) objK2, z92Var, tb3Var);
        boolean zH2 = z92Var.h(obj2) | z92Var.h(tb3Var);
        Object objK3 = z92Var.K();
        if (zH2 || objK3 == obj) {
            objK3 = new ub3(tb3Var, g11Var, (byte) 1);
            z92Var.g0(objK3);
        }
        rl3.i((o82) objK3, z92Var, tb3Var);
        return tb3Var;
    }
}
