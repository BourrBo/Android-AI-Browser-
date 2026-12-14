package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fg8 {
    public static hj2 a;

    public static final hj2 a() {
        hj2 hj2Var = a;
        if (hj2Var != null) {
            return hj2Var;
        }
        gj2 gj2Var = new gj2("Outlined.Download", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = dq6.a;
        lw5 lw5Var = new lw5(ps0.b);
        zv zvVar = new zv((byte) 2);
        zvVar.i(19.0f, 9.0f);
        zvVar.f(-4.0f);
        zvVar.g(15.0f, 3.0f);
        zvVar.g(9.0f, 3.0f);
        zvVar.m(6.0f);
        zvVar.g(5.0f, 9.0f);
        zvVar.h(7.0f, 7.0f);
        zvVar.h(7.0f, -7.0f);
        zvVar.b();
        zvVar.i(11.0f, 11.0f);
        zvVar.g(11.0f, 5.0f);
        zvVar.f(2.0f);
        zvVar.m(6.0f);
        zvVar.f(1.17f);
        zvVar.g(12.0f, 13.17f);
        zvVar.g(9.83f, 11.0f);
        zvVar.g(11.0f, 11.0f);
        zvVar.b();
        zvVar.i(5.0f, 18.0f);
        zvVar.f(14.0f);
        zvVar.m(2.0f);
        zvVar.g(5.0f, 20.0f);
        zvVar.b();
        gj2.a(gj2Var, zvVar.a, lw5Var);
        hj2 hj2VarB = gj2Var.b();
        a = hj2VarB;
        return hj2VarB;
    }
}
