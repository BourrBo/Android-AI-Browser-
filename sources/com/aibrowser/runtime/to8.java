package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class to8 {
    public static final Object a(tj0 tj0Var, g11 g11Var) {
        jl0 jl0Var = new jl0(1, vp2.n(g11Var));
        jl0Var.t();
        jl0Var.v(new g33(tj0Var, (byte) 0));
        tj0Var.j(new h33(jl0Var, (byte) 0));
        return jl0Var.p();
    }

    public static final Object b(tj0 tj0Var, g11 g11Var) {
        jl0 jl0Var = new jl0(1, vp2.n(g11Var));
        jl0Var.t();
        jl0Var.v(new g33(tj0Var, (byte) 1));
        tj0Var.j(new al0(jl0Var));
        return jl0Var.p();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void c(Throwable th, g11 g11Var) {
        i33 i33Var;
        if (g11Var instanceof i33) {
            i33Var = (i33) g11Var;
            int i = i33Var.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                i33Var.l = i - Integer.MIN_VALUE;
            } else {
                i33Var = new i33(g11Var);
            }
        } else {
            i33Var = new i33(g11Var);
        }
        Object obj = i33Var.k;
        int i2 = i33Var.l;
        if (i2 == 0) {
            et2.M(obj);
            i33Var.l = 1;
            ui1.a.c0(i33Var.getContext(), new j4((byte) 6, i33Var, th, false));
        } else if (i2 != 1) {
            lw.r("call to 'resume' before 'invoke' with coroutine");
        } else {
            et2.M(obj);
            bv1.t();
        }
    }
}
