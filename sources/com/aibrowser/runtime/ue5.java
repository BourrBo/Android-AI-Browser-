package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ue5 {
    public static final re5 a = new re5();
    public static final qe5 b = new qe5();
    public static final se5 c = new se5();

    public static lq3 a(lq3 lq3Var, bf5 bf5Var, c74 c74Var, boolean z, boolean z2, gt3 gt3Var) {
        return lq3Var.y0(new pe5(bf5Var, c74Var, z, z2, gt3Var));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(hf5 hf5Var, long j, h11 h11Var) {
        te5 te5Var;
        j15 j15Var;
        hf5 hf5Var2;
        if (h11Var instanceof te5) {
            te5Var = (te5) h11Var;
            int i = te5Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                te5Var.n = i - Integer.MIN_VALUE;
            } else {
                te5Var = new te5(h11Var);
            }
        } else {
            te5Var = new te5(h11Var);
        }
        Object obj = te5Var.m;
        int i2 = te5Var.n;
        if (i2 == 0) {
            et2.M(obj);
            j15Var = new j15();
            cf cfVar = new cf(hf5Var, j, j15Var, (g11) null);
            te5Var.k = hf5Var;
            te5Var.l = j15Var;
            te5Var.n = 1;
            Object objG = hf5Var.g(qu3.k, cfVar, te5Var);
            e31 e31Var = e31.k;
            if (objG == e31Var) {
                return e31Var;
            }
            hf5Var2 = hf5Var;
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j15 j15Var2 = te5Var.l;
            hf5 hf5Var3 = te5Var.k;
            et2.M(obj);
            j15Var = j15Var2;
            hf5Var2 = hf5Var3;
        }
        return new c34(hf5Var2.i(j15Var.k));
    }
}
