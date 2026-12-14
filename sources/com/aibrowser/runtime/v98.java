package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v98 {
    public static final c15 a(qz3 qz3Var, o53 o53Var, c15 c15Var) {
        return c15Var.k(qz3Var.g(o53Var, false).f());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final s43 b(s43 s43Var) {
        s43Var.getClass();
        if (s43Var instanceof nk6) {
            return ((nk6) s43Var).B();
        }
        return null;
    }

    public static final pn6 c(pn6 pn6Var, s43 s43Var) {
        pn6Var.getClass();
        s43Var.getClass();
        return d(pn6Var, b(s43Var));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final pn6 d(pn6 pn6Var, s43 s43Var) {
        pn6Var.getClass();
        if (pn6Var instanceof nk6) {
            return d(((nk6) pn6Var).k0(), s43Var);
        }
        if (s43Var == null || s43Var.equals(pn6Var)) {
            return pn6Var;
        }
        if (pn6Var instanceof zr5) {
            return new ds5((zr5) pn6Var, s43Var);
        }
        if (pn6Var instanceof k02) {
            return new o02((k02) pn6Var, s43Var);
        }
        bv1.p();
        return null;
    }
}
