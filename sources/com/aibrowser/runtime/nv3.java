package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class nv3 {
    public final dx3 a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public nv3(dx3 dx3Var, boolean z, boolean z2) {
        if (!dx3Var.a && z) {
            lw.e(dx3Var.b().concat(" does not allow nullable values"));
            throw null;
        }
        this.a = dx3Var;
        this.b = z;
        this.c = z2;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nv3.class != obj.getClass()) {
            return false;
        }
        nv3 nv3Var = (nv3) obj;
        return this.b == nv3Var.b && this.c == nv3Var.c && this.a.equals(nv3Var.a);
    }

    public final int hashCode() {
        return ((((this.a.hashCode() * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0)) * 31;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(f35.a.b(nv3.class).C());
        sb.append(" Type: " + this.a);
        sb.append(" Nullable: " + this.b);
        if (this.c) {
            sb.append(" DefaultValue: null");
        }
        return sb.toString();
    }
}
