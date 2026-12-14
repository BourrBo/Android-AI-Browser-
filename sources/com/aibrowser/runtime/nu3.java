package com.aibrowser.runtime;

import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class nu3 implements RandomAccess {
    public Object[] k;
    public mu3 l;
    public int m;

    public nu3(int i, Object[] objArr) {
        this.k = objArr;
        this.m = i;
    }

    public final void a(int i, Object obj) {
        int i2 = this.m + 1;
        if (this.k.length < i2) {
            m(i2);
        }
        Object[] objArr = this.k;
        int i3 = this.m;
        if (i != i3) {
            System.arraycopy(objArr, i, objArr, i + 1, i3 - i);
        }
        objArr[i] = obj;
        this.m++;
    }

    public final void b(Object obj) {
        int i = this.m + 1;
        if (this.k.length < i) {
            m(i);
        }
        Object[] objArr = this.k;
        int i2 = this.m;
        objArr[i2] = obj;
        this.m = i2 + 1;
    }

    public final void c(int i, nu3 nu3Var) {
        int i2 = nu3Var.m;
        if (i2 == 0) {
            return;
        }
        int i3 = this.m + i2;
        if (this.k.length < i3) {
            m(i3);
        }
        Object[] objArr = this.k;
        int i4 = this.m;
        if (i != i4) {
            System.arraycopy(objArr, i, objArr, i + i2, i4 - i);
        }
        System.arraycopy(nu3Var.k, 0, objArr, i, i2);
        this.m += i2;
    }

    public final void d(int i, List list) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        int i2 = this.m + size;
        if (this.k.length < i2) {
            m(i2);
        }
        Object[] objArr = this.k;
        int i3 = this.m;
        if (i != i3) {
            System.arraycopy(objArr, i, objArr, i + size, i3 - i);
        }
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            objArr[i + i4] = list.get(i4);
        }
        this.m += size;
    }

    public final boolean e(int i, Collection collection) {
        int i2 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size();
        int i3 = this.m + size;
        if (this.k.length < i3) {
            m(i3);
        }
        Object[] objArr = this.k;
        int i4 = this.m;
        if (i != i4) {
            System.arraycopy(objArr, i, objArr, i + size, i4 - i);
        }
        for (Object obj : collection) {
            int i5 = i2 + 1;
            if (i2 < 0) {
                qp2.l0();
                throw null;
            }
            objArr[i2 + i] = obj;
            i2 = i5;
        }
        this.m += size;
        return true;
    }

    public final List f() {
        mu3 mu3Var = this.l;
        if (mu3Var != null) {
            return mu3Var;
        }
        mu3 mu3Var2 = new mu3(this);
        this.l = mu3Var2;
        return mu3Var2;
    }

    public final void g() {
        Object[] objArr = this.k;
        int i = this.m;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.m = 0;
    }

    public final boolean h(Object obj) {
        int i = this.m - 1;
        if (i >= 0) {
            for (int i2 = 0; !qp2.o(this.k[i2], obj); i2++) {
                if (i2 != i) {
                }
            }
            return true;
        }
        return false;
    }

    public final int i(Object obj) {
        Object[] objArr = this.k;
        int i = this.m;
        for (int i2 = 0; i2 < i; i2++) {
            if (qp2.o(obj, objArr[i2])) {
                return i2;
            }
        }
        return -1;
    }

    public final boolean j(Object obj) {
        int i = i(obj);
        if (i < 0) {
            return false;
        }
        k(i);
        return true;
    }

    public final Object k(int i) {
        Object[] objArr = this.k;
        Object obj = objArr[i];
        int i2 = this.m;
        if (i != i2 - 1) {
            int i3 = i + 1;
            System.arraycopy(objArr, i3, objArr, i, i2 - i3);
        }
        int i4 = this.m - 1;
        this.m = i4;
        objArr[i4] = null;
        return obj;
    }

    public final void l(int i, int i2) {
        if (i2 > i) {
            int i3 = this.m;
            if (i2 < i3) {
                Object[] objArr = this.k;
                System.arraycopy(objArr, i2, objArr, i, i3 - i2);
            }
            int i4 = this.m;
            int i5 = i4 - (i2 - i);
            int i6 = i4 - 1;
            if (i5 <= i6) {
                int i7 = i5;
                while (true) {
                    this.k[i7] = null;
                    if (i7 == i6) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            this.m = i5;
        }
    }

    public final void m(int i) {
        Object[] objArr = this.k;
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i, length * 2)];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        this.k = objArr2;
    }
}
