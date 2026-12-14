package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class et0 {
    public static final gt0 a = new gt0(ds3.c, lr0.x);

    public static final gt0 a(qw qwVar, v30 v30Var, z92 z92Var, int i) {
        if (qwVar.equals(ds3.c) && v30Var.equals(lr0.x)) {
            z92Var.W(-1446604504);
            z92Var.p(false);
            return a;
        }
        z92Var.W(-1446550657);
        boolean z = true;
        boolean z2 = (((i & 14) ^ 6) > 4 && z92Var.f(qwVar)) || (i & 6) == 4;
        if ((((i & 112) ^ 48) <= 32 || !z92Var.f(v30Var)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objK = z92Var.K();
        if (z3 || objK == dx0.a) {
            objK = new gt0(qwVar, v30Var);
            z92Var.g0(objK);
        }
        gt0 gt0Var = (gt0) objK;
        z92Var.p(false);
        return gt0Var;
    }
}
