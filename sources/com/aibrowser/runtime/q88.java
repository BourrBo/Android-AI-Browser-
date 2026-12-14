package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q88 {
    public static hj2 a;

    public static final Object a(rp4 rp4Var, String str, h11 h11Var) {
        Object objB = rp4Var.b(str, new xn5((byte) 28), h11Var);
        return objB == e31.k ? objB : nm6.a;
    }

    public static final hj2 b() {
        hj2 hj2Var = a;
        if (hj2Var != null) {
            return hj2Var;
        }
        gj2 gj2Var = new gj2("AutoMirrored.Outlined.ArrowForward", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = dq6.a;
        lw5 lw5Var = new lw5(ps0.b);
        zv zvVar = new zv((byte) 2);
        zvVar.i(12.0f, 4.0f);
        zvVar.h(-1.41f, 1.41f);
        zvVar.g(16.17f, 11.0f);
        zvVar.e(4.0f);
        zvVar.m(2.0f);
        zvVar.f(12.17f);
        zvVar.h(-5.58f, 5.59f);
        zvVar.g(12.0f, 20.0f);
        zvVar.h(8.0f, -8.0f);
        zvVar.h(-8.0f, -8.0f);
        zvVar.b();
        gj2.a(gj2Var, zvVar.a, lw5Var);
        hj2 hj2VarB = gj2Var.b();
        a = hj2VarB;
        return hj2VarB;
    }
}
