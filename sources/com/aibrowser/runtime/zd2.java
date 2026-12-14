package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zd2 implements nn5 {
    public final String a;
    public final nn5 b;
    public final nn5 c;

    public zd2(String str, nn5 nn5Var, nn5 nn5Var2) {
        this.a = str;
        this.b = nn5Var;
        this.c = nn5Var2;
    }

    @Override // com.aibrowser.runtime.nn5
    public final String a() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.nn5
    public final int d(String str) {
        str.getClass();
        Integer numD0 = q06.d0(str);
        if (numD0 != null) {
            return numD0.intValue();
        }
        lw.n(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // com.aibrowser.runtime.nn5
    public final int e() {
        return 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zd2)) {
            return false;
        }
        zd2 zd2Var = (zd2) obj;
        return this.a.equals(zd2Var.a) && this.b.equals(zd2Var.b) && this.c.equals(zd2Var.c);
    }

    @Override // com.aibrowser.runtime.nn5
    public final String f(int i) {
        return String.valueOf(i);
    }

    @Override // com.aibrowser.runtime.nn5
    public final List g(int i) {
        if (i >= 0) {
            return lq1.k;
        }
        lw.e(ps4.n(ps4.p("Illegal index ", i, ", "), this.a, " expects only non-negative indices"));
        return null;
    }

    @Override // com.aibrowser.runtime.nn5
    public final et2 h() {
        return s06.d;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    @Override // com.aibrowser.runtime.nn5
    public final nn5 i(int i) {
        if (i < 0) {
            lw.e(ps4.n(ps4.p("Illegal index ", i, ", "), this.a, " expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.b;
        }
        if (i2 == 1) {
            return this.c;
        }
        lw.r("Unreached");
        return null;
    }

    @Override // com.aibrowser.runtime.nn5
    public final boolean k(int i) {
        if (i >= 0) {
            return false;
        }
        lw.e(ps4.n(ps4.p("Illegal index ", i, ", "), this.a, " expects only non-negative indices"));
        return false;
    }

    public final String toString() {
        return this.a + '(' + this.b + ", " + this.c + ')';
    }
}
