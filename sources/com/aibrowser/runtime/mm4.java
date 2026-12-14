package com.aibrowser.runtime;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mm4 extends f1 implements Collection, bz2 {
    public i1 k;
    public Object[] l;
    public Object[] m;
    public int n;
    public lr0 o = new lr0(15);
    public Object[] p;
    public Object[] q;
    public int r;

    public mm4(i1 i1Var, Object[] objArr, Object[] objArr2, int i) {
        this.k = i1Var;
        this.l = objArr;
        this.m = objArr2;
        this.n = i;
        this.p = objArr;
        this.q = objArr2;
        this.r = i1Var.a();
    }

    public static void e(Object[] objArr, int i, Iterator it) {
        while (i < 32 && it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
    }

    public final boolean A(k82 k82Var) {
        int i;
        k82 k82Var2 = k82Var;
        int iG = G();
        Object[] objArrP = null;
        j3 j3Var = new j3(null);
        boolean z = false;
        if (this.p != null) {
            b1 b1VarK = k(0);
            int iY = 32;
            while (iY == 32 && b1VarK.hasNext()) {
                iY = y(k82Var2, (Object[]) b1VarK.next(), 32, j3Var);
            }
            if (iY == 32) {
                int iZ = z(k82Var2, iG, j3Var);
                if (iZ == 0) {
                    r(this.p, this.r, this.n);
                }
                if (iZ != iG) {
                }
            } else {
                int i2 = (b1VarK.k - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iW = iY;
                while (b1VarK.hasNext()) {
                    iW = w(k82Var2, (Object[]) b1VarK.next(), 32, iW, j3Var, arrayList2, arrayList);
                    k82Var2 = k82Var;
                }
                int iW2 = w(k82Var, this.q, iG, iW, j3Var, arrayList2, arrayList);
                Object obj = j3Var.k;
                obj.getClass();
                Object[] objArr = (Object[]) obj;
                Arrays.fill(objArr, iW2, 32, (Object) null);
                boolean zIsEmpty = arrayList.isEmpty();
                Object[] objArrS = this.p;
                if (zIsEmpty) {
                    objArrS.getClass();
                } else {
                    objArrS = s(objArrS, i2, this.n, arrayList.iterator());
                }
                int size = i2 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    ur4.a("invalid size");
                }
                if (size == 0) {
                    this.n = 0;
                } else {
                    int i3 = size - 1;
                    while (true) {
                        i = this.n;
                        if ((i3 >> i) != 0) {
                            break;
                        }
                        this.n = i - 5;
                        Object[] objArr2 = objArrS[0];
                        objArr2.getClass();
                        objArrS = objArr2;
                    }
                    objArrP = p(objArrS, i3, i);
                }
                this.p = objArrP;
                this.q = objArr;
                this.r = size + iW2;
            }
            z = true;
        } else if (z(k82Var2, iG, j3Var) != iG) {
            z = true;
        }
        if (z) {
            ((AbstractList) this).modCount++;
        }
        return z;
    }

    public final Object[] B(Object[] objArr, int i, int i2, j3 j3Var) {
        int iW = fo2.w(i2, i);
        if (i == 0) {
            Object obj = objArr[iW];
            Object[] objArrL = l(objArr);
            ix.y0(objArr, objArrL, iW, iW + 1, 32);
            objArrL[31] = j3Var.k;
            j3Var.k = obj;
            return objArrL;
        }
        int iW2 = objArr[31] == null ? fo2.w(D() - 1, i) : 31;
        Object[] objArrL2 = l(objArr);
        int i3 = i - 5;
        int i4 = iW + 1;
        if (i4 <= iW2) {
            while (true) {
                Object obj2 = objArrL2[iW2];
                obj2.getClass();
                objArrL2[iW2] = B((Object[]) obj2, i3, 0, j3Var);
                if (iW2 == i4) {
                    break;
                }
                iW2--;
            }
        }
        Object obj3 = objArrL2[iW];
        obj3.getClass();
        objArrL2[iW] = B((Object[]) obj3, i3, i2, j3Var);
        return objArrL2;
    }

    public final Object C(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.r - i;
        Object[] objArr2 = this.q;
        if (i4 == 1) {
            Object obj = objArr2[0];
            r(objArr, i, i2);
            return obj;
        }
        Object obj2 = objArr2[i3];
        Object[] objArrL = l(objArr2);
        ix.y0(objArr2, objArrL, i3, i3 + 1, i4);
        objArrL[i4 - 1] = null;
        this.p = objArr;
        this.q = objArrL;
        this.r = (i + i4) - 1;
        this.n = i2;
        return obj2;
    }

    public final int D() {
        int i = this.r;
        if (i <= 32) {
            return 0;
        }
        return (i - 1) & (-32);
    }

    public final Object[] E(Object[] objArr, int i, int i2, Object obj, j3 j3Var) {
        int iW = fo2.w(i2, i);
        Object[] objArrL = l(objArr);
        if (i != 0) {
            Object obj2 = objArrL[iW];
            obj2.getClass();
            objArrL[iW] = E((Object[]) obj2, i - 5, i2, obj, j3Var);
            return objArrL;
        }
        if (objArrL != objArr) {
            ((AbstractList) this).modCount++;
        }
        j3Var.k = objArrL[iW];
        objArrL[iW] = obj;
        return objArrL;
    }

    public final void F(Collection collection, int i, Object[] objArr, int i2, Object[][] objArr2, int i3, Object[] objArr3) {
        Object[] objArrN;
        if (i3 < 1) {
            ur4.a("requires at least one nullBuffer");
        }
        Object[] objArrL = l(objArr);
        objArr2[0] = objArrL;
        int i4 = i & 31;
        int size = ((collection.size() + i) - 1) & 31;
        int i5 = (i2 - i4) + size;
        if (i5 < 32) {
            ix.y0(objArrL, objArr3, size + 1, i4, i2);
        } else {
            int i6 = i5 - 31;
            if (i3 == 1) {
                objArrN = objArrL;
            } else {
                objArrN = n();
                i3--;
                objArr2[i3] = objArrN;
            }
            int i7 = i2 - i6;
            ix.y0(objArrL, objArr3, 0, i7, i2);
            ix.y0(objArrL, objArrN, size + 1, i4, i7);
            objArr3 = objArrN;
        }
        Iterator it = collection.iterator();
        e(objArrL, i4, it);
        for (int i8 = 1; i8 < i3; i8++) {
            Object[] objArrN2 = n();
            e(objArrN2, 0, it);
            objArr2[i8] = objArrN2;
        }
        e(objArr3, 0, it);
    }

    public final int G() {
        int i = this.r;
        return i <= 32 ? i : i - ((i - 1) & (-32));
    }

    @Override // com.aibrowser.runtime.f1
    public final int a() {
        return this.r;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        vp2.e(i, a());
        if (i == a()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iD = D();
        if (i >= iD) {
            i(i - iD, obj, this.p);
            return;
        }
        j3 j3Var = new j3(null);
        Object[] objArr = this.p;
        objArr.getClass();
        i(0, j3Var.k, h(objArr, this.n, i, obj, j3Var));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        Collection collection2;
        Object[] objArrN;
        vp2.e(i, this.r);
        if (i == this.r) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i2 = (i >> 5) << 5;
        int size = ((collection.size() + (this.r - i2)) - 1) / 32;
        if (size == 0) {
            int i3 = i & 31;
            int size2 = ((collection.size() + i) - 1) & 31;
            Object[] objArr = this.q;
            Object[] objArrL = l(objArr);
            ix.y0(objArr, objArrL, size2 + 1, i3, G());
            e(objArrL, i3, collection.iterator());
            this.q = objArrL;
            this.r = collection.size() + this.r;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iG = G();
        int size3 = collection.size() + this.r;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i >= D()) {
            objArrN = n();
            collection2 = collection;
            F(collection2, i, this.q, iG, objArr2, size, objArrN);
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            Object[] objArr3 = this.q;
            if (size3 > iG) {
                int i4 = size3 - iG;
                Object[] objArrM = m(i4, objArr3);
                g(collection2, i, i4, objArr2, size, objArrM);
                objArr2 = objArr2;
                objArrN = objArrM;
            } else {
                objArrN = n();
                int i5 = iG - size3;
                ix.y0(objArr3, objArrN, 0, i5, iG);
                int i6 = 32 - i5;
                Object[] objArrM2 = m(i6, this.q);
                int i7 = size - 1;
                objArr2[i7] = objArrM2;
                g(collection2, i, i6, objArr2, i7, objArrM2);
                collection2 = collection2;
            }
        }
        this.p = t(this.p, i2, objArr2);
        this.q = objArrN;
        this.r = collection2.size() + this.r;
        return true;
    }

    @Override // com.aibrowser.runtime.f1
    public final Object b(int i) {
        vp2.c(i, a());
        ((AbstractList) this).modCount++;
        int iD = D();
        if (i >= iD) {
            return C(this.p, iD, this.n, i - iD);
        }
        j3 j3Var = new j3(this.q[0]);
        Object[] objArr = this.p;
        objArr.getClass();
        C(B(objArr, this.n, i, j3Var), iD, this.n, 0);
        return j3Var.k;
    }

    public final i1 c() {
        i1 lm4Var;
        Object[] objArr = this.p;
        if (objArr == this.l && this.q == this.m) {
            lm4Var = this.k;
        } else {
            this.o = new lr0((byte) 15);
            this.l = objArr;
            Object[] objArr2 = this.q;
            this.m = objArr2;
            if (objArr == null) {
                lm4Var = objArr2.length == 0 ? hu5.l : new hu5(Arrays.copyOf(objArr2, this.r));
            } else {
                lm4Var = new lm4(objArr, objArr2, this.r, this.n);
            }
        }
        this.k = lm4Var;
        return lm4Var;
    }

    public final int f() {
        return ((AbstractList) this).modCount;
    }

    public final void g(Collection collection, int i, int i2, Object[][] objArr, int i3, Object[] objArr2) {
        if (this.p == null) {
            lw.r("root is null");
            return;
        }
        int i4 = i >> 5;
        b1 b1VarK = k(D() >> 5);
        int i5 = i3;
        Object[] objArrM = objArr2;
        while (b1VarK.k - 1 != i4) {
            Object[] objArr3 = (Object[]) b1VarK.previous();
            ix.y0(objArr3, objArrM, 0, 32 - i2, 32);
            objArrM = m(i2, objArr3);
            i5--;
            objArr[i5] = objArrM;
        }
        Object[] objArr4 = (Object[]) b1VarK.previous();
        int iD = i3 - (((D() >> 5) - 1) - i4);
        if (iD < i3) {
            objArr2 = objArr[iD];
            objArr2.getClass();
        }
        F(collection, i, objArr4, 32, objArr, iD, objArr2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object[] objArr;
        vp2.c(i, a());
        if (D() <= i) {
            objArr = this.q;
        } else {
            Object[] objArr2 = this.p;
            objArr2.getClass();
            for (int i2 = this.n; i2 > 0; i2 -= 5) {
                Object[] objArr3 = objArr2[fo2.w(i, i2)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    public final Object[] h(Object[] objArr, int i, int i2, Object obj, j3 j3Var) {
        Object obj2;
        int iW = fo2.w(i2, i);
        if (i == 0) {
            j3Var.k = objArr[31];
            Object[] objArrL = l(objArr);
            ix.y0(objArr, objArrL, iW + 1, iW, 31);
            objArrL[iW] = obj;
            return objArrL;
        }
        Object[] objArrL2 = l(objArr);
        int i3 = i - 5;
        Object obj3 = objArrL2[iW];
        obj3.getClass();
        objArrL2[iW] = h((Object[]) obj3, i3, i2, obj, j3Var);
        while (true) {
            iW++;
            if (iW >= 32 || (obj2 = objArrL2[iW]) == null) {
                break;
            }
            objArrL2[iW] = h((Object[]) obj2, i3, 0, j3Var.k, j3Var);
        }
        return objArrL2;
    }

    public final void i(int i, Object obj, Object[] objArr) {
        int iG = G();
        Object[] objArrL = l(this.q);
        Object[] objArr2 = this.q;
        if (iG >= 32) {
            Object obj2 = objArr2[31];
            ix.y0(objArr2, objArrL, i + 1, i, 31);
            objArrL[i] = obj;
            u(objArr, objArrL, o(obj2));
            return;
        }
        ix.y0(objArr2, objArrL, i + 1, i, iG);
        objArrL[i] = obj;
        this.p = objArr;
        this.q = objArrL;
        this.r++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final boolean j(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.o;
    }

    public final b1 k(int i) {
        Object[] objArr = this.p;
        if (objArr == null) {
            lw.r("Invalid root");
            return null;
        }
        int iD = D() >> 5;
        vp2.e(i, iD);
        int i2 = this.n;
        return i2 == 0 ? new es5(i, objArr) : new ih6(objArr, i, iD, i2 / 5);
    }

    public final Object[] l(Object[] objArr) {
        if (objArr == null) {
            return n();
        }
        if (j(objArr)) {
            return objArr;
        }
        Object[] objArrN = n();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        ix.A0(objArr, objArrN, 0, length, 6);
        return objArrN;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        vp2.e(i, this.r);
        return new om4(this, i);
    }

    public final Object[] m(int i, Object[] objArr) {
        if (j(objArr)) {
            ix.y0(objArr, objArr, i, 0, 32 - i);
            return objArr;
        }
        Object[] objArrN = n();
        ix.y0(objArr, objArrN, i, 0, 32 - i);
        return objArrN;
    }

    public final Object[] n() {
        Object[] objArr = new Object[33];
        objArr[32] = this.o;
        return objArr;
    }

    public final Object[] o(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.o;
        return objArr;
    }

    public final Object[] p(Object[] objArr, int i, int i2) {
        if (i2 < 0) {
            ur4.a("shift should be positive");
        }
        if (i2 == 0) {
            return objArr;
        }
        int iW = fo2.w(i, i2);
        Object obj = objArr[iW];
        obj.getClass();
        Object objP = p((Object[]) obj, i, i2 - 5);
        if (iW < 31) {
            int i3 = iW + 1;
            if (objArr[i3] != null) {
                if (j(objArr)) {
                    Arrays.fill(objArr, i3, 32, (Object) null);
                }
                Object[] objArrN = n();
                ix.y0(objArr, objArrN, 0, 0, i3);
                objArr = objArrN;
            }
        }
        if (objP == objArr[iW]) {
            return objArr;
        }
        Object[] objArrL = l(objArr);
        objArrL[iW] = objP;
        return objArrL;
    }

    public final Object[] q(Object[] objArr, int i, int i2, j3 j3Var) {
        Object[] objArrQ;
        int iW = fo2.w(i2 - 1, i);
        if (i == 5) {
            j3Var.k = objArr[iW];
            objArrQ = null;
        } else {
            Object obj = objArr[iW];
            obj.getClass();
            objArrQ = q((Object[]) obj, i - 5, i2, j3Var);
        }
        if (objArrQ == null && iW == 0) {
            return null;
        }
        Object[] objArrL = l(objArr);
        objArrL[iW] = objArrQ;
        return objArrL;
    }

    public final void r(Object[] objArr, int i, int i2) {
        if (i2 == 0) {
            this.p = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.q = objArr;
            this.r = i;
            this.n = i2;
            return;
        }
        j3 j3Var = new j3(null);
        objArr.getClass();
        Object[] objArrQ = q(objArr, i2, i, j3Var);
        objArrQ.getClass();
        Object obj = j3Var.k;
        obj.getClass();
        this.q = (Object[]) obj;
        this.r = i;
        if (objArrQ[1] == null) {
            this.p = (Object[]) objArrQ[0];
            this.n = i2 - 5;
        } else {
            this.p = objArrQ;
            this.n = i2;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return A(new h1(collection, (byte) 1));
    }

    public final Object[] s(Object[] objArr, int i, int i2, Iterator it) {
        if (!it.hasNext()) {
            ur4.a("invalid buffersIterator");
        }
        if (!(i2 >= 0)) {
            ur4.a("negative shift");
        }
        if (i2 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrL = l(objArr);
        int iW = fo2.w(i, i2);
        int i3 = i2 - 5;
        objArrL[iW] = s((Object[]) objArrL[iW], i, i3, it);
        while (true) {
            iW++;
            if (iW >= 32 || !it.hasNext()) {
                break;
            }
            objArrL[iW] = s((Object[]) objArrL[iW], 0, i3, it);
        }
        return objArrL;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        vp2.c(i, a());
        if (D() > i) {
            j3 j3Var = new j3(null);
            Object[] objArr = this.p;
            objArr.getClass();
            this.p = E(objArr, this.n, i, obj, j3Var);
            return j3Var.k;
        }
        Object[] objArrL = l(this.q);
        if (objArrL != this.q) {
            ((AbstractList) this).modCount++;
        }
        int i2 = i & 31;
        Object obj2 = objArrL[i2];
        objArrL[i2] = obj;
        this.q = objArrL;
        return obj2;
    }

    public final Object[] t(Object[] objArr, int i, Object[][] objArr2) {
        x0 x0Var = new x0(objArr2);
        int i2 = i >> 5;
        int i3 = this.n;
        Object[] objArrS = i2 < (1 << i3) ? s(objArr, i, i3, x0Var) : l(objArr);
        while (x0Var.hasNext()) {
            this.n += 5;
            objArrS = o(objArrS);
            int i4 = this.n;
            s(objArrS, 1 << i4, i4, x0Var);
        }
        return objArrS;
    }

    public final void u(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.r;
        int i2 = i >> 5;
        int i3 = this.n;
        if (i2 > (1 << i3)) {
            this.p = v(this.n + 5, o(objArr), objArr2);
            this.q = objArr3;
            this.n += 5;
            this.r++;
            return;
        }
        if (objArr == null) {
            this.p = objArr2;
            this.q = objArr3;
            this.r = i + 1;
        } else {
            this.p = v(i3, objArr, objArr2);
            this.q = objArr3;
            this.r++;
        }
    }

    public final Object[] v(int i, Object[] objArr, Object[] objArr2) {
        int iW = fo2.w(a() - 1, i);
        Object[] objArrL = l(objArr);
        if (i == 5) {
            objArrL[iW] = objArr2;
            return objArrL;
        }
        objArrL[iW] = v(i - 5, (Object[]) objArrL[iW], objArr2);
        return objArrL;
    }

    public final int w(k82 k82Var, Object[] objArr, int i, int i2, j3 j3Var, ArrayList arrayList, ArrayList arrayList2) {
        if (j(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = j3Var.k;
        obj.getClass();
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrN = objArr2;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj2 = objArr[i3];
            if (!((Boolean) k82Var.A(obj2)).booleanValue()) {
                if (i2 == 32) {
                    objArrN = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : n();
                    i2 = 0;
                }
                objArrN[i2] = obj2;
                i2++;
            }
        }
        j3Var.k = objArrN;
        if (objArr2 != objArrN) {
            arrayList2.add(objArr2);
        }
        return i2;
    }

    public final int y(k82 k82Var, Object[] objArr, int i, j3 j3Var) {
        Object[] objArrL = objArr;
        int i2 = i;
        boolean z = false;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (((Boolean) k82Var.A(obj)).booleanValue()) {
                if (!z) {
                    objArrL = l(objArr);
                    z = true;
                    i2 = i3;
                }
            } else if (z) {
                objArrL[i2] = obj;
                i2++;
            }
        }
        j3Var.k = objArrL;
        return i2;
    }

    public final int z(k82 k82Var, int i, j3 j3Var) {
        int iY = y(k82Var, this.q, i, j3Var);
        Object obj = j3Var.k;
        if (iY == i) {
            return i;
        }
        obj.getClass();
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iY, i, (Object) null);
        this.q = objArr;
        this.r -= i - iY;
        return iY;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iG = G();
        if (iG < 32) {
            Object[] objArrL = l(this.q);
            objArrL[iG] = obj;
            this.q = objArrL;
            this.r = a() + 1;
        } else {
            u(this.p, this.q, o(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iG = G();
        Iterator it = collection.iterator();
        if (32 - iG >= collection.size()) {
            Object[] objArrL = l(this.q);
            e(objArrL, iG, it);
            this.q = objArrL;
            this.r = collection.size() + this.r;
            return true;
        }
        int size = ((collection.size() + iG) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] objArrL2 = l(this.q);
        e(objArrL2, iG, it);
        objArr[0] = objArrL2;
        for (int i = 1; i < size; i++) {
            Object[] objArrN = n();
            e(objArrN, 0, it);
            objArr[i] = objArrN;
        }
        this.p = t(this.p, D(), objArr);
        Object[] objArrN2 = n();
        e(objArrN2, 0, it);
        this.q = objArrN2;
        this.r = collection.size() + this.r;
        return true;
    }
}
