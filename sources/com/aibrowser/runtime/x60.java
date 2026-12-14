package com.aibrowser.runtime;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x60 {
    public static final u30 a = new u30(-1.0f);
    public static final u30 b = new u30(1.0f);
    public static final t30 c = new t30(-1.0f);
    public static final t30 d = new t30(1.0f);
    public static hj2 e;

    public static Object a(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(x60.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    public static final hj2 b() {
        hj2 hj2Var = e;
        if (hj2Var != null) {
            return hj2Var;
        }
        gj2 gj2Var = new gj2("AutoMirrored.Outlined.OpenInNew", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = dq6.a;
        lw5 lw5Var = new lw5(ps0.b);
        zv zvVar = new zv((byte) 2);
        zvVar.i(19.0f, 19.0f);
        zvVar.e(5.0f);
        zvVar.l(5.0f);
        zvVar.f(7.0f);
        zvVar.l(3.0f);
        zvVar.e(5.0f);
        zvVar.d(-1.11f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        zvVar.m(14.0f);
        zvVar.d(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        zvVar.f(14.0f);
        zvVar.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        zvVar.m(-7.0f);
        zvVar.f(-2.0f);
        zvVar.m(7.0f);
        zvVar.b();
        zvVar.i(14.0f, 3.0f);
        zvVar.m(2.0f);
        zvVar.f(3.59f);
        zvVar.h(-9.83f, 9.83f);
        zvVar.h(1.41f, 1.41f);
        zvVar.g(19.0f, 6.41f);
        zvVar.l(10.0f);
        zvVar.f(2.0f);
        zvVar.l(3.0f);
        zvVar.f(-7.0f);
        zvVar.b();
        gj2.a(gj2Var, zvVar.a, lw5Var);
        hj2 hj2VarB = gj2Var.b();
        e = hj2VarB;
        return hj2VarB;
    }
}
