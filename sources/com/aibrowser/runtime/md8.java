package com.aibrowser.runtime;

import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class md8 {
    public static hj2 a;

    public static final hj2 a() {
        hj2 hj2Var = a;
        if (hj2Var != null) {
            return hj2Var;
        }
        gj2 gj2Var = new gj2("Outlined.ContentCopy", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = dq6.a;
        lw5 lw5Var = new lw5(ps0.b);
        zv zvVar = new zv((byte) 2);
        zvVar.i(16.0f, 1.0f);
        zvVar.g(4.0f, 1.0f);
        zvVar.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        zvVar.m(14.0f);
        zvVar.f(2.0f);
        zvVar.g(4.0f, 3.0f);
        zvVar.f(12.0f);
        zvVar.g(16.0f, 1.0f);
        zvVar.b();
        zvVar.i(19.0f, 5.0f);
        zvVar.g(8.0f, 5.0f);
        zvVar.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        zvVar.m(14.0f);
        zvVar.d(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        zvVar.f(11.0f);
        zvVar.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        zvVar.g(21.0f, 7.0f);
        zvVar.d(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        zvVar.b();
        zvVar.i(19.0f, 21.0f);
        zvVar.g(8.0f, 21.0f);
        zvVar.g(8.0f, 7.0f);
        zvVar.f(11.0f);
        zvVar.m(14.0f);
        zvVar.b();
        gj2.a(gj2Var, zvVar.a, lw5Var);
        hj2 hj2VarB = gj2Var.b();
        a = hj2VarB;
        return hj2VarB;
    }

    public static AbstractList b(List list, rs8 rs8Var) {
        return list instanceof RandomAccess ? new cc7(list, rs8Var) : new dc7(list, rs8Var);
    }
}
