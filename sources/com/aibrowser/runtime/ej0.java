package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ej0 {
    public final ob6 a;

    public ej0(ob6 ob6Var) {
        this.a = ob6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ej0)) {
            return false;
        }
        ob6 ob6Var = this.a;
        an anVar = ob6Var.a;
        ob6 ob6Var2 = ((ej0) obj).a;
        return qp2.o(anVar, ob6Var2.a) && ob6Var.b.c(ob6Var2.b) && qp2.o(ob6Var.c, ob6Var2.c) && ob6Var.d == ob6Var2.d && ob6Var.e == ob6Var2.e && ob6Var.f == ob6Var2.f && qp2.o(ob6Var.g, ob6Var2.g) && ob6Var.h == ob6Var2.h && ob6Var.i == ob6Var2.i && tz0.b(ob6Var.j, ob6Var2.j);
    }

    public final int hashCode() {
        ob6 ob6Var = this.a;
        int iHashCode = ob6Var.a.hashCode() * 31;
        jc6 jc6Var = ob6Var.b;
        ww5 ww5Var = jc6Var.a;
        long j = ww5Var.b;
        rc6[] rc6VarArr = qc6.b;
        int iHashCode2 = Long.hashCode(j) * 31;
        k52 k52Var = ww5Var.c;
        int i = (iHashCode2 + (k52Var != null ? k52Var.k : 0)) * 31;
        i52 i52Var = ww5Var.d;
        int iHashCode3 = (i + (i52Var != null ? Integer.hashCode(i52Var.a) : 0)) * 31;
        j52 j52Var = ww5Var.e;
        int iHashCode4 = (iHashCode3 + (j52Var != null ? Integer.hashCode(j52Var.a) : 0)) * 31;
        h42 h42Var = ww5Var.f;
        int iHashCode5 = (iHashCode4 + (h42Var != null ? h42Var.hashCode() : 0)) * 31;
        String str = ww5Var.g;
        int iG = gt2.g(ww5Var.h, (iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31);
        w10 w10Var = ww5Var.i;
        int iHashCode6 = (iG + (w10Var != null ? Float.hashCode(w10Var.a) : 0)) * 31;
        eb6 eb6Var = ww5Var.j;
        int iHashCode7 = (iHashCode6 + (eb6Var != null ? eb6Var.hashCode() : 0)) * 31;
        qh3 qh3Var = ww5Var.k;
        int iHashCode8 = (iHashCode7 + (qh3Var != null ? qh3Var.k.hashCode() : 0)) * 31;
        long j2 = ww5Var.l;
        int i2 = ps0.h;
        int iG2 = gt2.g(j2, iHashCode8, 31);
        io4 io4Var = ww5Var.o;
        int iHashCode9 = (jc6Var.b.hashCode() + ((iG2 + (io4Var != null ? io4Var.hashCode() : 0)) * 31)) * 31;
        po4 po4Var = jc6Var.c;
        return Long.hashCode(ob6Var.j) + ((ob6Var.i.hashCode() + ((ob6Var.h.hashCode() + ((ob6Var.g.hashCode() + ps4.b(ob6Var.f, gt2.f((gt2.e((iHashCode9 + (po4Var != null ? po4Var.hashCode() : 0) + iHashCode) * 31, 31, ob6Var.c) + ob6Var.d) * 31, 31, ob6Var.e), 31)) * 31)) * 31)) * 31);
    }
}
