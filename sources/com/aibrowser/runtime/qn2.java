package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qn2 {
    public final tt3 a;
    public final kt3 b;
    public int c;
    public int d;
    public final int e;
    public final boolean f;
    public dt3 g;

    public qn2(qn2 qn2Var) {
        int i;
        if (qn2Var == null) {
            tt3 tt3Var = new tt3();
            this.a = tt3Var;
            kt3 kt3Var = new kt3();
            this.b = kt3Var;
            long jA = ql8.a(Integer.MAX_VALUE, Integer.MIN_VALUE, false, false);
            int i2 = kt3Var.b;
            kt3Var.a(ql8.a(0, 0, false, false));
            kt3Var.a(0L);
            kt3Var.a(jA);
            kt3Var.a(jA);
            tt3Var.a(null);
            this.e = i2;
            this.d = i2;
            this.c = 0;
            this.f = true;
            return;
        }
        tt3 tt3Var2 = new tt3(qn2Var.a.b);
        tt3Var2.b(qn2Var.a);
        this.a = tt3Var2;
        kt3 kt3Var2 = new kt3(qn2Var.b.b);
        kt3 kt3Var3 = qn2Var.b;
        int i3 = kt3Var2.b;
        kt3Var3.getClass();
        if (i3 < 0 || i3 > (i = kt3Var2.b)) {
            lw.f("");
            throw null;
        }
        int i4 = kt3Var3.b;
        if (i4 != 0) {
            kt3Var2.b(i + i4);
            long[] jArr = kt3Var2.a;
            int i5 = kt3Var2.b;
            if (i3 != i5) {
                ix.x0(jArr, jArr, kt3Var3.b + i3, i3, i5);
            }
            ix.x0(kt3Var3.a, jArr, i3, 0, kt3Var3.b);
            kt3Var2.b += kt3Var3.b;
        }
        this.b = kt3Var2;
        this.e = qn2Var.e;
        this.d = qn2Var.d;
        this.c = qn2Var.c;
        this.f = qn2Var.f;
    }

    public final void a(int i) {
        int iH = this.d;
        int i2 = this.e;
        int i3 = i2;
        while (iH != i2) {
            i3 = iH;
            iH = m(i) <= m(iH) ? h(iH) : l(iH);
        }
        v(i, i3);
        if (i3 == i2) {
            this.d = i;
        } else if (m(i) <= m(i3)) {
            t(i3, i);
        } else {
            w(i3, i);
        }
        y(i3);
        while (i != this.d && f(k(i)) == 0) {
            int iK = k(k(i));
            if (k(i) == h(iK)) {
                int iL = l(iK);
                if (f(iL) == 0) {
                    s(iL, 1);
                    s(k(i), 1);
                    s(iK, 0);
                    i = iK;
                } else {
                    if (i == l(k(i))) {
                        i = k(i);
                        q(i);
                    }
                    s(k(i), 1);
                    s(iK, 0);
                    r(iK);
                }
            } else {
                int iH2 = h(iK);
                if (f(iH2) == 0) {
                    s(iH2, 1);
                    s(k(i), 1);
                    s(iK, 0);
                    i = iK;
                } else {
                    if (i == h(k(i))) {
                        i = k(i);
                        r(i);
                    }
                    s(k(i), 1);
                    s(iK, 0);
                    q(iK);
                }
            }
        }
        s(this.d, 1);
    }

    public final void b() {
        kt3 kt3Var;
        if (this.c == 0) {
            return;
        }
        dt3 dt3VarO = o();
        dt3VarO.b(p());
        int iP = p();
        int i = 0;
        int i2 = 0;
        while (true) {
            kt3Var = this.b;
            if (i >= iP) {
                break;
            }
            if (ql8.c(kt3Var.c(i * 4))) {
                i2++;
            }
            dt3VarO.a((i - i2) * 4);
            i++;
        }
        this.d = dt3VarO.c(this.d / 4);
        int i3 = 4;
        int i4 = 4;
        while (true) {
            int i5 = kt3Var.b;
            tt3 tt3Var = this.a;
            if (i3 >= i5) {
                kt3Var.d(i4, i5);
                int i6 = tt3Var.b;
                tt3Var.m(i6 - this.c, i6);
                this.c = 0;
                dt3VarO.b = 0;
                return;
            }
            long jC = kt3Var.c(i3);
            if (ql8.c(jC)) {
                i3 += 4;
            } else {
                if (i4 != i3) {
                    kt3Var.e((jC & (-2147483648L)) | ((long) dt3VarO.c(((int) (2147483647L & jC)) / 4)), i4);
                    long jC2 = kt3Var.c(i3 + 1);
                    kt3Var.e((((long) dt3VarO.c(((int) (jC2 >> 32)) / 4)) << 32) | (((long) dt3VarO.c(((int) (jC2 & 4294967295L)) / 4)) & 4294967295L), i4 + 1);
                    kt3Var.e(kt3Var.c(i3 + 2), i4 + 2);
                    kt3Var.e(kt3Var.c(i3 + 3), i4 + 3);
                    tt3Var.o(i4 / 4, tt3Var.g(i3 / 4));
                } else {
                    kt3Var.e((jC & (-2147483648L)) | ((long) dt3VarO.c(((int) (2147483647L & jC)) / 4)), i4);
                    long jC3 = kt3Var.c(i3 + 1);
                    kt3Var.e((((long) dt3VarO.c(((int) (jC3 >> 32)) / 4)) << 32) | (((long) dt3VarO.c(((int) (jC3 & 4294967295L)) / 4)) & 4294967295L), i4 + 1);
                }
                i3 += 4;
                i4 += 4;
            }
        }
    }

    public final void c() {
        if (p() <= 64 || this.c < p() / 2) {
            return;
        }
        b();
    }

    public final void d(int i) {
        int iK;
        int iH;
        int iK2;
        int iF = f(i);
        int iH2 = h(i);
        int i2 = this.e;
        if (iH2 == i2) {
            iH = l(i);
            iK = k(i);
            x(i, l(i));
            y(iK);
            y(i2);
        } else if (l(i) == i2) {
            iH = h(i);
            iK = k(i);
            x(i, h(i));
            y(iK);
            y(i2);
        } else {
            int iL = l(i);
            while (h(iL) != i2) {
                iL = h(iL);
            }
            int iF2 = f(iL);
            int iL2 = l(iL);
            if (k(iL) == i) {
                iK = iL;
            } else {
                iK = k(iL);
                x(iL, l(iL));
                w(iL, l(i));
                v(l(iL), iL);
            }
            t(iL, h(i));
            v(h(iL), iL);
            s(iL, f(i));
            u(this.b.c(i + 3), iL);
            x(i, iL);
            y(iK);
            y(iL);
            iF = iF2;
            iH = iL2;
        }
        if (iF == 1) {
            while (iH != this.d && f(iH) == 1) {
                if (iH == h(iK)) {
                    int iL3 = l(iK);
                    if (f(iL3) == 0) {
                        s(iL3, 1);
                        s(iK, 0);
                        q(iK);
                        iL3 = l(iK);
                    }
                    if (f(h(iL3)) == 1 && f(l(iL3)) == 1) {
                        s(iL3, 0);
                        iK2 = k(iK);
                        iH = iK;
                        iK = iK2;
                    } else {
                        if (f(l(iL3)) == 1) {
                            s(h(iL3), 1);
                            s(iL3, 0);
                            r(iL3);
                            iL3 = l(iK);
                        }
                        s(iL3, f(iK));
                        s(iK, 1);
                        s(l(iL3), 1);
                        q(iK);
                        iH = this.d;
                    }
                } else {
                    int iH3 = h(iK);
                    if (f(iH3) == 0) {
                        s(iH3, 1);
                        s(iK, 0);
                        r(iK);
                        iH3 = h(iK);
                    }
                    if (f(l(iH3)) == 1 && f(h(iH3)) == 1) {
                        s(iH3, 0);
                        iK2 = k(iK);
                        iH = iK;
                        iK = iK2;
                    } else {
                        if (f(h(iH3)) == 1) {
                            s(l(iH3), 1);
                            s(iH3, 0);
                            q(iH3);
                            iH3 = h(iK);
                        }
                        s(iH3, f(iK));
                        s(iK, 1);
                        s(h(iH3), 1);
                        r(iK);
                        iH = this.d;
                    }
                }
            }
            s(iH, 1);
        }
    }

    public final void e(int i) {
        kt3 kt3Var = this.b;
        kt3Var.e(kt3Var.c(i) | 2147483648L, i);
        this.c++;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qn2)) {
            return false;
        }
        int i = this.d + 3;
        kt3 kt3Var = this.b;
        long jC = kt3Var.c(i);
        qn2 qn2Var = (qn2) obj;
        kt3 kt3Var2 = qn2Var.b;
        if (jC != kt3Var2.c(qn2Var.d + 3) || p() - this.c != qn2Var.p() - qn2Var.c) {
            return false;
        }
        int i2 = 4;
        int i3 = 4;
        while (i2 < kt3Var.b && i3 < kt3Var2.b) {
            if (ql8.c(kt3Var.c(i2))) {
                i2 += 4;
            } else {
                if (!ql8.c(kt3Var2.c(i3))) {
                    if (kt3Var.c(i2 + 2) != kt3Var2.c(i3 + 2)) {
                        return false;
                    }
                    if (!qp2.o(this.a.g(i2 / 4), qn2Var.a.g(i3 / 4))) {
                        return false;
                    }
                    i2 += 4;
                }
                i3 += 4;
            }
        }
        return true;
    }

    public final int f(int i) {
        return !ql8.b(this.b.c(i)) ? 1 : 0;
    }

    public final int g(int i) {
        return (int) (n(i) & 2147483647L);
    }

    public final int h(int i) {
        return (int) (this.b.c(i + 1) >> 32);
    }

    public final int hashCode() {
        int i = 4;
        int iHashCode = 0;
        while (true) {
            kt3 kt3Var = this.b;
            if (i >= kt3Var.b) {
                return iHashCode;
            }
            if (!ql8.c(kt3Var.c(i))) {
                int iG = (g(i) + ((m(i) + (iHashCode * 31)) * 31)) * 31;
                Object objG = this.a.g(i / 4);
                iHashCode = iG + (objG != null ? objG.hashCode() : 0);
            }
            i += 4;
        }
    }

    public final int i(int i) {
        return (int) (this.b.c(i + 3) & 2147483647L);
    }

    public final int j(int i) {
        return ql8.d(this.b.c(i + 3));
    }

    public final int k(int i) {
        return (int) (this.b.c(i) & 2147483647L);
    }

    public final int l(int i) {
        return (int) (this.b.c(i + 1) & 4294967295L);
    }

    public final int m(int i) {
        return ql8.d(n(i));
    }

    public final long n(int i) {
        return this.b.c(i + 2);
    }

    public final dt3 o() {
        dt3 dt3Var = this.g;
        if (dt3Var != null) {
            return dt3Var;
        }
        dt3 dt3Var2 = new dt3();
        this.g = dt3Var2;
        return dt3Var2;
    }

    public final int p() {
        return this.b.b / 4;
    }

    public final void q(int i) {
        int iL = l(i);
        w(i, h(iL));
        int iH = h(iL);
        int i2 = this.e;
        if (iH != i2) {
            v(h(iL), i);
        }
        v(iL, k(i));
        if (k(i) == i2) {
            this.d = iL;
        } else if (h(k(i)) == i) {
            t(k(i), iL);
        } else {
            w(k(i), iL);
        }
        t(iL, i);
        v(i, iL);
        y(i);
        y(k(i));
    }

    public final void r(int i) {
        int iH = h(i);
        t(i, l(iH));
        int iL = l(iH);
        int i2 = this.e;
        if (iL != i2) {
            v(l(iH), i);
        }
        v(iH, k(i));
        if (k(i) == i2) {
            this.d = iH;
        } else if (l(k(i)) == i) {
            w(k(i), iH);
        } else {
            t(k(i), iH);
        }
        w(iH, i);
        v(i, iH);
        y(i);
        y(k(i));
    }

    public final void s(int i, int i2) {
        kt3 kt3Var = this.b;
        long jC = kt3Var.c(i);
        kt3Var.e(i2 == 0 ? jC | Long.MIN_VALUE : jC & Long.MAX_VALUE, i);
    }

    public final void t(int i, int i2) {
        int i3 = i + 1;
        kt3 kt3Var = this.b;
        kt3Var.e((((long) ((int) (kt3Var.c(i3) & 4294967295L))) & 4294967295L) | (((long) i2) << 32), i3);
    }

    public final void u(long j, int i) {
        this.b.e(j, i + 3);
    }

    public final void v(int i, int i2) {
        kt3 kt3Var = this.b;
        kt3Var.e((kt3Var.c(i) & (-2147483648L)) | ((long) i2), i);
    }

    public final void w(int i, int i2) {
        int i3 = i + 1;
        kt3 kt3Var = this.b;
        kt3Var.e((((long) ((int) (kt3Var.c(i3) >> 32))) << 32) | (((long) i2) & 4294967295L), i3);
    }

    public final void x(int i, int i2) {
        if (i == i2) {
            return;
        }
        int iK = k(i);
        int i3 = this.e;
        if (iK == i3) {
            this.d = i2;
        } else if (i == h(k(i))) {
            t(k(i), i2);
        } else {
            w(k(i), i2);
        }
        if (i2 == i3) {
            return;
        }
        v(i2, k(i));
    }

    public final void y(int i) {
        while (i != this.e) {
            long jC = this.b.c(i + 3);
            int iMin = Math.min(m(i), Math.min(j(h(i)), j(l(i))));
            int iMax = Math.max(g(i), Math.max(i(h(i)), i(l(i))));
            if (ql8.d(jC) == iMin && ((int) (jC & 2147483647L)) == iMax) {
                return;
            }
            u(ql8.a(iMin, iMax, false, false), i);
            i = k(i);
        }
    }
}
