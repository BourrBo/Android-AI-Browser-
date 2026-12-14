package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class sf3 implements nn5 {
    public final nn5 a;

    public sf3(nn5 nn5Var) {
        this.a = nn5Var;
    }

    @Override // com.aibrowser.runtime.nn5
    public final int d(String str) {
        str.getClass();
        Integer numD0 = q06.d0(str);
        if (numD0 != null) {
            return numD0.intValue();
        }
        lw.n(str.concat(" is not a valid list index"));
        return 0;
    }

    @Override // com.aibrowser.runtime.nn5
    public final int e() {
        return 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sf3)) {
            return false;
        }
        sf3 sf3Var = (sf3) obj;
        return qp2.o(this.a, sf3Var.a) && qp2.o(a(), sf3Var.a());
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
        StringBuilder sbP = ps4.p("Illegal index ", i, ", ");
        sbP.append(a());
        sbP.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbP.toString().toString());
    }

    @Override // com.aibrowser.runtime.nn5
    public final et2 h() {
        return s06.c;
    }

    public final int hashCode() {
        return a().hashCode() + (this.a.hashCode() * 31);
    }

    @Override // com.aibrowser.runtime.nn5
    public final nn5 i(int i) {
        if (i >= 0) {
            return this.a;
        }
        StringBuilder sbP = ps4.p("Illegal index ", i, ", ");
        sbP.append(a());
        sbP.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbP.toString().toString());
    }

    @Override // com.aibrowser.runtime.nn5
    public final boolean k(int i) {
        if (i >= 0) {
            return false;
        }
        StringBuilder sbP = ps4.p("Illegal index ", i, ", ");
        sbP.append(a());
        sbP.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbP.toString().toString());
    }

    public final String toString() {
        return a() + '(' + this.a + ')';
    }
}
