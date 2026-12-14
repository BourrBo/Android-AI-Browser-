package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class dg8 {
    public static hj2 a;

    public static final hj2 a() {
        hj2 hj2Var = a;
        if (hj2Var != null) {
            return hj2Var;
        }
        gj2 gj2Var = new gj2("Outlined.DownloadForOffline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = dq6.a;
        lw5 lw5Var = new lw5(ps0.b);
        zv zvVar = new zv((byte) 2);
        zvVar.i(12.0f, 2.0f);
        zvVar.c(6.49f, 2.0f, 2.0f, 6.49f, 2.0f, 12.0f);
        zvVar.k(4.49f, 10.0f, 10.0f, 10.0f);
        zvVar.k(10.0f, -4.49f, 10.0f, -10.0f);
        zvVar.j(17.51f, 2.0f, 12.0f, 2.0f);
        zvVar.b();
        zvVar.i(12.0f, 20.0f);
        zvVar.d(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        zvVar.k(3.59f, -8.0f, 8.0f, -8.0f);
        zvVar.k(8.0f, 3.59f, 8.0f, 8.0f);
        zvVar.j(16.41f, 20.0f, 12.0f, 20.0f);
        zvVar.b();
        zvVar.i(14.59f, 8.59f);
        zvVar.g(16.0f, 10.0f);
        zvVar.h(-4.0f, 4.0f);
        zvVar.h(-4.0f, -4.0f);
        zvVar.h(1.41f, -1.41f);
        zvVar.g(11.0f, 10.17f);
        zvVar.l(6.0f);
        zvVar.f(2.0f);
        zvVar.m(4.17f);
        zvVar.g(14.59f, 8.59f);
        zvVar.b();
        zvVar.i(17.0f, 17.0f);
        zvVar.e(7.0f);
        zvVar.m(-2.0f);
        zvVar.f(10.0f);
        zvVar.l(17.0f);
        zvVar.b();
        gj2.a(gj2Var, zvVar.a, lw5Var);
        hj2 hj2VarB = gj2Var.b();
        a = hj2VarB;
        return hj2VarB;
    }
}
