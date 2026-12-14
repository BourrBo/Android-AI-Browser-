package com.aibrowser.runtime;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cr2 {
    public final vx6 a;
    public final Collection b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public cr2(vx6 vx6Var, Collection collection, int i) {
        this(vx6Var, collection, vx6Var.a == e14.m, (i & 8) == 0, (i & 16) == 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cr2)) {
            return false;
        }
        cr2 cr2Var = (cr2) obj;
        return qp2.o(this.a, cr2Var.a) && qp2.o(this.b, cr2Var.b) && this.c == cr2Var.c && this.d == cr2Var.d && this.e == cr2Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + gt2.f(gt2.f((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d);
    }

    public final String toString() {
        return "JavaDefaultQualifiers(nullabilityQualifier=" + this.a + ", qualifierApplicabilityTypes=" + this.b + ", definitelyNotNull=" + this.c + ", preferQualifierOverBound=" + this.d + ", preferQualifierOverSupertype=" + this.e + ')';
    }

    public cr2(vx6 vx6Var, Collection collection, boolean z, boolean z2, boolean z3) {
        collection.getClass();
        this.a = vx6Var;
        this.b = collection;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
