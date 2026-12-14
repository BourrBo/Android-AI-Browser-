package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mg3 {
    public static final mg3 d;
    public final mo0 a;
    public final mo0 b;
    public final mo0 c;

    static {
        lg3 lg3Var = lg3.c;
        d = new mg3(lg3Var, lg3Var, lg3Var);
    }

    public mg3(mo0 mo0Var, mo0 mo0Var2, mo0 mo0Var3) {
        this.a = mo0Var;
        this.b = mo0Var2;
        this.c = mo0Var3;
    }

    public static mg3 a(mg3 mg3Var, int i) {
        int i2 = i & 1;
        mo0 mo0Var = lg3.c;
        mo0 mo0Var2 = i2 != 0 ? mg3Var.a : mo0Var;
        mo0 mo0Var3 = (i & 2) != 0 ? mg3Var.b : mo0Var;
        if ((i & 4) != 0) {
            mo0Var = mg3Var.c;
        }
        return new mg3(mo0Var2, mo0Var3, mo0Var);
    }

    public final mg3 b(ng3 ng3Var) {
        ng3Var.getClass();
        int iOrdinal = ng3Var.ordinal();
        if (iOrdinal == 0) {
            return a(this, 6);
        }
        if (iOrdinal == 1) {
            return a(this, 5);
        }
        if (iOrdinal == 2) {
            return a(this, 3);
        }
        bv1.p();
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mg3)) {
            return false;
        }
        mg3 mg3Var = (mg3) obj;
        return this.a.equals(mg3Var.a) && this.b.equals(mg3Var.b) && this.c.equals(mg3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "LoadStates(refresh=" + this.a + ", prepend=" + this.b + ", append=" + this.c + ')';
    }
}
