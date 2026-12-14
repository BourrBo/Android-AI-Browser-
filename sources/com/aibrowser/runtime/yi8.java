package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class yi8 {
    public static final uq3 a(xq3 xq3Var, aq0 aq0Var) {
        xq3Var.getClass();
        aq0Var.getClass();
        pq0 pq0VarB = b(xq3Var, aq0Var);
        if (pq0VarB instanceof uq3) {
            return (uq3) pq0VarB;
        }
        return null;
    }

    public static final pq0 b(xq3 xq3Var, aq0 aq0Var) {
        xq3Var.getClass();
        aq0Var.getClass();
        if (xq3Var.W(ps7.a) != null) {
            zu3.c();
            return null;
        }
        rb3 rb3VarN = xq3Var.N(aq0Var.a);
        d62 d62Var = aq0Var.b.a;
        d62Var.getClass();
        List listF = d62.f(d62Var);
        xb3 xb3Var = rb3VarN.q;
        cv3 cv3Var = (cv3) is0.D0(listF);
        ez3 ez3Var = ez3.q;
        pq0 pq0VarB = xb3Var.b(cv3Var, ez3Var);
        if (pq0VarB != null) {
            for (cv3 cv3Var2 : listF.subList(1, listF.size())) {
                if (pq0VarB instanceof uq3) {
                    pq0 pq0VarB2 = ((uq3) pq0VarB).q0().b(cv3Var2, ez3Var);
                    pq0VarB = pq0VarB2 instanceof uq3 ? (uq3) pq0VarB2 : null;
                    if (pq0VarB != null) {
                    }
                }
            }
            return pq0VarB;
        }
        return null;
    }

    public static final uq3 c(xq3 xq3Var, aq0 aq0Var, o oVar) {
        xq3Var.getClass();
        aq0Var.getClass();
        oVar.getClass();
        uq3 uq3VarA = a(xq3Var, aq0Var);
        return uq3VarA != null ? uq3VarA : oVar.w(aq0Var, hn5.Q(new eg6(hn5.L(aq0Var, hz1.r), lf1.s)));
    }
}
