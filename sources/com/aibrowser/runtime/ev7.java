package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ev7 {
    public static final tx1 a;
    public static final tx1[] b;
    public static hj2 c;

    static {
        tx1 tx1Var = new tx1("moduleinstall", 7L);
        a = tx1Var;
        b = new tx1[]{tx1Var};
    }

    public static final hj2 a() {
        hj2 hj2Var = c;
        if (hj2Var != null) {
            return hj2Var;
        }
        gj2 gj2Var = new gj2("Outlined.SmartToy", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = dq6.a;
        lw5 lw5Var = new lw5(ps0.b);
        zv zvVar = new zv((byte) 2);
        zvVar.i(20.0f, 9.0f);
        zvVar.l(7.0f);
        zvVar.d(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        zvVar.f(-3.0f);
        zvVar.d(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        zvVar.j(9.0f, 3.34f, 9.0f, 5.0f);
        zvVar.e(6.0f);
        zvVar.c(4.9f, 5.0f, 4.0f, 5.9f, 4.0f, 7.0f);
        zvVar.m(2.0f);
        zvVar.d(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        zvVar.k(1.34f, 3.0f, 3.0f, 3.0f);
        zvVar.m(4.0f);
        zvVar.d(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        zvVar.f(12.0f);
        zvVar.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        zvVar.m(-4.0f);
        zvVar.d(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
        zvVar.j(21.66f, 9.0f, 20.0f, 9.0f);
        zvVar.b();
        zvVar.i(18.0f, 19.0f);
        zvVar.g(6.0f, 19.0f);
        zvVar.l(7.0f);
        zvVar.f(12.0f);
        zvVar.l(19.0f);
        zvVar.b();
        zvVar.i(9.0f, 13.0f);
        zvVar.d(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        zvVar.j(8.17f, 10.0f, 9.0f, 10.0f);
        zvVar.k(1.5f, 0.67f, 1.5f, 1.5f);
        zvVar.j(9.83f, 13.0f, 9.0f, 13.0f);
        zvVar.b();
        zvVar.i(16.5f, 11.5f);
        zvVar.d(0.0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f);
        zvVar.k(-1.5f, -0.67f, -1.5f, -1.5f);
        zvVar.j(14.17f, 10.0f, 15.0f, 10.0f);
        zvVar.j(16.5f, 10.67f, 16.5f, 11.5f);
        zvVar.b();
        zvVar.i(8.0f, 15.0f);
        zvVar.f(8.0f);
        zvVar.m(2.0f);
        zvVar.e(8.0f);
        zvVar.l(15.0f);
        zvVar.b();
        gj2.a(gj2Var, zvVar.a, lw5Var);
        hj2 hj2VarB = gj2Var.b();
        c = hj2VarB;
        return hj2VarB;
    }
}
