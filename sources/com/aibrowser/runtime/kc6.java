package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kc6 {
    public final boolean a;
    public final qn2 b;
    public int c;
    public int d;

    public kc6(kc6 kc6Var, boolean z) {
        qn2 qn2Var;
        this.a = z;
        if (kc6Var != null) {
            qn2 qn2Var2 = kc6Var.b;
            qn2Var2.b();
            qn2Var = new qn2(qn2Var2);
        } else {
            qn2Var = new qn2(null);
        }
        this.b = qn2Var;
        if (kc6Var != null) {
            this.c = kc6Var.c;
            this.d = kc6Var.d;
        } else {
            this.c = 0;
            this.d = 1000;
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00df  */
    public final void a(int i) {
        int iD;
        int i2;
        if (i == 0) {
            return;
        }
        int i3 = this.d;
        int i4 = i3 + i;
        qn2 qn2Var = this.b;
        dt3 dt3VarO = qn2Var.o();
        int i5 = qn2Var.e;
        int i6 = qn2Var.d;
        if (i6 != i5 && qn2Var.i(i6) >= i3 && qn2Var.j(qn2Var.d) <= i4) {
            int iK = qn2Var.d;
            loop0: while (true) {
                char c = 0;
                while (true) {
                    if (iK == i5) {
                        break loop0;
                    }
                    if (c == 0) {
                        if (qn2Var.h(iK) != i5 && qn2Var.i(qn2Var.h(iK)) >= i3) {
                            iK = qn2Var.h(iK);
                            break;
                        }
                        c = 1;
                    } else if (c == 1) {
                        if (qn2Var.m(iK) <= i4 && qn2Var.g(iK) >= i3) {
                            dt3VarO.a(iK);
                        }
                        if (qn2Var.l(iK) != i5 && qn2Var.i(qn2Var.l(iK)) >= i3 && qn2Var.j(qn2Var.l(iK)) <= i4) {
                            iK = qn2Var.l(iK);
                            break;
                        }
                        c = 2;
                    } else if (c == 2) {
                        if (qn2Var.k(iK) != i5) {
                            c = iK == qn2Var.h(qn2Var.k(iK)) ? (char) 1 : (char) 2;
                        }
                        iK = qn2Var.k(iK);
                    }
                }
            }
        }
        int i7 = dt3VarO.b;
        int i8 = i3;
        int i9 = 0;
        int i10 = 0;
        while (i9 < i7) {
            int iC = dt3VarO.c(i9);
            long jN = qn2Var.n(iC);
            int iD2 = ql8.d(jN);
            int i11 = this.d;
            if (iD2 != i11) {
                int iD3 = ql8.d(jN);
                if (i11 > iD3 || iD3 > i4) {
                    iD = ql8.d(jN);
                } else if (ql8.b(jN)) {
                    iD = this.c;
                } else {
                    iD = i4;
                }
            } else {
                iD = i4;
            }
            int i12 = i9;
            int i13 = (int) (jN & 2147483647L);
            int i14 = this.d;
            if (i13 == i14) {
                i13 = i4;
            } else if (i14 <= i13 && i13 <= i4) {
                if (ql8.c(jN)) {
                    i13 = i4;
                } else {
                    i13 = this.c;
                }
            }
            long jA = (iD >= i13 || (iD == this.c && i13 == i4)) ? ql8.a(iD, iD, false, false) : ql8.a(iD, i13, ql8.b(jN), ql8.c(jN));
            int iM = qn2Var.m(iC);
            qn2Var.b.e(jA, iC + 2);
            qn2Var.y(iC);
            int iD4 = ql8.d(jA);
            if (iD4 >= ((int) (jA & 2147483647L))) {
                qn2Var.d(iC);
                qn2Var.e(iC);
            } else {
                if (iD4 < i8 || iD4 > i4 || (iD4 != iM && iM < i3)) {
                    qn2Var.d(iC);
                    i2 = i12;
                    dt3VarO.e(i10, dt3VarO.c(i2));
                    i10++;
                } else {
                    i8 = iD4;
                }
                i9 = i2 + 1;
            }
            i2 = i12;
            i9 = i2 + 1;
        }
        for (int i15 = 0; i15 < i10; i15++) {
            int iC2 = dt3VarO.c(i15);
            qn2Var.s(iC2, 0);
            qn2Var.u(qn2Var.n(iC2), iC2);
            qn2Var.t(iC2, i5);
            qn2Var.w(iC2, i5);
            qn2Var.a(iC2);
        }
        dt3VarO.b = 0;
        qn2Var.c();
        this.d += i;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e2  */
    public final void b(int i) {
        int iD;
        int i2;
        if (i == 0) {
            return;
        }
        int i3 = this.c;
        int i4 = i3 - i;
        qn2 qn2Var = this.b;
        dt3 dt3VarO = qn2Var.o();
        int i5 = qn2Var.e;
        int i6 = qn2Var.d;
        if (i6 != i5 && qn2Var.i(i6) >= i4 && qn2Var.j(qn2Var.d) <= i3) {
            int iK = qn2Var.d;
            loop0: while (true) {
                char c = 0;
                while (true) {
                    if (iK == i5) {
                        break loop0;
                    }
                    if (c == 0) {
                        if (qn2Var.h(iK) != i5 && qn2Var.i(qn2Var.h(iK)) >= i4) {
                            iK = qn2Var.h(iK);
                            break;
                        }
                        c = 1;
                    } else if (c == 1) {
                        if (qn2Var.m(iK) <= i3 && qn2Var.g(iK) >= i4) {
                            dt3VarO.a(iK);
                        }
                        if (qn2Var.l(iK) != i5 && qn2Var.i(qn2Var.l(iK)) >= i4 && qn2Var.j(qn2Var.l(iK)) <= i3) {
                            iK = qn2Var.l(iK);
                            break;
                        }
                        c = 2;
                    } else if (c == 2) {
                        if (qn2Var.k(iK) != i5) {
                            c = iK == qn2Var.h(qn2Var.k(iK)) ? (char) 1 : (char) 2;
                        }
                        iK = qn2Var.k(iK);
                    }
                }
            }
        }
        int i7 = dt3VarO.b;
        int i8 = i4;
        int i9 = 0;
        int i10 = 0;
        while (i9 < i7) {
            int iC = dt3VarO.c(i9);
            long jN = qn2Var.n(iC);
            int iD2 = ql8.d(jN);
            int i11 = this.c;
            if (iD2 != i11) {
                int iD3 = ql8.d(jN);
                if (i4 > iD3 || iD3 >= i11) {
                    iD = ql8.d(jN);
                } else if (ql8.b(jN)) {
                    iD = i4;
                } else {
                    iD = this.d;
                }
            } else {
                iD = i4;
            }
            int i12 = i9;
            int i13 = (int) (jN & 2147483647L);
            int i14 = this.c;
            if (i13 == i14) {
                i13 = i4;
            } else if (i4 <= i13 && i13 < i14) {
                if (ql8.c(jN)) {
                    i13 = this.d;
                } else {
                    i13 = i4;
                }
            }
            long jA = (iD >= i13 || (iD == i4 && i13 == this.d)) ? ql8.a(iD, iD, false, false) : ql8.a(iD, i13, ql8.b(jN), ql8.c(jN));
            int iM = qn2Var.m(iC);
            qn2Var.b.e(jA, iC + 2);
            qn2Var.y(iC);
            int iD4 = ql8.d(jA);
            if (iD4 >= ((int) (jA & 2147483647L))) {
                qn2Var.d(iC);
                qn2Var.e(iC);
            } else {
                if (iD4 < i8 || iD4 > i3 || (iD4 != iM && iM < i4)) {
                    qn2Var.d(iC);
                    i2 = i12;
                    dt3VarO.e(i10, dt3VarO.c(i2));
                    i10++;
                } else {
                    i8 = iD4;
                }
                i9 = i2 + 1;
            }
            i2 = i12;
            i9 = i2 + 1;
        }
        for (int i15 = 0; i15 < i10; i15++) {
            int iC2 = dt3VarO.c(i15);
            qn2Var.s(iC2, 0);
            qn2Var.u(qn2Var.n(iC2), iC2);
            qn2Var.t(iC2, i5);
            qn2Var.w(iC2, i5);
            qn2Var.a(iC2);
        }
        dt3VarO.b = 0;
        qn2Var.c();
        this.c -= i;
    }

    public final int c() {
        return this.d - this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kc6)) {
            return false;
        }
        kc6 kc6Var = (kc6) obj;
        if (this.c == kc6Var.c && this.d == kc6Var.d) {
            return this.b.equals(kc6Var.b);
        }
        return false;
    }

    public final int hashCode() {
        return (((this.b.hashCode() * 31) + this.c) * 31) + this.d;
    }
}
