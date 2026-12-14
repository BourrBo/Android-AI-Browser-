package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class d55 {
    public final hi5 a;
    public final hh5 b;
    public final boolean c;
    public final gi5 d;
    public final List e;
    public final int f;

    public d55(hi5 hi5Var, hh5 hh5Var, boolean z, gi5 gi5Var, List list, int i) {
        hi5Var.getClass();
        list.getClass();
        this.a = hi5Var;
        this.b = hh5Var;
        this.c = z;
        this.d = gi5Var;
        this.e = list;
        this.f = i;
    }

    public static d55 a(d55 d55Var, hi5 hi5Var, hh5 hh5Var, boolean z, gi5 gi5Var, List list, int i, int i2) {
        if ((i2 & 1) != 0) {
            hi5Var = d55Var.a;
        }
        hi5 hi5Var2 = hi5Var;
        if ((i2 & 2) != 0) {
            hh5Var = d55Var.b;
        }
        hh5 hh5Var2 = hh5Var;
        if ((i2 & 4) != 0) {
            z = d55Var.c;
        }
        boolean z2 = z;
        if ((i2 & 8) != 0) {
            gi5Var = d55Var.d;
        }
        gi5 gi5Var2 = gi5Var;
        if ((i2 & 16) != 0) {
            list = d55Var.e;
        }
        List list2 = list;
        if ((i2 & 32) != 0) {
            i = d55Var.f;
        }
        d55Var.getClass();
        hi5Var2.getClass();
        list2.getClass();
        return new d55(hi5Var2, hh5Var2, z2, gi5Var2, list2, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d55)) {
            return false;
        }
        d55 d55Var = (d55) obj;
        return this.a == d55Var.a && qp2.o(this.b, d55Var.b) && this.c == d55Var.c && qp2.o(this.d, d55Var.d) && qp2.o(this.e, d55Var.e) && this.f == d55Var.f;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        hh5 hh5Var = this.b;
        int iF = gt2.f((iHashCode + (hh5Var == null ? 0 : hh5Var.hashCode())) * 31, 31, this.c);
        gi5 gi5Var = this.d;
        return Integer.hashCode(this.f) + gt2.e((iF + (gi5Var != null ? gi5Var.hashCode() : 0)) * 31, 31, this.e);
    }

    public final String toString() {
        return "ResearchState(health=" + this.a + ", answer=" + this.b + ", isLoading=" + this.c + ", capabilities=" + this.d + ", relatedQueries=" + this.e + ", unavailableEngineCount=" + this.f + ")";
    }
}
