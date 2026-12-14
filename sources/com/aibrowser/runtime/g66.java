package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g66 {
    public final an a;
    public an b;
    public boolean c = false;
    public is3 d = null;

    public g66(an anVar, an anVar2) {
        this.a = anVar;
        this.b = anVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g66)) {
            return false;
        }
        g66 g66Var = (g66) obj;
        return qp2.o(this.a, g66Var.a) && qp2.o(this.b, g66Var.b) && this.c == g66Var.c && qp2.o(this.d, g66Var.d);
    }

    public final int hashCode() {
        int iF = gt2.f((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        is3 is3Var = this.d;
        return iF + (is3Var == null ? 0 : is3Var.hashCode());
    }

    public final String toString() {
        an anVar = this.b;
        return "TextSubstitutionValue(original=" + ((Object) this.a) + ", substitution=" + ((Object) anVar) + ", isShowingSubstitution=" + this.c + ", layoutCache=" + this.d + ")";
    }
}
