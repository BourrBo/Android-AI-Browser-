package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class mp8 {
    public static final qz5 a(boolean z, z72 z72Var, z92 z92Var, int i) {
        a80 a80Var = (a80) z92Var.j(c80.a);
        p53 p53Var = (p53) z92Var.j(ay0.n);
        boolean zD = ((((i & 896) ^ 384) > 256 && z92Var.f(z72Var)) || (i & 384) == 256) | ((((i & 14) ^ 6) > 4 && z92Var.g(false)) || (i & 6) == 4) | z92Var.d(p53Var.ordinal()) | z92Var.f(a80Var) | ((((i & 112) ^ 48) > 32 && z92Var.g(z)) || (i & 48) == 32);
        Object objK = z92Var.K();
        if (zD || objK == dx0.a) {
            objK = new qz5(z72Var, p53Var, z, a80Var);
            z92Var.g0(objK);
        }
        return (qz5) objK;
    }
}
