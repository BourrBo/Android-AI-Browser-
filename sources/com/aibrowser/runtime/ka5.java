package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ka5 {
    public static final la5 a = new la5(ds3.a, lr0.u);

    public static final la5 a(ow owVar, w30 w30Var, z92 z92Var, int i) {
        if (owVar.equals(ds3.a) && qp2.o(w30Var, lr0.u)) {
            z92Var.W(-1073830487);
            z92Var.p(false);
            return a;
        }
        z92Var.W(-1073779616);
        boolean z = true;
        boolean z2 = (((i & 14) ^ 6) > 4 && z92Var.f(owVar)) || (i & 6) == 4;
        if ((((i & 112) ^ 48) <= 32 || !z92Var.f(w30Var)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objK = z92Var.K();
        if (z3 || objK == dx0.a) {
            objK = new la5(owVar, w30Var);
            z92Var.g0(objK);
        }
        la5 la5Var = (la5) objK;
        z92Var.p(false);
        return la5Var;
    }
}
