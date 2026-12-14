package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bk0 {
    public final c62 a;
    public final cv3 b;

    static {
        cv3 cv3Var = kx5.f;
        c62 c62Var = c62.c;
        tj8.a(cv3Var);
    }

    public bk0(c62 c62Var, cv3 cv3Var) {
        c62Var.getClass();
        this.a = c62Var;
        this.b = cv3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bk0)) {
            return false;
        }
        bk0 bk0Var = (bk0) obj;
        return this.a.equals(bk0Var.a) && this.b.equals(bk0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 527) * 961);
    }

    public final String toString() {
        return q06.Z(this.a.a.a, '.', '/') + "/" + this.b;
    }
}
