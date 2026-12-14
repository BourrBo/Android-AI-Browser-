package com.aibrowser.runtime;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class uw extends f1 {
    public static final Object[] n = new Object[0];
    public int k;
    public Object[] l;
    public int m;

    public uw(int i) {
        Object[] objArr;
        if (i == 0) {
            objArr = n;
        } else {
            if (i <= 0) {
                lw.n(ps4.h(i, "Illegal Capacity: "));
                throw null;
            }
            objArr = new Object[i];
        }
        this.l = objArr;
    }

    @Override // com.aibrowser.runtime.f1
    public final int a() {
        return this.m;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2 = this.m;
        if (i < 0 || i > i2) {
            lw.f(ps4.g(i, i2, "index: ", ", size: "));
            return;
        }
        if (i == i2) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        l();
        e(this.m + 1);
        int iK = k(this.k + i);
        int i3 = this.m;
        if (i < ((i3 + 1) >> 1)) {
            int length = iK == 0 ? this.l.length - 1 : iK - 1;
            int i4 = this.k;
            int length2 = i4 == 0 ? this.l.length - 1 : i4 - 1;
            Object[] objArr = this.l;
            if (length >= i4) {
                objArr[length2] = objArr[i4];
                ix.y0(objArr, objArr, i4, i4 + 1, length + 1);
            } else {
                ix.y0(objArr, objArr, i4 - 1, i4, objArr.length);
                Object[] objArr2 = this.l;
                objArr2[objArr2.length - 1] = objArr2[0];
                ix.y0(objArr2, objArr2, 0, 1, length + 1);
            }
            this.l[length] = obj;
            this.k = length2;
        } else {
            int iK2 = k(i3 + this.k);
            Object[] objArr3 = this.l;
            if (iK < iK2) {
                ix.y0(objArr3, objArr3, iK + 1, iK, iK2);
            } else {
                ix.y0(objArr3, objArr3, 1, 0, iK2);
                Object[] objArr4 = this.l;
                objArr4[0] = objArr4[objArr4.length - 1];
                ix.y0(objArr4, objArr4, iK + 1, iK, objArr4.length - 1);
            }
            this.l[iK] = obj;
        }
        this.m++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        int i2 = this.m;
        if (i < 0 || i > i2) {
            lw.f(ps4.g(i, i2, "index: ", ", size: "));
            return false;
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i == this.m) {
            return addAll(collection);
        }
        l();
        e(collection.size() + this.m);
        int iK = k(this.m + this.k);
        int iK2 = k(this.k + i);
        int size = collection.size();
        if (i >= ((this.m + 1) >> 1)) {
            int i3 = iK2 + size;
            Object[] objArr = this.l;
            if (iK2 < iK) {
                int i4 = size + iK;
                if (i4 <= objArr.length) {
                    ix.y0(objArr, objArr, i3, iK2, iK);
                } else if (i3 >= objArr.length) {
                    ix.y0(objArr, objArr, i3 - objArr.length, iK2, iK);
                } else {
                    int length = iK - (i4 - objArr.length);
                    ix.y0(objArr, objArr, 0, length, iK);
                    Object[] objArr2 = this.l;
                    ix.y0(objArr2, objArr2, i3, iK2, length);
                }
            } else {
                ix.y0(objArr, objArr, size, 0, iK);
                Object[] objArr3 = this.l;
                if (i3 >= objArr3.length) {
                    ix.y0(objArr3, objArr3, i3 - objArr3.length, iK2, objArr3.length);
                } else {
                    ix.y0(objArr3, objArr3, 0, objArr3.length - size, objArr3.length);
                    Object[] objArr4 = this.l;
                    ix.y0(objArr4, objArr4, i3, iK2, objArr4.length - size);
                }
            }
            c(iK2, collection);
            return true;
        }
        int i5 = this.k;
        int length2 = i5 - size;
        Object[] objArr5 = this.l;
        if (iK2 < i5) {
            ix.y0(objArr5, objArr5, length2, i5, objArr5.length);
            Object[] objArr6 = this.l;
            if (size >= iK2) {
                ix.y0(objArr6, objArr6, objArr6.length - size, 0, iK2);
            } else {
                ix.y0(objArr6, objArr6, objArr6.length - size, 0, size);
                Object[] objArr7 = this.l;
                ix.y0(objArr7, objArr7, 0, size, iK2);
            }
        } else if (length2 >= 0) {
            ix.y0(objArr5, objArr5, length2, i5, iK2);
        } else {
            length2 += objArr5.length;
            int i6 = iK2 - i5;
            int length3 = objArr5.length - length2;
            if (length3 >= i6) {
                ix.y0(objArr5, objArr5, length2, i5, iK2);
            } else {
                ix.y0(objArr5, objArr5, length2, i5, i5 + length3);
                Object[] objArr8 = this.l;
                ix.y0(objArr8, objArr8, 0, this.k + length3, iK2);
            }
        }
        this.k = length2;
        c(i(iK2 - size), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        l();
        e(this.m + 1);
        int length = this.k;
        if (length == 0) {
            length = this.l.length;
        }
        int i = length - 1;
        this.k = i;
        this.l[i] = obj;
        this.m++;
    }

    public final void addLast(Object obj) {
        l();
        e(this.m + 1);
        this.l[k(this.m + this.k)] = obj;
        this.m++;
    }

    @Override // com.aibrowser.runtime.f1
    public final Object b(int i) {
        int i2 = this.m;
        if (i < 0 || i >= i2) {
            lw.f(ps4.g(i, i2, "index: ", ", size: "));
            return null;
        }
        if (i == a() - 1) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        l();
        int iK = k(this.k + i);
        Object[] objArr = this.l;
        Object obj = objArr[iK];
        int i3 = this.m >> 1;
        int i4 = this.k;
        if (i < i3) {
            if (iK >= i4) {
                ix.y0(objArr, objArr, i4 + 1, i4, iK);
            } else {
                ix.y0(objArr, objArr, 1, 0, iK);
                Object[] objArr2 = this.l;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i5 = this.k;
                ix.y0(objArr2, objArr2, i5 + 1, i5, objArr2.length - 1);
            }
            Object[] objArr3 = this.l;
            int i6 = this.k;
            objArr3[i6] = null;
            this.k = g(i6);
        } else {
            int iK2 = k((a() - 1) + i4);
            Object[] objArr4 = this.l;
            if (iK <= iK2) {
                ix.y0(objArr4, objArr4, iK, iK + 1, iK2 + 1);
            } else {
                ix.y0(objArr4, objArr4, iK, iK + 1, objArr4.length);
                Object[] objArr5 = this.l;
                objArr5[objArr5.length - 1] = objArr5[0];
                ix.y0(objArr5, objArr5, 0, 1, iK2 + 1);
            }
            this.l[iK2] = null;
        }
        this.m--;
        return obj;
    }

    public final void c(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.l.length;
        while (i < length && it.hasNext()) {
            this.l[i] = it.next();
            i++;
        }
        int i2 = this.k;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.l[i3] = it.next();
        }
        this.m = collection.size() + this.m;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            l();
            j(this.k, k(this.m + this.k));
        }
        this.k = 0;
        this.m = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(int i) {
        if (i < 0) {
            lw.r("Deque is too big.");
            return;
        }
        Object[] objArr = this.l;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == n) {
            if (i < 10) {
                i = 10;
            }
            this.l = new Object[i];
            return;
        }
        int length = objArr.length;
        int i2 = length + (length >> 1);
        if (i2 - i < 0) {
            i2 = i;
        }
        if (i2 - 2147483639 > 0) {
            i2 = i > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i2];
        ix.y0(objArr, objArr2, 0, this.k, objArr.length);
        Object[] objArr3 = this.l;
        int length2 = objArr3.length;
        int i3 = this.k;
        ix.y0(objArr3, objArr2, length2 - i3, 0, i3);
        this.k = 0;
        this.l = objArr2;
    }

    public final Object f() {
        if (isEmpty()) {
            return null;
        }
        return this.l[this.k];
    }

    public final Object first() {
        if (!isEmpty()) {
            return this.l[this.k];
        }
        zu3.n("ArrayDeque is empty.");
        return null;
    }

    public final int g(int i) {
        if (i == this.l.length - 1) {
            return 0;
        }
        return i + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int i2 = this.m;
        if (i >= 0 && i < i2) {
            return this.l[k(this.k + i)];
        }
        lw.f(ps4.g(i, i2, "index: ", ", size: "));
        return null;
    }

    public final Object h() {
        if (isEmpty()) {
            return null;
        }
        return this.l[k((a() - 1) + this.k)];
    }

    public final int i(int i) {
        return i < 0 ? i + this.l.length : i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int iK = k(this.m + this.k);
        int length = this.k;
        if (length < iK) {
            while (length < iK) {
                if (qp2.o(obj, this.l[length])) {
                    i = this.k;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (isEmpty() || (length = this.k) < iK) {
            return -1;
        }
        int length2 = this.l.length;
        while (length < length2) {
            if (qp2.o(obj, this.l[length])) {
                i = this.k;
            } else {
                length++;
            }
        }
        for (int i2 = 0; i2 < iK; i2++) {
            if (qp2.o(obj, this.l[i2])) {
                length = i2 + this.l.length;
                i = this.k;
            }
        }
        return -1;
        return length - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return a() == 0;
    }

    public final void j(int i, int i2) {
        Object[] objArr = this.l;
        if (i < i2) {
            Arrays.fill(objArr, i, i2, (Object) null);
        } else {
            Arrays.fill(objArr, i, objArr.length, (Object) null);
            Arrays.fill(this.l, 0, i2, (Object) null);
        }
    }

    public final int k(int i) {
        Object[] objArr = this.l;
        return i >= objArr.length ? i - objArr.length : i;
    }

    public final void l() {
        ((AbstractList) this).modCount++;
    }

    public final Object last() {
        if (isEmpty()) {
            zu3.n("ArrayDeque is empty.");
            return null;
        }
        return this.l[k((a() - 1) + this.k)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr;
        int length;
        int i;
        int iK = k(this.m + this.k);
        int i2 = this.k;
        if (i2 < iK) {
            length = iK - 1;
            if (i2 <= length) {
                while (!qp2.o(obj, this.l[length])) {
                    if (length != i2) {
                        length--;
                    }
                }
                i = this.k;
                return length - i;
            }
            return -1;
        }
        if (!isEmpty() && this.k >= iK) {
            do {
                iK--;
                objArr = this.l;
                if (-1 >= iK) {
                    length = objArr.length - 1;
                    int i3 = this.k;
                    if (i3 <= length) {
                        while (!qp2.o(obj, this.l[length])) {
                            if (length != i3) {
                                length--;
                            }
                        }
                        i = this.k;
                    }
                }
                return length - i;
            } while (!qp2.o(obj, objArr[iK]));
            length = iK + this.l.length;
            i = this.k;
            return length - i;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        b(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iK;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.l.length != 0) {
            int iK2 = k(this.m + this.k);
            int i = this.k;
            if (i < iK2) {
                iK = i;
                while (true) {
                    objArr = this.l;
                    if (i >= iK2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.l[iK] = obj;
                        iK++;
                    }
                    i++;
                }
                Arrays.fill(objArr, iK, iK2, (Object) null);
            } else {
                int length = this.l.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.l;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.l[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                iK = k(i2);
                for (int i3 = 0; i3 < iK2; i3++) {
                    Object[] objArr3 = this.l;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.l[iK] = obj3;
                        iK = g(iK);
                    }
                }
                z = z2;
            }
            if (z) {
                l();
                this.m = i(iK - this.k);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            zu3.n("ArrayDeque is empty.");
            return null;
        }
        l();
        Object[] objArr = this.l;
        int i = this.k;
        Object obj = objArr[i];
        objArr[i] = null;
        this.k = g(i);
        this.m--;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            zu3.n("ArrayDeque is empty.");
            return null;
        }
        l();
        int iK = k((a() - 1) + this.k);
        Object[] objArr = this.l;
        Object obj = objArr[iK];
        objArr[iK] = null;
        this.m--;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        b91.p(i, i2, this.m);
        int i3 = i2 - i;
        if (i3 == 0) {
            return;
        }
        if (i3 == this.m) {
            clear();
            return;
        }
        if (i3 == 1) {
            b(i);
            return;
        }
        l();
        int i4 = this.m - i2;
        int i5 = this.k;
        int i6 = this.k;
        if (i < i4) {
            int iK = k((i - 1) + i5);
            int iK2 = k((i2 - 1) + i6);
            while (i > 0) {
                int i7 = iK + 1;
                int iMin = Math.min(i, Math.min(i7, iK2 + 1));
                Object[] objArr = this.l;
                int i8 = iK2 - iMin;
                int i9 = iK - iMin;
                ix.y0(objArr, objArr, i8 + 1, i9 + 1, i7);
                iK = i(i9);
                iK2 = i(i8);
                i -= iMin;
            }
            int iK3 = k(this.k + i3);
            j(this.k, iK3);
            this.k = iK3;
        } else {
            int iK4 = k(i5 + i2);
            int iK5 = k(i6 + i);
            int i10 = this.m;
            while (true) {
                i10 -= i2;
                if (i10 <= 0) {
                    break;
                }
                Object[] objArr2 = this.l;
                i2 = Math.min(i10, Math.min(objArr2.length - iK4, objArr2.length - iK5));
                Object[] objArr3 = this.l;
                int i11 = iK4 + i2;
                ix.y0(objArr3, objArr3, iK5, iK4, i11);
                iK4 = k(i11);
                iK5 = k(iK5 + i2);
            }
            int iK6 = k(this.m + this.k);
            j(i(iK6 - i3), iK6);
        }
        this.m -= i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iK;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.l.length != 0) {
            int iK2 = k(this.m + this.k);
            int i = this.k;
            if (i < iK2) {
                iK = i;
                while (true) {
                    objArr = this.l;
                    if (i >= iK2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        this.l[iK] = obj;
                        iK++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                Arrays.fill(objArr, iK, iK2, (Object) null);
            } else {
                int length = this.l.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.l;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        this.l[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iK = k(i2);
                for (int i3 = 0; i3 < iK2; i3++) {
                    Object[] objArr3 = this.l;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        this.l[iK] = obj3;
                        iK = g(iK);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                l();
                this.m = i(iK - this.k);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int i2 = this.m;
        if (i < 0 || i >= i2) {
            lw.f(ps4.g(i, i2, "index: ", ", size: "));
            return null;
        }
        int iK = k(this.k + i);
        Object[] objArr = this.l;
        Object obj2 = objArr[iK];
        objArr[iK] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i = this.m;
        if (length < i) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i);
            objNewInstance.getClass();
            objArr = (Object[]) objNewInstance;
        }
        int iK = k(this.m + this.k);
        int i2 = this.k;
        if (i2 < iK) {
            ix.A0(this.l, objArr, i2, iK, 2);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.l;
            ix.y0(objArr2, objArr, 0, this.k, objArr2.length);
            Object[] objArr3 = this.l;
            ix.y0(objArr3, objArr, objArr3.length - this.k, 0, iK);
        }
        int i3 = this.m;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    public uw() {
        this.l = n;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        l();
        e(collection.size() + this.m);
        c(k(this.m + this.k), collection);
        return true;
    }
}
