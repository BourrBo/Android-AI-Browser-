package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class k76 implements Appendable {
    public final go2 k;
    public final ui4 l;
    public final kc6 m;
    public boolean n;
    public eh0 o;
    public long p;
    public zb6 q;
    public nu3 r;
    public gh4 s;

    public k76(l76 l76Var, eh0 eh0Var, go2 go2Var, int i) {
        nu3 nu3Var = null;
        eh0Var = (i & 2) != 0 ? null : eh0Var;
        this.k = (i & 8) != 0 ? null : go2Var;
        ui4 ui4Var = new ui4();
        ui4Var.k = l76Var;
        ui4Var.m = -1;
        ui4Var.n = -1;
        this.l = ui4Var;
        za6 za6Var = l76Var.l;
        List list = l76Var.k;
        this.m = za6Var != null ? new kc6(za6Var.a, true) : null;
        this.o = eh0Var != null ? new eh0(eh0Var) : null;
        this.p = l76Var.n;
        this.q = l76Var.o;
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            zm[] zmVarArr = new zm[size];
            for (int i2 = 0; i2 < size; i2++) {
                zmVarArr[i2] = (zm) list.get(i2);
            }
            nu3Var = new nu3(size, zmVarArr);
        }
        this.r = nu3Var;
    }

    public static void d(k76 k76Var, int i, int i2, CharSequence charSequence, int i3, boolean z, int i4) {
        if ((i4 & 16) != 0) {
            i3 = charSequence.length();
        }
        if ((i4 & 32) != 0) {
            z = false;
        }
        ui4 ui4Var = k76Var.l;
        if (i > i2) {
            ul2.a("Expected start=" + i + " <= end=" + i2);
        }
        if (i3 < 0) {
            ul2.a("Expected textStart=0 <= textEnd=" + i3);
        }
        int iO = et2.o(i, 0, ui4Var.length());
        int iO2 = et2.o(i2, 0, ui4Var.length());
        int iO3 = et2.o(0, 0, charSequence.length());
        int iO4 = et2.o(i3, 0, charSequence.length());
        k76Var.b(iO, iO2, iO4 - iO3, z);
        k76Var.l.a(iO, iO2, charSequence, iO3, iO4);
        k76Var.f(null);
        k76Var.s = null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022  */
    public static l76 h(k76 k76Var, long j, zb6 zb6Var, int i) {
        List list;
        if ((i & 1) != 0) {
            j = k76Var.p;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            zb6Var = k76Var.q;
        }
        zb6 zb6Var2 = zb6Var;
        nu3 nu3Var = k76Var.r;
        if (nu3Var != null) {
            List listF = nu3Var.f();
            if (((mu3) listF).isEmpty()) {
                list = null;
            } else {
                list = listF;
            }
        } else {
            list = null;
        }
        return new l76(k76Var.l.toString(), j2, zb6Var2, null, list, null, y68.c(k76Var), 8);
    }

    public final eh0 a() {
        eh0 eh0Var = this.o;
        if (eh0Var != null) {
            return eh0Var;
        }
        eh0 eh0Var2 = new eh0((eh0) null);
        this.o = eh0Var2;
        return eh0Var2;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence != null) {
            ui4 ui4Var = this.l;
            b(ui4Var.length(), ui4Var.length(), charSequence.length(), false);
            ui4Var.a(ui4Var.length(), ui4Var.length(), charSequence, 0, charSequence.length());
        }
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:302:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:303:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:309:0x04d5  */
    public final void b(int i, int i2, int i3, boolean z) {
        int i4;
        long j;
        int i5;
        int iD;
        int iC;
        long jA;
        int iD2;
        int i6;
        int iD3;
        char c;
        eh0 eh0VarA = a();
        if (i != i2 || i3 != 0) {
            int iMin = Math.min(i, i2);
            int iMax = Math.max(i, i2);
            int i7 = i3 - (iMax - iMin);
            cn0 cn0Var = null;
            int i8 = 0;
            boolean z2 = false;
            while (true) {
                nu3 nu3Var = (nu3) eh0VarA.l;
                if (i8 >= nu3Var.m) {
                    break;
                }
                cn0 cn0Var2 = (cn0) nu3Var.k[i8];
                int i9 = cn0Var2.a;
                if ((iMin > i9 || i9 > iMax) && ((iMin > (i4 = cn0Var2.b) || i4 > iMax) && ((iMin > i4 || i9 > iMin) && (iMax > i4 || i9 > iMax)))) {
                    if (i9 > iMax && !z2) {
                        eh0VarA.x(cn0Var, iMin, iMax, i7, z);
                        z2 = true;
                    }
                    if (z2) {
                        cn0Var2.a += i7;
                        cn0Var2.b += i7;
                    }
                    ((nu3) eh0VarA.m).b(cn0Var2);
                } else if (cn0Var == null) {
                    cn0Var = cn0Var2;
                } else {
                    cn0Var.b = cn0Var2.b;
                    cn0Var.d = cn0Var2.d;
                    cn0Var.e = cn0Var.e || cn0Var2.e;
                }
                i8++;
            }
            if (!z2) {
                eh0VarA.x(cn0Var, iMin, iMax, i7, z);
            }
            nu3 nu3Var2 = (nu3) eh0VarA.l;
            eh0VarA.l = (nu3) eh0VarA.m;
            eh0VarA.m = nu3Var2;
            nu3Var2.g();
        }
        go2 go2Var = this.k;
        if (go2Var != null) {
            go2Var.f(i, i2, i3);
        }
        this.p = i68.a(this.p, i, i2, i3);
        kc6 kc6Var = this.m;
        if (kc6Var != null) {
            qn2 qn2Var = kc6Var.b;
            kt3 kt3Var = qn2Var.b;
            if (!kc6Var.a) {
                ul2.c("This buffer is immutable");
            }
            int i10 = qn2Var.d;
            int i11 = qn2Var.e;
            if (i10 == i11) {
                return;
            }
            int i12 = i2 - i;
            int i13 = i3 - i12;
            char c2 = 2;
            if (i10 != i11 && kc6Var.c() < i13) {
                int iC2 = (kc6Var.c() - i13) + 1000;
                int i14 = kc6Var.c;
                dt3 dt3VarO = qn2Var.o();
                j = 2147483647L;
                int i15 = qn2Var.d;
                if (i15 != i11 && qn2Var.i(i15) >= i14 && qn2Var.j(qn2Var.d) <= Integer.MAX_VALUE) {
                    int iH = qn2Var.d;
                    char c3 = 0;
                    while (iH != i11) {
                        if (c3 != 0) {
                            if (c3 == 1) {
                                if (qn2Var.m(iH) <= Integer.MAX_VALUE && qn2Var.g(iH) >= i14) {
                                    dt3VarO.a(iH);
                                }
                                if (qn2Var.l(iH) != i11 && qn2Var.i(qn2Var.l(iH)) >= i14 && qn2Var.j(qn2Var.l(iH)) <= Integer.MAX_VALUE) {
                                    iH = qn2Var.l(iH);
                                    c3 = 0;
                                } else {
                                    c3 = 2;
                                }
                            } else if (c3 == c2) {
                                if (qn2Var.k(iH) != i11) {
                                    c3 = iH == qn2Var.h(qn2Var.k(iH)) ? (char) 1 : (char) 2;
                                }
                                iH = qn2Var.k(iH);
                            }
                        } else if (qn2Var.h(iH) != i11 && qn2Var.i(qn2Var.h(iH)) >= i14) {
                            iH = qn2Var.h(iH);
                            c3 = 0;
                        } else {
                            c3 = 1;
                        }
                        c2 = 2;
                    }
                }
                int i16 = dt3VarO.b;
                int i17 = i14;
                int i18 = 0;
                int i19 = 0;
                while (i18 < i16) {
                    int iC3 = dt3VarO.c(i18);
                    long jN = qn2Var.n(iC3);
                    int i20 = iC2;
                    int iD4 = ql8.d(jN) > kc6Var.c ? ql8.d(jN) + i20 : ql8.d(jN);
                    int i21 = (int) (jN & 2147483647L);
                    if (i21 > kc6Var.c) {
                        i21 += i20;
                    }
                    long jA2 = ql8.a(iD4, i21, ql8.b(jN), ql8.c(jN));
                    int iM = qn2Var.m(iC3);
                    kt3Var.e(jA2, iC3 + 2);
                    qn2Var.y(iC3);
                    int iD5 = ql8.d(jA2);
                    if (iD5 >= ((int) (jA2 & 2147483647L))) {
                        qn2Var.d(iC3);
                        qn2Var.e(iC3);
                        c = 65535;
                    } else {
                        c = 65535;
                        if (iD5 < i17 || iD5 > Integer.MAX_VALUE || (iD5 != iM && iM < i14)) {
                            qn2Var.d(iC3);
                            dt3VarO.e(i19, dt3VarO.c(i18));
                            i19++;
                        } else {
                            i17 = iD5;
                        }
                    }
                    i18++;
                    iC2 = i20;
                }
                int i22 = iC2;
                for (int i23 = 0; i23 < i19; i23++) {
                    int iC4 = dt3VarO.c(i23);
                    qn2Var.s(iC4, 0);
                    qn2Var.u(qn2Var.n(iC4), iC4);
                    qn2Var.t(iC4, i11);
                    qn2Var.w(iC4, i11);
                    qn2Var.a(iC4);
                }
                dt3VarO.b = 0;
                qn2Var.c();
                kc6Var.d += i22;
            } else {
                j = 2147483647L;
            }
            int i24 = kc6Var.c;
            if (i < i24 && i2 <= i24) {
                int i25 = i24 - i2;
                if (i25 != 0) {
                    int i26 = i24 - i25;
                    dt3 dt3VarO2 = qn2Var.o();
                    int i27 = qn2Var.d;
                    if (i27 != i11 && qn2Var.i(i27) >= i26 && qn2Var.j(qn2Var.d) <= i24) {
                        int iK = qn2Var.d;
                        loop3: while (true) {
                            char c4 = 0;
                            while (true) {
                                if (iK == i11) {
                                    break loop3;
                                }
                                if (c4 == 0) {
                                    if (qn2Var.h(iK) != i11 && qn2Var.i(qn2Var.h(iK)) >= i26) {
                                        iK = qn2Var.h(iK);
                                        break;
                                    }
                                    c4 = 1;
                                } else if (c4 == 1) {
                                    if (qn2Var.m(iK) <= i24 && qn2Var.g(iK) >= i26) {
                                        dt3VarO2.a(iK);
                                    }
                                    if (qn2Var.l(iK) != i11 && qn2Var.i(qn2Var.l(iK)) >= i26 && qn2Var.j(qn2Var.l(iK)) <= i24) {
                                        iK = qn2Var.l(iK);
                                        break;
                                    }
                                    c4 = 2;
                                } else if (c4 == 2) {
                                    if (qn2Var.k(iK) != i11) {
                                        c4 = iK == qn2Var.h(qn2Var.k(iK)) ? (char) 1 : (char) 2;
                                    }
                                    iK = qn2Var.k(iK);
                                }
                            }
                        }
                    }
                    int i28 = i26;
                    int i29 = 0;
                    int i30 = 0;
                    for (int i31 = dt3VarO2.b; i29 < i31; i31 = i6) {
                        int iC5 = dt3VarO2.c(i29);
                        long jN2 = qn2Var.n(iC5);
                        int i32 = i25;
                        if (ql8.d(jN2) == i26 && ql8.b(jN2)) {
                            iD3 = ql8.d(jN2);
                            i6 = i31;
                        } else {
                            int i33 = kc6Var.c;
                            i6 = i31;
                            int iD6 = ql8.d(jN2);
                            iD3 = (i26 > iD6 || iD6 > i33) ? ql8.d(jN2) : ql8.d(jN2) + kc6Var.c();
                        }
                        int iC6 = (int) (jN2 & j);
                        if (iC6 != i26 || ql8.c(jN2)) {
                            int i34 = kc6Var.c;
                            if (i26 <= iC6 && iC6 <= i34) {
                                iC6 += kc6Var.c();
                            }
                        }
                        long jA3 = ql8.a(iD3, iC6, ql8.b(jN2), ql8.c(jN2));
                        int iM2 = qn2Var.m(iC5);
                        kt3Var.e(jA3, iC5 + 2);
                        qn2Var.y(iC5);
                        int iD7 = ql8.d(jA3);
                        if (iD7 >= ((int) (jA3 & j))) {
                            qn2Var.d(iC5);
                            qn2Var.e(iC5);
                        } else if (iD7 < i28 || iD7 > i24 || (iD7 != iM2 && iM2 < i26)) {
                            qn2Var.d(iC5);
                            dt3VarO2.e(i30, dt3VarO2.c(i29));
                            i30++;
                        } else {
                            i28 = iD7;
                        }
                        i29++;
                        i25 = i32;
                    }
                    int i35 = i25;
                    for (int i36 = 0; i36 < i30; i36++) {
                        int iC7 = dt3VarO2.c(i36);
                        qn2Var.s(iC7, 0);
                        qn2Var.u(qn2Var.n(iC7), iC7);
                        qn2Var.t(iC7, i11);
                        qn2Var.w(iC7, i11);
                        qn2Var.a(iC7);
                    }
                    dt3VarO2.b = 0;
                    qn2Var.c();
                    kc6Var.c -= i35;
                    kc6Var.d -= i35;
                }
                kc6Var.b(i12);
            } else if (i >= i24 || i2 < i24) {
                int i37 = i - i24;
                if (i37 != 0) {
                    int i38 = kc6Var.d;
                    int i39 = i38 + i37;
                    dt3 dt3VarO3 = qn2Var.o();
                    int i40 = qn2Var.d;
                    if (i40 != i11 && qn2Var.i(i40) >= i38 && qn2Var.j(qn2Var.d) <= i39) {
                        int iK2 = qn2Var.d;
                        loop7: while (true) {
                            char c5 = 0;
                            while (true) {
                                if (iK2 == i11) {
                                    break loop7;
                                }
                                if (c5 == 0) {
                                    if (qn2Var.h(iK2) != i11 && qn2Var.i(qn2Var.h(iK2)) >= i38) {
                                        iK2 = qn2Var.h(iK2);
                                        break;
                                    }
                                    c5 = 1;
                                } else if (c5 == 1) {
                                    if (qn2Var.m(iK2) <= i39 && qn2Var.g(iK2) >= i38) {
                                        dt3VarO3.a(iK2);
                                    }
                                    if (qn2Var.l(iK2) != i11 && qn2Var.i(qn2Var.l(iK2)) >= i38 && qn2Var.j(qn2Var.l(iK2)) <= i39) {
                                        iK2 = qn2Var.l(iK2);
                                        break;
                                    }
                                    c5 = 2;
                                } else if (c5 == 2) {
                                    if (qn2Var.k(iK2) != i11) {
                                        c5 = iK2 == qn2Var.h(qn2Var.k(iK2)) ? (char) 1 : (char) 2;
                                    }
                                    iK2 = qn2Var.k(iK2);
                                }
                            }
                        }
                    }
                    int i41 = i38;
                    int i42 = 0;
                    int i43 = 0;
                    for (int i44 = dt3VarO3.b; i42 < i44; i44 = i5) {
                        int iC8 = dt3VarO3.c(i42);
                        long jN3 = qn2Var.n(iC8);
                        int i45 = i37;
                        if (ql8.d(jN3) == i39 && ql8.b(jN3)) {
                            iD = ql8.d(jN3) - kc6Var.c();
                            i5 = i44;
                        } else {
                            int i46 = kc6Var.d;
                            i5 = i44;
                            int iD8 = ql8.d(jN3);
                            iD = (i46 > iD8 || iD8 >= i39) ? ql8.d(jN3) : ql8.d(jN3) - kc6Var.c();
                        }
                        int i47 = (int) (jN3 & j);
                        if (i47 != i39 || ql8.c(jN3)) {
                            if (kc6Var.d <= i47 && i47 < i39) {
                                iC = kc6Var.c();
                            }
                            jA = ql8.a(iD, i47, ql8.b(jN3), ql8.c(jN3));
                            int iM3 = qn2Var.m(iC8);
                            kt3Var.e(jA, iC8 + 2);
                            qn2Var.y(iC8);
                            iD2 = ql8.d(jA);
                            if (iD2 >= ((int) (jA & j))) {
                                qn2Var.d(iC8);
                                qn2Var.e(iC8);
                            } else if (iD2 >= i41 || iD2 > i39 || (iD2 != iM3 && iM3 < i38)) {
                                qn2Var.d(iC8);
                                dt3VarO3.e(i43, dt3VarO3.c(i42));
                                i43++;
                            } else {
                                i41 = iD2;
                            }
                            i42++;
                            i37 = i45;
                        } else {
                            iC = kc6Var.c();
                        }
                        i47 -= iC;
                        jA = ql8.a(iD, i47, ql8.b(jN3), ql8.c(jN3));
                        int iM4 = qn2Var.m(iC8);
                        kt3Var.e(jA, iC8 + 2);
                        qn2Var.y(iC8);
                        iD2 = ql8.d(jA);
                        if (iD2 >= ((int) (jA & j))) {
                            qn2Var.d(iC8);
                            qn2Var.e(iC8);
                        } else if (iD2 >= i41) {
                            qn2Var.d(iC8);
                            dt3VarO3.e(i43, dt3VarO3.c(i42));
                            i43++;
                        } else {
                            qn2Var.d(iC8);
                            dt3VarO3.e(i43, dt3VarO3.c(i42));
                            i43++;
                        }
                        i42++;
                        i37 = i45;
                    }
                    int i48 = i37;
                    for (int i49 = 0; i49 < i43; i49++) {
                        int iC9 = dt3VarO3.c(i49);
                        qn2Var.s(iC9, 0);
                        qn2Var.u(qn2Var.n(iC9), iC9);
                        qn2Var.t(iC9, i11);
                        qn2Var.w(iC9, i11);
                        qn2Var.a(iC9);
                    }
                    dt3VarO3.b = 0;
                    qn2Var.c();
                    kc6Var.c += i48;
                    kc6Var.d += i48;
                }
                kc6Var.a(i12);
            } else {
                kc6Var.b(i24 - i);
                kc6Var.a(i2 - i24);
            }
            kc6Var.c += i3;
        }
    }

    public final void c(int i, String str, int i2) {
        d(this, i, i2, str, str.length(), false, 32);
    }

    public final void e(int i, int i2, List list) {
        ui4 ui4Var = this.l;
        if (i < 0 || i > ui4Var.length()) {
            lw.f(ps4.g(i, ui4Var.length(), "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > ui4Var.length()) {
            lw.f(ps4.g(i2, ui4Var.length(), "end (", ") offset is outside of text region "));
            return;
        }
        if (i >= i2) {
            lw.n(ps4.g(i, i2, "Do not set reversed or empty range: ", " > "));
            return;
        }
        f(new zb6(fo2.d(i, i2)));
        nu3 nu3Var = this.r;
        if (nu3Var != null) {
            nu3Var.g();
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        if (this.r == null) {
            this.r = new nu3(0, new zm[16]);
        }
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            zm zmVar = (zm) list.get(i3);
            nu3 nu3Var2 = this.r;
            if (nu3Var2 != null) {
                nu3Var2.b(zm.a(zmVar, null, zmVar.b + i, zmVar.c + i, 9));
            }
        }
    }

    public final void f(zb6 zb6Var) {
        if (zb6Var != null && !zb6.d(zb6Var.a)) {
            this.q = zb6Var;
            return;
        }
        this.q = null;
        nu3 nu3Var = this.r;
        if (nu3Var != null) {
            nu3Var.g();
        }
    }

    public final void g(long j) {
        long jD = fo2.d(0, this.l.length());
        if (!zb6.a(jD, j)) {
            ul2.a("Expected " + zb6.i(j) + " to be in " + zb6.i(jD));
        }
        this.p = j;
        this.s = null;
    }

    public final String toString() {
        return this.l.toString();
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        ui4 ui4Var = this.l;
        b(ui4Var.length(), ui4Var.length(), 1, false);
        int length = ui4Var.length();
        int length2 = ui4Var.length();
        String strValueOf = String.valueOf(c);
        ui4Var.a(length, length2, strValueOf, 0, strValueOf.length());
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        if (charSequence != null) {
            ui4 ui4Var = this.l;
            b(ui4Var.length(), ui4Var.length(), i2 - i, false);
            int length = ui4Var.length();
            int length2 = ui4Var.length();
            CharSequence charSequenceSubSequence = charSequence.subSequence(i, i2);
            ui4Var.a(length, length2, charSequenceSubSequence, 0, charSequenceSubSequence.length());
        }
        return this;
    }
}
