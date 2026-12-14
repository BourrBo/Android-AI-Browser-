package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gs2 {
    public static final gs2 d = new gs2(s45.STRICT, 6);
    public final s45 a;
    public final y43 b;
    public final s45 c;

    public gs2(s45 s45Var, int i) {
        this(s45Var, (i & 2) != 0 ? new y43(1, 0, 0) : null, s45Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gs2)) {
            return false;
        }
        gs2 gs2Var = (gs2) obj;
        return this.a == gs2Var.a && qp2.o(this.b, gs2Var.b) && this.c == gs2Var.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        y43 y43Var = this.b;
        return this.c.hashCode() + ((iHashCode + (y43Var == null ? 0 : y43Var.n)) * 31);
    }

    public final String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.a + ", sinceVersion=" + this.b + ", reportLevelAfter=" + this.c + ')';
    }

    public gs2(s45 s45Var, y43 y43Var, s45 s45Var2) {
        this.a = s45Var;
        this.b = y43Var;
        this.c = s45Var2;
    }
}
