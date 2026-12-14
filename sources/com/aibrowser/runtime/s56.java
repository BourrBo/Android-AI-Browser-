package com.aibrowser.runtime;

import java.math.BigInteger;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class s56 {
    public final long a;
    public final BigInteger b;
    public final za c;
    public final List d;
    public final jp6 e;
    public final List f;
    public final i16 g;
    public final t40 h;
    public final t40 i;
    public final List j;

    public s56(long j, BigInteger bigInteger, za zaVar, List list, jp6 jp6Var, List list2, i16 i16Var, t40 t40Var, t40 t40Var2, List list3) {
        i16Var.getClass();
        this.a = j;
        this.b = bigInteger;
        this.c = zaVar;
        this.d = list;
        this.e = jp6Var;
        this.f = list2;
        this.g = i16Var;
        this.h = t40Var;
        this.i = t40Var2;
        this.j = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s56)) {
            return false;
        }
        s56 s56Var = (s56) obj;
        return this.a == s56Var.a && this.b.equals(s56Var.b) && this.c.equals(s56Var.c) && this.d.equals(s56Var.d) && this.e.equals(s56Var.e) && this.f.equals(s56Var.f) && qp2.o(this.g, s56Var.g) && qp2.o(this.h, s56Var.h) && qp2.o(this.i, s56Var.i) && this.j.equals(s56Var.j);
    }

    public final int hashCode() {
        int iHashCode = (this.g.hashCode() + gt2.e((this.e.hashCode() + gt2.e((this.c.hashCode() + ((this.b.hashCode() + (((int) this.a) * 31)) * 31)) * 31, 31, this.d)) * 31, 31, this.f)) * 31;
        t40 t40Var = this.h;
        int iHashCode2 = (iHashCode + (t40Var != null ? t40Var.hashCode() : 0)) * 31;
        t40 t40Var2 = this.i;
        return this.j.hashCode() + ((iHashCode2 + (t40Var2 != null ? t40Var2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "TbsCertificate(version=" + this.a + ", serialNumber=" + this.b + ", signature=" + this.c + ", issuer=" + this.d + ", validity=" + this.e + ", subject=" + this.f + ", subjectPublicKeyInfo=" + this.g + ", issuerUniqueID=" + this.h + ", subjectUniqueID=" + this.i + ", extensions=" + this.j + ')';
    }
}
