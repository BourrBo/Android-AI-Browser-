package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lm4 extends i1 {
    public final Object[] k;
    public final Object[] l;
    public final int m;
    public final int n;

    public lm4(Object[] objArr, Object[] objArr2, int i, int i2) {
        this.k = objArr;
        this.l = objArr2;
        this.m = i;
        this.n = i2;
        if (!(a() > 32)) {
            ur4.a("Trie-based persistent vector should have at least 33 elements, got " + a());
        }
        int length = objArr2.length;
    }

    public static Object[] j(Object[] objArr, int i, int i2, Object obj, j3 j3Var) {
        int iW = fo2.w(i2, i);
        if (i == 0) {
            Object[] objArrCopyOf = iW == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            ix.y0(objArr, objArrCopyOf, iW + 1, iW, 31);
            j3Var.k = objArr[31];
            objArrCopyOf[iW] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i3 = i - 5;
        Object obj2 = objArr[iW];
        obj2.getClass();
        objArrCopyOf2[iW] = j((Object[]) obj2, i3, i2, obj, j3Var);
        while (true) {
            iW++;
            if (iW >= 32 || objArrCopyOf2[iW] == null) {
                break;
            }
            Object obj3 = objArr[iW];
            obj3.getClass();
            objArrCopyOf2[iW] = j((Object[]) obj3, i3, 0, j3Var.k, j3Var);
        }
        return objArrCopyOf2;
    }

    public static Object[] l(Object[] objArr, int i, int i2, j3 j3Var) {
        Object[] objArrL;
        int iW = fo2.w(i2, i);
        if (i == 5) {
            j3Var.k = objArr[iW];
            objArrL = null;
        } else {
            Object obj = objArr[iW];
            obj.getClass();
            objArrL = l((Object[]) obj, i - 5, i2, j3Var);
        }
        if (objArrL == null && iW == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        objArrCopyOf[iW] = objArrL;
        return objArrCopyOf;
    }

    public static Object[] r(int i, int i2, Object obj, Object[] objArr) {
        int iW = fo2.w(i2, i);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        if (i == 0) {
            objArrCopyOf[iW] = obj;
            return objArrCopyOf;
        }
        Object obj2 = objArrCopyOf[iW];
        obj2.getClass();
        objArrCopyOf[iW] = r(i - 5, i2, obj, (Object[]) obj2);
        return objArrCopyOf;
    }

    @Override // com.aibrowser.runtime.g0
    public final int a() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.i1
    public final i1 b(int i, Object obj) {
        int i2 = this.m;
        vp2.e(i, i2);
        if (i == i2) {
            return c(obj);
        }
        int iQ = q();
        Object[] objArr = this.k;
        if (i >= iQ) {
            return k(i - iQ, obj, objArr);
        }
        j3 j3Var = new j3(null);
        return k(0, j3Var.k, j(objArr, this.n, i, obj, j3Var));
    }

    @Override // com.aibrowser.runtime.i1
    public final i1 c(Object obj) {
        int iQ = q();
        int i = this.m;
        int i2 = i - iQ;
        Object[] objArr = this.k;
        Object[] objArr2 = this.l;
        if (i2 < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            objArrCopyOf[i2] = obj;
            return new lm4(objArr, objArrCopyOf, i + 1, this.n);
        }
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj;
        return m(objArr, objArr2, objArr3);
    }

    @Override // com.aibrowser.runtime.i1
    public final mm4 f() {
        return new mm4(this, this.k, this.l, this.n);
    }

    @Override // com.aibrowser.runtime.i1
    public final i1 g(h1 h1Var) {
        mm4 mm4Var = new mm4(this, this.k, this.l, this.n);
        mm4Var.A(h1Var);
        return mm4Var.c();
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object[] objArr;
        vp2.c(i, a());
        if (q() <= i) {
            objArr = this.l;
        } else {
            Object[] objArr2 = this.k;
            for (int i2 = this.n; i2 > 0; i2 -= 5) {
                Object[] objArr3 = objArr2[fo2.w(i, i2)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    @Override // com.aibrowser.runtime.i1
    public final i1 h(int i) {
        vp2.c(i, a());
        int iQ = q();
        int i2 = this.n;
        Object[] objArr = this.k;
        return i >= iQ ? p(objArr, iQ, i2, i - iQ) : p(o(objArr, i2, i, new j3(this.l[0])), iQ, i2, 0);
    }

    @Override // com.aibrowser.runtime.i1
    public final i1 i(int i, Object obj) {
        int i2 = this.m;
        vp2.c(i, i2);
        int iQ = q();
        Object[] objArr = this.k;
        Object[] objArr2 = this.l;
        int i3 = this.n;
        if (iQ > i) {
            return new lm4(r(i3, i, obj, objArr), objArr2, i2, i3);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        objArrCopyOf[i & 31] = obj;
        return new lm4(objArr, objArrCopyOf, i2, i3);
    }

    public final lm4 k(int i, Object obj, Object[] objArr) {
        int iQ = q();
        int i2 = this.m;
        int i3 = i2 - iQ;
        Object[] objArr2 = this.l;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        if (i3 < 32) {
            ix.y0(objArr2, objArrCopyOf, i + 1, i, i3);
            objArrCopyOf[i] = obj;
            return new lm4(objArr, objArrCopyOf, i2 + 1, this.n);
        }
        Object obj2 = objArr2[31];
        ix.y0(objArr2, objArrCopyOf, i + 1, i, i3 - 1);
        objArrCopyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return m(objArr, objArrCopyOf, objArr3);
    }

    @Override // com.aibrowser.runtime.a1, java.util.List
    public final ListIterator listIterator(int i) {
        vp2.e(i, this.m);
        return new nm4(this.k, this.l, i, this.m, (this.n / 5) + 1);
    }

    public final lm4 m(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.m;
        int i2 = i >> 5;
        int i3 = this.n;
        if (i2 <= (1 << i3)) {
            return new lm4(n(i3, objArr, objArr2), objArr3, i + 1, i3);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i4 = i3 + 5;
        return new lm4(n(i4, objArr4, objArr2), objArr3, i + 1, i4);
    }

    public final Object[] n(int i, Object[] objArr, Object[] objArr2) {
        int iW = fo2.w(a() - 1, i);
        Object[] objArrCopyOf = objArr != null ? Arrays.copyOf(objArr, 32) : new Object[32];
        if (i == 5) {
            objArrCopyOf[iW] = objArr2;
            return objArrCopyOf;
        }
        objArrCopyOf[iW] = n(i - 5, (Object[]) objArrCopyOf[iW], objArr2);
        return objArrCopyOf;
    }

    public final Object[] o(Object[] objArr, int i, int i2, j3 j3Var) {
        int iW = fo2.w(i2, i);
        if (i == 0) {
            Object[] objArrCopyOf = iW == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            ix.y0(objArr, objArrCopyOf, iW, iW + 1, 32);
            objArrCopyOf[31] = j3Var.k;
            j3Var.k = objArr[iW];
            return objArrCopyOf;
        }
        int iW2 = objArr[31] == null ? fo2.w(q() - 1, i) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i3 = i - 5;
        int i4 = iW + 1;
        if (i4 <= iW2) {
            while (true) {
                Object obj = objArrCopyOf2[iW2];
                obj.getClass();
                objArrCopyOf2[iW2] = o((Object[]) obj, i3, 0, j3Var);
                if (iW2 == i4) {
                    break;
                }
                iW2--;
            }
        }
        Object obj2 = objArrCopyOf2[iW];
        obj2.getClass();
        objArrCopyOf2[iW] = o((Object[]) obj2, i3, i2, j3Var);
        return objArrCopyOf2;
    }

    public final i1 p(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.m - i;
        if (i4 != 1) {
            Object[] objArr2 = this.l;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            int i5 = i4 - 1;
            if (i3 < i5) {
                ix.y0(objArr2, objArrCopyOf, i3, i3 + 1, i4);
            }
            objArrCopyOf[i5] = null;
            return new lm4(objArr, objArrCopyOf, (i + i4) - 1, i2);
        }
        if (i2 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
            }
            return new hu5(objArr);
        }
        j3 j3Var = new j3(null);
        Object[] objArrL = l(objArr, i2, i - 1, j3Var);
        objArrL.getClass();
        Object obj = j3Var.k;
        obj.getClass();
        Object[] objArr3 = (Object[]) obj;
        if (objArrL[1] != null) {
            return new lm4(objArrL, objArr3, i, i2);
        }
        Object obj2 = objArrL[0];
        obj2.getClass();
        return new lm4((Object[]) obj2, objArr3, i, i2 - 5);
    }

    public final int q() {
        return (this.m - 1) & (-32);
    }
}
