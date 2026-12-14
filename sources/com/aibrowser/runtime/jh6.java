package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class jh6 {
    public static final jh6 e = new jh6(0, 0, new Object[0], null);
    public int a;
    public int b;
    public final lr0 c;
    public Object[] d;

    public jh6(int i, int i2, Object[] objArr, lr0 lr0Var) {
        this.a = i;
        this.b = i2;
        this.c = lr0Var;
        this.d = objArr;
    }

    public static jh6 j(int i, Object obj, Object obj2, int i2, Object obj3, Object obj4, int i3, lr0 lr0Var) {
        if (i3 > 30) {
            return new jh6(0, 0, new Object[]{obj, obj2, obj3, obj4}, lr0Var);
        }
        int iW = ip2.w(i, i3);
        int iW2 = ip2.w(i2, i3);
        if (iW != iW2) {
            return new jh6((1 << iW) | (1 << iW2), 0, iW < iW2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, lr0Var);
        }
        return new jh6(0, 1 << iW, new Object[]{j(i, obj, obj2, i2, obj3, obj4, i3 + 5, lr0Var)}, lr0Var);
    }

    public final Object[] a(int i, int i2, int i3, Object obj, Object obj2, int i4, lr0 lr0Var) {
        Object obj3 = this.d[i];
        jh6 jh6VarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, x(i), i3, obj, obj2, i4 + 5, lr0Var);
        int iT = t(i2);
        int i5 = iT + 1;
        Object[] objArr = this.d;
        Object[] objArr2 = new Object[objArr.length - 1];
        ix.A0(objArr, objArr2, 0, i, 6);
        ix.y0(objArr, objArr2, i, i + 2, i5);
        objArr2[iT - 1] = jh6VarJ;
        ix.y0(objArr, objArr2, iT, i5, objArr.length);
        return objArr2;
    }

    public final int b() {
        if (this.b == 0) {
            return this.d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.a);
        int length = this.d.length;
        for (int i = iBitCount * 2; i < length; i++) {
            iBitCount += s(i).b();
        }
        return iBitCount;
    }

    public final boolean c(Object obj) {
        wn2 wn2VarJ = et2.J(et2.R(0, this.d.length), 2);
        int i = wn2VarJ.k;
        int i2 = wn2VarJ.l;
        int i3 = wn2VarJ.m;
        if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
            while (!qp2.o(obj, this.d[i])) {
                if (i != i2) {
                    i += i3;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(int i, int i2, Object obj) {
        int iW = 1 << ip2.w(i, i2);
        if (h(iW)) {
            return qp2.o(obj, this.d[f(iW)]);
        }
        if (!i(iW)) {
            return false;
        }
        jh6 jh6VarS = s(t(iW));
        return i2 == 30 ? jh6VarS.c(obj) : jh6VarS.d(i, i2 + 5, obj);
    }

    public final boolean e(jh6 jh6Var) {
        if (this == jh6Var) {
            return true;
        }
        if (this.b == jh6Var.b && this.a == jh6Var.a) {
            int length = this.d.length;
            for (int i = 0; i < length; i++) {
                if (this.d[i] == jh6Var.d[i]) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f(int i) {
        return Integer.bitCount(this.a & (i - 1)) * 2;
    }

    public final Object g(int i, int i2, Object obj) {
        int iW = 1 << ip2.w(i, i2);
        if (h(iW)) {
            int iF = f(iW);
            if (qp2.o(obj, this.d[iF])) {
                return x(iF);
            }
            return null;
        }
        if (!i(iW)) {
            return null;
        }
        jh6 jh6VarS = s(t(iW));
        if (i2 != 30) {
            return jh6VarS.g(i, i2 + 5, obj);
        }
        wn2 wn2VarJ = et2.J(et2.R(0, jh6VarS.d.length), 2);
        int i3 = wn2VarJ.k;
        int i4 = wn2VarJ.l;
        int i5 = wn2VarJ.m;
        if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
            return null;
        }
        while (!qp2.o(obj, jh6VarS.d[i3])) {
            if (i3 == i4) {
                return null;
            }
            i3 += i5;
        }
        return jh6VarS.x(i3);
    }

    public final boolean h(int i) {
        return (this.a & i) != 0;
    }

    public final boolean i(int i) {
        return (this.b & i) != 0;
    }

    public final jh6 k(int i, yl4 yl4Var) {
        yl4Var.e(yl4Var.o - 1);
        yl4Var.m = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != yl4Var.k) {
            return new jh6(0, 0, ip2.F(i, objArr), yl4Var.k);
        }
        this.d = ip2.F(i, objArr);
        return this;
    }

    public final jh6 l(int i, Object obj, Object obj2, int i2, yl4 yl4Var) {
        yl4 yl4Var2;
        jh6 jh6VarL;
        int iW = 1 << ip2.w(i, i2);
        boolean zH = h(iW);
        lr0 lr0Var = this.c;
        if (zH) {
            int iF = f(iW);
            if (!qp2.o(obj, this.d[iF])) {
                yl4Var.e(yl4Var.o + 1);
                lr0 lr0Var2 = yl4Var.k;
                if (lr0Var != lr0Var2) {
                    return new jh6(this.a ^ iW, this.b | iW, a(iF, iW, i, obj, obj2, i2, lr0Var2), lr0Var2);
                }
                this.d = a(iF, iW, i, obj, obj2, i2, lr0Var2);
                this.a ^= iW;
                this.b |= iW;
                return this;
            }
            yl4Var.m = x(iF);
            if (x(iF) == obj2) {
                return this;
            }
            if (lr0Var == yl4Var.k) {
                this.d[iF + 1] = obj2;
                return this;
            }
            yl4Var.n++;
            Object[] objArr = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            objArrCopyOf[iF + 1] = obj2;
            return new jh6(this.a, this.b, objArrCopyOf, yl4Var.k);
        }
        if (!i(iW)) {
            yl4Var.e(yl4Var.o + 1);
            lr0 lr0Var3 = yl4Var.k;
            int iF2 = f(iW);
            Object[] objArr2 = this.d;
            if (lr0Var != lr0Var3) {
                return new jh6(this.a | iW, this.b, ip2.x(objArr2, iF2, obj, obj2), lr0Var3);
            }
            this.d = ip2.x(objArr2, iF2, obj, obj2);
            this.a |= iW;
            return this;
        }
        int iT = t(iW);
        jh6 jh6VarS = s(iT);
        if (i2 == 30) {
            wn2 wn2VarJ = et2.J(et2.R(0, jh6VarS.d.length), 2);
            int i3 = wn2VarJ.k;
            int i4 = wn2VarJ.l;
            int i5 = wn2VarJ.m;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (!qp2.o(obj, jh6VarS.d[i3])) {
                        if (i3 == i4) {
                            yl4Var.e(yl4Var.o + 1);
                            jh6VarL = new jh6(0, 0, ip2.x(jh6VarS.d, 0, obj, obj2), yl4Var.k);
                            break;
                        }
                        i3 += i5;
                    } else {
                        yl4Var.m = jh6VarS.x(i3);
                        if (jh6VarS.c != yl4Var.k) {
                            yl4Var.n++;
                            Object[] objArr3 = jh6VarS.d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length);
                            objArrCopyOf2[i3 + 1] = obj2;
                            jh6VarL = new jh6(0, 0, objArrCopyOf2, yl4Var.k);
                            break;
                        }
                        jh6VarS.d[i3 + 1] = obj2;
                        jh6VarL = jh6VarS;
                        break;
                    }
                }
            } else {
                yl4Var.e(yl4Var.o + 1);
                jh6VarL = new jh6(0, 0, ip2.x(jh6VarS.d, 0, obj, obj2), yl4Var.k);
                break;
            }
            yl4Var2 = yl4Var;
        } else {
            yl4Var2 = yl4Var;
            jh6VarL = jh6VarS.l(i, obj, obj2, i2 + 5, yl4Var2);
        }
        return jh6VarS == jh6VarL ? this : r(iT, jh6VarL, yl4Var2.k);
    }

    public final jh6 m(jh6 jh6Var, int i, vc1 vc1Var, yl4 yl4Var) {
        jh6 jh6Var2;
        Object[] objArr;
        jh6 jh6VarJ;
        if (this == jh6Var) {
            vc1Var.a += b();
            return this;
        }
        int i2 = 0;
        if (i > 30) {
            lr0 lr0Var = yl4Var.k;
            int i3 = jh6Var.b;
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + jh6Var.d.length);
            int length = this.d.length;
            wn2 wn2VarJ = et2.J(et2.R(0, jh6Var.d.length), 2);
            int i4 = wn2VarJ.k;
            int i5 = wn2VarJ.l;
            int i6 = wn2VarJ.m;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (c(jh6Var.d[i4])) {
                        vc1Var.a++;
                    } else {
                        Object[] objArr3 = jh6Var.d;
                        objArrCopyOf[length] = objArr3[i4];
                        objArrCopyOf[length + 1] = objArr3[i4 + 1];
                        length += 2;
                    }
                    if (i4 == i5) {
                        break;
                    }
                    i4 += i6;
                }
            }
            if (length != this.d.length) {
                if (length == jh6Var.d.length) {
                    return jh6Var;
                }
                return length == objArrCopyOf.length ? new jh6(0, 0, objArrCopyOf, lr0Var) : new jh6(0, 0, Arrays.copyOf(objArrCopyOf, length), lr0Var);
            }
        } else {
            int i7 = this.b | jh6Var.b;
            int i8 = this.a;
            int i9 = jh6Var.a;
            int i10 = (i8 ^ i9) & (~i7);
            int i11 = i8 & i9;
            int i12 = i10;
            while (i11 != 0) {
                int iLowestOneBit = Integer.lowestOneBit(i11);
                if (qp2.o(this.d[f(iLowestOneBit)], jh6Var.d[jh6Var.f(iLowestOneBit)])) {
                    i12 |= iLowestOneBit;
                } else {
                    i7 |= iLowestOneBit;
                }
                i11 ^= iLowestOneBit;
            }
            if ((i7 & i12) != 0) {
                ur4.b("Check failed.");
            }
            if (qp2.o(this.c, yl4Var.k) && this.a == i12 && this.b == i7) {
                jh6Var2 = this;
            } else {
                jh6Var2 = new jh6(i12, i7, new Object[Integer.bitCount(i7) + (Integer.bitCount(i12) * 2)], null);
            }
            int i13 = i7;
            int i14 = 0;
            while (i13 != 0) {
                int iLowestOneBit2 = Integer.lowestOneBit(i13);
                Object[] objArr4 = jh6Var2.d;
                int length2 = (objArr4.length - 1) - i14;
                if (i(iLowestOneBit2)) {
                    jh6VarJ = s(t(iLowestOneBit2));
                    if (jh6Var.i(iLowestOneBit2)) {
                        jh6VarJ = jh6VarJ.m(jh6Var.s(jh6Var.t(iLowestOneBit2)), i + 5, vc1Var, yl4Var);
                        objArr = objArr4;
                    } else if (jh6Var.h(iLowestOneBit2)) {
                        int iF = jh6Var.f(iLowestOneBit2);
                        Object obj = jh6Var.d[iF];
                        Object objX = jh6Var.x(iF);
                        int i15 = yl4Var.o;
                        objArr = objArr4;
                        jh6VarJ = jh6VarJ.l(obj != null ? obj.hashCode() : i2, obj, objX, i + 5, yl4Var);
                        if (yl4Var.o == i15) {
                            vc1Var.a++;
                        }
                    } else {
                        objArr = objArr4;
                    }
                } else {
                    objArr = objArr4;
                    if (jh6Var.i(iLowestOneBit2)) {
                        jh6 jh6VarS = jh6Var.s(jh6Var.t(iLowestOneBit2));
                        if (h(iLowestOneBit2)) {
                            int iF2 = f(iLowestOneBit2);
                            Object obj2 = this.d[iF2];
                            int i16 = i + 5;
                            if (jh6VarS.d(obj2 != null ? obj2.hashCode() : 0, i16, obj2)) {
                                vc1Var.a++;
                                jh6VarJ = jh6VarS;
                            } else {
                                jh6VarJ = jh6VarS.l(obj2 != null ? obj2.hashCode() : 0, obj2, x(iF2), i16, yl4Var);
                            }
                        } else {
                            jh6VarJ = jh6VarS;
                        }
                    } else {
                        int iF3 = f(iLowestOneBit2);
                        Object obj3 = this.d[iF3];
                        Object objX2 = x(iF3);
                        int iF4 = jh6Var.f(iLowestOneBit2);
                        Object obj4 = jh6Var.d[iF4];
                        jh6VarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, objX2, obj4 != null ? obj4.hashCode() : 0, obj4, jh6Var.x(iF4), i + 5, yl4Var.k);
                    }
                }
                objArr[length2] = jh6VarJ;
                i14++;
                i13 ^= iLowestOneBit2;
                i2 = 0;
            }
            int i17 = 0;
            while (i12 != 0) {
                int iLowestOneBit3 = Integer.lowestOneBit(i12);
                int i18 = i17 * 2;
                if (jh6Var.h(iLowestOneBit3)) {
                    int iF5 = jh6Var.f(iLowestOneBit3);
                    Object[] objArr5 = jh6Var2.d;
                    objArr5[i18] = jh6Var.d[iF5];
                    objArr5[i18 + 1] = jh6Var.x(iF5);
                    if (h(iLowestOneBit3)) {
                        vc1Var.a++;
                    }
                } else {
                    int iF6 = f(iLowestOneBit3);
                    Object[] objArr6 = jh6Var2.d;
                    objArr6[i18] = this.d[iF6];
                    objArr6[i18 + 1] = x(iF6);
                }
                i17++;
                i12 ^= iLowestOneBit3;
            }
            if (!e(jh6Var2)) {
                return jh6Var.e(jh6Var2) ? jh6Var : jh6Var2;
            }
        }
        return this;
    }

    public final jh6 n(int i, Object obj, int i2, yl4 yl4Var) {
        jh6 jh6VarN;
        int iW = 1 << ip2.w(i, i2);
        if (h(iW)) {
            int iF = f(iW);
            if (qp2.o(obj, this.d[iF])) {
                return p(iF, iW, yl4Var);
            }
        } else if (i(iW)) {
            int iT = t(iW);
            jh6 jh6VarS = s(iT);
            if (i2 == 30) {
                wn2 wn2VarJ = et2.J(et2.R(0, jh6VarS.d.length), 2);
                int i3 = wn2VarJ.k;
                int i4 = wn2VarJ.l;
                int i5 = wn2VarJ.m;
                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                    while (true) {
                        if (!qp2.o(obj, jh6VarS.d[i3])) {
                            if (i3 == i4) {
                                jh6VarN = jh6VarS;
                                break;
                            }
                            i3 += i5;
                        } else {
                            jh6VarN = jh6VarS.k(i3, yl4Var);
                            break;
                        }
                    }
                } else {
                    jh6VarN = jh6VarS;
                    break;
                }
            } else {
                jh6VarN = jh6VarS.n(i, obj, i2 + 5, yl4Var);
            }
            return q(jh6VarS, jh6VarN, iT, iW, yl4Var.k);
        }
        return this;
    }

    public final jh6 o(int i, Object obj, Object obj2, int i2, yl4 yl4Var) {
        yl4 yl4Var2;
        jh6 jh6VarO;
        int iW = 1 << ip2.w(i, i2);
        if (h(iW)) {
            int iF = f(iW);
            return (qp2.o(obj, this.d[iF]) && qp2.o(obj2, x(iF))) ? p(iF, iW, yl4Var) : this;
        }
        if (!i(iW)) {
            return this;
        }
        int iT = t(iW);
        jh6 jh6VarS = s(iT);
        if (i2 == 30) {
            wn2 wn2VarJ = et2.J(et2.R(0, jh6VarS.d.length), 2);
            int i3 = wn2VarJ.k;
            int i4 = wn2VarJ.l;
            int i5 = wn2VarJ.m;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (!qp2.o(obj, jh6VarS.d[i3]) || !qp2.o(obj2, jh6VarS.x(i3))) {
                        if (i3 == i4) {
                            jh6VarO = jh6VarS;
                            break;
                        }
                        i3 += i5;
                    } else {
                        jh6VarO = jh6VarS.k(i3, yl4Var);
                        break;
                    }
                }
            } else {
                jh6VarO = jh6VarS;
                break;
            }
            yl4Var2 = yl4Var;
        } else {
            yl4Var2 = yl4Var;
            jh6VarO = jh6VarS.o(i, obj, obj2, i2 + 5, yl4Var2);
        }
        return q(jh6VarS, jh6VarO, iT, iW, yl4Var2.k);
    }

    public final jh6 p(int i, int i2, yl4 yl4Var) {
        yl4Var.e(yl4Var.o - 1);
        yl4Var.m = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != yl4Var.k) {
            return new jh6(i2 ^ this.a, this.b, ip2.F(i, objArr), yl4Var.k);
        }
        this.d = ip2.F(i, objArr);
        this.a ^= i2;
        return this;
    }

    public final jh6 q(jh6 jh6Var, jh6 jh6Var2, int i, int i2, lr0 lr0Var) {
        lr0 lr0Var2 = this.c;
        if (jh6Var2 != null) {
            return (lr0Var2 == lr0Var || jh6Var != jh6Var2) ? r(i, jh6Var2, lr0Var) : this;
        }
        Object[] objArr = this.d;
        if (objArr.length == 1) {
            return null;
        }
        if (lr0Var2 != lr0Var) {
            return new jh6(this.a, this.b ^ i2, ip2.G(i, objArr), lr0Var);
        }
        this.d = ip2.G(i, objArr);
        this.b ^= i2;
        return this;
    }

    public final jh6 r(int i, jh6 jh6Var, lr0 lr0Var) {
        Object[] objArr = this.d;
        if (objArr.length == 1 && jh6Var.d.length == 2 && jh6Var.b == 0) {
            jh6Var.a = this.b;
            return jh6Var;
        }
        if (this.c == lr0Var) {
            objArr[i] = jh6Var;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = jh6Var;
        return new jh6(this.a, this.b, objArrCopyOf, lr0Var);
    }

    public final jh6 s(int i) {
        Object obj = this.d[i];
        obj.getClass();
        return (jh6) obj;
    }

    public final int t(int i) {
        return (this.d.length - 1) - Integer.bitCount(this.b & (i - 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c6, code lost:
    
        if (r13 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00cf, code lost:
    
        if (r13 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d2, code lost:
    
        r13.b = w(r11, r4, (com.aibrowser.runtime.jh6) r13.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00dc, code lost:
    
        return r13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.aibrowser.runtime.ex0 u(int r12, int r13, java.lang.Object r14, java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.jh6.u(int, int, java.lang.Object, java.lang.Object):com.aibrowser.runtime.ex0");
    }

    public final jh6 v(int i, int i2, Object obj) {
        jh6 jh6VarV;
        int iW = 1 << ip2.w(i, i2);
        if (h(iW)) {
            int iF = f(iW);
            if (!qp2.o(obj, this.d[iF])) {
                return this;
            }
            Object[] objArr = this.d;
            if (objArr.length != 2) {
                return new jh6(this.a ^ iW, this.b, ip2.F(iF, objArr), null);
            }
        } else {
            if (!i(iW)) {
                return this;
            }
            int iT = t(iW);
            jh6 jh6VarS = s(iT);
            if (i2 == 30) {
                wn2 wn2VarJ = et2.J(et2.R(0, jh6VarS.d.length), 2);
                int i3 = wn2VarJ.k;
                int i4 = wn2VarJ.l;
                int i5 = wn2VarJ.m;
                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                    while (true) {
                        if (!qp2.o(obj, jh6VarS.d[i3])) {
                            if (i3 == i4) {
                                jh6VarV = jh6VarS;
                                break;
                            }
                            i3 += i5;
                        } else {
                            Object[] objArr2 = jh6VarS.d;
                            if (objArr2.length != 2) {
                                jh6VarV = new jh6(0, 0, ip2.F(i3, objArr2), null);
                                break;
                            }
                            jh6VarV = null;
                            break;
                        }
                    }
                } else {
                    jh6VarV = jh6VarS;
                    break;
                }
            } else {
                jh6VarV = jh6VarS.v(i, i2 + 5, obj);
            }
            if (jh6VarV != null) {
                return jh6VarS != jh6VarV ? w(iT, iW, jh6VarV) : this;
            }
            Object[] objArr3 = this.d;
            if (objArr3.length != 1) {
                return new jh6(this.a, this.b ^ iW, ip2.G(iT, objArr3), null);
            }
        }
        return null;
    }

    public final jh6 w(int i, int i2, jh6 jh6Var) {
        Object[] objArr = jh6Var.d;
        if (objArr.length != 2 || jh6Var.b != 0) {
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            objArrCopyOf[i] = jh6Var;
            return new jh6(this.a, this.b, objArrCopyOf, null);
        }
        if (this.d.length == 1) {
            jh6Var.a = this.b;
            return jh6Var;
        }
        int iF = f(i2);
        Object[] objArr3 = this.d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        ix.y0(objArrCopyOf2, objArrCopyOf2, i + 2, i + 1, objArr3.length);
        ix.y0(objArrCopyOf2, objArrCopyOf2, iF + 2, iF, i);
        objArrCopyOf2[iF] = obj;
        objArrCopyOf2[iF + 1] = obj2;
        return new jh6(this.a ^ i2, this.b ^ i2, objArrCopyOf2, null);
    }

    public final Object x(int i) {
        return this.d[i + 1];
    }
}
