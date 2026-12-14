package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class kt7 {
    public static final vs0 a = vs0.D;
    public static final dq5 b = dq5.l;
    public static final vs0 c = vs0.s;
    public static final float d = 4.0f;
    public static final float e = 32.0f;
    public static final float f = 1.0f;
    public static hj2 g;

    public static final hj2 a() {
        hj2 hj2Var = g;
        if (hj2Var != null) {
            return hj2Var;
        }
        gj2 gj2Var = new gj2("Outlined.Security", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = dq6.a;
        lw5 lw5Var = new lw5(ps0.b);
        zv zvVar = new zv((byte) 2);
        zvVar.i(12.0f, 1.0f);
        zvVar.g(3.0f, 5.0f);
        zvVar.m(6.0f);
        zvVar.d(0.0f, 5.55f, 3.84f, 10.74f, 9.0f, 12.0f);
        zvVar.d(5.16f, -1.26f, 9.0f, -6.45f, 9.0f, -12.0f);
        zvVar.g(21.0f, 5.0f);
        zvVar.h(-9.0f, -4.0f);
        zvVar.b();
        zvVar.i(12.0f, 11.99f);
        zvVar.f(7.0f);
        zvVar.d(-0.53f, 4.12f, -3.28f, 7.79f, -7.0f, 8.94f);
        zvVar.g(12.0f, 12.0f);
        zvVar.g(5.0f, 12.0f);
        zvVar.g(5.0f, 6.3f);
        zvVar.h(7.0f, -3.11f);
        zvVar.m(8.8f);
        zvVar.b();
        gj2.a(gj2Var, zvVar.a, lw5Var);
        hj2 hj2VarB = gj2Var.b();
        g = hj2VarB;
        return hj2VarB;
    }
}
