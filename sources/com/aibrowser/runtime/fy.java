package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fy {
    public static final fy a = new fy();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(zz4 zz4Var, yi2 yi2Var, h11 h11Var) {
        ey eyVar;
        if (h11Var instanceof ey) {
            eyVar = (ey) h11Var;
            int i = eyVar.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                eyVar.n = i - Integer.MIN_VALUE;
            } else {
                eyVar = new ey(this, h11Var);
            }
        } else {
            eyVar = new ey(this, h11Var);
        }
        Object objB = eyVar.l;
        int i2 = eyVar.n;
        if (i2 == 0) {
            et2.M(objB);
            eyVar.k = yi2Var;
            eyVar.n = 1;
            objB = zz4Var.b(yi2Var, eyVar);
            Object obj = e31.k;
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yi2Var = eyVar.k;
            et2.M(objB);
        }
        cj2 cj2Var = (cj2) objB;
        if (cj2Var instanceof t16) {
            t16 t16Var = (t16) cj2Var;
            return new zx(cl8.a(t16Var.a, yi2Var.a), t16Var);
        }
        if (!(cj2Var instanceof qu1)) {
            bv1.p();
            return null;
        }
        qu1 qu1Var = (qu1) cj2Var;
        ni2 ni2Var = qu1Var.a;
        return new xx(ni2Var != null ? cl8.a(ni2Var, yi2Var.a) : null, qu1Var);
    }
}
