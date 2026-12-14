package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ar8 {
    public static hj2 a;

    public static final hj2 a() {
        hj2 hj2Var = a;
        if (hj2Var != null) {
            return hj2Var;
        }
        gj2 gj2Var = new gj2("Outlined.Mic", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = dq6.a;
        long j = ps0.b;
        lw5 lw5Var = new lw5(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new xj4(12.0f, 14.0f));
        arrayList.add(new ck4(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f));
        arrayList.add(new kk4(5.0f));
        arrayList.add(new ck4(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f));
        arrayList.add(new zj4(9.0f, 3.34f, 9.0f, 5.0f));
        arrayList.add(new jk4(6.0f));
        arrayList.add(new uj4(9.0f, 12.66f, 10.34f, 14.0f, 12.0f, 14.0f));
        arrayList.add(tj4.c);
        gj2.a(gj2Var, arrayList, lw5Var);
        lw5 lw5Var2 = new lw5(j);
        zv zvVar = new zv((byte) 2);
        zvVar.i(17.0f, 11.0f);
        zvVar.d(0.0f, 2.76f, -2.24f, 5.0f, -5.0f, 5.0f);
        zvVar.k(-5.0f, -2.24f, -5.0f, -5.0f);
        zvVar.e(5.0f);
        zvVar.d(0.0f, 3.53f, 2.61f, 6.43f, 6.0f, 6.92f);
        zvVar.l(21.0f);
        zvVar.f(2.0f);
        zvVar.m(-3.08f);
        zvVar.d(3.39f, -0.49f, 6.0f, -3.39f, 6.0f, -6.92f);
        zvVar.e(17.0f);
        zvVar.b();
        gj2.a(gj2Var, zvVar.a, lw5Var2);
        hj2 hj2VarB = gj2Var.b();
        a = hj2VarB;
        return hj2VarB;
    }
}
