package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z38 {
    public static hj2 a;

    public static final hj2 a() {
        hj2 hj2Var = a;
        if (hj2Var != null) {
            return hj2Var;
        }
        gj2 gj2Var = new gj2("Outlined.Stop", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = dq6.a;
        lw5 lw5Var = new lw5(ps0.b);
        zv zvVar = new zv((byte) 2);
        zvVar.i(16.0f, 8.0f);
        zvVar.m(8.0f);
        zvVar.e(8.0f);
        zvVar.l(8.0f);
        zvVar.f(8.0f);
        fk4 fk4Var = new fk4(2.0f, -2.0f);
        ArrayList arrayList = zvVar.a;
        arrayList.add(fk4Var);
        zvVar.e(6.0f);
        zvVar.m(12.0f);
        zvVar.f(12.0f);
        zvVar.l(6.0f);
        zvVar.b();
        gj2.a(gj2Var, arrayList, lw5Var);
        hj2 hj2VarB = gj2Var.b();
        a = hj2VarB;
        return hj2VarB;
    }

    public static boolean b(hk6 hk6Var, d75 d75Var, d75 d75Var2) {
        if (hk6Var.d(d75Var) == hk6Var.d(d75Var2) && hk6Var.d0(d75Var) == hk6Var.d0(d75Var2) && hk6Var.P(d75Var) == hk6Var.P(d75Var2) && hk6Var.S(hk6Var.u(d75Var), hk6Var.u(d75Var2))) {
            if (hk6Var.n0(d75Var, d75Var2)) {
                return true;
            }
            int iD = hk6Var.d(d75Var);
            for (int i = 0; i < iD; i++) {
                ti6 ti6VarO0 = hk6Var.o0(d75Var, i);
                ti6 ti6VarO1 = hk6Var.o0(d75Var2, i);
                if (hk6Var.v(ti6VarO0) == hk6Var.v(ti6VarO1)) {
                    if (!hk6Var.v(ti6VarO0)) {
                        if (hk6Var.w0(ti6VarO0) == hk6Var.w0(ti6VarO1)) {
                            w43 w43VarP0 = hk6Var.p0(ti6VarO0);
                            w43VarP0.getClass();
                            w43 w43VarP1 = hk6Var.p0(ti6VarO1);
                            w43VarP1.getClass();
                            if (!c(hk6Var, w43VarP0, w43VarP1)) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean c(hk6 hk6Var, w43 w43Var, w43 w43Var2) {
        if (w43Var == w43Var2) {
            return true;
        }
        d75 d75VarU0 = hk6Var.u0(w43Var);
        d75 d75VarU1 = hk6Var.u0(w43Var2);
        if (d75VarU0 != null && d75VarU1 != null) {
            return b(hk6Var, d75VarU0, d75VarU1);
        }
        n02 n02VarD0 = hk6Var.D0(w43Var);
        n02 n02VarD1 = hk6Var.D0(w43Var2);
        return n02VarD0 != null && n02VarD1 != null && b(hk6Var, hk6Var.h(n02VarD0), hk6Var.h(n02VarD1)) && b(hk6Var, hk6Var.i(n02VarD0), hk6Var.i(n02VarD1));
    }
}
