package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class qb6 {
    public final pb6 a;
    public o53 b = null;
    public o53 c;

    public qb6(pb6 pb6Var, o53 o53Var) {
        this.a = pb6Var;
        this.c = o53Var;
    }

    public final long a(long j) {
        c15 c15VarG;
        o53 o53Var = this.b;
        c15 c15Var = c15.e;
        if (o53Var != null) {
            if (o53Var.s()) {
                o53 o53Var2 = this.c;
                c15VarG = o53Var2 != null ? o53Var2.g(o53Var, true) : null;
            } else {
                c15VarG = c15Var;
            }
            if (c15VarG != null) {
                c15Var = c15VarG;
            }
        }
        return f78.d(j, c15Var);
    }

    public final int b(long j, boolean z) {
        if (z) {
            j = a(j);
        }
        return this.a.b.g(d(j));
    }

    public final boolean c(long j) {
        long jD = d(a(j));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (4294967295L & jD));
        pb6 pb6Var = this.a;
        int iE = pb6Var.b.e(fIntBitsToFloat);
        int i = (int) (jD >> 32);
        return Float.intBitsToFloat(i) >= pb6Var.f(iE) && Float.intBitsToFloat(i) <= pb6Var.g(iE);
    }

    public final long d(long j) {
        o53 o53Var;
        o53 o53Var2 = this.b;
        if (o53Var2 != null) {
            if (!o53Var2.s()) {
                o53Var2 = null;
            }
            if (o53Var2 != null && (o53Var = this.c) != null) {
                o53 o53Var3 = o53Var.s() ? o53Var : null;
                if (o53Var3 != null) {
                    return o53Var2.T(o53Var3, j);
                }
            }
        }
        return j;
    }

    public final long e(long j) {
        o53 o53Var;
        o53 o53Var2 = this.b;
        if (o53Var2 != null) {
            if (!o53Var2.s()) {
                o53Var2 = null;
            }
            if (o53Var2 != null && (o53Var = this.c) != null) {
                o53 o53Var3 = o53Var.s() ? o53Var : null;
                if (o53Var3 != null) {
                    return o53Var3.T(o53Var2, j);
                }
            }
        }
        return j;
    }
}
