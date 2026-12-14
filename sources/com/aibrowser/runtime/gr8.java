package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gr8 {
    public static hj2 a;

    public static final hj2 a() {
        hj2 hj2Var = a;
        if (hj2Var != null) {
            return hj2Var;
        }
        gj2 gj2Var = new gj2("Outlined.MoreVert", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = dq6.a;
        lw5 lw5Var = new lw5(ps0.b);
        zv zvVar = new zv((byte) 2);
        zvVar.i(12.0f, 8.0f);
        zvVar.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        zvVar.k(-0.9f, -2.0f, -2.0f, -2.0f);
        zvVar.k(-2.0f, 0.9f, -2.0f, 2.0f);
        zvVar.k(0.9f, 2.0f, 2.0f, 2.0f);
        zvVar.b();
        zvVar.i(12.0f, 10.0f);
        zvVar.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        zvVar.k(0.9f, 2.0f, 2.0f, 2.0f);
        zvVar.k(2.0f, -0.9f, 2.0f, -2.0f);
        zvVar.k(-0.9f, -2.0f, -2.0f, -2.0f);
        zvVar.b();
        zvVar.i(12.0f, 16.0f);
        zvVar.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        zvVar.k(0.9f, 2.0f, 2.0f, 2.0f);
        zvVar.k(2.0f, -0.9f, 2.0f, -2.0f);
        zvVar.k(-0.9f, -2.0f, -2.0f, -2.0f);
        zvVar.b();
        gj2.a(gj2Var, zvVar.a, lw5Var);
        hj2 hj2VarB = gj2Var.b();
        a = hj2VarB;
        return hj2VarB;
    }
}
