package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gn7 {
    public static final fr2 a = new fr2(new pm8((byte) 25), (byte) 2);
    public static hj2 b;

    public static final hj2 a() {
        hj2 hj2Var = b;
        if (hj2Var != null) {
            return hj2Var;
        }
        gj2 gj2Var = new gj2("Outlined.Refresh", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = dq6.a;
        lw5 lw5Var = new lw5(ps0.b);
        zv zvVar = new zv((byte) 2);
        zvVar.i(17.65f, 6.35f);
        zvVar.c(16.2f, 4.9f, 14.21f, 4.0f, 12.0f, 4.0f);
        zvVar.d(-4.42f, 0.0f, -7.99f, 3.58f, -7.99f, 8.0f);
        zvVar.k(3.57f, 8.0f, 7.99f, 8.0f);
        zvVar.d(3.73f, 0.0f, 6.84f, -2.55f, 7.73f, -6.0f);
        zvVar.f(-2.08f);
        zvVar.d(-0.82f, 2.33f, -3.04f, 4.0f, -5.65f, 4.0f);
        zvVar.d(-3.31f, 0.0f, -6.0f, -2.69f, -6.0f, -6.0f);
        zvVar.k(2.69f, -6.0f, 6.0f, -6.0f);
        zvVar.d(1.66f, 0.0f, 3.14f, 0.69f, 4.22f, 1.78f);
        zvVar.g(13.0f, 11.0f);
        zvVar.f(7.0f);
        zvVar.l(4.0f);
        zvVar.h(-2.35f, 2.35f);
        zvVar.b();
        gj2.a(gj2Var, zvVar.a, lw5Var);
        hj2 hj2VarB = gj2Var.b();
        b = hj2VarB;
        return hj2VarB;
    }
}
