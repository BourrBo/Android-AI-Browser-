package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class f03 {
    public static final f03 c = new f03(null, null);
    public final j03 a;
    public final a03 b;

    public f03(a03 a03Var, j03 j03Var) {
        String str;
        this.a = j03Var;
        this.b = a03Var;
        if ((j03Var == null) == (a03Var == null)) {
            return;
        }
        if (j03Var == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + j03Var + " requires type to be specified.";
        }
        lw.e(str);
        throw null;
    }

    public final a03 a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f03)) {
            return false;
        }
        f03 f03Var = (f03) obj;
        return this.a == f03Var.a && qp2.o(this.b, f03Var.b);
    }

    public final int hashCode() {
        j03 j03Var = this.a;
        int iHashCode = (j03Var == null ? 0 : j03Var.hashCode()) * 31;
        a03 a03Var = this.b;
        return iHashCode + (a03Var != null ? a03Var.hashCode() : 0);
    }

    public final String toString() {
        j03 j03Var = this.a;
        int i = j03Var == null ? -1 : e03.a[j03Var.ordinal()];
        if (i == -1) {
            return "*";
        }
        a03 a03Var = this.b;
        if (i == 1) {
            return String.valueOf(a03Var);
        }
        if (i == 2) {
            return "in " + a03Var;
        }
        if (i != 3) {
            bv1.p();
            return null;
        }
        return "out " + a03Var;
    }
}
