package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qk5 {
    public final pk5 a;
    public final pk5 b;
    public final boolean c;

    public qk5(pk5 pk5Var, pk5 pk5Var2, boolean z) {
        this.a = pk5Var;
        this.b = pk5Var2;
        this.c = z;
    }

    public static qk5 a(qk5 qk5Var, pk5 pk5Var, pk5 pk5Var2, boolean z, int i) {
        if ((i & 1) != 0) {
            pk5Var = qk5Var.a;
        }
        if ((i & 2) != 0) {
            pk5Var2 = qk5Var.b;
        }
        if ((i & 4) != 0) {
            z = qk5Var.c;
        }
        qk5Var.getClass();
        return new qk5(pk5Var, pk5Var2, z);
    }

    public final pk5 b() {
        return this.b;
    }

    public final pk5 c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qk5)) {
            return false;
        }
        qk5 qk5Var = (qk5) obj;
        return qp2.o(this.a, qk5Var.a) && qp2.o(this.b, qk5Var.b) && this.c == qk5Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Selection(start=" + this.a + ", end=" + this.b + ", handlesCrossed=" + this.c + ")";
    }
}
