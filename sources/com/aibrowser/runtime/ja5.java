package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ja5 {
    public float a = 0.0f;
    public boolean b = true;
    public p31 c = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ja5)) {
            return false;
        }
        ja5 ja5Var = (ja5) obj;
        return Float.compare(this.a, ja5Var.a) == 0 && this.b == ja5Var.b && qp2.o(this.c, ja5Var.c);
    }

    public final int hashCode() {
        int iF = gt2.f(Float.hashCode(this.a) * 31, 31, this.b);
        p31 p31Var = this.c;
        return (iF + (p31Var == null ? 0 : p31Var.hashCode())) * 31;
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.a + ", fill=" + this.b + ", crossAxisAlignment=" + this.c + ", flowLayoutData=null)";
    }
}
