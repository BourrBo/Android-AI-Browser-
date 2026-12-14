package com.aibrowser.runtime;

import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q38 {
    public static final float a = 0.38f;

    public static boolean a(xi6 xi6Var, d75 d75Var, g98 g98Var) {
        wi6 wi6Var = wi6.c;
        xi6Var.getClass();
        d75Var.getClass();
        hk6 hk6Var = xi6Var.c;
        if ((hk6Var.a0(d75Var) && !hk6Var.d0(d75Var)) || hk6Var.P(d75Var)) {
            return true;
        }
        xi6Var.b();
        ArrayDeque arrayDeque = xi6Var.g;
        arrayDeque.getClass();
        ru5 ru5Var = xi6Var.h;
        ru5Var.getClass();
        arrayDeque.push(d75Var);
        while (!arrayDeque.isEmpty()) {
            d75 d75Var2 = (d75) arrayDeque.pop();
            d75Var2.getClass();
            if (ru5Var.add(d75Var2)) {
                g98 g98Var2 = hk6Var.d0(d75Var2) ? wi6Var : g98Var;
                if (g98Var2.equals(wi6Var)) {
                    g98Var2 = null;
                }
                if (g98Var2 == null) {
                    continue;
                } else {
                    Iterator it = hk6Var.e0(hk6Var.u(d75Var2)).iterator();
                    while (it.hasNext()) {
                        d75 d75VarC = g98Var2.c(xi6Var, (w43) it.next());
                        if ((hk6Var.a0(d75VarC) && !hk6Var.d0(d75VarC)) || hk6Var.P(d75VarC)) {
                            xi6Var.a();
                            return true;
                        }
                        arrayDeque.add(d75VarC);
                    }
                }
            }
        }
        xi6Var.a();
        return false;
    }

    public static boolean b(xi6 xi6Var, d75 d75Var, aj6 aj6Var) {
        hk6 hk6Var = xi6Var.c;
        if (hk6Var.n(d75Var)) {
            return true;
        }
        if (hk6Var.d0(d75Var)) {
            return false;
        }
        if (xi6Var.b) {
            hk6Var.J(d75Var);
        }
        return hk6Var.S(hk6Var.u(d75Var), aj6Var);
    }
}
