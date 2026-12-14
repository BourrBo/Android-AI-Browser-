package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class rf8 {
    public static final pq0 a(f91 f91Var) {
        f91 f91VarQ = f91Var.q();
        if (f91VarQ == null || (f91Var instanceof ie4)) {
            return null;
        }
        if (!(f91VarQ.q() instanceof ie4)) {
            return a(f91VarQ);
        }
        if (f91VarQ instanceof pq0) {
            return (pq0) f91VarQ;
        }
        return null;
    }

    public static final uq3 b(xq3 xq3Var, c62 c62Var) {
        um3 um3VarQ0;
        xq3Var.getClass();
        c62Var.getClass();
        d62 d62Var = c62Var.a;
        if (!d62Var.c()) {
            xb3 xb3Var = xq3Var.N(c62Var.b()).q;
            cv3 cv3VarG = d62Var.g();
            ez3 ez3Var = ez3.k;
            pq0 pq0VarB = xb3Var.b(cv3VarG, ez3Var);
            uq3 uq3Var = pq0VarB instanceof uq3 ? (uq3) pq0VarB : null;
            if (uq3Var != null) {
                return uq3Var;
            }
            uq3 uq3VarB = b(xq3Var, c62Var.b());
            pq0 pq0VarB2 = (uq3VarB == null || (um3VarQ0 = uq3VarB.q0()) == null) ? null : um3VarQ0.b(d62Var.g(), ez3Var);
            if (pq0VarB2 instanceof uq3) {
                return (uq3) pq0VarB2;
            }
        }
        return null;
    }
}
