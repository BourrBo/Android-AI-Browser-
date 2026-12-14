package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bo {
    public final int a;
    public final long b;
    public final boolean c;
    public final long d;
    public final xf0 e;

    public bo(int i, long j, boolean z, long j2, xf0 xf0Var) {
        xf0Var.getClass();
        this.a = i;
        this.b = j;
        this.c = z;
        this.d = j2;
        this.e = xf0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bo)) {
            return false;
        }
        bo boVar = (bo) obj;
        return this.a == boVar.a && this.b == boVar.b && this.c == boVar.c && this.d == boVar.d && qp2.o(this.e, boVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + gt2.g(this.d, gt2.f(gt2.g(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c), 31);
    }

    public final String toString() {
        return "AnyValue(tagClass=" + this.a + ", tag=" + this.b + ", constructed=" + this.c + ", length=" + this.d + ", bytes=" + this.e + ')';
    }
}
