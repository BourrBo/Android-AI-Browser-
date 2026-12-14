package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class c62 {
    public static final c62 c = new c62("");
    public final d62 a;
    public transient c62 b;

    public c62(String str) {
        str.getClass();
        this.a = new d62(this, str);
    }

    public final c62 a(cv3 cv3Var) {
        cv3Var.getClass();
        return new c62(this.a.a(cv3Var), this);
    }

    public final c62 b() {
        c62 c62Var = this.b;
        if (c62Var != null) {
            return c62Var;
        }
        d62 d62Var = this.a;
        if (d62Var.c()) {
            lw.r("root");
            return null;
        }
        c62 c62Var2 = new c62(d62Var.e());
        this.b = c62Var2;
        return c62Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c62) {
            return qp2.o(this.a, ((c62) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }

    public c62(d62 d62Var) {
        this.a = d62Var;
    }

    public c62(d62 d62Var, c62 c62Var) {
        this.a = d62Var;
        this.b = c62Var;
    }
}
