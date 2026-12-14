package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class us2 {
    public static final us2 f = new us2(null, false);
    public final e14 a;
    public final xs3 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public us2(e14 e14Var, xs3 xs3Var, boolean z, boolean z2, boolean z3) {
        this.a = e14Var;
        this.b = xs3Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof us2)) {
            return false;
        }
        us2 us2Var = (us2) obj;
        return this.a == us2Var.a && this.b == us2Var.b && this.c == us2Var.c && this.d == us2Var.d && this.e == us2Var.e;
    }

    public final int hashCode() {
        e14 e14Var = this.a;
        int iHashCode = (e14Var == null ? 0 : e14Var.hashCode()) * 31;
        xs3 xs3Var = this.b;
        return Boolean.hashCode(this.e) + gt2.f(gt2.f((iHashCode + (xs3Var != null ? xs3Var.hashCode() : 0)) * 31, 31, this.c), 31, this.d);
    }

    public final String toString() {
        return "JavaTypeQualifiers(nullability=" + this.a + ", mutability=" + this.b + ", definitelyNotNull=" + this.c + ", isNullabilityQualifierForWarning=" + this.d + ", isMutabilityQualifierForWarning=" + this.e + ')';
    }

    public /* synthetic */ us2(e14 e14Var, boolean z) {
        this(e14Var, null, z, false, false);
    }
}
