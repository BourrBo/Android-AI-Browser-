package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rn1 implements eq4 {
    public final long k;
    public final wc1 l;
    public final int m;
    public final we n;
    public final kb o;
    public final kb p;
    public final av6 q;
    public final av6 r;
    public final lb s;
    public final lb t;
    public final lb u;
    public final bv6 v;
    public final bv6 w;

    public rn1(long j, wc1 wc1Var, we weVar) {
        int iB0 = wc1Var.B0(48.0f);
        this.k = j;
        this.l = wc1Var;
        this.m = iB0;
        this.n = weVar;
        int iB1 = wc1Var.B0(Float.intBitsToFloat((int) (j >> 32)));
        v30 v30Var = lr0.x;
        this.o = new kb(v30Var, v30Var, iB1);
        v30 v30Var2 = lr0.z;
        this.p = new kb(v30Var2, v30Var2, iB1);
        this.q = new av6(x60.c);
        this.r = new av6(x60.d);
        int iB2 = wc1Var.B0(Float.intBitsToFloat((int) (j & 4294967295L)));
        w30 w30Var = lr0.u;
        w30 w30Var2 = lr0.w;
        this.s = new lb(w30Var, w30Var2, iB2);
        this.t = new lb(w30Var2, w30Var, iB2);
        this.u = new lb(lr0.v, w30Var, iB2);
        this.v = new bv6(w30Var, iB0);
        this.w = new bv6(w30Var2, iB0);
    }

    @Override // com.aibrowser.runtime.eq4
    public final long M(zn2 zn2Var, long j, p53 p53Var, long j2) {
        zn2 zn2Var2;
        long j3;
        char c;
        int iA;
        int i;
        int i2;
        char c2 = ' ';
        int i3 = (int) (j >> 32);
        boolean z = true;
        List listW = qp2.W(this.o, this.p, ((int) (zn2Var.a() >> 32)) < i3 / 2 ? this.q : this.r);
        int size = listW.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                zn2Var2 = zn2Var;
                j3 = j;
                c = c2;
                iA = 0;
                break;
            }
            ao3 ao3Var = (ao3) listW.get(i4);
            int i5 = (int) (j2 >> c2);
            int i6 = size;
            c = c2;
            j3 = j;
            int i7 = i4;
            zn2Var2 = zn2Var;
            iA = ao3Var.a(zn2Var2, j3, i5, p53Var);
            if (i7 == listW.size() - 1 || (iA >= 0 && i5 + iA <= i3)) {
                break;
            }
            i4 = i7 + 1;
            size = i6;
            c2 = c;
        }
        int i8 = (int) (j3 & 4294967295L);
        List listW2 = qp2.W(this.s, this.t, this.u, ((int) (zn2Var2.a() & 4294967295L)) < i8 / 2 ? this.v : this.w);
        int size2 = listW2.size();
        int i9 = 0;
        while (i9 < size2) {
            boolean z2 = z;
            int i10 = (int) (j2 & 4294967295L);
            int iA2 = ((bo3) listW2.get(i9)).a(zn2Var2, j3, i10);
            if (i9 == listW2.size() - 1 || (iA2 >= (i2 = this.m) && i10 + iA2 <= i8 - i2)) {
                i = iA2;
                long j4 = (((long) iA) << c) | (((long) i) & 4294967295L);
                this.n.invoke(zn2Var2, ao2.a(j4, j2));
                return j4;
            }
            i9++;
            z = z2;
        }
        i = 0;
        long j5 = (((long) iA) << c) | (((long) i) & 4294967295L);
        this.n.invoke(zn2Var2, ao2.a(j5, j2));
        return j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof rn1) {
            rn1 rn1Var = (rn1) obj;
            return this.k == rn1Var.k && qp2.o(this.l, rn1Var.l) && this.m == rn1Var.m && this.n == rn1Var.n;
        }
        return false;
    }

    public final int hashCode() {
        return this.n.hashCode() + ps4.b(this.m, (this.l.hashCode() + (Long.hashCode(this.k) * 31)) * 31, 31);
    }

    public final String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ((Object) xk1.a(this.k)) + ", density=" + this.l + ", verticalMargin=" + this.m + ", onPositionCalculated=" + this.n + ')';
    }
}
