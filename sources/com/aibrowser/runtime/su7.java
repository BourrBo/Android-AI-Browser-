package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class su7 {
    public static final au6 a = new au6((byte) 2);
    public static final au6 b = new au6((byte) 3);
    public static hj2 c;

    public static final hj2 a() {
        hj2 hj2Var = c;
        if (hj2Var != null) {
            return hj2Var;
        }
        gj2 gj2Var = new gj2("Outlined.Share", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = dq6.a;
        lw5 lw5Var = new lw5(ps0.b);
        zv zvVar = new zv((byte) 2);
        zvVar.i(18.0f, 16.08f);
        zvVar.d(-0.76f, 0.0f, -1.44f, 0.3f, -1.96f, 0.77f);
        zvVar.g(8.91f, 12.7f);
        zvVar.d(0.05f, -0.23f, 0.09f, -0.46f, 0.09f, -0.7f);
        zvVar.k(-0.04f, -0.47f, -0.09f, -0.7f);
        zvVar.h(7.05f, -4.11f);
        zvVar.d(0.54f, 0.5f, 1.25f, 0.81f, 2.04f, 0.81f);
        zvVar.d(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
        zvVar.k(-1.34f, -3.0f, -3.0f, -3.0f);
        zvVar.k(-3.0f, 1.34f, -3.0f, 3.0f);
        zvVar.d(0.0f, 0.24f, 0.04f, 0.47f, 0.09f, 0.7f);
        zvVar.g(8.04f, 9.81f);
        zvVar.c(7.5f, 9.31f, 6.79f, 9.0f, 6.0f, 9.0f);
        zvVar.d(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        zvVar.k(1.34f, 3.0f, 3.0f, 3.0f);
        zvVar.d(0.79f, 0.0f, 1.5f, -0.31f, 2.04f, -0.81f);
        zvVar.h(7.12f, 4.16f);
        zvVar.d(-0.05f, 0.21f, -0.08f, 0.43f, -0.08f, 0.65f);
        zvVar.d(0.0f, 1.61f, 1.31f, 2.92f, 2.92f, 2.92f);
        zvVar.k(2.92f, -1.31f, 2.92f, -2.92f);
        zvVar.d(0.0f, -1.61f, -1.31f, -2.92f, -2.92f, -2.92f);
        zvVar.b();
        zvVar.i(18.0f, 4.0f);
        zvVar.d(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        zvVar.k(-0.45f, 1.0f, -1.0f, 1.0f);
        zvVar.k(-1.0f, -0.45f, -1.0f, -1.0f);
        zvVar.k(0.45f, -1.0f, 1.0f, -1.0f);
        zvVar.b();
        zvVar.i(6.0f, 13.0f);
        zvVar.d(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        zvVar.k(0.45f, -1.0f, 1.0f, -1.0f);
        zvVar.k(1.0f, 0.45f, 1.0f, 1.0f);
        zvVar.k(-0.45f, 1.0f, -1.0f, 1.0f);
        zvVar.b();
        zvVar.i(18.0f, 20.02f);
        zvVar.d(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        zvVar.k(0.45f, -1.0f, 1.0f, -1.0f);
        zvVar.k(1.0f, 0.45f, 1.0f, 1.0f);
        zvVar.k(-0.45f, 1.0f, -1.0f, 1.0f);
        zvVar.b();
        gj2.a(gj2Var, zvVar.a, lw5Var);
        hj2 hj2VarB = gj2Var.b();
        c = hj2VarB;
        return hj2VarB;
    }

    public static final lq3 b(lq3 lq3Var) {
        return lq3Var.y0(new t36(b));
    }

    public static final lq3 c(lq3 lq3Var) {
        return lq3Var.y0(new t36(a));
    }
}
