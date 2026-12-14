package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class bb6 {
    public final an a;
    public final long b;
    public final zb6 c;

    public bb6(an anVar, long j, zb6 zb6Var) {
        this.a = anVar;
        this.b = fo2.j(j, anVar.l.length());
        this.c = zb6Var != null ? new zb6(fo2.j(zb6Var.a, anVar.l.length())) : null;
    }

    public static bb6 a(bb6 bb6Var, an anVar, long j, int i) {
        if ((i & 1) != 0) {
            anVar = bb6Var.a;
        }
        if ((i & 2) != 0) {
            j = bb6Var.b;
        }
        zb6 zb6Var = (i & 4) != 0 ? bb6Var.c : null;
        bb6Var.getClass();
        return new bb6(anVar, j, zb6Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bb6)) {
            return false;
        }
        bb6 bb6Var = (bb6) obj;
        return zb6.c(this.b, bb6Var.b) && qp2.o(this.c, bb6Var.c) && qp2.o(this.a, bb6Var.a);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        int i = zb6.c;
        int iG = gt2.g(this.b, iHashCode, 31);
        zb6 zb6Var = this.c;
        return iG + (zb6Var != null ? Long.hashCode(zb6Var.a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.a) + "', selection=" + zb6.i(this.b) + ", composition=" + this.c + ")";
    }

    public bb6(int i, long j, String str) {
        this(new an((i & 1) != 0 ? "" : str), (i & 2) != 0 ? zb6.b : j, (zb6) null);
    }
}
