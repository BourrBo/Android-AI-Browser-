package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class j92 extends ek0 implements y82, zy2 {
    public final byte q;

    /* JADX WARN: Multi-variable type inference failed */
    public j92(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.q = i;
    }

    @Override // com.aibrowser.runtime.ek0
    public final ey2 T() {
        return f35.a.a(this);
    }

    @Override // com.aibrowser.runtime.ek0
    public final ey2 V() {
        return (zy2) super.V();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j92) {
            j92 j92Var = (j92) obj;
            return this.n.equals(j92Var.n) && this.o.equals(j92Var.o) && qp2.o(this.l, j92Var.l) && qp2.o(U(), j92Var.U());
        }
        if (obj instanceof zy2) {
            return obj.equals(S());
        }
        return false;
    }

    @Override // com.aibrowser.runtime.y82
    public final int getArity() {
        return this.q;
    }

    public final int hashCode() {
        return this.o.hashCode() + ps4.c(U() == null ? 0 : U().hashCode() * 31, this.n, 31);
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean j() {
        return ((zy2) super.V()).j();
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean l() {
        return ((zy2) super.V()).l();
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean p() {
        return ((zy2) super.V()).p();
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean t() {
        return ((zy2) super.V()).t();
    }

    public final String toString() {
        ey2 ey2VarS = S();
        if (ey2VarS != this) {
            return ey2VarS.toString();
        }
        String str = this.n;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : ps4.l("function ", str, " (Kotlin reflection is not available)");
    }

    public j92(int i, Class cls, String str, String str2, int i2) {
        this(i, dk0.k, cls, str, str2, i2);
    }
}
