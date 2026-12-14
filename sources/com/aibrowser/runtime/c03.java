package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class c03 implements aj6, vj6, vy2 {
    public final Object k;
    public final b73 l;
    public final String m;
    public final j03 n;
    public final tj6 o;
    public volatile List p;

    /* JADX WARN: Illegal instructions before constructor call */
    public c03(d03 d03Var, tj6 tj6Var) {
        j03 j03Var;
        d03Var.getClass();
        String strB = tj6Var.getName().b();
        strB.getClass();
        yp6 yp6VarD = tj6Var.D();
        yp6VarD.getClass();
        int iOrdinal = yp6VarD.ordinal();
        if (iOrdinal == 0) {
            j03Var = j03.k;
        } else if (iOrdinal == 1) {
            j03Var = j03.l;
        } else {
            if (iOrdinal != 2) {
                bv1.p();
                throw null;
            }
            j03Var = j03.m;
        }
        tj6Var.z();
        this(tj6Var, d03Var, strB, j03Var);
        List upperBounds = tj6Var.getUpperBounds();
        upperBounds.getClass();
        ArrayList arrayList = new ArrayList(js0.p0(upperBounds, 10));
        Iterator it = upperBounds.iterator();
        while (it.hasNext()) {
            arrayList.add(new cf1((s43) it.next(), 0));
        }
        this.p = arrayList;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c03)) {
            return false;
        }
        c03 c03Var = (c03) obj;
        return qp2.o(this.m, c03Var.m) && this.k.equals(c03Var.k);
    }

    public final List getUpperBounds() {
        List list = this.p;
        if (list != null) {
            return list;
        }
        qp2.m0("upperBounds");
        throw null;
    }

    public final int hashCode() {
        return this.m.hashCode() + (this.k.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int iOrdinal = this.n.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                sb.append("in ");
            } else {
                if (iOrdinal != 2) {
                    bv1.p();
                    return null;
                }
                sb.append("out ");
            }
        }
        sb.append(this.m);
        return sb.toString();
    }

    public c03(tj6 tj6Var, d03 d03Var, String str, j03 j03Var) {
        d03Var.getClass();
        this.k = d03Var;
        this.l = hw2.t(fc3.k, new s6(this, (byte) 28));
        this.m = str;
        this.n = j03Var;
        this.o = tj6Var;
    }
}
