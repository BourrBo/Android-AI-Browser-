package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u48 {
    public static final float a = 32.0f;

    public static float a() {
        return a;
    }

    public static y2 b() {
        y2 y2Var = y2.c;
        if (y2Var != null) {
            return y2Var;
        }
        y2 y2Var2 = new y2((byte) 0);
        y2.c = y2Var2;
        return y2Var2;
    }

    public static bq5 c(z92 z92Var) {
        return hq5.a(au7.a, z92Var);
    }

    public static n60 d(z92 z92Var) {
        long jE = ws0.e(au7.g, z92Var);
        ps0.b(au7.f, ws0.e(au7.e, z92Var));
        return t60.d(au7.h, jE);
    }

    public static ap0 e(z92 z92Var) {
        us0 us0Var = (us0) z92Var.j(ws0.a);
        ue4 ue4Var = lp0.a;
        ap0 ap0Var = us0Var.c0;
        if (ap0Var != null) {
            return ap0Var;
        }
        long j = ps0.f;
        long jD = ws0.d(us0Var, au7.i);
        long jD2 = ws0.d(us0Var, au7.m);
        long j2 = ps0.g;
        ap0 ap0Var2 = new ap0(j, jD, jD2, j2, j, ps0.b(au7.c, ws0.d(us0Var, au7.b)), ps0.b(au7.l, ws0.d(us0Var, au7.k)), j2);
        us0Var.c0 = ap0Var2;
        return ap0Var2;
    }

    public static bp0 f() {
        return new bp0(au7.d);
    }
}
