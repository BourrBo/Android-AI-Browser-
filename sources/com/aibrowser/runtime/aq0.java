package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class aq0 {
    public final c62 a;
    public final c62 b;
    public final boolean c;

    public aq0(c62 c62Var, c62 c62Var2, boolean z) {
        c62Var.getClass();
        c62Var2.getClass();
        this.a = c62Var;
        this.b = c62Var2;
        this.c = z;
        c62Var2.a.c();
    }

    public static final String c(c62 c62Var) {
        String str = c62Var.a.a;
        return j06.g0(str, '/') ? ps4.f('`', "`", str) : str;
    }

    public final c62 a() {
        c62 c62Var = this.a;
        boolean zC = c62Var.a.c();
        c62 c62Var2 = this.b;
        if (zC) {
            return c62Var2;
        }
        return new c62(c62Var.a.a + '.' + c62Var2.a.a);
    }

    public final String b() {
        c62 c62Var = this.a;
        boolean zC = c62Var.a.c();
        c62 c62Var2 = this.b;
        if (zC) {
            return c(c62Var2);
        }
        return q06.Z(c62Var.a.a, '.', '/') + "/" + c(c62Var2);
    }

    public final aq0 d(cv3 cv3Var) {
        cv3Var.getClass();
        return new aq0(this.a, this.b.a(cv3Var), this.c);
    }

    public final aq0 e() {
        c62 c62VarB = this.b.b();
        if (c62VarB.a.c()) {
            return null;
        }
        return new aq0(this.a, c62VarB, this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aq0)) {
            return false;
        }
        aq0 aq0Var = (aq0) obj;
        return qp2.o(this.a, aq0Var.a) && qp2.o(this.b, aq0Var.b) && this.c == aq0Var.c;
    }

    public final cv3 f() {
        return this.b.a.g();
    }

    public final boolean g() {
        return !this.b.b().a.c();
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        boolean zC = this.a.a.c();
        String strB = b();
        return zC ? "/".concat(strB) : strB;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public aq0(c62 c62Var, cv3 cv3Var) {
        this(c62Var, tj8.a(cv3Var), false);
        c62Var.getClass();
        cv3Var.getClass();
        c62 c62Var2 = c62.c;
    }
}
