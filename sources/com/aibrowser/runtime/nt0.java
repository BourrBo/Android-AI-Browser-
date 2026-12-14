package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nt0 {
    public final mo0 a;
    public final mo0 b;
    public final mo0 c;
    public final mg3 d;
    public final mg3 e;

    public nt0(mo0 mo0Var, mo0 mo0Var2, mo0 mo0Var3, mg3 mg3Var, mg3 mg3Var2) {
        mo0Var.getClass();
        mo0Var2.getClass();
        mo0Var3.getClass();
        mg3Var.getClass();
        this.a = mo0Var;
        this.b = mo0Var2;
        this.c = mo0Var3;
        this.d = mg3Var;
        this.e = mg3Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nt0.class != obj.getClass()) {
            return false;
        }
        nt0 nt0Var = (nt0) obj;
        return qp2.o(this.a, nt0Var.a) && qp2.o(this.b, nt0Var.b) && qp2.o(this.c, nt0Var.c) && qp2.o(this.d, nt0Var.d) && qp2.o(this.e, nt0Var.e);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31;
        mg3 mg3Var = this.e;
        return iHashCode + (mg3Var != null ? mg3Var.hashCode() : 0);
    }

    public final String toString() {
        return "CombinedLoadStates(refresh=" + this.a + ", prepend=" + this.b + ", append=" + this.c + ", source=" + this.d + ", mediator=" + this.e + ')';
    }
}
