package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class jx3 {
    public final hq2 a;
    public final List b;
    public final List c;
    public final int d;
    public df3 e;

    public jx3(hq2 hq2Var, List list, List list2, int i) {
        this.a = hq2Var;
        this.b = list;
        this.c = list2;
        this.d = i;
    }

    public final List a() {
        df3 df3VarT = this.e;
        if (df3VarT == null) {
            df3 df3VarF = qp2.F();
            df3VarF.addAll(this.b);
            hq2 hq2Var = this.a;
            if (hq2Var != null) {
                df3VarF.add(hq2Var);
            }
            df3VarF.addAll(this.c);
            df3VarT = qp2.t(df3VarF);
            this.e = df3VarT;
        }
        df3VarT.getClass();
        return df3VarT;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jx3.class != obj.getClass()) {
            return false;
        }
        jx3 jx3Var = (jx3) obj;
        return this.d == jx3Var.d && a().equals(jx3Var.a());
    }

    public final int hashCode() {
        return a().hashCode() + (this.d * 31);
    }

    public final String toString() {
        return "NavigationEventHistory(currentIndex=" + this.d + ", mergedHistory=" + a() + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public jx3() {
        lq1 lq1Var = lq1.k;
        this(null, lq1Var, lq1Var, -1);
    }
}
