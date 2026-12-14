package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ss5 {
    static {
        b91.R(0.0f, 0.0f, null, 7);
    }

    public static final uy5 a(long j, qx5 qx5Var, z92 z92Var) {
        boolean zF = z92Var.f(ps0.e(j));
        Object objK = z92Var.K();
        if (zF || objK == dx0.a) {
            ji6 ji6Var = new ji6(fl.p, new yl(ps0.e(j), (byte) 2));
            z92Var.g0(ji6Var);
            objK = ji6Var;
        }
        return el.a(new ps0(j), (ji6) objK, qx5Var, null, "ColorAnimation", z92Var, 0, 8);
    }
}
