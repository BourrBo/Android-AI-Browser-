package com.aibrowser.runtime;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qs2 {
    public final ik6 a;
    public final ss2 b;
    public final boolean c;
    public final boolean d;
    public final Set e;
    public final zr5 f;

    public /* synthetic */ qs2(ik6 ik6Var, boolean z, boolean z2, Set set, int i) {
        this(ik6Var, ss2.k, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? null : set, null);
    }

    public static qs2 a(qs2 qs2Var, ss2 ss2Var, boolean z, Set set, zr5 zr5Var, int i) {
        ik6 ik6Var = qs2Var.a;
        if ((i & 2) != 0) {
            ss2Var = qs2Var.b;
        }
        ss2 ss2Var2 = ss2Var;
        if ((i & 4) != 0) {
            z = qs2Var.c;
        }
        boolean z2 = z;
        boolean z3 = qs2Var.d;
        if ((i & 16) != 0) {
            set = qs2Var.e;
        }
        Set set2 = set;
        if ((i & 32) != 0) {
            zr5Var = qs2Var.f;
        }
        qs2Var.getClass();
        ik6Var.getClass();
        ss2Var2.getClass();
        return new qs2(ik6Var, ss2Var2, z2, z3, set2, zr5Var);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qs2)) {
            return false;
        }
        qs2 qs2Var = (qs2) obj;
        return qp2.o(qs2Var.f, this.f) && qs2Var.a == this.a && qs2Var.b == this.b && qs2Var.c == this.c && qs2Var.d == this.d;
    }

    public final int hashCode() {
        zr5 zr5Var = this.f;
        int iHashCode = zr5Var != null ? zr5Var.hashCode() : 0;
        int iHashCode2 = this.a.hashCode() + (iHashCode * 31) + iHashCode;
        int iHashCode3 = this.b.hashCode() + (iHashCode2 * 31) + iHashCode2;
        int i = (iHashCode3 * 31) + (this.c ? 1 : 0) + iHashCode3;
        return (i * 31) + (this.d ? 1 : 0) + i;
    }

    public final String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.a + ", flexibility=" + this.b + ", isRaw=" + this.c + ", isForAnnotationParameter=" + this.d + ", visitedTypeParameters=" + this.e + ", defaultType=" + this.f + ')';
    }

    public qs2(ik6 ik6Var, ss2 ss2Var, boolean z, boolean z2, Set set, zr5 zr5Var) {
        this.a = ik6Var;
        this.b = ss2Var;
        this.c = z;
        this.d = z2;
        this.e = set;
        this.f = zr5Var;
    }
}
