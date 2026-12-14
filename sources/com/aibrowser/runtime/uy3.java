package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uy3 {
    public final int a;
    public final long b;
    public final long c;
    public final sy3 d;
    public final vw5 e;
    public final Object f;

    public uy3(int i, long j, long j2, sy3 sy3Var, vw5 vw5Var, Object obj) {
        this.a = i;
        this.b = j;
        this.c = j2;
        this.d = sy3Var;
        this.e = vw5Var;
        this.f = obj;
    }

    public static uy3 a(uy3 uy3Var, sy3 sy3Var, int i) {
        int i2 = uy3Var.a;
        long j = uy3Var.b;
        long j2 = uy3Var.c;
        vw5 vw5Var = (i & 16) != 0 ? uy3Var.e : null;
        Object obj = uy3Var.f;
        uy3Var.getClass();
        return new uy3(i2, j, j2, sy3Var, vw5Var, obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uy3)) {
            return false;
        }
        uy3 uy3Var = (uy3) obj;
        return this.a == uy3Var.a && this.b == uy3Var.b && this.c == uy3Var.c && qp2.o(this.d, uy3Var.d) && qp2.o(this.e, uy3Var.e) && qp2.o(this.f, uy3Var.f);
    }

    public final int hashCode() {
        int iHashCode = (this.d.a.hashCode() + gt2.g(this.c, gt2.g(this.b, this.a * 31, 31), 31)) * 31;
        vw5 vw5Var = this.e;
        int iHashCode2 = (iHashCode + (vw5Var == null ? 0 : vw5Var.k.hashCode())) * 31;
        Object obj = this.f;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkResponse(code=" + this.a + ", requestMillis=" + this.b + ", responseMillis=" + this.c + ", headers=" + this.d + ", body=" + this.e + ", delegate=" + this.f + ")";
    }
}
